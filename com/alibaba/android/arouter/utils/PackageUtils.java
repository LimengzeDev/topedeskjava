package com.alibaba.android.arouter.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import com.alibaba.android.arouter.launcher.ARouter;

public class PackageUtils {
   private static int NEW_VERSION_CODE;
   private static String NEW_VERSION_NAME;

   private static PackageInfo getPackageInfo(Context var0) {
      PackageInfo var2;
      try {
         var2 = var0.getPackageManager().getPackageInfo(var0.getPackageName(), 16384);
      } catch (Exception var1) {
         ARouter.logger.error("ARouter::", "Get package info error.");
         var2 = null;
      }

      return var2;
   }

   public static boolean isNewVersion(Context var0) {
      PackageInfo var3 = getPackageInfo(var0);
      if (var3 != null) {
         String var2 = var3.versionName;
         int var1 = var3.versionCode;
         SharedPreferences var4 = var0.getSharedPreferences("SP_AROUTER_CACHE", 0);
         if (var2.equals(var4.getString("LAST_VERSION_NAME", (String)null)) && var1 == var4.getInt("LAST_VERSION_CODE", -1)) {
            return false;
         }

         NEW_VERSION_NAME = var2;
         NEW_VERSION_CODE = var1;
      }

      return true;
   }

   public static void updateVersion(Context var0) {
      if (!android.text.TextUtils.isEmpty(NEW_VERSION_NAME) && NEW_VERSION_CODE != 0) {
         var0.getSharedPreferences("SP_AROUTER_CACHE", 0).edit().putString("LAST_VERSION_NAME", NEW_VERSION_NAME).putInt("LAST_VERSION_CODE", NEW_VERSION_CODE).apply();
      }

   }
}
