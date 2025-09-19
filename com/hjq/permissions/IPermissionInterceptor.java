package com.hjq.permissions;

import android.app.Activity;
import java.util.List;

public interface IPermissionInterceptor {
   void deniedPermissions(Activity var1, List<String> var2, List<String> var3, boolean var4, OnPermissionCallback var5);

   void grantedPermissions(Activity var1, List<String> var2, List<String> var3, boolean var4, OnPermissionCallback var5);

   void requestPermissions(Activity var1, List<String> var2, OnPermissionCallback var3);
}
