package com.hjq.permissions;

import java.util.List;

public interface OnPermissionCallback {
   void onDenied(List<String> var1, boolean var2);

   void onGranted(List<String> var1, boolean var2);
}
