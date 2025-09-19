package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;

class PermissionDelegateImplV33 extends PermissionDelegateImplV31 {
   public boolean isGrantedPermission(Context var1, String var2) {
      if (!PermissionUtils.equalsPermission(var2, "android.permission.BODY_SENSORS_BACKGROUND")) {
         return !PermissionUtils.equalsPermission(var2, "android.permission.POST_NOTIFICATIONS") && !PermissionUtils.equalsPermission(var2, "android.permission.NEARBY_WIFI_DEVICES") && !PermissionUtils.equalsPermission(var2, "android.permission.READ_MEDIA_IMAGES") && !PermissionUtils.equalsPermission(var2, "android.permission.READ_MEDIA_VIDEO") && !PermissionUtils.equalsPermission(var2, "android.permission.READ_MEDIA_AUDIO") ? super.isGrantedPermission(var1, var2) : PermissionUtils.checkSelfPermission(var1, var2);
      } else {
         boolean var3;
         if (PermissionUtils.checkSelfPermission(var1, "android.permission.BODY_SENSORS") && PermissionUtils.checkSelfPermission(var1, "android.permission.BODY_SENSORS_BACKGROUND")) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }
   }

   public boolean isPermissionPermanentDenied(Activity var1, String var2) {
      boolean var3 = PermissionUtils.equalsPermission(var2, "android.permission.BODY_SENSORS_BACKGROUND");
      boolean var5 = false;
      boolean var4 = false;
      if (var3) {
         if (!PermissionUtils.checkSelfPermission(var1, "android.permission.BODY_SENSORS")) {
            return PermissionUtils.shouldShowRequestPermissionRationale(var1, "android.permission.BODY_SENSORS") ^ true;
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
      } else if (!PermissionUtils.equalsPermission(var2, "android.permission.POST_NOTIFICATIONS") && !PermissionUtils.equalsPermission(var2, "android.permission.NEARBY_WIFI_DEVICES") && !PermissionUtils.equalsPermission(var2, "android.permission.READ_MEDIA_IMAGES") && !PermissionUtils.equalsPermission(var2, "android.permission.READ_MEDIA_VIDEO") && !PermissionUtils.equalsPermission(var2, "android.permission.READ_MEDIA_AUDIO")) {
         return super.isPermissionPermanentDenied(var1, var2);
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
