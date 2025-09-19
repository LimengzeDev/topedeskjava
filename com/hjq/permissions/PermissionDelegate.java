package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

public interface PermissionDelegate {
   Intent getPermissionIntent(Context var1, String var2);

   boolean isGrantedPermission(Context var1, String var2);

   boolean isPermissionPermanentDenied(Activity var1, String var2);
}
