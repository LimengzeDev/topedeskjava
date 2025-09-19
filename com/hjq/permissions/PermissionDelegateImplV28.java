package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;

class PermissionDelegateImplV28 extends PermissionDelegateImplV26 {
   public boolean isGrantedPermission(Context var1, String var2) {
      return PermissionUtils.equalsPermission(var2, "android.permission.ACCEPT_HANDOVER") ? PermissionUtils.checkSelfPermission(var1, var2) : super.isGrantedPermission(var1, var2);
   }

   public boolean isPermissionPermanentDenied(Activity var1, String var2) {
      if (!PermissionUtils.equalsPermission(var2, "android.permission.ACCEPT_HANDOVER")) {
         return super.isPermissionPermanentDenied(var1, var2);
      } else {
         boolean var3;
         if (!PermissionUtils.checkSelfPermission(var1, var2) && !PermissionUtils.shouldShowRequestPermissionRationale(var1, var2)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }
   }
}
