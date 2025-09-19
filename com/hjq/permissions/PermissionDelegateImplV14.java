package com.hjq.permissions;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.net.VpnService;
import androidx.core.app.NotificationManagerCompat;

class PermissionDelegateImplV14 implements PermissionDelegate {
   private static Intent getNotificationListenerIntent(Context var0) {
      Intent var1;
      if (AndroidVersion.isAndroid5_1()) {
         var1 = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
      } else {
         var1 = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
      }

      Intent var2 = var1;
      if (!PermissionUtils.areActivityIntent(var0, var1)) {
         var2 = PermissionUtils.getApplicationDetailsIntent(var0);
      }

      return var2;
   }

   private static Intent getNotifyPermissionIntent(Context var0) {
      Intent var1;
      if (AndroidVersion.isAndroid8()) {
         var1 = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
         var1.putExtra("android.provider.extra.APP_PACKAGE", var0.getPackageName());
      } else {
         var1 = null;
      }

      Intent var2;
      if (var1 != null) {
         var2 = var1;
         if (PermissionUtils.areActivityIntent(var0, var1)) {
            return var2;
         }
      }

      var2 = PermissionUtils.getApplicationDetailsIntent(var0);
      return var2;
   }

   private static Intent getPackagePermissionIntent(Context var0) {
      Intent var1;
      Intent var2;
      if (AndroidVersion.isAndroid5()) {
         var2 = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
         var1 = var2;
         if (AndroidVersion.isAndroid10()) {
            var2.setData(PermissionUtils.getPackageNameUri(var0));
            var1 = var2;
         }
      } else {
         var1 = null;
      }

      if (var1 != null) {
         var2 = var1;
         if (PermissionUtils.areActivityIntent(var0, var1)) {
            return var2;
         }
      }

      var2 = PermissionUtils.getApplicationDetailsIntent(var0);
      return var2;
   }

   private static Intent getVpnPermissionIntent(Context var0) {
      Intent var2 = VpnService.prepare(var0);
      Intent var1;
      if (var2 != null) {
         var1 = var2;
         if (PermissionUtils.areActivityIntent(var0, var2)) {
            return var1;
         }
      }

      var1 = PermissionUtils.getApplicationDetailsIntent(var0);
      return var1;
   }

   private static boolean isGrantedNotificationListenerPermission(Context var0) {
      return AndroidVersion.isAndroid4_3() ? NotificationManagerCompat.getEnabledListenerPackages(var0).contains(var0.getPackageName()) : true;
   }

   private static boolean isGrantedNotifyPermission(Context var0) {
      return NotificationManagerCompat.from(var0).areNotificationsEnabled();
   }

   private static boolean isGrantedPackagePermission(Context var0) {
      boolean var4 = AndroidVersion.isAndroid5();
      boolean var3 = true;
      boolean var2 = var3;
      if (var4) {
         AppOpsManager var5 = (AppOpsManager)var0.getSystemService("appops");
         int var1;
         if (AndroidVersion.isAndroid10()) {
            var1 = var5.unsafeCheckOpNoThrow("android:get_usage_stats", var0.getApplicationInfo().uid, var0.getPackageName());
         } else {
            var1 = var5.checkOpNoThrow("android:get_usage_stats", var0.getApplicationInfo().uid, var0.getPackageName());
         }

         if (var1 == 0) {
            var2 = var3;
         } else {
            var2 = false;
         }
      }

      return var2;
   }

   private static boolean isGrantedVpnPermission(Context var0) {
      boolean var1;
      if (VpnService.prepare(var0) == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Intent getPermissionIntent(Context var1, String var2) {
      if (PermissionUtils.equalsPermission(var2, "android.permission.NOTIFICATION_SERVICE")) {
         return getNotifyPermissionIntent(var1);
      } else if (PermissionUtils.equalsPermission(var2, "android.permission.PACKAGE_USAGE_STATS")) {
         return getPackagePermissionIntent(var1);
      } else if (PermissionUtils.equalsPermission(var2, "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE")) {
         return getNotificationListenerIntent(var1);
      } else if (PermissionUtils.equalsPermission(var2, "android.permission.BIND_VPN_SERVICE")) {
         return getVpnPermissionIntent(var1);
      } else {
         return !AndroidVersion.isAndroid13() && PermissionUtils.equalsPermission(var2, "android.permission.POST_NOTIFICATIONS") ? getNotifyPermissionIntent(var1) : PermissionUtils.getApplicationDetailsIntent(var1);
      }
   }

   public boolean isGrantedPermission(Context var1, String var2) {
      if (PermissionUtils.equalsPermission(var2, "android.permission.NOTIFICATION_SERVICE")) {
         return isGrantedNotifyPermission(var1);
      } else if (PermissionUtils.equalsPermission(var2, "android.permission.PACKAGE_USAGE_STATS")) {
         return isGrantedPackagePermission(var1);
      } else if (PermissionUtils.equalsPermission(var2, "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE")) {
         return isGrantedNotificationListenerPermission(var1);
      } else if (PermissionUtils.equalsPermission(var2, "android.permission.BIND_VPN_SERVICE")) {
         return isGrantedVpnPermission(var1);
      } else {
         return !AndroidVersion.isAndroid13() && PermissionUtils.equalsPermission(var2, "android.permission.POST_NOTIFICATIONS") ? isGrantedNotifyPermission(var1) : true;
      }
   }

   public boolean isPermissionPermanentDenied(Activity var1, String var2) {
      return false;
   }
}
