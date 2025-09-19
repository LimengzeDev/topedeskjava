package org.eclipse.paho.client.mqttv3.internal;

import java.util.Enumeration;
import java.util.Properties;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.eclipse.paho.client.mqttv3.BufferedMessage;
import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import org.eclipse.paho.client.mqttv3.IMqttAsyncClient;
import org.eclipse.paho.client.mqttv3.IMqttMessageListener;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttCallbackExtended;
import org.eclipse.paho.client.mqttv3.MqttClientPersistence;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.eclipse.paho.client.mqttv3.MqttPersistenceException;
import org.eclipse.paho.client.mqttv3.MqttPingSender;
import org.eclipse.paho.client.mqttv3.MqttToken;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttConnack;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttConnect;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttDisconnect;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttPublish;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

public class ClientComms {
   public static String BUILD_LEVEL;
   private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.internal.ClientComms";
   private static final byte CLOSED = 4;
   private static final byte CONNECTED = 0;
   private static final byte CONNECTING = 1;
   private static final byte DISCONNECTED = 3;
   private static final byte DISCONNECTING = 2;
   public static String VERSION;
   private static final Logger log = LoggerFactory.getLogger("org.eclipse.paho.client.mqttv3.internal.nls.logcat", ClientComms.class.getName());
   private CommsCallback callback;
   private IMqttAsyncClient client;
   private ClientState clientState;
   private boolean closePending = false;
   private Object conLock = new Object();
   private MqttConnectOptions conOptions;
   private byte conState = 3;
   private DisconnectedMessageBuffer disconnectedMessageBuffer;
   private ExecutorService executorService;
   private int networkModuleIndex;
   private NetworkModule[] networkModules;
   private MqttClientPersistence persistence;
   private MqttPingSender pingSender;
   private CommsReceiver receiver;
   private boolean resting = false;
   private CommsSender sender;
   private boolean stoppingComms = false;
   private CommsTokenStore tokenStore;

   public ClientComms(IMqttAsyncClient var1, MqttClientPersistence var2, MqttPingSender var3, ExecutorService var4) throws MqttException {
      this.conState = 3;
      this.client = var1;
      this.persistence = var2;
      this.pingSender = var3;
      var3.init(this);
      this.executorService = var4;
      this.tokenStore = new CommsTokenStore(this.getClient().getClientId());
      this.callback = new CommsCallback(this);
      ClientState var5 = new ClientState(var2, this.tokenStore, this.callback, this, var3);
      this.clientState = var5;
      this.callback.setClientState(var5);
      log.setResourceName(this.getClient().getClientId());
   }

   private MqttToken handleOldTokens(MqttToken var1, MqttException var2) {
      MqttToken var3;
      label92: {
         log.fine(CLASS_NAME, "handleOldTokens", "222");
         Enumeration var5 = null;
         Object var4 = null;
         boolean var10001;
         if (var1 != null) {
            label91: {
               var3 = var5;

               try {
                  if (this.tokenStore.getToken(var1.internalTok.getKey()) != null) {
                     break label91;
                  }
               } catch (Exception var13) {
                  var10001 = false;
                  break label92;
               }

               var3 = var5;

               try {
                  this.tokenStore.saveToken(var1, var1.internalTok.getKey());
               } catch (Exception var12) {
                  var10001 = false;
                  break label92;
               }
            }
         }

         var3 = var5;

         try {
            var5 = this.clientState.resolveOldTokens(var2).elements();
         } catch (Exception var11) {
            var10001 = false;
            break label92;
         }

         var1 = (MqttToken)var4;

         while(true) {
            var3 = var1;

            try {
               if (!var5.hasMoreElements()) {
                  return var1;
               }
            } catch (Exception var8) {
               var10001 = false;
               break;
            }

            var3 = var1;

            MqttToken var14;
            try {
               var14 = (MqttToken)var5.nextElement();
            } catch (Exception var7) {
               var10001 = false;
               break;
            }

            var3 = var1;

            label65: {
               label90: {
                  try {
                     if (var14.internalTok.getKey().equals("Disc")) {
                        break label90;
                     }
                  } catch (Exception var10) {
                     var10001 = false;
                     break;
                  }

                  var3 = var1;

                  try {
                     if (!var14.internalTok.getKey().equals("Con")) {
                        break label65;
                     }
                  } catch (Exception var9) {
                     var10001 = false;
                     break;
                  }
               }

               var1 = var14;
               continue;
            }

            var3 = var1;

            try {
               this.callback.asyncOperationComplete(var14);
            } catch (Exception var6) {
               var10001 = false;
               break;
            }
         }
      }

      var1 = var3;
      return var1;
   }

