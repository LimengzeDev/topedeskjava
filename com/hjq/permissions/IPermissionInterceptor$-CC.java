package com.hjq.permissions;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;

// $FF: synthetic class
public final class IPermissionInterceptor$-CC {
   public static void $default$deniedPermissions(IPermissionInterceptor var0, Activity var1, List var2, List var3, boolean var4, OnPermissionCallback var5) {
      if (var5 != null) {
         var5.onDenied(var3, var4);
      }
   }

   public static void $default$grantedPermissions(IPermissionInterceptor var0, Activity var1, List var2, List var3, boolean var4, OnPermissionCallback var5) {
      if (var5 != null) {
         var5.onGranted(var3, var4);
      }
   }

   public static void $default$requestPermissions(IPermissionInterceptor var0, Activity var1, List var2, OnPermissionCallback var3) {
      PermissionFragment.beginRequest(var1, new ArrayList(var2), var0, var3);
   }
}
