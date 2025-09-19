package org.eclipse.paho.android.service;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.os.Build.VERSION;
import android.util.Log;
import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import org.eclipse.paho.client.mqttv3.IMqttToken;
import org.eclipse.paho.client.mqttv3.MqttPingSender;
import org.eclipse.paho.client.mqttv3.internal.ClientComms;

class AlarmPingSender implements MqttPingSender {
   private static final String TAG = "AlarmPingSender";
   private BroadcastReceiver alarmReceiver;
   private ClientComms comms;
   private volatile boolean hasStarted = false;
   private PendingIntent pendingIntent;
   private MqttService service;
   private AlarmPingSender that;

   public AlarmPingSender(MqttService var1) {
      if (var1 != null) {
         this.service = var1;
         this.that = this;
      } else {
         throw new IllegalArgumentException("Neither service nor client can be null.");
      }
   }

   public void init(ClientComms var1) {
      this.comms = var1;
      this.alarmReceiver = new AlarmReceiver(this);
   }

   public void schedule(long var1) {
      long var3 = System.currentTimeMillis() + var1;
      StringBuilder var5 = new StringBuilder();
      var5.append("Schedule next alarm at ");
      var5.append(var3);
      Log.d("AlarmPingSender", var5.toString());
      AlarmManager var7 = (AlarmManager)this.service.getSystemService("alarm");
      StringBuilder var6;
      if (VERSION.SDK_INT >= 23) {
         var6 = new StringBuilder();
         var6.append("Alarm scheule using setExactAndAllowWhileIdle, next: ");
         var6.append(var1);
         Log.d("AlarmPingSender", var6.toString());
         var7.setExactAndAllowWhileIdle(0, var3, this.pendingIntent);
      } else if (VERSION.SDK_INT >= 19) {
         var6 = new StringBuilder();
         var6.append("Alarm scheule using setExact, delay: ");
         var6.append(var1);
         Log.d("AlarmPingSender", var6.toString());
         var7.setExact(0, var3, this.pendingIntent);
      } else {
         var7.set(0, var3, this.pendingIntent);
      }

   }

   public void start() {
      StringBuilder var1 = new StringBuilder();
      var1.append("MqttService.pingSender.");
      var1.append(this.comms.getClient().getClientId());
      String var3 = var1.toString();
      StringBuilder var2 = new StringBuilder();
      var2.append("Register alarmreceiver to MqttService");
      var2.append(var3);
      Log.d("AlarmPingSender", var2.toString());
      this.service.registerReceiver(this.alarmReceiver, new IntentFilter(var3));
      this.pendingIntent = PendingIntent.getBroadcast(this.service, 0, new Intent(var3), 134217728);
      this.schedule(this.comms.getKeepAlive());
      this.hasStarted = true;
   }

   public void stop() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Unregister alarmreceiver to MqttService");
      var1.append(this.comms.getClient().getClientId());
      Log.d("AlarmPingSender", var1.toString());
      if (this.hasStarted) {
         if (this.pendingIntent != null) {
            ((AlarmManager)this.service.getSystemService("alarm")).cancel(this.pendingIntent);
         }

         this.hasStarted = false;

         try {
            this.service.unregisterReceiver(this.alarmReceiver);
         } catch (IllegalArgumentException var2) {
         }
      }

   }

   class AlarmReceiver extends BroadcastReceiver {
      final AlarmPingSender this$0;
      private final String wakeLockTag;
      private PowerManager.WakeLock wakelock;

      AlarmReceiver(AlarmPingSender var1) {
         this.this$0 = var1;
         StringBuilder var2 = new StringBuilder();
         var2.append("MqttService.client.");
         var2.append(var1.that.comms.getClient().getClientId());
         this.wakeLockTag = var2.toString();
      }

      public void onReceive(Context var1, Intent var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Sending Ping at:");
         var3.append(System.currentTimeMillis());
         Log.d("AlarmPingSender", var3.toString());
         PowerManager.WakeLock var4 = ((PowerManager)this.this$0.service.getSystemService("power")).newWakeLock(1, this.wakeLockTag);
         this.wakelock = var4;
         var4.acquire();
         if (this.this$0.comms.checkForActivity(new IMqttActionListener(this) {
            final AlarmReceiver this$1;

            {
               this.this$1 = var1;
            }

            public void onFailure(IMqttToken var1, Throwable var2) {
               StringBuilder var3 = new StringBuilder();
               var3.append("Failure. Release lock(");
               var3.append(this.this$1.wakeLockTag);
               var3.append("):");
               var3.append(System.currentTimeMillis());
               Log.d("AlarmPingSender", var3.toString());
               this.this$1.wakelock.release();
            }

            public void onSuccess(IMqttToken var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Success. Release lock(");
               var2.append(this.this$1.wakeLockTag);
               var2.append("):");
               var2.append(System.currentTimeMillis());
               Log.d("AlarmPingSender", var2.toString());
               this.this$1.wakelock.release();
            }
         }) == null && this.wakelock.isHeld()) {
            this.wakelock.release();
         }

      }
   }
}
