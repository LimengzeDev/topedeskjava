package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;

public final class DeviceProperties {
   private static Boolean zzgn;
   private static Boolean zzgo;
   private static Boolean zzgp;
   private static Boolean zzgq;
   private static Boolean zzgr;
   private static Boolean zzgs;
   private static Boolean zzgt;
   private static Boolean zzgu;

   private DeviceProperties() {
   }

   public static boolean isAuto(Context var0) {
      if (zzgt == null) {
         boolean var1;
         if (PlatformVersion.isAtLeastO() && var0.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            var1 = true;
         } else {
            var1 = false;
         }

         zzgt = var1;
      }

      return zzgt;
   }

   public static boolean isLatchsky(Context var0) {
      if (zzgr == null) {
         PackageManager var2 = var0.getPackageManager();
         boolean var1;
         if (var2.hasSystemFeature("com.google.android.feature.services_updater") && var2.hasSystemFeature("cn.google.services")) {
            var1 = true;
         } else {
            var1 = false;
         }

         zzgr = var1;
      }

      return zzgr;
   }

   public static boolean isSidewinder(Context var0) {
      if (zzgq == null) {
         boolean var1;
         if (PlatformVersion.isAtLeastLollipop() && var0.getPackageManager().hasSystemFeature("cn.google")) {
            var1 = true;
         } else {
            var1 = false;
         }

         zzgq = var1;
      }

      return zzgq;
   }

   public static boolean isTablet(Resources var0) {
      boolean var3 = false;
      if (var0 == null) {
         return false;
      } else {
         if (zzgn == null) {
            boolean var1;
            if ((var0.getConfiguration().screenLayout & 15) > 3) {
               var1 = true;
            } else {
               var1 = false;
            }

            boolean var2;
            label35: {
               if (!var1) {
                  if (zzgo == null) {
                     Configuration var4 = var0.getConfiguration();
                     if ((var4.screenLayout & 15) <= 3 && var4.smallestScreenWidthDp >= 600) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }

                     zzgo = var2;
                  }

                  var2 = var3;
                  if (!zzgo) {
                     break label35;
                  }
               }

               var2 = true;
            }

            zzgn = var2;
         }

         return zzgn;
      }
   }

   public static boolean isTv(Context var0) {
      if (zzgu == null) {
         PackageManager var2 = var0.getPackageManager();
         boolean var1;
         if (!var2.hasSystemFeature("com.google.android.tv") && !var2.hasSystemFeature("android.hardware.type.television") && !var2.hasSystemFeature("android.software.leanback")) {
            var1 = false;
         } else {
            var1 = true;
         }

         zzgu = var1;
      }

      return zzgu;
   }

   public static boolean isUserBuild() {
      return "user".equals(Build.TYPE);
   }

   public static boolean isWearable(Context var0) {
      if (zzgp == null) {
         boolean var1;
         if (PlatformVersion.isAtLeastKitKatWatch() && var0.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            var1 = true;
         } else {
            var1 = false;
         }

         zzgp = var1;
      }

      return zzgp;
   }

   public static boolean isWearableWithoutPlayStore(Context var0) {
      return isWearable(var0) && (!PlatformVersion.isAtLeastN() || isSidewinder(var0) && !PlatformVersion.isAtLeastO());
   }

   public static boolean zzf(Context var0) {
      if (zzgs == null) {
         boolean var1;
         if (!var0.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !var0.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
            var1 = false;
         } else {
            var1 = true;
         }

         zzgs = var1;
      }

      return zzgs;
   }
}
