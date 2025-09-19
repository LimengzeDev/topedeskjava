package org.eclipse.paho.android.service;

import android.os.Bundle;
import android.os.PowerManager;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.eclipse.paho.client.mqttv3.DisconnectedBufferOptions;
import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.IMqttMessageListener;
import org.eclipse.paho.client.mqttv3.IMqttToken;
import org.eclipse.paho.client.mqttv3.MqttAsyncClient;
import org.eclipse.paho.client.mqttv3.MqttCallbackExtended;
import org.eclipse.paho.client.mqttv3.MqttClientPersistence;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.eclipse.paho.client.mqttv3.MqttPersistenceException;
import org.eclipse.paho.client.mqttv3.persist.MqttDefaultFilePersistence;

class MqttConnection implements MqttCallbackExtended {
   private static final String NOT_CONNECTED = "not connected";
   private static final String TAG = "MqttConnection";
   private AlarmPingSender alarmPingSender = null;
   private DisconnectedBufferOptions bufferOpts = null;
   private boolean cleanSession = true;
   private String clientHandle;
   private String clientId;
   private MqttConnectOptions connectOptions;
   private volatile boolean disconnected = true;
   private volatile boolean isConnecting = false;
   private MqttAsyncClient myClient = null;
   private MqttClientPersistence persistence = null;
   private String reconnectActivityToken = null;
   private Map<IMqttDeliveryToken, String> savedActivityTokens = new HashMap();
   private Map<IMqttDeliveryToken, String> savedInvocationContexts = new HashMap();
   private Map<IMqttDeliveryToken, MqttMessage> savedSentMessages = new HashMap();
   private Map<IMqttDeliveryToken, String> savedTopics = new HashMap();
   private String serverURI;
   private MqttService service = null;
   private String wakeLockTag = null;
   private PowerManager.WakeLock wakelock = null;

   MqttConnection(MqttService var1, String var2, String var3, MqttClientPersistence var4, String var5) {
      this.serverURI = var2;
      this.service = var1;
      this.clientId = var3;
      this.persistence = var4;
      this.clientHandle = var5;
      StringBuilder var6 = new StringBuilder(this.getClass().getCanonicalName());
      var6.append(" ");
      var6.append(var3);
      var6.append(" ");
      var6.append("on host ");
      var6.append(var2);
      this.wakeLockTag = var6.toString();
   }

   private void acquireWakeLock() {
      if (this.wakelock == null) {
         this.wakelock = ((PowerManager)this.service.getSystemService("power")).newWakeLock(1, this.wakeLockTag);
      }

      this.wakelock.acquire();
   }

   private void deliverBacklog() {
      Iterator var1 = this.service.messageStore.getAllArrivedMessages(this.clientHandle);

      while(var1.hasNext()) {
         MessageStore.StoredMessage var2 = (MessageStore.StoredMessage)var1.next();
         Bundle var3 = this.messageToBundle(var2.getMessageId(), var2.getTopic(), var2.getMessage());
         var3.putString("MqttService.callbackAction", "messageArrived");
         this.service.callbackToActivity(this.clientHandle, Status.OK, var3);
      }

   }

   private void doAfterConnectFail(Bundle var1) {
      this.acquireWakeLock();
      this.disconnected = true;
      this.setConnectingState(false);
      this.service.callbackToActivity(this.clientHandle, Status.ERROR, var1);
      this.releaseWakeLock();
   }

   private void doAfterConnectSuccess(Bundle var1) {
      this.acquireWakeLock();
      this.service.callbackToActivity(this.clientHandle, Status.OK, var1);
      this.deliverBacklog();
      this.setConnectingState(false);
      this.disconnected = false;
      this.releaseWakeLock();
   }

   private void handleException(Bundle var1, Exception var2) {
      var1.putString("MqttService.errorMessage", var2.getLocalizedMessage());
      var1.putSerializable("MqttService.exception", var2);
      this.service.callbackToActivity(this.clientHandle, Status.ERROR, var1);
   }

