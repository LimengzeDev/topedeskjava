package org.eclipse.paho.android.service;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.util.SparseArray;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import org.eclipse.paho.client.mqttv3.DisconnectedBufferOptions;
import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import org.eclipse.paho.client.mqttv3.IMqttAsyncClient;
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.IMqttMessageListener;
import org.eclipse.paho.client.mqttv3.IMqttToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttCallbackExtended;
import org.eclipse.paho.client.mqttv3.MqttClientPersistence;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.eclipse.paho.client.mqttv3.MqttPersistenceException;
import org.eclipse.paho.client.mqttv3.MqttSecurityException;

public class MqttAndroidClient extends BroadcastReceiver implements IMqttAsyncClient {
   private static final int BIND_SERVICE_FLAG = 0;
   private static final String SERVICE_NAME = "org.eclipse.paho.android.service.MqttService";
   private static final ExecutorService pool = Executors.newCachedThreadPool();
   private volatile boolean bindedService;
   private MqttCallback callback;
   private String clientHandle;
   private final String clientId;
   private MqttConnectOptions connectOptions;
   private IMqttToken connectToken;
   private final Ack messageAck;
   private MqttService mqttService;
   private Context myContext;
   private MqttClientPersistence persistence;
   private volatile boolean receiverRegistered;
   private final String serverURI;
   private final MyServiceConnection serviceConnection;
   private final SparseArray<IMqttToken> tokenMap;
   private int tokenNumber;
   private MqttTraceHandler traceCallback;
   private boolean traceEnabled;

   public MqttAndroidClient(Context var1, String var2, String var3) {
      this(var1, var2, var3, (MqttClientPersistence)null, MqttAndroidClient.Ack.AUTO_ACK);
   }

   public MqttAndroidClient(Context var1, String var2, String var3, Ack var4) {
      this(var1, var2, var3, (MqttClientPersistence)null, var4);
   }

   public MqttAndroidClient(Context var1, String var2, String var3, MqttClientPersistence var4) {
      this(var1, var2, var3, var4, MqttAndroidClient.Ack.AUTO_ACK);
   }

   public MqttAndroidClient(Context var1, String var2, String var3, MqttClientPersistence var4, Ack var5) {
      this.serviceConnection = new MyServiceConnection(this);
      this.tokenMap = new SparseArray();
      this.tokenNumber = 0;
      this.persistence = null;
      this.traceEnabled = false;
      this.receiverRegistered = false;
      this.bindedService = false;
      this.myContext = var1;
      this.serverURI = var2;
      this.clientId = var3;
      this.persistence = var4;
      this.messageAck = var5;
   }

   private void connectAction(Bundle var1) {
      IMqttToken var2 = this.connectToken;
      this.removeMqttToken(var1);
      this.simpleAction(var2, var1);
   }

   private void connectExtendedAction(Bundle var1) {
      if (this.callback instanceof MqttCallbackExtended) {
         boolean var2 = var1.getBoolean("MqttService.reconnect", false);
         String var3 = var1.getString("MqttService.serverURI");
         ((MqttCallbackExtended)this.callback).connectComplete(var2, var3);
      }

   }

   private void connectionLostAction(Bundle var1) {
      if (this.callback != null) {
         Exception var2 = (Exception)var1.getSerializable("MqttService.exception");
         this.callback.connectionLost(var2);
      }

   }

   private void disconnected(Bundle var1) {
      this.clientHandle = null;
      IMqttToken var2 = this.removeMqttToken(var1);
      if (var2 != null) {
         ((MqttTokenAndroid)var2).notifyComplete();
      }

      MqttCallback var3 = this.callback;
      if (var3 != null) {
         var3.connectionLost((Throwable)null);
      }

   }

   private void doConnect() {
      if (this.clientHandle == null) {
         this.clientHandle = this.mqttService.getClient(this.serverURI, this.clientId, this.myContext.getApplicationInfo().packageName, this.persistence);
      }

      this.mqttService.setTraceEnabled(this.traceEnabled);
      this.mqttService.setTraceCallbackId(this.clientHandle);
      String var1 = this.storeToken(this.connectToken);

      try {
         this.mqttService.connect(this.clientHandle, this.connectOptions, (String)null, var1);
      } catch (MqttException var3) {
         IMqttActionListener var4 = this.connectToken.getActionCallback();
         if (var4 != null) {
            var4.onFailure(this.connectToken, var3);
         }
      }

   }

