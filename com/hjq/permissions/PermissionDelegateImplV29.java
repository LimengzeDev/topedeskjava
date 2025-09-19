package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.os.Environment;

class PermissionDelegateImplV29 extends PermissionDelegateImplV28 {
   private boolean hasReadStoragePermission(Context var1) {
      boolean var4 = AndroidVersion.isAndroid13();
      boolean var3 = false;
      boolean var2 = false;
      if (var4 && AndroidVersion.getTargetSdkVersionCode(var1) >= 33) {
         if (PermissionUtils.checkSelfPermission(var1, "android.permission.READ_MEDIA_IMAGES") || this.isGrantedPermission(var1, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
            var2 = true;
         }

         return var2;
      } else if (AndroidVersion.isAndroid11() && AndroidVersion.getTargetSdkVersionCode(var1) >= 30) {
         if (!PermissionUtils.checkSelfPermission(var1, "android.permission.READ_EXTERNAL_STORAGE")) {
            var2 = var3;
            if (!this.isGrantedPermission(var1, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
               return var2;
            }
         }

         var2 = true;
         return var2;
      } else {
         return PermissionUtils.checkSelfPermission(var1, "android.permission.READ_EXTERNAL_STORAGE");
      }
   }

   private static boolean isUseDeprecationExternalStorage() {
      return Environment.isExternalStorageLegacy();
   }

   public boolean isGrantedPermission(Context var1, String var2) {
      boolean var3 = PermissionUtils.equalsPermission(var2, "android.permission.ACCESS_MEDIA_LOCATION");
      boolean var4 = false;
      if (var3) {
         var3 = var4;
         if (this.hasReadStoragePermission(var1)) {
            var3 = var4;
            if (PermissionUtils.checkSelfPermission(var1, "android.permission.ACCESS_MEDIA_LOCATION")) {
               var3 = true;
            }
         }

         return var3;
      } else if (!PermissionUtils.equalsPermission(var2, "android.permission.ACCESS_BACKGROUND_LOCATION") && !PermissionUtils.equalsPermission(var2, "android.permission.ACTIVITY_RECOGNITION")) {
         return !AndroidVersion.isAndroid11() && PermissionUtils.equalsPermission(var2, "android.permission.MANAGE_EXTERNAL_STORAGE") && !isUseDeprecationExternalStorage() ? false : super.isGrantedPermission(var1, var2);
      } else {
         return PermissionUtils.checkSelfPermission(var1, var2);
      }
   }

   public boolean isPermissionPermanentDenied(Activity var1, String var2) {
      boolean var3 = PermissionUtils.equalsPermission(var2, "android.permission.ACCESS_BACKGROUND_LOCATION");
      boolean var5 = false;
      boolean var6 = false;
      boolean var4 = false;
      if (var3) {
         if (!PermissionUtils.checkSelfPermission(var1, "android.permission.ACCESS_FINE_LOCATION")) {
            return PermissionUtils.shouldShowRequestPermissionRationale(var1, "android.permission.ACCESS_FINE_LOCATION") ^ true;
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
      } else if (PermissionUtils.equalsPermission(var2, "android.permission.ACCESS_MEDIA_LOCATION")) {
         var3 = var5;
         if (this.hasReadStoragePermission(var1)) {
            var3 = var5;
            if (!PermissionUtils.checkSelfPermission(var1, var2)) {
               var3 = var5;
               if (!PermissionUtils.shouldShowRequestPermissionRationale(var1, var2)) {
                  var3 = true;
               }
            }
         }

         return var3;
      } else if (PermissionUtils.equalsPermission(var2, "android.permission.ACTIVITY_RECOGNITION")) {
         var3 = var6;
         if (!PermissionUtils.checkSelfPermission(var1, var2)) {
            var3 = var6;
            if (!PermissionUtils.shouldShowRequestPermissionRationale(var1, var2)) {
               var3 = true;
            }
         }

         return var3;
      } else {
         return !AndroidVersion.isAndroid11() && PermissionUtils.equalsPermission(var2, "android.permission.MANAGE_EXTERNAL_STORAGE") && !isUseDeprecationExternalStorage() ? true : super.isPermissionPermanentDenied(var1, var2);
      }
   }
}