   private Bundle messageToBundle(String var1, String var2, MqttMessage var3) {
      Bundle var4 = new Bundle();
      var4.putString("MqttService.messageId", var1);
      var4.putString("MqttService.destinationName", var2);
      var4.putParcelable("MqttService.PARCEL", new ParcelableMqttMessage(var3));
      return var4;
   }

   private void releaseWakeLock() {
      PowerManager.WakeLock var1 = this.wakelock;
      if (var1 != null && var1.isHeld()) {
         this.wakelock.release();
      }

   }

   private void setConnectingState(boolean var1) {
      synchronized(this){}

      try {
         this.isConnecting = var1;
      } finally {
         ;
      }

   }

   private void storeSendDetails(String var1, MqttMessage var2, IMqttDeliveryToken var3, String var4, String var5) {
      this.savedTopics.put(var3, var1);
      this.savedSentMessages.put(var3, var2);
      this.savedActivityTokens.put(var3, var5);
      this.savedInvocationContexts.put(var3, var4);
   }

   void close() {
      this.service.traceDebug("MqttConnection", "close()");

      MqttException var10000;
      label28: {
         MqttAsyncClient var1;
         boolean var10001;
         try {
            var1 = this.myClient;
         } catch (MqttException var3) {
            var10000 = var3;
            var10001 = false;
            break label28;
         }

         if (var1 == null) {
            return;
         }

         try {
            var1.close();
            return;
         } catch (MqttException var2) {
            var10000 = var2;
            var10001 = false;
         }
      }

      MqttException var4 = var10000;
      this.handleException(new Bundle(), var4);
   }