   private IMqttToken getMqttToken(Bundle var1) {
      synchronized(this){}

      IMqttToken var5;
      try {
         String var4 = var1.getString("MqttService.activityToken");
         var5 = (IMqttToken)this.tokenMap.get(Integer.parseInt(var4));
      } finally {
         ;
      }

      return var5;
   }

   private void messageArrivedAction(Bundle var1) {
      if (this.callback != null) {
         String var3 = var1.getString("MqttService.messageId");
         String var2 = var1.getString("MqttService.destinationName");
         ParcelableMqttMessage var5 = (ParcelableMqttMessage)var1.getParcelable("MqttService.PARCEL");

         try {
            if (this.messageAck == MqttAndroidClient.Ack.AUTO_ACK) {
               this.callback.messageArrived(var2, var5);
               this.mqttService.acknowledgeMessageArrival(this.clientHandle, var3);
            } else {
               var5.messageId = var3;
               this.callback.messageArrived(var2, var5);
            }
         } catch (Exception var4) {
         }
      }

   }

   private void messageDeliveredAction(Bundle var1) {
      IMqttToken var2 = this.removeMqttToken(var1);
      if (var2 != null && this.callback != null && (Status)var1.getSerializable("MqttService.callbackStatus") == Status.OK && var2 instanceof IMqttDeliveryToken) {
         this.callback.deliveryComplete((IMqttDeliveryToken)var2);
      }

   }

   private void registerReceiver(BroadcastReceiver var1) {
      IntentFilter var2 = new IntentFilter();
      var2.addAction("MqttService.callbackToActivity.v0");
      LocalBroadcastManager.getInstance(this.myContext).registerReceiver(var1, var2);
      this.receiverRegistered = true;
   }

   private IMqttToken removeMqttToken(Bundle var1) {
      synchronized(this){}

      Throwable var10000;
      label78: {
         boolean var10001;
         String var9;
         try {
            var9 = var1.getString("MqttService.activityToken");
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label78;
         }

         if (var9 == null) {
            return null;
         }

         IMqttToken var11;
         try {
            int var2 = Integer.parseInt(var9);
            var11 = (IMqttToken)this.tokenMap.get(var2);
            this.tokenMap.delete(var2);
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label78;
         }

         return var11;
      }

      Throwable var10 = var10000;
      throw var10;
   }

   private void sendAction(Bundle var1) {
      this.simpleAction(this.getMqttToken(var1), var1);
   }

   private void simpleAction(IMqttToken var1, Bundle var2) {
      if (var1 != null) {
         if ((Status)var2.getSerializable("MqttService.callbackStatus") == Status.OK) {
            ((MqttTokenAndroid)var1).notifyComplete();
         } else {
            Exception var3 = (Exception)var2.getSerializable("MqttService.exception");
            ((MqttTokenAndroid)var1).notifyFailure(var3);
         }
      } else {
         this.mqttService.traceError("MqttService", "simpleAction : token is null");
      }

   }

   private String storeToken(IMqttToken var1) {
      synchronized(this){}

      String var5;
      try {
         this.tokenMap.put(this.tokenNumber, var1);
         int var2 = this.tokenNumber++;
         var5 = Integer.toString(var2);
      } finally {
         ;
      }

      return var5;
   }

   private void subscribeAction(Bundle var1) {
      this.simpleAction(this.removeMqttToken(var1), var1);
   }

   private void traceAction(Bundle var1) {
      if (this.traceCallback != null) {
         String var4 = var1.getString("MqttService.traceSeverity");
         String var2 = var1.getString("MqttService.errorMessage");
         String var3 = var1.getString("MqttService.traceTag");
         if ("debug".equals(var4)) {
            this.traceCallback.traceDebug(var3, var2);
         } else if ("error".equals(var4)) {
            this.traceCallback.traceError(var3, var2);
         } else {
            Exception var5 = (Exception)var1.getSerializable("MqttService.exception");
            this.traceCallback.traceException(var3, var2, var5);
         }
      }

   }

   private void unSubscribeAction(Bundle var1) {
      this.simpleAction(this.removeMqttToken(var1), var1);
   }

   public boolean acknowledgeMessage(String var1) {
      Ack var5 = this.messageAck;
      Ack var4 = MqttAndroidClient.Ack.MANUAL_ACK;
      boolean var3 = false;
      boolean var2 = var3;
      if (var5 == var4) {
         var2 = var3;
         if (this.mqttService.acknowledgeMessageArrival(this.clientHandle, var1) == Status.OK) {
            var2 = true;
         }
      }

      return var2;
   }

