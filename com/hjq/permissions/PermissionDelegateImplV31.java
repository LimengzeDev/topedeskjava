package com.hjq.permissions;

import android.app.Activity;
import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;

class PermissionDelegateImplV31 extends PermissionDelegateImplV30 {
   private static Intent getAlarmPermissionIntent(Context var0) {
      Intent var2 = new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
      var2.setData(PermissionUtils.getPackageNameUri(var0));
      Intent var1 = var2;
      if (!PermissionUtils.areActivityIntent(var0, var2)) {
         var1 = PermissionUtils.getApplicationDetailsIntent(var0);
      }

      return var1;
   }

   private static boolean isGrantedAlarmPermission(Context var0) {
      return ((AlarmManager)var0.getSystemService(AlarmManager.class)).canScheduleExactAlarms();
   }

   public Intent getPermissionIntent(Context var1, String var2) {
      return PermissionUtils.equalsPermission(var2, "android.permission.SCHEDULE_EXACT_ALARM") ? getAlarmPermissionIntent(var1) : super.getPermissionIntent(var1, var2);
   }

   public boolean isGrantedPermission(Context var1, String var2) {
      if (PermissionUtils.equalsPermission(var2, "android.permission.SCHEDULE_EXACT_ALARM")) {
         return isGrantedAlarmPermission(var1);
      } else {
         return !PermissionUtils.equalsPermission(var2, "android.permission.BLUETOOTH_SCAN") && !PermissionUtils.equalsPermission(var2, "android.permission.BLUETOOTH_CONNECT") && !PermissionUtils.equalsPermission(var2, "android.permission.BLUETOOTH_ADVERTISE") ? super.isGrantedPermission(var1, var2) : PermissionUtils.checkSelfPermission(var1, var2);
      }
   }

   public boolean isPermissionPermanentDenied(Activity var1, String var2) {
      boolean var3 = PermissionUtils.equalsPermission(var2, "android.permission.SCHEDULE_EXACT_ALARM");
      boolean var4 = false;
      boolean var5 = false;
      boolean var6 = false;
      if (var3) {
         return false;
      } else if (!PermissionUtils.equalsPermission(var2, "android.permission.BLUETOOTH_SCAN") && !PermissionUtils.equalsPermission(var2, "android.permission.BLUETOOTH_CONNECT") && !PermissionUtils.equalsPermission(var2, "android.permission.BLUETOOTH_ADVERTISE")) {
         if (var1.getApplicationInfo().targetSdkVersion >= 31 && PermissionUtils.equalsPermission(var2, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            if (!PermissionUtils.checkSelfPermission(var1, "android.permission.ACCESS_FINE_LOCATION") && !PermissionUtils.checkSelfPermission(var1, "android.permission.ACCESS_COARSE_LOCATION")) {
               var3 = var6;
               if (!PermissionUtils.shouldShowRequestPermissionRationale(var1, "android.permission.ACCESS_FINE_LOCATION")) {
                  var3 = var6;
                  if (!PermissionUtils.shouldShowRequestPermissionRationale(var1, "android.permission.ACCESS_COARSE_LOCATION")) {
                     var3 = true;
                  }
               }

               return var3;
            } else {
               var3 = var4;
               if (!PermissionUtils.checkSelfPermission(var1, var2)) {
                  var3 = var4;
                  if (!PermissionUtils.shouldShowRequestPermissionRationale(var1, var2)) {
                     var3 = true;
                  }
               }

               return var3;
            }
         } else {
            return super.isPermissionPermanentDenied(var1, var2);
         }
      } else {
         var3 = var5;
         if (!PermissionUtils.checkSelfPermission(var1, var2)) {
            var3 = var5;
            if (!PermissionUtils.shouldShowRequestPermissionRationale(var1, var2)) {
               var3 = true;
            }
         }

         return var3;
      }
   }
}