   public void connect(MqttConnectOptions var1, String var2, String var3) {
      this.connectOptions = var1;
      this.reconnectActivityToken = var3;
      if (var1 != null) {
         this.cleanSession = var1.isCleanSession();
      }

      if (this.connectOptions.isCleanSession()) {
         this.service.messageStore.clearArrivedMessages(this.clientHandle);
      }

      MqttService var4 = this.service;
      StringBuilder var14 = new StringBuilder();
      var14.append("Connecting {");
      var14.append(this.serverURI);
      var14.append("} as {");
      var14.append(this.clientId);
      var14.append("}");
      var4.traceDebug("MqttConnection", var14.toString());
      Bundle var23 = new Bundle();
      var23.putString("MqttService.activityToken", var3);
      var23.putString("MqttService.invocationContext", var2);
      var23.putString("MqttService.callbackAction", "connect");

      Exception var10000;
      label92: {
         boolean var10001;
         label93: {
            File var20;
            try {
               if (this.persistence != null) {
                  break label93;
               }

               var20 = this.service.getExternalFilesDir("MqttConnection");
            } catch (Exception var13) {
               var10000 = var13;
               var10001 = false;
               break label92;
            }

            File var15 = var20;
            if (var20 == null) {
               try {
                  var20 = this.service.getDir("MqttConnection", 0);
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label92;
               }

               var15 = var20;
               if (var20 == null) {
                  try {
                     var23.putString("MqttService.errorMessage", "Error! No external and internal storage available");
                     MqttPersistenceException var18 = new MqttPersistenceException();
                     var23.putSerializable("MqttService.exception", var18);
                     this.service.callbackToActivity(this.clientHandle, Status.ERROR, var23);
                     return;
                  } catch (Exception var5) {
                     var10000 = var5;
                     var10001 = false;
                     break label92;
                  }
               }
            }

            try {
               MqttDefaultFilePersistence var22 = new MqttDefaultFilePersistence(var15.getAbsolutePath());
               this.persistence = var22;
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label92;
            }
         }

         MqttConnectionListener var19;
         MqttAsyncClient var24;
         try {
            var19 = new MqttConnectionListener(this, var23, var23) {
               final MqttConnection this$0;
               final Bundle val$resultBundle;

               {
                  this.this$0 = var1;
                  this.val$resultBundle = var3;
               }

               public void onFailure(IMqttToken var1, Throwable var2) {
                  this.val$resultBundle.putString("MqttService.errorMessage", var2.getLocalizedMessage());
                  this.val$resultBundle.putSerializable("MqttService.exception", var2);
                  MqttService var4 = this.this$0.service;
                  StringBuilder var3 = new StringBuilder();
                  var3.append("connect fail, call connect to reconnect.reason:");
                  var3.append(var2.getMessage());
                  var4.traceError("MqttConnection", var3.toString());
                  this.this$0.doAfterConnectFail(this.val$resultBundle);
               }

               public void onSuccess(IMqttToken var1) {
                  this.this$0.doAfterConnectSuccess(this.val$resultBundle);
                  this.this$0.service.traceDebug("MqttConnection", "connect success!");
               }
            };
            var24 = this.myClient;
         } catch (Exception var9) {
            var10000 = var9;
            var10001 = false;
            break label92;
         }

         if (var24 != null) {
            label94: {
               try {
                  if (this.isConnecting) {
                     this.service.traceDebug("MqttConnection", "myClient != null and the client is connecting. Connect return directly.");
                     MqttService var21 = this.service;
                     StringBuilder var17 = new StringBuilder();
                     var17.append("Connect return:isConnecting:");
                     var17.append(this.isConnecting);
                     var17.append(".disconnected:");
                     var17.append(this.disconnected);
                     var21.traceDebug("MqttConnection", var17.toString());
                     return;
                  }
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label94;
               }

               try {
                  if (!this.disconnected) {
                     this.service.traceDebug("MqttConnection", "myClient != null and the client is connected and notify!");
                     this.doAfterConnectSuccess(var23);
                     return;
                  }
               } catch (Exception var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label94;
               }

               try {
                  this.service.traceDebug("MqttConnection", "myClient != null and the client is not connected");
                  this.service.traceDebug("MqttConnection", "Do Real connect!");
                  this.setConnectingState(true);
                  this.myClient.connect(this.connectOptions, var2, var19);
                  return;
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
               }
            }
         } else {
            try {
               AlarmPingSender var25 = new AlarmPingSender(this.service);
               this.alarmPingSender = var25;
               var24 = new MqttAsyncClient(this.serverURI, this.clientId, this.persistence, this.alarmPingSender);
               this.myClient = var24;
               var24.setCallback(this);
               this.service.traceDebug("MqttConnection", "Do Real connect!");
               this.setConnectingState(true);
               this.myClient.connect(this.connectOptions, var2, var19);
               return;
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
            }
         }
      }

      Exception var26 = var10000;
      MqttService var16 = this.service;
      var14 = new StringBuilder();
      var14.append("Exception occurred attempting to connect: ");
      var14.append(var26.getMessage());
      var16.traceError("MqttConnection", var14.toString());
      this.setConnectingState(false);
      this.handleException(var23, var26);
   }

   public void connectComplete(boolean var1, String var2) {
      Bundle var3 = new Bundle();
      var3.putString("MqttService.callbackAction", "connectExtended");
      var3.putBoolean("MqttService.reconnect", var1);
      var3.putString("MqttService.serverURI", var2);
      this.service.callbackToActivity(this.clientHandle, Status.OK, var3);
   }

   public void connectionLost(Throwable var1) {
      MqttService var2 = this.service;
      StringBuilder var3 = new StringBuilder();
      var3.append("connectionLost(");
      var3.append(var1.getMessage());
      var3.append(")");
      var2.traceDebug("MqttConnection", var3.toString());
      this.disconnected = true;

      try {
         if (!this.connectOptions.isAutomaticReconnect()) {
            MqttAsyncClient var7 = this.myClient;
            IMqttActionListener var5 = new IMqttActionListener(this) {
               final MqttConnection this$0;

               {
                  this.this$0 = var1;
               }

               public void onFailure(IMqttToken var1, Throwable var2) {
               }

               public void onSuccess(IMqttToken var1) {
               }
            };
            var7.disconnect((Object)null, var5);
         } else {
            this.alarmPingSender.schedule(100L);
         }
      } catch (Exception var4) {
      }

      Bundle var6 = new Bundle();
      var6.putString("MqttService.callbackAction", "onConnectionLost");
      if (var1 != null) {
         var6.putString("MqttService.errorMessage", var1.getMessage());
         if (var1 instanceof MqttException) {
            var6.putSerializable("MqttService.exception", var1);
         }

         var6.putString("MqttService.exceptionStack", Log.getStackTraceString(var1));
      }

      this.service.callbackToActivity(this.clientHandle, Status.OK, var6);
      this.releaseWakeLock();
   }

