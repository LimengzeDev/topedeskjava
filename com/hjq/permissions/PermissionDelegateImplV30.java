package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Environment;

class PermissionDelegateImplV30 extends PermissionDelegateImplV29 {
   private static Intent getManageStoragePermissionIntent(Context var0) {
      Intent var2 = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
      var2.setData(PermissionUtils.getPackageNameUri(var0));
      Intent var1 = var2;
      if (!PermissionUtils.areActivityIntent(var0, var2)) {
         var1 = new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION");
      }

      var2 = var1;
      if (!PermissionUtils.areActivityIntent(var0, var1)) {
         var2 = PermissionUtils.getApplicationDetailsIntent(var0);
      }

      return var2;
   }

   private static boolean isGrantedManageStoragePermission() {
      return Environment.isExternalStorageManager();
   }

   public Intent getPermissionIntent(Context var1, String var2) {
      return PermissionUtils.equalsPermission(var2, "android.permission.MANAGE_EXTERNAL_STORAGE") ? getManageStoragePermissionIntent(var1) : super.getPermissionIntent(var1, var2);
   }

   public boolean isGrantedPermission(Context var1, String var2) {
      return PermissionUtils.equalsPermission(var2, "android.permission.MANAGE_EXTERNAL_STORAGE") ? isGrantedManageStoragePermission() : super.isGrantedPermission(var1, var2);
   }

   public boolean isPermissionPermanentDenied(Activity var1, String var2) {
      return PermissionUtils.equalsPermission(var2, "android.permission.MANAGE_EXTERNAL_STORAGE") ? false : super.isPermissionPermanentDenied(var1, var2);
   }
}
