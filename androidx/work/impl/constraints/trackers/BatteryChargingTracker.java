package androidx.work.impl.constraints.trackers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build.VERSION;
import androidx.work.Logger;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

public class BatteryChargingTracker extends BroadcastReceiverConstraintTracker<Boolean> {
   private static final String TAG = Logger.tagWithPrefix("BatteryChrgTracker");

   public BatteryChargingTracker(Context var1, TaskExecutor var2) {
      super(var1, var2);
   }

   private boolean isBatteryChangedIntentCharging(Intent var1) {
      int var2 = VERSION.SDK_INT;
      boolean var4 = true;
      boolean var3;
      if (var2 >= 23) {
         var2 = var1.getIntExtra("status", -1);
         var3 = var4;
         if (var2 == 2) {
            return var3;
         }

         if (var2 == 5) {
            var3 = var4;
            return var3;
         }
      } else if (var1.getIntExtra("plugged", 0) != 0) {
         var3 = var4;
         return var3;
      }

      var3 = false;
      return var3;
   }

   public Boolean getInitialState() {
      IntentFilter var1 = new IntentFilter("android.intent.action.BATTERY_CHANGED");
      Intent var2 = this.mAppContext.registerReceiver((BroadcastReceiver)null, var1);
      if (var2 == null) {
         Logger.get().error(TAG, "getInitialState - null intent received");
         return null;
      } else {
         return this.isBatteryChangedIntentCharging(var2);
      }
   }

   public IntentFilter getIntentFilter() {
      IntentFilter var1 = new IntentFilter();
      if (VERSION.SDK_INT >= 23) {
         var1.addAction("android.os.action.CHARGING");
         var1.addAction("android.os.action.DISCHARGING");
      } else {
         var1.addAction("android.intent.action.ACTION_POWER_CONNECTED");
         var1.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
      }

      return var1;
   }

   public void onBroadcastReceive(Context var1, Intent var2) {
      String var4 = var2.getAction();
      if (var4 != null) {
         Logger.get().debug(TAG, String.format("Received %s", var4));
         var4.hashCode();
         switch (var4) {
            case "android.intent.action.ACTION_POWER_DISCONNECTED":
               this.setState(false);
               break;
            case "android.os.action.DISCHARGING":
               this.setState(false);
               break;
            case "android.os.action.CHARGING":
               this.setState(true);
               break;
            case "android.intent.action.ACTION_POWER_CONNECTED":
               this.setState(true);
         }

      }
   }
}
