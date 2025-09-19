package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.work.Logger;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.utils.PackageManagerHelper;

public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {
   static final String ACTION = "androidx.work.impl.background.systemalarm.UpdateProxies";
   static final String KEY_BATTERY_CHARGING_PROXY_ENABLED = "KEY_BATTERY_CHARGING_PROXY_ENABLED";
   static final String KEY_BATTERY_NOT_LOW_PROXY_ENABLED = "KEY_BATTERY_NOT_LOW_PROXY_ENABLED";
   static final String KEY_NETWORK_STATE_PROXY_ENABLED = "KEY_NETWORK_STATE_PROXY_ENABLED";
   static final String KEY_STORAGE_NOT_LOW_PROXY_ENABLED = "KEY_STORAGE_NOT_LOW_PROXY_ENABLED";
   static final String TAG = Logger.tagWithPrefix("ConstrntProxyUpdtRecvr");

   public static Intent newConstraintProxyUpdateIntent(Context var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      Intent var5 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
      var5.setComponent(new ComponentName(var0, ConstraintProxyUpdateReceiver.class));
      var5.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", var1).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", var2).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", var3).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", var4);
      return var5;
   }

   public void onReceive(Context var1, Intent var2) {
      String var3;
      if (var2 != null) {
         var3 = var2.getAction();
      } else {
         var3 = null;
      }

      if (!"androidx.work.impl.background.systemalarm.UpdateProxies".equals(var3)) {
         Logger.get().debug(TAG, String.format("Ignoring unknown action %s", var3));
      } else {
         BroadcastReceiver.PendingResult var4 = this.goAsync();
         WorkManagerImpl.getInstance(var1).getWorkTaskExecutor().executeOnBackgroundThread(new Runnable(this, var2, var1, var4) {
            final ConstraintProxyUpdateReceiver this$0;
            final Context val$context;
            final Intent val$intent;
            final BroadcastReceiver.PendingResult val$pendingResult;

            {
               this.this$0 = var1;
               this.val$intent = var2;
               this.val$context = var3;
               this.val$pendingResult = var4;
            }

            public void run() {
               try {
                  boolean var4 = this.val$intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                  boolean var1 = this.val$intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                  boolean var2 = this.val$intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                  boolean var3 = this.val$intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                  Logger.get().debug(ConstraintProxyUpdateReceiver.TAG, String.format("Updating proxies: BatteryNotLowProxy enabled (%s), BatteryChargingProxy enabled (%s), StorageNotLowProxy (%s), NetworkStateProxy enabled (%s)", var4, var1, var2, var3));
                  PackageManagerHelper.setComponentEnabled(this.val$context, ConstraintProxy.BatteryNotLowProxy.class, var4);
                  PackageManagerHelper.setComponentEnabled(this.val$context, ConstraintProxy.BatteryChargingProxy.class, var1);
                  PackageManagerHelper.setComponentEnabled(this.val$context, ConstraintProxy.StorageNotLowProxy.class, var2);
                  PackageManagerHelper.setComponentEnabled(this.val$context, ConstraintProxy.NetworkStateProxy.class, var3);
               } finally {
                  this.val$pendingResult.finish();
               }

            }
         });
      }

   }
}