   private void handleRunException(Exception var1) {
      log.fine(CLASS_NAME, "handleRunException", "804", (Object[])null, var1);
      MqttException var2;
      if (!(var1 instanceof MqttException)) {
         var2 = new MqttException(32109, var1);
      } else {
         var2 = (MqttException)var1;
      }

      this.shutdownConnection((MqttToken)null, var2);
   }

   private void shutdownExecutorService() {
      this.executorService.shutdown();

      try {
         if (!this.executorService.awaitTermination(1L, TimeUnit.SECONDS)) {
            this.executorService.shutdownNow();
            if (!this.executorService.awaitTermination(1L, TimeUnit.SECONDS)) {
               log.fine(CLASS_NAME, "shutdownExecutorService", "executorService did not terminate");
            }
         }
      } catch (InterruptedException var2) {
         this.executorService.shutdownNow();
         Thread.currentThread().interrupt();
      }

   }

   public MqttToken checkForActivity() {
      return this.checkForActivity((IMqttActionListener)null);
   }

   public MqttToken checkForActivity(IMqttActionListener var1) {
      MqttToken var4;
      try {
         var4 = this.clientState.checkForActivity(var1);
         return var4;
      } catch (MqttException var2) {
         this.handleRunException(var2);
      } catch (Exception var3) {
         this.handleRunException(var3);
      }

      var4 = null;
      return var4;
   }

   public void close(boolean var1) throws MqttException {
      Object var2 = this.conLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label549: {
         label548: {
            label547: {
               label553: {
                  label545: {
                     label544: {
                        try {
                           if (this.isClosed()) {
                              break label553;
                           }

                           if (!this.isDisconnected()) {
                              break label544;
                           }
                        } catch (Throwable var59) {
                           var10000 = var59;
                           var10001 = false;
                           break label549;
                        }

                        if (!var1) {
                           break label545;
                        }
                     }

                     try {
                        log.fine(CLASS_NAME, "close", "224");
                        if (this.isConnecting()) {
                           break label547;
                        }

                        if (this.isConnected()) {
                           break label548;
                        }

                        if (this.isDisconnecting()) {
                           this.closePending = true;
                           return;
                        }
                     } catch (Throwable var58) {
                        var10000 = var58;
                        var10001 = false;
                        break label549;
                     }
                  }

                  try {
                     this.conState = 4;
                     this.shutdownExecutorService();
                     this.clientState.close();
                     this.clientState = null;
                     this.callback = null;
                     this.persistence = null;
                     this.sender = null;
                     this.pingSender = null;
                     this.receiver = null;
                     this.networkModules = null;
                     this.conOptions = null;
                     this.tokenStore = null;
                  } catch (Throwable var57) {
                     var10000 = var57;
                     var10001 = false;
                     break label549;
                  }
               }

               try {
                  return;
               } catch (Throwable var56) {
                  var10000 = var56;
                  var10001 = false;
                  break label549;
               }
            }

            try {
               MqttException var3 = new MqttException(32110);
               throw var3;
            } catch (Throwable var55) {
               var10000 = var55;
               var10001 = false;
               break label549;
            }
         }

         label521:
         try {
            throw ExceptionHelper.createMqttException(32100);
         } catch (Throwable var54) {
            var10000 = var54;
            var10001 = false;
            break label521;
         }
      }

      while(true) {
         Throwable var60 = var10000;

         try {
            throw var60;
         } catch (Throwable var53) {
            var10000 = var53;
            var10001 = false;
            continue;
         }
      }
   }

