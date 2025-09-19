package androidx.work.impl.constraints.trackers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.Logger;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

public class BatteryNotLowTracker extends BroadcastReceiverConstraintTracker<Boolean> {
   static final float BATTERY_LOW_PERCENTAGE = 0.15F;
   static final int BATTERY_PLUGGED_NONE = 0;
   private static final String TAG = Logger.tagWithPrefix("BatteryNotLowTracker");

   public BatteryNotLowTracker(Context var1, TaskExecutor var2) {
      super(var1, var2);
   }

   public Boolean getInitialState() {
      IntentFilter var7 = new IntentFilter("android.intent.action.BATTERY_CHANGED");
      Intent var8 = this.mAppContext.registerReceiver((BroadcastReceiver)null, var7);
      boolean var6 = false;
      if (var8 == null) {
         Logger.get().error(TAG, "getInitialState - null intent received");
         return null;
      } else {
         int var5 = var8.getIntExtra("plugged", 0);
         int var4 = var8.getIntExtra("status", -1);
         int var3 = var8.getIntExtra("level", -1);
         int var2 = var8.getIntExtra("scale", -1);
         float var1 = (float)var3 / (float)var2;
         if (var5 != 0 || var4 == 1 || var1 > 0.15F) {
            var6 = true;
         }

         return var6;
      }
   }

   public IntentFilter getIntentFilter() {
      IntentFilter var1 = new IntentFilter();
      var1.addAction("android.intent.action.BATTERY_OKAY");
      var1.addAction("android.intent.action.BATTERY_LOW");
      return var1;
   }

   public void onBroadcastReceive(Context var1, Intent var2) {
      if (var2.getAction() != null) {
         Logger.get().debug(TAG, String.format("Received %s", var2.getAction()));
         String var3 = var2.getAction();
         var3.hashCode();
         if (!var3.equals("android.intent.action.BATTERY_OKAY")) {
            if (var3.equals("android.intent.action.BATTERY_LOW")) {
               this.setState(false);
            }
         } else {
            this.setState(true);
         }

      }
   }
}
