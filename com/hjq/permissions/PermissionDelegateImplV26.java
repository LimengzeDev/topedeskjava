package com.hjq.permissions;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;

class PermissionDelegateImplV26 extends PermissionDelegateImplV23 {
   private static Intent getInstallPermissionIntent(Context var0) {
      Intent var2 = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
      var2.setData(PermissionUtils.getPackageNameUri(var0));
      Intent var1 = var2;
      if (!PermissionUtils.areActivityIntent(var0, var2)) {
         var1 = PermissionUtils.getApplicationDetailsIntent(var0);
      }

      return var1;
   }

   private static Intent getPictureInPicturePermissionIntent(Context var0) {
      Intent var2 = new Intent("android.settings.PICTURE_IN_PICTURE_SETTINGS");
      var2.setData(PermissionUtils.getPackageNameUri(var0));
      Intent var1 = var2;
      if (!PermissionUtils.areActivityIntent(var0, var2)) {
         var1 = PermissionUtils.getApplicationDetailsIntent(var0);
      }

      return var1;
   }

   private static boolean isGrantedInstallPermission(Context var0) {
      return var0.getPackageManager().canRequestPackageInstalls();
   }

   private static boolean isGrantedPictureInPicturePermission(Context var0) {
      AppOpsManager var3 = (AppOpsManager)var0.getSystemService("appops");
      int var1;
      if (AndroidVersion.isAndroid10()) {
         var1 = var3.unsafeCheckOpNoThrow("android:picture_in_picture", var0.getApplicationInfo().uid, var0.getPackageName());
      } else {
         var1 = var3.checkOpNoThrow("android:picture_in_picture", var0.getApplicationInfo().uid, var0.getPackageName());
      }

      boolean var2;
      if (var1 == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public Intent getPermissionIntent(Context var1, String var2) {
      if (PermissionUtils.equalsPermission(var2, "android.permission.REQUEST_INSTALL_PACKAGES")) {
         return getInstallPermissionIntent(var1);
      } else {
         return PermissionUtils.equalsPermission(var2, "android.permission.PICTURE_IN_PICTURE") ? getPictureInPicturePermissionIntent(var1) : super.getPermissionIntent(var1, var2);
      }
   }

   public boolean isGrantedPermission(Context var1, String var2) {
      if (PermissionUtils.equalsPermission(var2, "android.permission.REQUEST_INSTALL_PACKAGES")) {
         return isGrantedInstallPermission(var1);
      } else if (PermissionUtils.equalsPermission(var2, "android.permission.PICTURE_IN_PICTURE")) {
         return isGrantedPictureInPicturePermission(var1);
      } else {
         return !PermissionUtils.equalsPermission(var2, "android.permission.READ_PHONE_NUMBERS") && !PermissionUtils.equalsPermission(var2, "android.permission.ANSWER_PHONE_CALLS") ? super.isGrantedPermission(var1, var2) : PermissionUtils.checkSelfPermission(var1, var2);
      }
   }

   public boolean isPermissionPermanentDenied(Activity var1, String var2) {
      boolean var3 = PermissionUtils.equalsPermission(var2, "android.permission.REQUEST_INSTALL_PACKAGES");
      boolean var4 = false;
      if (var3) {
         return false;
      } else if (PermissionUtils.equalsPermission(var2, "android.permission.PICTURE_IN_PICTURE")) {
         return false;
      } else if (!PermissionUtils.equalsPermission(var2, "android.permission.READ_PHONE_NUMBERS") && !PermissionUtils.equalsPermission(var2, "android.permission.ANSWER_PHONE_CALLS")) {
         return super.isPermissionPermanentDenied(var1, var2);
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
   }
}