   public void connect(MqttConnectOptions var1, MqttToken var2) throws MqttException {
      Object var3 = this.conLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label438: {
         try {
            if (this.isDisconnected() && !this.closePending) {
               log.fine(CLASS_NAME, "connect", "214");
               this.conState = 1;
               this.conOptions = var1;
               MqttConnect var52 = new MqttConnect(this.client.getClientId(), this.conOptions.getMqttVersion(), this.conOptions.isCleanSession(), this.conOptions.getKeepAliveInterval(), this.conOptions.getUserName(), this.conOptions.getPassword(), this.conOptions.getWillMessage(), this.conOptions.getWillDestination());
               this.clientState.setKeepAliveSecs((long)this.conOptions.getKeepAliveInterval());
               this.clientState.setCleanSession(this.conOptions.isCleanSession());
               this.clientState.setMaxInflight(this.conOptions.getMaxInflight());
               this.tokenStore.open();
               ConnectBG var51 = new ConnectBG(this, this, var2, var52, this.executorService);
               var51.start();
               return;
            }
         } catch (Throwable var46) {
            var10000 = var46;
            var10001 = false;
            break label438;
         }

         MqttException var48;
         label430: {
            label429: {
               try {
                  Logger var4 = log;
                  String var50 = CLASS_NAME;
                  Byte var47 = new Byte(this.conState);
                  var4.fine(var50, "connect", "207", new Object[]{var47});
                  if (this.isClosed() || this.closePending) {
                     break label429;
                  }

                  if (this.isConnecting()) {
                     break label430;
                  }

                  if (this.isDisconnecting()) {
                     var48 = new MqttException(32102);
                     throw var48;
                  }
               } catch (Throwable var45) {
                  var10000 = var45;
                  var10001 = false;
                  break label438;
               }

               try {
                  throw ExceptionHelper.createMqttException(32100);
               } catch (Throwable var42) {
                  var10000 = var42;
                  var10001 = false;
                  break label438;
               }
            }

            try {
               var48 = new MqttException(32111);
               throw var48;
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label438;
            }
         }

         label416:
         try {
            var48 = new MqttException(32110);
            throw var48;
         } catch (Throwable var43) {
            var10000 = var43;
            var10001 = false;
            break label416;
         }
      }

      while(true) {
         Throwable var49 = var10000;

         try {
            throw var49;
         } catch (Throwable var41) {
            var10000 = var41;
            var10001 = false;
            continue;
         }
      }
   }