   public void close() {
      MqttService var1 = this.mqttService;
      if (var1 != null) {
         if (this.clientHandle == null) {
            this.clientHandle = var1.getClient(this.serverURI, this.clientId, this.myContext.getApplicationInfo().packageName, this.persistence);
         }

         this.mqttService.close(this.clientHandle);
      }

   }

   public IMqttToken connect() throws MqttException {
      return this.connect((Object)null, (IMqttActionListener)null);
   }

   public IMqttToken connect(Object var1, IMqttActionListener var2) throws MqttException {
      return this.connect(new MqttConnectOptions(), var1, var2);
   }

   public IMqttToken connect(MqttConnectOptions var1) throws MqttException {
      return this.connect(var1, (Object)null, (IMqttActionListener)null);
   }

   public IMqttToken connect(MqttConnectOptions var1, Object var2, IMqttActionListener var3) throws MqttException {
      MqttTokenAndroid var5 = new MqttTokenAndroid(this, var2, var3);
      this.connectOptions = var1;
      this.connectToken = var5;
      if (this.mqttService == null) {
         Intent var4 = new Intent();
         var4.setClassName(this.myContext, "org.eclipse.paho.android.service.MqttService");
         if (this.myContext.startService(var4) == null) {
            var3 = var5.getActionCallback();
            if (var3 != null) {
               var3.onFailure(var5, new RuntimeException("cannot start service org.eclipse.paho.android.service.MqttService"));
            }
         }

         this.myContext.bindService(var4, this.serviceConnection, 1);
         if (!this.receiverRegistered) {
            this.registerReceiver(this);
         }
      } else {
         pool.execute(new Runnable(this) {
            final MqttAndroidClient this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               this.this$0.doConnect();
               if (!this.this$0.receiverRegistered) {
                  MqttAndroidClient var1 = this.this$0;
                  var1.registerReceiver(var1);
               }

            }
         });
      }