   public void deleteBufferedMessage(int var1) {
      this.myClient.deleteBufferedMessage(var1);
   }

   public void deliveryComplete(IMqttDeliveryToken var1) {
      MqttService var3 = this.service;
      StringBuilder var2 = new StringBuilder();
      var2.append("deliveryComplete(");
      var2.append(var1);
      var2.append(")");
      var3.traceDebug("MqttConnection", var2.toString());
      MqttMessage var4 = (MqttMessage)this.savedSentMessages.remove(var1);
      if (var4 != null) {
         String var7 = (String)this.savedTopics.remove(var1);
         String var6 = (String)this.savedActivityTokens.remove(var1);
         String var5 = (String)this.savedInvocationContexts.remove(var1);
         Bundle var8 = this.messageToBundle((String)null, var7, var4);
         if (var6 != null) {
            var8.putString("MqttService.callbackAction", "send");
            var8.putString("MqttService.activityToken", var6);
            var8.putString("MqttService.invocationContext", var5);
            this.service.callbackToActivity(this.clientHandle, Status.OK, var8);
         }

         var8.putString("MqttService.callbackAction", "messageDelivered");
         this.service.callbackToActivity(this.clientHandle, Status.OK, var8);
      }

   }

   void disconnect(long var1, String var3, String var4) {
      this.service.traceDebug("MqttConnection", "disconnect()");
      this.disconnected = true;
      Bundle var5 = new Bundle();
      var5.putString("MqttService.activityToken", var4);
      var5.putString("MqttService.invocationContext", var3);
      var5.putString("MqttService.callbackAction", "disconnect");
      MqttAsyncClient var8 = this.myClient;
      if (var8 != null && var8.isConnected()) {
         MqttConnectionListener var9 = new MqttConnectionListener(this, var5);

         try {
            this.myClient.disconnect(var1, var3, var9);
         } catch (Exception var6) {
            this.handleException(var5, var6);
         }
      } else {
         var5.putString("MqttService.errorMessage", "not connected");
         this.service.traceError("disconnect", "not connected");
         this.service.callbackToActivity(this.clientHandle, Status.ERROR, var5);
      }

      MqttConnectOptions var7 = this.connectOptions;
      if (var7 != null && var7.isCleanSession()) {
         this.service.messageStore.clearArrivedMessages(this.clientHandle);
      }

      this.releaseWakeLock();
   }

   void disconnect(String var1, String var2) {
      this.service.traceDebug("MqttConnection", "disconnect()");
      this.disconnected = true;
      Bundle var3 = new Bundle();
      var3.putString("MqttService.activityToken", var2);
      var3.putString("MqttService.invocationContext", var1);
      var3.putString("MqttService.callbackAction", "disconnect");
      MqttAsyncClient var6 = this.myClient;
      if (var6 != null && var6.isConnected()) {
         MqttConnectionListener var7 = new MqttConnectionListener(this, var3);

         try {
            this.myClient.disconnect(var1, var7);
         } catch (Exception var4) {
            this.handleException(var3, var4);
         }
      } else {
         var3.putString("MqttService.errorMessage", "not connected");
         this.service.traceError("disconnect", "not connected");
         this.service.callbackToActivity(this.clientHandle, Status.ERROR, var3);
      }

      MqttConnectOptions var5 = this.connectOptions;
      if (var5 != null && var5.isCleanSession()) {
         this.service.messageStore.clearArrivedMessages(this.clientHandle);
      }

      this.releaseWakeLock();
   }

   public MqttMessage getBufferedMessage(int var1) {
      return this.myClient.getBufferedMessage(var1);
   }

   public int getBufferedMessageCount() {
      return this.myClient.getBufferedMessageCount();
   }

   public String getClientHandle() {
      return this.clientHandle;
   }

