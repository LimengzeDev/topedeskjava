package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.Constraints;
import androidx.work.Logger;
import androidx.work.NetworkType;
import androidx.work.impl.model.WorkSpec;
import java.util.Iterator;
import java.util.List;

abstract class ConstraintProxy extends BroadcastReceiver {
   private static final String TAG = Logger.tagWithPrefix("ConstraintProxy");

   static void updateAll(Context var0, List<WorkSpec> var1) {
      Iterator var11 = var1.iterator();
      boolean var6 = false;
      boolean var5 = false;
      boolean var4 = false;
      boolean var3 = false;

      boolean var7;
      boolean var8;
      boolean var9;
      boolean var10;
      while(true) {
         var8 = var6;
         var10 = var5;
         var9 = var4;
         var7 = var3;
         if (!var11.hasNext()) {
            break;
         }

         Constraints var12 = ((WorkSpec)var11.next()).constraints;
         var8 = var6 | var12.requiresBatteryNotLow();
         var10 = var5 | var12.requiresCharging();
         var9 = var4 | var12.requiresStorageNotLow();
         boolean var2;
         if (var12.getRequiredNetworkType() != NetworkType.NOT_REQUIRED) {
            var2 = true;
         } else {
            var2 = false;
         }

         var7 = var3 | var2;
         var6 = var8;
         var5 = var10;
         var4 = var9;
         var3 = var7;
         if (var8) {
            var6 = var8;
            var5 = var10;
            var4 = var9;
            var3 = var7;
            if (var10) {
               var6 = var8;
               var5 = var10;
               var4 = var9;
               var3 = var7;
               if (var9) {
                  var6 = var8;
                  var5 = var10;
                  var4 = var9;
                  var3 = var7;
                  if (var7) {
                     break;
                  }
               }
            }
         }
      }

      var0.sendBroadcast(ConstraintProxyUpdateReceiver.newConstraintProxyUpdateIntent(var0, var8, var10, var9, var7));
   }

   public void onReceive(Context var1, Intent var2) {
      Logger.get().debug(TAG, String.format("onReceive : %s", var2));
      var1.startService(CommandHandler.createConstraintsChangedIntent(var1));
   }

   public static class BatteryChargingProxy extends ConstraintProxy {
   }

   public static class BatteryNotLowProxy extends ConstraintProxy {
   }

   public static class NetworkStateProxy extends ConstraintProxy {
   }

   public static class StorageNotLowProxy extends ConstraintProxy {
   }
}