      return var5;
   }

   public void deleteBufferedMessage(int var1) {
      this.mqttService.deleteBufferedMessage(this.clientHandle, var1);
   }

   public IMqttToken disconnect() throws MqttException {
      MqttTokenAndroid var1 = new MqttTokenAndroid(this, (Object)null, (IMqttActionListener)null);
      String var2 = this.storeToken(var1);
      this.mqttService.disconnect(this.clientHandle, (String)null, var2);
      return var1;
   }

   public IMqttToken disconnect(long var1) throws MqttException {
      MqttTokenAndroid var3 = new MqttTokenAndroid(this, (Object)null, (IMqttActionListener)null);
      String var4 = this.storeToken(var3);
      this.mqttService.disconnect(this.clientHandle, var1, (String)null, var4);
      return var3;
   }

   public IMqttToken disconnect(long var1, Object var3, IMqttActionListener var4) throws MqttException {
      MqttTokenAndroid var6 = new MqttTokenAndroid(this, var3, var4);
      String var5 = this.storeToken(var6);
      this.mqttService.disconnect(this.clientHandle, var1, (String)null, var5);
      return var6;
   }

   public IMqttToken disconnect(Object var1, IMqttActionListener var2) throws MqttException {
      MqttTokenAndroid var4 = new MqttTokenAndroid(this, var1, var2);
      String var3 = this.storeToken(var4);
      this.mqttService.disconnect(this.clientHandle, (String)null, var3);
      return var4;
   }

   public void disconnectForcibly() throws MqttException {
      throw new UnsupportedOperationException();
   }

   public void disconnectForcibly(long var1) throws MqttException {
      throw new UnsupportedOperationException();
   }

   public void disconnectForcibly(long var1, long var3) throws MqttException {
      throw new UnsupportedOperationException();
   }

   public MqttMessage getBufferedMessage(int var1) {
      return this.mqttService.getBufferedMessage(this.clientHandle, var1);
   }

   public int getBufferedMessageCount() {
      return this.mqttService.getBufferedMessageCount(this.clientHandle);
   }

   public String getClientId() {
      return this.clientId;
   }

   public IMqttDeliveryToken[] getPendingDeliveryTokens() {
      return this.mqttService.getPendingDeliveryTokens(this.clientHandle);
   }

   public SSLSocketFactory getSSLSocketFactory(InputStream var1, String var2) throws MqttSecurityException {
      Object var9;
      try {
         KeyStore var3 = KeyStore.getInstance("BKS");
         var3.load(var1, var2.toCharArray());
         TrustManagerFactory var11 = TrustManagerFactory.getInstance("X509");
         var11.init(var3);
         TrustManager[] var12 = var11.getTrustManagers();
         SSLContext var10 = SSLContext.getInstance("TLSv1");
         var10.init((KeyManager[])null, var12, (SecureRandom)null);
         SSLSocketFactory var13 = var10.getSocketFactory();
         return var13;
      } catch (KeyStoreException var4) {
         var9 = var4;
      } catch (CertificateException var5) {
         var9 = var5;
      } catch (IOException var6) {
         var9 = var6;
      } catch (NoSuchAlgorithmException var7) {
         var9 = var7;
      } catch (KeyManagementException var8) {
         var9 = var8;
      }

      throw new MqttSecurityException((Throwable)var9);
   }

   public String getServerURI() {
      return this.serverURI;
   }

   public boolean isConnected() {
      String var3 = this.clientHandle;
      boolean var1;
      if (var3 != null) {
         MqttService var2 = this.mqttService;
         if (var2 != null && var2.isConnected(var3)) {
            var1 = true;
            return var1;
         }
      }

      var1 = false;
      return var1;
   }

   public void messageArrivedComplete(int var1, int var2) throws MqttException {
      throw new UnsupportedOperationException();
   }

   public void onReceive(Context var1, Intent var2) {
      Bundle var3 = var2.getExtras();
      String var4 = var3.getString("MqttService.clientHandle");
      if (var4 != null && var4.equals(this.clientHandle)) {
         var4 = var3.getString("MqttService.callbackAction");
         if ("connect".equals(var4)) {
            this.connectAction(var3);
         } else if ("connectExtended".equals(var4)) {
            this.connectExtendedAction(var3);
         } else if ("messageArrived".equals(var4)) {
            this.messageArrivedAction(var3);
         } else if ("subscribe".equals(var4)) {
            this.subscribeAction(var3);
         } else if ("unsubscribe".equals(var4)) {
            this.unSubscribeAction(var3);
         } else if ("send".equals(var4)) {
            this.sendAction(var3);
         } else if ("messageDelivered".equals(var4)) {
            this.messageDeliveredAction(var3);
         } else if ("onConnectionLost".equals(var4)) {
            this.connectionLostAction(var3);
         } else if ("disconnect".equals(var4)) {
            this.disconnected(var3);
         } else if ("trace".equals(var4)) {
            this.traceAction(var3);
         } else {
            this.mqttService.traceError("MqttService", "Callback action doesn't exist.");
         }
      }

   }

   public IMqttDeliveryToken publish(String var1, MqttMessage var2) throws MqttException, MqttPersistenceException {
      return this.publish(var1, var2, (Object)null, (IMqttActionListener)null);
   }

   public IMqttDeliveryToken publish(String var1, MqttMessage var2, Object var3, IMqttActionListener var4) throws MqttException, MqttPersistenceException {
      MqttDeliveryTokenAndroid var5 = new MqttDeliveryTokenAndroid(this, var3, var4, var2);
      String var6 = this.storeToken(var5);
      var5.setDelegate(this.mqttService.publish(this.clientHandle, var1, var2, (String)null, var6));
      return var5;
   }

   public IMqttDeliveryToken publish(String var1, byte[] var2, int var3, boolean var4) throws MqttException, MqttPersistenceException {
      return this.publish(var1, var2, var3, var4, (Object)null, (IMqttActionListener)null);
   }

   public IMqttDeliveryToken publish(String var1, byte[] var2, int var3, boolean var4, Object var5, IMqttActionListener var6) throws MqttException, MqttPersistenceException {
      MqttMessage var7 = new MqttMessage(var2);
      var7.setQos(var3);
      var7.setRetained(var4);
      MqttDeliveryTokenAndroid var8 = new MqttDeliveryTokenAndroid(this, var5, var6, var7);
      String var9 = this.storeToken(var8);
      var8.setDelegate(this.mqttService.publish(this.clientHandle, var1, var2, var3, var4, (String)null, var9));
      return var8;
   }

   public void registerResources(Context var1) {
      if (var1 != null) {
         this.myContext = var1;
         if (!this.receiverRegistered) {
            this.registerReceiver(this);
         }
      }

   }

   public void setBufferOpts(DisconnectedBufferOptions var1) {
      this.mqttService.setBufferOpts(this.clientHandle, var1);
   }

   public void setCallback(MqttCallback var1) {
      this.callback = var1;
   }

   public void setManualAcks(boolean var1) {
      throw new UnsupportedOperationException();
   }

   public void setTraceCallback(MqttTraceHandler var1) {
      this.traceCallback = var1;
   }

   public void setTraceEnabled(boolean var1) {
      this.traceEnabled = var1;
      MqttService var2 = this.mqttService;
      if (var2 != null) {
         var2.setTraceEnabled(var1);
      }

   }

   public IMqttToken subscribe(String var1, int var2) throws MqttException, MqttSecurityException {
      return this.subscribe(var1, var2, (Object)null, (IMqttActionListener)null);
   }

   public IMqttToken subscribe(String var1, int var2, Object var3, IMqttActionListener var4) throws MqttException {
      MqttTokenAndroid var6 = new MqttTokenAndroid(this, var3, var4, new String[]{var1});
      String var5 = this.storeToken(var6);
      this.mqttService.subscribe(this.clientHandle, var1, var2, (String)null, var5);
      return var6;
   }

   public IMqttToken subscribe(String var1, int var2, Object var3, IMqttActionListener var4, IMqttMessageListener var5) throws MqttException {
      return this.subscribe(new String[]{var1}, new int[]{var2}, var3, var4, new IMqttMessageListener[]{var5});
   }

   public IMqttToken subscribe(String var1, int var2, IMqttMessageListener var3) throws MqttException {
      return this.subscribe(var1, var2, (Object)null, (IMqttActionListener)null, var3);
   }

   public IMqttToken subscribe(String[] var1, int[] var2) throws MqttException, MqttSecurityException {
      return this.subscribe(var1, var2, (Object)null, (IMqttActionListener)null);
   }

   public IMqttToken subscribe(String[] var1, int[] var2, Object var3, IMqttActionListener var4) throws MqttException {
      MqttTokenAndroid var6 = new MqttTokenAndroid(this, var3, var4, var1);
      String var5 = this.storeToken(var6);
      this.mqttService.subscribe(this.clientHandle, var1, var2, (String)null, var5);
      return var6;
   }

   public IMqttToken subscribe(String[] var1, int[] var2, Object var3, IMqttActionListener var4, IMqttMessageListener[] var5) throws MqttException {
      String var6 = this.storeToken(new MqttTokenAndroid(this, var3, var4, var1));
      this.mqttService.subscribe(this.clientHandle, var1, var2, (String)null, var6, var5);
      return null;
   }

   public IMqttToken subscribe(String[] var1, int[] var2, IMqttMessageListener[] var3) throws MqttException {
      return this.subscribe(var1, var2, (Object)null, (IMqttActionListener)null, var3);
   }

   public void unregisterResources() {
      // $FF: Couldn't be decompiled
   }

   public IMqttToken unsubscribe(String var1) throws MqttException {
      return this.unsubscribe((String)var1, (Object)null, (IMqttActionListener)null);
   }

   public IMqttToken unsubscribe(String var1, Object var2, IMqttActionListener var3) throws MqttException {
      MqttTokenAndroid var4 = new MqttTokenAndroid(this, var2, var3);
      String var5 = this.storeToken(var4);
      this.mqttService.unsubscribe(this.clientHandle, (String)var1, (String)null, var5);
      return var4;
   }

   public IMqttToken unsubscribe(String[] var1) throws MqttException {
      return this.unsubscribe((String[])var1, (Object)null, (IMqttActionListener)null);
   }

   public IMqttToken unsubscribe(String[] var1, Object var2, IMqttActionListener var3) throws MqttException {
      MqttTokenAndroid var4 = new MqttTokenAndroid(this, var2, var3);
      String var5 = this.storeToken(var4);
      this.mqttService.unsubscribe(this.clientHandle, (String[])var1, (String)null, var5);
      return var4;
   }

   public static enum Ack {
      private static final Ack[] $VALUES;
      AUTO_ACK,
      MANUAL_ACK;

      static {
         Ack var0 = new Ack("AUTO_ACK", 0);
         AUTO_ACK = var0;
         Ack var1 = new Ack("MANUAL_ACK", 1);
         MANUAL_ACK = var1;
         $VALUES = new Ack[]{var0, var1};
      }
   }

   private final class MyServiceConnection implements ServiceConnection {
      final MqttAndroidClient this$0;

      private MyServiceConnection(MqttAndroidClient var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      MyServiceConnection(MqttAndroidClient var1, Object var2) {
         this(var1);
      }

      public void onServiceConnected(ComponentName var1, IBinder var2) {
         this.this$0.mqttService = ((MqttServiceBinder)var2).getService();
         this.this$0.bindedService = true;
         this.this$0.doConnect();
      }

      public void onServiceDisconnected(ComponentName var1) {
         this.this$0.mqttService = null;
      }
   }
}