   public String getClientId() {
      return this.clientId;
   }

   public MqttConnectOptions getConnectOptions() {
      return this.connectOptions;
   }

   public IMqttDeliveryToken[] getPendingDeliveryTokens() {
      return this.myClient.getPendingDeliveryTokens();
   }

   public String getServerURI() {
      return this.serverURI;
   }

   public boolean isConnected() {
      MqttAsyncClient var2 = this.myClient;
      boolean var1;
      if (var2 != null && var2.isConnected()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void messageArrived(String var1, MqttMessage var2) throws Exception {
      MqttService var4 = this.service;
      StringBuilder var3 = new StringBuilder();
      var3.append("messageArrived(");
      var3.append(var1);
      var3.append(",{");
      var3.append(var2.toString());
      var3.append("})");
      var4.traceDebug("MqttConnection", var3.toString());
      String var6 = this.service.messageStore.storeArrived(this.clientHandle, var1, var2);
      Bundle var5 = this.messageToBundle(var6, var1, var2);
      var5.putString("MqttService.callbackAction", "messageArrived");
      var5.putString("MqttService.messageId", var6);
      this.service.callbackToActivity(this.clientHandle, Status.OK, var5);
   }

   void offline() {
      if (!this.disconnected && !this.cleanSession) {
         this.connectionLost(new Exception("Android offline"));
      }

   }

   public IMqttDeliveryToken publish(String var1, MqttMessage var2, String var3, String var4) {
      Bundle var8 = new Bundle();
      var8.putString("MqttService.callbackAction", "send");
      var8.putString("MqttService.activityToken", var4);
      var8.putString("MqttService.invocationContext", var3);
      MqttAsyncClient var9 = this.myClient;
      IMqttDeliveryToken var5 = null;
      MqttConnectionListener var7 = null;
      DisconnectedBufferOptions var6 = null;
      IMqttDeliveryToken var14;
      Exception var15;
      Exception var10000;
      IMqttDeliveryToken var17;
      boolean var10001;
      if (var9 != null && var9.isConnected()) {
         var7 = new MqttConnectionListener(this, var8);
         var5 = var6;

         label80: {
            label66: {
               try {
                  var17 = this.myClient.publish(var1, var2, var3, var7);
               } catch (Exception var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label66;
               }

               var5 = var17;

               try {
                  this.storeSendDetails(var1, var2, var17, var3, var4);
                  break label80;
               } catch (Exception var12) {
                  var10000 = var12;
                  var10001 = false;
               }
            }

            var15 = var10000;
            this.handleException(var8, var15);
            var14 = var5;
            return var14;
         }

         var14 = var17;
      } else {
         if (this.myClient != null) {
            var6 = this.bufferOpts;
            if (var6 != null && var6.isBufferEnabled()) {
               MqttConnectionListener var16 = new MqttConnectionListener(this, var8);

               label82: {
                  label68: {
                     try {
                        var17 = this.myClient.publish(var1, var2, var3, var16);
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label68;
                     }

                     var5 = var17;

                     try {
                        this.storeSendDetails(var1, var2, var17, var3, var4);
                        break label82;
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                     }
                  }

                  var15 = var10000;
                  this.handleException(var8, var15);
                  var14 = var5;
                  return var14;
               }

               var14 = var17;
               return var14;
            }
         }

         Log.i("MqttConnection", "Client is not connected, so not sending message");
         var8.putString("MqttService.errorMessage", "not connected");
         this.service.traceError("send", "not connected");
         this.service.callbackToActivity(this.clientHandle, Status.ERROR, var8);
         var14 = var7;
      }

      return var14;
   }

   public IMqttDeliveryToken publish(String var1, byte[] var2, int var3, boolean var4, String var5, String var6) {
      Bundle var9 = new Bundle();
      var9.putString("MqttService.callbackAction", "send");
      var9.putString("MqttService.activityToken", var6);
      var9.putString("MqttService.invocationContext", var5);
      MqttAsyncClient var10 = this.myClient;
      MqttMessage var8 = null;
      Object var7 = null;
      IMqttDeliveryToken var14;
      if (var10 != null && var10.isConnected()) {
         MqttConnectionListener var13 = new MqttConnectionListener(this, var9);

         IMqttDeliveryToken var15;
         label38: {
            Exception var16;
            label24: {
               try {
                  var8 = new MqttMessage(var2);
                  var8.setQos(var3);
                  var8.setRetained(var4);
                  var15 = this.myClient.publish(var1, var2, var3, var4, var5, var13);
               } catch (Exception var12) {
                  var16 = var12;
                  var14 = (IMqttDeliveryToken)var7;
                  break label24;
               }

               try {
                  this.storeSendDetails(var1, var8, var15, var5, var6);
                  break label38;
               } catch (Exception var11) {
                  var16 = var11;
                  var14 = var15;
               }
            }

            this.handleException(var9, var16);
            return var14;
         }

         var14 = var15;
      } else {
         var9.putString("MqttService.errorMessage", "not connected");
         this.service.traceError("send", "not connected");
         this.service.callbackToActivity(this.clientHandle, Status.ERROR, var9);
         var14 = var8;
      }

      return var14;
   }

   void reconnect() {
      synchronized(this){}

      try {
         if (this.myClient == null) {
            this.service.traceError("MqttConnection", "Reconnect myClient = null. Will not do reconnect");
            return;
         }

         if (!this.isConnecting) {
            if (!this.service.isOnline()) {
               this.service.traceDebug("MqttConnection", "The network is not reachable. Will not do reconnect");
               return;
            }

            Bundle var1;
            StringBuilder var3;
            if (this.connectOptions.isAutomaticReconnect()) {
               Log.i("MqttConnection", "Requesting Automatic reconnect using New Java AC");
               var1 = new Bundle();
               var1.putString("MqttService.activityToken", this.reconnectActivityToken);
               var1.putString("MqttService.invocationContext", (String)null);
               var1.putString("MqttService.callbackAction", "connect");

               try {
                  this.myClient.reconnect();
               } catch (MqttException var11) {
                  var3 = new StringBuilder();
                  var3.append("Exception occurred attempting to reconnect: ");
                  var3.append(var11.getMessage());
                  Log.e("MqttConnection", var3.toString());
                  this.setConnectingState(false);
                  this.handleException(var1, var11);
               }

               return;
            } else {
               if (this.disconnected && !this.cleanSession) {
                  this.service.traceDebug("MqttConnection", "Do Real Reconnect!");
                  var1 = new Bundle();
                  var1.putString("MqttService.activityToken", this.reconnectActivityToken);
                  var1.putString("MqttService.invocationContext", (String)null);
                  var1.putString("MqttService.callbackAction", "connect");

                  try {
                     MqttConnectionListener var13 = new MqttConnectionListener(this, var1, var1) {
                        final MqttConnection this$0;
                        final Bundle val$resultBundle;

                        {
                           this.this$0 = var1;
                           this.val$resultBundle = var3;
                        }

                        public void onFailure(IMqttToken var1, Throwable var2) {
                           this.val$resultBundle.putString("MqttService.errorMessage", var2.getLocalizedMessage());
                           this.val$resultBundle.putSerializable("MqttService.exception", var2);
                           this.this$0.service.callbackToActivity(this.this$0.clientHandle, Status.ERROR, this.val$resultBundle);
                           this.this$0.doAfterConnectFail(this.val$resultBundle);
                        }

                        public void onSuccess(IMqttToken var1) {
                           this.this$0.service.traceDebug("MqttConnection", "Reconnect Success!");
                           this.this$0.service.traceDebug("MqttConnection", "DeliverBacklog when reconnect.");
                           this.this$0.doAfterConnectSuccess(this.val$resultBundle);
                        }
                     };
                     this.myClient.connect(this.connectOptions, (Object)null, var13);
                     this.setConnectingState(true);
                  } catch (MqttException var9) {
                     MqttService var2 = this.service;
                     var3 = new StringBuilder();
                     var3.append("Cannot reconnect to remote server.");
                     var3.append(var9.getMessage());
                     var2.traceError("MqttConnection", var3.toString());
                     this.setConnectingState(false);
                     this.handleException(var1, var9);
                  } catch (Exception var10) {
                     MqttService var14 = this.service;
                     StringBuilder var4 = new StringBuilder();
                     var4.append("Cannot reconnect to remote server.");
                     var4.append(var10.getMessage());
                     var14.traceError("MqttConnection", var4.toString());
                     this.setConnectingState(false);
                     MqttException var15 = new MqttException(6, var10.getCause());
                     this.handleException(var1, var15);
                  }

                  return;
               }

               return;
            }
         }

         this.service.traceDebug("MqttConnection", "The client is connecting. Reconnect return directly.");
      } finally {
         ;
      }

   }

   public void setBufferOpts(DisconnectedBufferOptions var1) {
      this.bufferOpts = var1;
      this.myClient.setBufferOpts(var1);
   }

   public void setClientHandle(String var1) {
      this.clientHandle = var1;
   }

   public void setClientId(String var1) {
      this.clientId = var1;
   }

   public void setConnectOptions(MqttConnectOptions var1) {
      this.connectOptions = var1;
   }

   public void setServerURI(String var1) {
      this.serverURI = var1;
   }

   public void subscribe(String var1, int var2, String var3, String var4) {
      MqttService var5 = this.service;
      StringBuilder var6 = new StringBuilder();
      var6.append("subscribe({");
      var6.append(var1);
      var6.append("},");
      var6.append(var2);
      var6.append(",{");
      var6.append(var3);
      var6.append("}, {");
      var6.append(var4);
      var6.append("}");
      var5.traceDebug("MqttConnection", var6.toString());
      Bundle var8 = new Bundle();
      var8.putString("MqttService.callbackAction", "subscribe");
      var8.putString("MqttService.activityToken", var4);
      var8.putString("MqttService.invocationContext", var3);
      MqttAsyncClient var9 = this.myClient;
      if (var9 != null && var9.isConnected()) {
         MqttConnectionListener var10 = new MqttConnectionListener(this, var8);

         try {
            this.myClient.subscribe(var1, var2, var3, var10);
         } catch (Exception var7) {
            this.handleException(var8, var7);
         }
      } else {
         var8.putString("MqttService.errorMessage", "not connected");
         this.service.traceError("subscribe", "not connected");
         this.service.callbackToActivity(this.clientHandle, Status.ERROR, var8);
      }

   }

   public void subscribe(String[] var1, int[] var2, String var3, String var4) {
      MqttService var5 = this.service;
      StringBuilder var6 = new StringBuilder();
      var6.append("subscribe({");
      var6.append(Arrays.toString(var1));
      var6.append("},");
      var6.append(Arrays.toString(var2));
      var6.append(",{");
      var6.append(var3);
      var6.append("}, {");
      var6.append(var4);
      var6.append("}");
      var5.traceDebug("MqttConnection", var6.toString());
      Bundle var8 = new Bundle();
      var8.putString("MqttService.callbackAction", "subscribe");
      var8.putString("MqttService.activityToken", var4);
      var8.putString("MqttService.invocationContext", var3);
      MqttAsyncClient var9 = this.myClient;
      if (var9 != null && var9.isConnected()) {
         MqttConnectionListener var10 = new MqttConnectionListener(this, var8);

         try {
            this.myClient.subscribe(var1, var2, var3, var10);
         } catch (Exception var7) {
            this.handleException(var8, var7);
         }
      } else {
         var8.putString("MqttService.errorMessage", "not connected");
         this.service.traceError("subscribe", "not connected");
         this.service.callbackToActivity(this.clientHandle, Status.ERROR, var8);
      }

   }

   public void subscribe(String[] var1, int[] var2, String var3, String var4, IMqttMessageListener[] var5) {
      MqttService var6 = this.service;
      StringBuilder var7 = new StringBuilder();
      var7.append("subscribe({");
      var7.append(Arrays.toString(var1));
      var7.append("},");
      var7.append(Arrays.toString(var2));
      var7.append(",{");
      var7.append(var3);
      var7.append("}, {");
      var7.append(var4);
      var7.append("}");
      var6.traceDebug("MqttConnection", var7.toString());
      Bundle var9 = new Bundle();
      var9.putString("MqttService.callbackAction", "subscribe");
      var9.putString("MqttService.activityToken", var4);
      var9.putString("MqttService.invocationContext", var3);
      MqttAsyncClient var10 = this.myClient;
      if (var10 != null && var10.isConnected()) {
         new MqttConnectionListener(this, var9);

         try {
            this.myClient.subscribe(var1, var2, var5);
         } catch (Exception var8) {
            this.handleException(var9, var8);
         }
      } else {
         var9.putString("MqttService.errorMessage", "not connected");
         this.service.traceError("subscribe", "not connected");
         this.service.callbackToActivity(this.clientHandle, Status.ERROR, var9);
      }

   }

   void unsubscribe(String var1, String var2, String var3) {
      MqttService var4 = this.service;
      StringBuilder var5 = new StringBuilder();
      var5.append("unsubscribe({");
      var5.append(var1);
      var5.append("},{");
      var5.append(var2);
      var5.append("}, {");
      var5.append(var3);
      var5.append("})");
      var4.traceDebug("MqttConnection", var5.toString());
      Bundle var9 = new Bundle();
      var9.putString("MqttService.callbackAction", "unsubscribe");
      var9.putString("MqttService.activityToken", var3);
      var9.putString("MqttService.invocationContext", var2);
      MqttAsyncClient var7 = this.myClient;
      if (var7 != null && var7.isConnected()) {
         MqttConnectionListener var8 = new MqttConnectionListener(this, var9);

         try {
            this.myClient.unsubscribe((String)var1, var2, var8);
         } catch (Exception var6) {
            this.handleException(var9, var6);
         }
      } else {
         var9.putString("MqttService.errorMessage", "not connected");
         this.service.traceError("subscribe", "not connected");
         this.service.callbackToActivity(this.clientHandle, Status.ERROR, var9);
      }

   }

   void unsubscribe(String[] var1, String var2, String var3) {
      MqttService var4 = this.service;
      StringBuilder var5 = new StringBuilder();
      var5.append("unsubscribe({");
      var5.append(Arrays.toString(var1));
      var5.append("},{");
      var5.append(var2);
      var5.append("}, {");
      var5.append(var3);
      var5.append("})");
      var4.traceDebug("MqttConnection", var5.toString());
      Bundle var9 = new Bundle();
      var9.putString("MqttService.callbackAction", "unsubscribe");
      var9.putString("MqttService.activityToken", var3);
      var9.putString("MqttService.invocationContext", var2);
      MqttAsyncClient var7 = this.myClient;
      if (var7 != null && var7.isConnected()) {
         MqttConnectionListener var8 = new MqttConnectionListener(this, var9);

         try {
            this.myClient.unsubscribe((String[])var1, var2, var8);
         } catch (Exception var6) {
            this.handleException(var9, var6);
         }
      } else {
         var9.putString("MqttService.errorMessage", "not connected");
         this.service.traceError("subscribe", "not connected");
         this.service.callbackToActivity(this.clientHandle, Status.ERROR, var9);
      }

   }

   private class MqttConnectionListener implements IMqttActionListener {
      private final Bundle resultBundle;
      final MqttConnection this$0;

      private MqttConnectionListener(MqttConnection var1, Bundle var2) {
         this.this$0 = var1;
         this.resultBundle = var2;
      }

      // $FF: synthetic method
      MqttConnectionListener(MqttConnection var1, Bundle var2, Object var3) {
         this(var1, var2);
      }

      public void onFailure(IMqttToken var1, Throwable var2) {
         this.resultBundle.putString("MqttService.errorMessage", var2.getLocalizedMessage());
         this.resultBundle.putSerializable("MqttService.exception", var2);
         this.this$0.service.callbackToActivity(this.this$0.clientHandle, Status.ERROR, this.resultBundle);
      }

      public void onSuccess(IMqttToken var1) {
         this.this$0.service.callbackToActivity(this.this$0.clientHandle, Status.OK, this.resultBundle);
      }
   }
}
