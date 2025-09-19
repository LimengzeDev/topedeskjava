package ren.yale.android.cachewebviewlib.utils;

import android.content.Context;
import android.content.pm.PackageManager;

public class AppUtils {
   public static int getVersionCode(Context var0) {
      PackageManager var3 = var0.getPackageManager();
      byte var2 = 0;

      int var1;
      try {
         var1 = var3.getPackageInfo(var0.getPackageName(), 0).versionCode;
      } catch (PackageManager.NameNotFoundException var4) {
         var4.printStackTrace();
         var1 = var2;
      }

      return var1;
   }
}
