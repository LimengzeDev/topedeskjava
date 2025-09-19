package androidx.work.impl.constraints.trackers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.Logger;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

public class StorageNotLowTracker extends BroadcastReceiverConstraintTracker<Boolean> {
   private static final String TAG = Logger.tagWithPrefix("StorageNotLowTracker");

   public StorageNotLowTracker(Context var1, TaskExecutor var2) {
      super(var1, var2);
   }

   public Boolean getInitialState() {
      Intent var2 = this.mAppContext.registerReceiver((BroadcastReceiver)null, this.getIntentFilter());
      Boolean var1 = true;
      if (var2 != null && var2.getAction() != null) {
         String var3 = var2.getAction();
         var3.hashCode();
         if (!var3.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
            return !var3.equals("android.intent.action.DEVICE_STORAGE_OK") ? null : var1;
         } else {
            return false;
         }
      } else {
         return var1;
      }
   }

   public IntentFilter getIntentFilter() {
      IntentFilter var1 = new IntentFilter();
      var1.addAction("android.intent.action.DEVICE_STORAGE_OK");
      var1.addAction("android.intent.action.DEVICE_STORAGE_LOW");
      return var1;
   }

   public void onBroadcastReceive(Context var1, Intent var2) {
      if (var2.getAction() != null) {
         Logger.get().debug(TAG, String.format("Received %s", var2.getAction()));
         String var3 = var2.getAction();
         var3.hashCode();
         if (!var3.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
            if (var3.equals("android.intent.action.DEVICE_STORAGE_OK")) {
               this.setState(true);
            }
         } else {
            this.setState(false);
         }

      }
   }
}
