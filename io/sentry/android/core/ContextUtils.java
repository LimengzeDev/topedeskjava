package io.sentry.android.core;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.ApplicationInfoFlags;
import android.content.pm.PackageManager.PackageInfoFlags;
import io.sentry.ILogger;
import io.sentry.SentryLevel;

final class ContextUtils {
   private ContextUtils() {
   }

   static ApplicationInfo getApplicationInfo(Context var0, long var1, BuildInfoProvider var3) throws PackageManager.NameNotFoundException {
      return var3.getSdkInfoVersion() >= 33 ? var0.getPackageManager().getApplicationInfo(var0.getPackageName(), ApplicationInfoFlags.of(var1)) : var0.getPackageManager().getApplicationInfo(var0.getPackageName(), 128);
   }

   static PackageInfo getPackageInfo(Context var0, int var1, ILogger var2, BuildInfoProvider var3) {
      try {
         if (var3.getSdkInfoVersion() >= 33) {
            return var0.getPackageManager().getPackageInfo(var0.getPackageName(), PackageInfoFlags.of((long)var1));
         } else {
            PackageInfo var6 = var0.getPackageManager().getPackageInfo(var0.getPackageName(), var1);
            return var6;
         }
      } catch (Throwable var5) {
         var2.log(SentryLevel.ERROR, "Error getting package info.", var5);
         return null;
      }
   }

   static PackageInfo getPackageInfo(Context var0, ILogger var1, BuildInfoProvider var2) {
      return getPackageInfo(var0, 0, var1, var2);
   }

   static String getVersionCode(PackageInfo var0, BuildInfoProvider var1) {
      return var1.getSdkInfoVersion() >= 28 ? Long.toString(var0.getLongVersionCode()) : getVersionCodeDep(var0);
   }

   private static String getVersionCodeDep(PackageInfo var0) {
      return Integer.toString(var0.versionCode);
   }

   static String getVersionName(PackageInfo var0) {
      return var0.versionName;
   }
}