   public void connectComplete(MqttConnack var1, MqttException var2) throws MqttException {
      int var3 = var1.getReturnCode();
      Object var16 = this.conLock;
      synchronized(var16){}
      Throwable var10000;
      boolean var10001;
      if (var3 == 0) {
         label103:
         try {
            log.fine(CLASS_NAME, "connectComplete", "215");
            this.conState = 0;
            return;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label103;
         }
      } else {
         label106: {
            try {
               ;
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label106;
            }

            log.fine(CLASS_NAME, "connectComplete", "204", new Object[]{new Integer(var3)});
            throw var2;
         }
      }

      while(true) {
         Throwable var17 = var10000;

         try {
            throw var17;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public void deleteBufferedMessage(int var1) {
      this.disconnectedMessageBuffer.deleteMessage(var1);
   }

   protected void deliveryComplete(int var1) throws MqttPersistenceException {
      this.clientState.deliveryComplete(var1);
   }

   protected void deliveryComplete(MqttPublish var1) throws MqttPersistenceException {
      this.clientState.deliveryComplete(var1);
   }

   public void disconnect(MqttDisconnect var1, long var2, MqttToken var4) throws MqttException {
      Object var5 = this.conLock;
      synchronized(var5){}

      Throwable var10000;
      boolean var10001;
      label418: {
         label417: {
            label416: {
               label415: {
                  try {
                     if (this.isClosed()) {
                        break label417;
                     }

                     if (!this.isDisconnected()) {
                        if (this.isDisconnecting()) {
                           break label415;
                        }

                        if (Thread.currentThread() == this.callback.getThread()) {
                           break label416;
                        }

                        log.fine(CLASS_NAME, "disconnect", "218");
                        this.conState = 2;
                        DisconnectBG var6 = new DisconnectBG(this, var1, var2, var4, this.executorService);
                        var6.start();
                        return;
                     }
                  } catch (Throwable var48) {
                     var10000 = var48;
                     var10001 = false;
                     break label418;
                  }

                  try {
                     log.fine(CLASS_NAME, "disconnect", "211");
                     throw ExceptionHelper.createMqttException(32101);
                  } catch (Throwable var46) {
                     var10000 = var46;
                     var10001 = false;
                     break label418;
                  }
               }

               try {
                  log.fine(CLASS_NAME, "disconnect", "219");
                  throw ExceptionHelper.createMqttException(32102);
               } catch (Throwable var45) {
                  var10000 = var45;
                  var10001 = false;
                  break label418;
               }
            }

            try {
               log.fine(CLASS_NAME, "disconnect", "210");
               throw ExceptionHelper.createMqttException(32107);
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label418;
            }
         }

         label401:
         try {
            log.fine(CLASS_NAME, "disconnect", "223");
            throw ExceptionHelper.createMqttException(32111);
         } catch (Throwable var47) {
            var10000 = var47;
            var10001 = false;
            break label401;
         }
      }

      while(true) {
         Throwable var49 = var10000;

         try {
            throw var49;
         } catch (Throwable var43) {
            var10000 = var43;
            var10001 = false;
            continue;
         }
      }
   }

   public void disconnectForcibly(long var1, long var3) throws MqttException {
      this.disconnectForcibly(var1, var3, true);
   }

   public void disconnectForcibly(long var1, long var3, boolean var5) throws MqttException {
      ClientState var6 = this.clientState;
      if (var6 != null) {
         var6.quiesce(var1);
      }

      MqttToken var12 = new MqttToken(this.client.getClientId());
      if (var5) {
         try {
            MqttDisconnect var7 = new MqttDisconnect();
            this.internalSend(var7, var12);
            var12.waitForCompletion(var3);
         } catch (Exception var10) {
         } finally {
            var12.internalTok.markComplete((MqttWireMessage)null, (MqttException)null);
            this.shutdownConnection(var12, (MqttException)null);
         }
      }

   }

   public int getActualInFlight() {
      return this.clientState.getActualInFlight();
   }

   public MqttMessage getBufferedMessage(int var1) {
      return ((MqttPublish)this.disconnectedMessageBuffer.getMessage(var1).getMessage()).getMessage();
   }

   public int getBufferedMessageCount() {
      return this.disconnectedMessageBuffer.getMessageCount();
   }

   public IMqttAsyncClient getClient() {
      return this.client;
   }

   public ClientState getClientState() {
      return this.clientState;
   }

   public MqttConnectOptions getConOptions() {
      return this.conOptions;
   }

   public Properties getDebug() {
      Properties var1 = new Properties();
      var1.put("conState", new Integer(this.conState));
      var1.put("serverURI", this.getClient().getServerURI());
      var1.put("callback", this.callback);
      var1.put("stoppingComms", new Boolean(this.stoppingComms));
      return var1;
   }

   public long getKeepAlive() {
      return this.clientState.getKeepAlive();
   }

   public int getNetworkModuleIndex() {
      return this.networkModuleIndex;
   }

   public NetworkModule[] getNetworkModules() {
      return this.networkModules;
   }

   public MqttDeliveryToken[] getPendingDeliveryTokens() {
      return this.tokenStore.getOutstandingDelTokens();
   }

   CommsReceiver getReceiver() {
      return this.receiver;
   }

   protected MqttTopic getTopic(String var1) {
      return new MqttTopic(var1, this);
   }

   void internalSend(MqttWireMessage var1, MqttToken var2) throws MqttException {
      Logger var4 = log;
      String var3 = CLASS_NAME;
      var4.fine(var3, "internalSend", "200", new Object[]{var1.getKey(), var1, var2});
      if (var2.getClient() == null) {
         var2.internalTok.setClient(this.getClient());

         try {
            this.clientState.send(var1, var2);
         } catch (MqttException var5) {
            if (var1 instanceof MqttPublish) {
               this.clientState.undo((MqttPublish)var1);
            }

            throw var5;
         }
      } else {
         var4.fine(var3, "internalSend", "213", new Object[]{var1.getKey(), var1, var2});
         throw new MqttException(32201);
      }
   }

   public boolean isClosed() {
      Object var3 = this.conLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label134: {
         boolean var1;
         label133: {
            label132: {
               try {
                  if (this.conState == 4) {
                     break label132;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label134;
               }

               var1 = false;
               break label133;
            }

            var1 = true;
         }

         label126:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label126;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean isConnected() {
      Object var2 = this.conLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label134: {
         boolean var1;
         label133: {
            label132: {
               try {
                  if (this.conState == 0) {
                     break label132;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label134;
               }

               var1 = false;
               break label133;
            }

            var1 = true;
         }

         label126:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label126;
         }
      }

      while(true) {
         Throwable var3 = var10000;

         try {
            throw var3;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean isConnecting() {
      Object var4 = this.conLock;
      synchronized(var4){}

      Throwable var10000;
      boolean var10001;
      label139: {
         byte var1;
         try {
            var1 = this.conState;
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label139;
         }

         boolean var2 = true;
         if (var1 != 1) {
            var2 = false;
         }

         label130:
         try {
            return var2;
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label130;
         }
      }

      while(true) {
         Throwable var3 = var10000;

         try {
            throw var3;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean isDisconnected() {
      Object var2 = this.conLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label134: {
         boolean var1;
         label133: {
            label132: {
               try {
                  if (this.conState == 3) {
                     break label132;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label134;
               }

               var1 = false;
               break label133;
            }

            var1 = true;
         }

         label126:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label126;
         }
      }

      while(true) {
         Throwable var3 = var10000;

         try {
            throw var3;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean isDisconnecting() {
      Object var2 = this.conLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label134: {
         boolean var1;
         label133: {
            label132: {
               try {
                  if (this.conState == 2) {
                     break label132;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label134;
               }

               var1 = false;
               break label133;
            }

            var1 = true;
         }

         label126:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label126;
         }
      }

      while(true) {
         Throwable var3 = var10000;

         try {
            throw var3;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean isResting() {
      // $FF: Couldn't be decompiled
   }

   public void messageArrivedComplete(int var1, int var2) throws MqttException {
      this.callback.messageArrivedComplete(var1, var2);
   }

   public void notifyConnect() {
      if (this.disconnectedMessageBuffer != null) {
         log.fine(CLASS_NAME, "notifyConnect", "509");
         this.disconnectedMessageBuffer.setPublishCallback(new ReconnectDisconnectedBufferCallback(this, "notifyConnect"));
         this.executorService.execute(this.disconnectedMessageBuffer);
      }

   }

   public void removeMessageListener(String var1) {
      this.callback.removeMessageListener(var1);
   }

   public void sendNoWait(MqttWireMessage var1, MqttToken var2) throws MqttException {
      if (this.isConnected() || !this.isConnected() && var1 instanceof MqttConnect || this.isDisconnecting() && var1 instanceof MqttDisconnect) {
         DisconnectedMessageBuffer var3 = this.disconnectedMessageBuffer;
         if (var3 != null && var3.getMessageCount() != 0) {
            log.fine(CLASS_NAME, "sendNoWait", "507", new Object[]{var1.getKey()});
            if (this.disconnectedMessageBuffer.isPersistBuffer()) {
               this.clientState.persistBufferedMessage(var1);
            }

            this.disconnectedMessageBuffer.putMessage(var1, var2);
         } else {
            this.internalSend(var1, var2);
         }
      } else {
         if (this.disconnectedMessageBuffer == null) {
            log.fine(CLASS_NAME, "sendNoWait", "208");
            throw ExceptionHelper.createMqttException(32104);
         }

         log.fine(CLASS_NAME, "sendNoWait", "508", new Object[]{var1.getKey()});
         if (this.disconnectedMessageBuffer.isPersistBuffer()) {
            this.clientState.persistBufferedMessage(var1);
         }

         this.disconnectedMessageBuffer.putMessage(var1, var2);
      }

   }

   public void setCallback(MqttCallback var1) {
      this.callback.setCallback(var1);
   }

   public void setDisconnectedMessageBuffer(DisconnectedMessageBuffer var1) {
      this.disconnectedMessageBuffer = var1;
   }

   public void setManualAcks(boolean var1) {
      this.callback.setManualAcks(var1);
   }

   public void setMessageListener(String var1, IMqttMessageListener var2) {
      this.callback.setMessageListener(var1, var2);
   }

   public void setNetworkModuleIndex(int var1) {
      this.networkModuleIndex = var1;
   }

   public void setNetworkModules(NetworkModule[] var1) {
      this.networkModules = var1;
   }

   public void setReconnectCallback(MqttCallbackExtended var1) {
      this.callback.setReconnectCallback(var1);
   }

   public void setRestingState(boolean var1) {
      this.resting = var1;
   }

   public void shutdownConnection(MqttToken param1, MqttException param2) {
      // $FF: Couldn't be decompiled
   }

   private class ConnectBG implements Runnable {
      ClientComms clientComms;
      MqttConnect conPacket;
      MqttToken conToken;
      final ClientComms this$0;
      private String threadName;

      ConnectBG(ClientComms var1, ClientComms var2, MqttToken var3, MqttConnect var4, ExecutorService var5) {
         this.this$0 = var1;
         this.clientComms = null;
         this.clientComms = var2;
         this.conToken = var3;
         this.conPacket = var4;
         StringBuilder var6 = new StringBuilder("MQTT Con: ");
         var6.append(var1.getClient().getClientId());
         this.threadName = var6.toString();
      }

      public void run() {
         Thread.currentThread().setName(this.threadName);
         ClientComms.log.fine(ClientComms.CLASS_NAME, "connectBG:run", "220");
         MqttException var2 = null;

         label48: {
            MqttException var22;
            label47: {
               Exception var10000;
               label52: {
                  MqttDeliveryToken[] var3;
                  boolean var10001;
                  try {
                     var3 = this.this$0.tokenStore.getOutstandingDelTokens();
                  } catch (MqttException var10) {
                     var22 = var10;
                     var10001 = false;
                     break label47;
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label52;
                  }

                  int var1 = 0;

                  while(true) {
                     try {
                        if (var1 >= var3.length) {
                           this.this$0.tokenStore.saveToken(this.conToken, (MqttWireMessage)this.conPacket);
                           NetworkModule var13 = this.this$0.networkModules[this.this$0.networkModuleIndex];
                           var13.start();
                           ClientComms var4 = this.this$0;
                           CommsReceiver var5 = new CommsReceiver(this.clientComms, this.this$0.clientState, this.this$0.tokenStore, var13.getInputStream());
                           var4.receiver = var5;
                           CommsReceiver var16 = this.this$0.receiver;
                           StringBuilder var19 = new StringBuilder("MQTT Rec: ");
                           var19.append(this.this$0.getClient().getClientId());
                           var16.start(var19.toString(), this.this$0.executorService);
                           ClientComms var21 = this.this$0;
                           CommsSender var17 = new CommsSender(this.clientComms, this.this$0.clientState, this.this$0.tokenStore, var13.getOutputStream());
                           var21.sender = var17;
                           CommsSender var14 = this.this$0.sender;
                           StringBuilder var18 = new StringBuilder("MQTT Snd: ");
                           var18.append(this.this$0.getClient().getClientId());
                           var14.start(var18.toString(), this.this$0.executorService);
                           CommsCallback var20 = this.this$0.callback;
                           StringBuilder var15 = new StringBuilder("MQTT Call: ");
                           var15.append(this.this$0.getClient().getClientId());
                           var20.start(var15.toString(), this.this$0.executorService);
                           this.this$0.internalSend(this.conPacket, this.conToken);
                           break label48;
                        }
                     } catch (MqttException var8) {
                        var22 = var8;
                        var10001 = false;
                        break label47;
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break;
                     }

                     try {
                        var3[var1].internalTok.setException((MqttException)null);
                     } catch (MqttException var6) {
                        var22 = var6;
                        var10001 = false;
                        break label47;
                     } catch (Exception var7) {
                        var10000 = var7;
                        var10001 = false;
                        break;
                     }

                     ++var1;
                  }
               }

               Exception var12 = var10000;
               ClientComms.log.fine(ClientComms.CLASS_NAME, "connectBG:run", "209", (Object[])null, var12);
               var2 = ExceptionHelper.createMqttException(var12);
               break label48;
            }

            var2 = var22;
            ClientComms.log.fine(ClientComms.CLASS_NAME, "connectBG:run", "212", (Object[])null, var2);
         }

         if (var2 != null) {
            this.this$0.shutdownConnection(this.conToken, var2);
         }

      }

      void start() {
         this.this$0.executorService.execute(this);
      }
   }

   private class DisconnectBG implements Runnable {
      MqttDisconnect disconnect;
      long quiesceTimeout;
      final ClientComms this$0;
      private String threadName;
      MqttToken token;

      DisconnectBG(ClientComms var1, MqttDisconnect var2, long var3, MqttToken var5, ExecutorService var6) {
         this.this$0 = var1;
         this.disconnect = var2;
         this.quiesceTimeout = var3;
         this.token = var5;
      }

      public void run() {
         Thread.currentThread().setName(this.threadName);
         ClientComms.log.fine(ClientComms.CLASS_NAME, "disconnectBG:run", "221");
         this.this$0.clientState.quiesce(this.quiesceTimeout);

         try {
            this.this$0.internalSend(this.disconnect, this.token);
            this.token.internalTok.waitUntilSent();
         } catch (MqttException var4) {
         } finally {
            this.token.internalTok.markComplete((MqttWireMessage)null, (MqttException)null);
            this.this$0.shutdownConnection(this.token, (MqttException)null);
         }

      }

      void start() {
         StringBuilder var1 = new StringBuilder("MQTT Disc: ");
         var1.append(this.this$0.getClient().getClientId());
         this.threadName = var1.toString();
         this.this$0.executorService.execute(this);
      }
   }

   class ReconnectDisconnectedBufferCallback implements IDisconnectedBufferCallback {
      final String methodName;
      final ClientComms this$0;

      ReconnectDisconnectedBufferCallback(ClientComms var1, String var2) {
         this.this$0 = var1;
         this.methodName = var2;
      }

      public void publishBufferedMessage(BufferedMessage var1) throws MqttException {
         if (!this.this$0.isConnected()) {
            ClientComms.log.fine(ClientComms.CLASS_NAME, this.methodName, "208");
            throw ExceptionHelper.createMqttException(32104);
         } else {
            while(this.this$0.clientState.getActualInFlight() >= this.this$0.clientState.getMaxInFlight() - 1) {
               Thread.yield();
            }

            ClientComms.log.fine(ClientComms.CLASS_NAME, this.methodName, "510", new Object[]{var1.getMessage().getKey()});
            this.this$0.internalSend(var1.getMessage(), var1.getToken());
            this.this$0.clientState.unPersistBufferedMessage(var1.getMessage());
         }
      }
   }
}
