package org.eclipse.paho.android.service;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.PowerManager;
import android.os.Build.VERSION;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.eclipse.paho.client.mqttv3.DisconnectedBufferOptions;
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.IMqttMessageListener;
import org.eclipse.paho.client.mqttv3.MqttClientPersistence;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.eclipse.paho.client.mqttv3.MqttPersistenceException;
import org.eclipse.paho.client.mqttv3.MqttSecurityException;

public class MqttService extends Service implements MqttTraceHandler {
   static final String TAG = "MqttService";
   private volatile boolean backgroundDataEnabled = true;
   private BackgroundDataPreferenceReceiver backgroundDataPreferenceMonitor;
   private Map<String, MqttConnection> connections = new ConcurrentHashMap();
   MessageStore messageStore;
   private MqttServiceBinder mqttServiceBinder;
   private NetworkConnectionIntentReceiver networkConnectionMonitor;
   private String traceCallbackId;
   private boolean traceEnabled = false;

   private MqttConnection getConnection(String var1) {
      MqttConnection var2 = (MqttConnection)this.connections.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         throw new IllegalArgumentException("Invalid ClientHandle");
      }
   }

   private void notifyClientsOffline() {
      Iterator var1 = this.connections.values().iterator();

      while(var1.hasNext()) {
         ((MqttConnection)var1.next()).offline();
      }

   }

   private void registerBroadcastReceivers() {
      if (this.networkConnectionMonitor == null) {
         NetworkConnectionIntentReceiver var1 = new NetworkConnectionIntentReceiver(this);
         this.networkConnectionMonitor = var1;
         this.registerReceiver(var1, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
      }

      if (VERSION.SDK_INT < 14) {
         this.backgroundDataEnabled = ((ConnectivityManager)this.getSystemService("connectivity")).getBackgroundDataSetting();
         if (this.backgroundDataPreferenceMonitor == null) {
            BackgroundDataPreferenceReceiver var2 = new BackgroundDataPreferenceReceiver(this);
            this.backgroundDataPreferenceMonitor = var2;
            this.registerReceiver(var2, new IntentFilter("android.net.conn.BACKGROUND_DATA_SETTING_CHANGED"));
         }
      }

   }

   private void traceCallback(String var1, String var2, String var3) {
      if (this.traceCallbackId != null && this.traceEnabled) {
         Bundle var4 = new Bundle();
         var4.putString("MqttService.callbackAction", "trace");
         var4.putString("MqttService.traceSeverity", var1);
         var4.putString("MqttService.traceTag", var2);
         var4.putString("MqttService.errorMessage", var3);
         this.callbackToActivity(this.traceCallbackId, Status.ERROR, var4);
      }

   }

   private void unregisterBroadcastReceivers() {
      NetworkConnectionIntentReceiver var1 = this.networkConnectionMonitor;
      if (var1 != null) {
         this.unregisterReceiver(var1);
         this.networkConnectionMonitor = null;
      }

      if (VERSION.SDK_INT < 14) {
         BackgroundDataPreferenceReceiver var2 = this.backgroundDataPreferenceMonitor;
         if (var2 != null) {
            this.unregisterReceiver(var2);
         }
      }

   }

   public Status acknowledgeMessageArrival(String var1, String var2) {
      return this.messageStore.discardArrived(var1, var2) ? Status.OK : Status.ERROR;
   }

   void callbackToActivity(String var1, Status var2, Bundle var3) {
      Intent var4 = new Intent("MqttService.callbackToActivity.v0");
      if (var1 != null) {
         var4.putExtra("MqttService.clientHandle", var1);
      }

      var4.putExtra("MqttService.callbackStatus", var2);
      if (var3 != null) {
         var4.putExtras(var3);
      }

      LocalBroadcastManager.getInstance(this).sendBroadcast(var4);
   }

   public void close(String var1) {
      this.getConnection(var1).close();
   }

   public void connect(String var1, MqttConnectOptions var2, String var3, String var4) throws MqttSecurityException, MqttException {
      this.getConnection(var1).connect(var2, (String)null, var4);
   }

   public void deleteBufferedMessage(String var1, int var2) {
      this.getConnection(var1).deleteBufferedMessage(var2);
   }

   public void disconnect(String var1, long var2, String var4, String var5) {
      this.getConnection(var1).disconnect(var2, var4, var5);
      this.connections.remove(var1);
      this.stopSelf();
   }

   public void disconnect(String var1, String var2, String var3) {
      this.getConnection(var1).disconnect(var2, var3);
      this.connections.remove(var1);
      this.stopSelf();
   }

   public MqttMessage getBufferedMessage(String var1, int var2) {
      return this.getConnection(var1).getBufferedMessage(var2);
   }

   public int getBufferedMessageCount(String var1) {
      return this.getConnection(var1).getBufferedMessageCount();
   }

   public String getClient(String var1, String var2, String var3, MqttClientPersistence var4) {
      StringBuilder var5 = new StringBuilder();
      var5.append(var1);
      var5.append(":");
      var5.append(var2);
      var5.append(":");
      var5.append(var3);
      var3 = var5.toString();
      if (!this.connections.containsKey(var3)) {
         MqttConnection var6 = new MqttConnection(this, var1, var2, var4, var3);
         this.connections.put(var3, var6);
      }

      return var3;
   }

   public IMqttDeliveryToken[] getPendingDeliveryTokens(String var1) {
      return this.getConnection(var1).getPendingDeliveryTokens();
   }

   public boolean isConnected(String var1) {
      return this.getConnection(var1).isConnected();
   }

   public boolean isOnline() {
      NetworkInfo var1 = ((ConnectivityManager)this.getSystemService("connectivity")).getActiveNetworkInfo();
      return var1 != null && var1.isAvailable() && var1.isConnected() && this.backgroundDataEnabled;
   }

   public boolean isTraceEnabled() {
      return this.traceEnabled;
   }

   public IBinder onBind(Intent var1) {
      String var2 = var1.getStringExtra("MqttService.activityToken");
      this.mqttServiceBinder.setActivityToken(var2);
      return this.mqttServiceBinder;
   }

   public void onCreate() {
      super.onCreate();
      this.mqttServiceBinder = new MqttServiceBinder(this);
      this.messageStore = new DatabaseMessageStore(this, this);
   }

   public void onDestroy() {
      Iterator var1 = this.connections.values().iterator();

      while(var1.hasNext()) {
         ((MqttConnection)var1.next()).disconnect((String)null, (String)null);
      }

      if (this.mqttServiceBinder != null) {
         this.mqttServiceBinder = null;
      }

      this.unregisterBroadcastReceivers();
      MessageStore var2 = this.messageStore;
      if (var2 != null) {
         var2.close();
      }

      super.onDestroy();
   }

   public int onStartCommand(Intent var1, int var2, int var3) {
      this.registerBroadcastReceivers();
      return 1;
   }

   public IMqttDeliveryToken publish(String var1, String var2, MqttMessage var3, String var4, String var5) throws MqttPersistenceException, MqttException {
      return this.getConnection(var1).publish(var2, var3, var4, var5);
   }

   public IMqttDeliveryToken publish(String var1, String var2, byte[] var3, int var4, boolean var5, String var6, String var7) throws MqttPersistenceException, MqttException {
      return this.getConnection(var1).publish(var2, var3, var4, var5, var6, var7);
   }

   void reconnect() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Reconnect to server, client size=");
      var1.append(this.connections.size());
      this.traceDebug("MqttService", var1.toString());
      Iterator var3 = this.connections.values().iterator();

      while(var3.hasNext()) {
         MqttConnection var2 = (MqttConnection)var3.next();
         var1 = new StringBuilder();
         var1.append(var2.getClientId());
         var1.append('/');
         var1.append(var2.getServerURI());
         this.traceDebug("Reconnect Client:", var1.toString());
         if (this.isOnline()) {
            var2.reconnect();
         }
      }

   }

   public void setBufferOpts(String var1, DisconnectedBufferOptions var2) {
      this.getConnection(var1).setBufferOpts(var2);
   }

   public void setTraceCallbackId(String var1) {
      this.traceCallbackId = var1;
   }

   public void setTraceEnabled(boolean var1) {
      this.traceEnabled = var1;
   }

   public void subscribe(String var1, String var2, int var3, String var4, String var5) {
      this.getConnection(var1).subscribe(var2, var3, var4, var5);
   }

   public void subscribe(String var1, String[] var2, int[] var3, String var4, String var5) {
      this.getConnection(var1).subscribe(var2, var3, var4, var5);
   }

   public void subscribe(String var1, String[] var2, int[] var3, String var4, String var5, IMqttMessageListener[] var6) {
      this.getConnection(var1).subscribe(var2, var3, var4, var5, var6);
   }

   public void traceDebug(String var1, String var2) {
      this.traceCallback("debug", var1, var2);
   }

   public void traceError(String var1, String var2) {
      this.traceCallback("error", var1, var2);
   }

   public void traceException(String var1, String var2, Exception var3) {
      if (this.traceCallbackId != null) {
         Bundle var4 = new Bundle();
         var4.putString("MqttService.callbackAction", "trace");
         var4.putString("MqttService.traceSeverity", "exception");
         var4.putString("MqttService.errorMessage", var2);
         var4.putSerializable("MqttService.exception", var3);
         var4.putString("MqttService.traceTag", var1);
         this.callbackToActivity(this.traceCallbackId, Status.ERROR, var4);
      }

   }

   public void unsubscribe(String var1, String var2, String var3, String var4) {
      this.getConnection(var1).unsubscribe(var2, var3, var4);
   }

   public void unsubscribe(String var1, String[] var2, String var3, String var4) {
      this.getConnection(var1).unsubscribe(var2, var3, var4);
   }

   private class BackgroundDataPreferenceReceiver extends BroadcastReceiver {
      final MqttService this$0;

      private BackgroundDataPreferenceReceiver(MqttService var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      BackgroundDataPreferenceReceiver(MqttService var1, Object var2) {
         this(var1);
      }

      public void onReceive(Context var1, Intent var2) {
         ConnectivityManager var3 = (ConnectivityManager)this.this$0.getSystemService("connectivity");
         this.this$0.traceDebug("MqttService", "Reconnect since BroadcastReceiver.");
         if (var3.getBackgroundDataSetting()) {
            if (!this.this$0.backgroundDataEnabled) {
               this.this$0.backgroundDataEnabled = true;
               this.this$0.reconnect();
            }
         } else {
            this.this$0.backgroundDataEnabled = false;
            this.this$0.notifyClientsOffline();
         }

      }
   }

   private class NetworkConnectionIntentReceiver extends BroadcastReceiver {
      final MqttService this$0;

      private NetworkConnectionIntentReceiver(MqttService var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      NetworkConnectionIntentReceiver(MqttService var1, Object var2) {
         this(var1);
      }

      public void onReceive(Context var1, Intent var2) {
         this.this$0.traceDebug("MqttService", "Internal network status receive.");
         PowerManager.WakeLock var3 = ((PowerManager)this.this$0.getSystemService("power")).newWakeLock(1, "MQTT");
         var3.acquire();
         this.this$0.traceDebug("MqttService", "Reconnect for Network recovery.");
         if (this.this$0.isOnline()) {
            this.this$0.traceDebug("MqttService", "Online,reconnect.");
            this.this$0.reconnect();
         } else {
            this.this$0.notifyClientsOffline();
         }

         var3.release();
      }
   }
}
