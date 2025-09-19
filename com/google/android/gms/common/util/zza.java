package com.google.android.gms.common.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.os.SystemClock;

public final class zza {
   private static final IntentFilter filter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
   private static long zzgv;
   private static float zzgw = Float.NaN;

   public static int zzg(Context var0) {
      if (var0 != null && var0.getApplicationContext() != null) {
         Intent var4 = var0.getApplicationContext().registerReceiver((BroadcastReceiver)null, filter);
         byte var2 = 0;
         int var1;
         if (var4 == null) {
            var1 = 0;
         } else {
            var1 = var4.getIntExtra("plugged", 0);
         }

         byte var6;
         if ((var1 & 7) != 0) {
            var6 = 1;
         } else {
            var6 = 0;
         }

         PowerManager var5 = (PowerManager)var0.getSystemService("power");
         if (var5 == null) {
            return -1;
         } else {
            boolean var3;
            if (PlatformVersion.isAtLeastKitKatWatch()) {
               var3 = var5.isInteractive();
            } else {
               var3 = var5.isScreenOn();
            }

            if (var3) {
               var2 = 2;
            }

            return var2 | var6;
         }
      } else {
         return -1;
      }
   }

   public static float zzh(Context var0) {
      Class var4 = zza.class;
      synchronized(var4){}

      Throwable var10000;
      label221: {
         float var1;
         boolean var10001;
         try {
            if (SystemClock.elapsedRealtime() - zzgv < 60000L && !Float.isNaN(zzgw)) {
               var1 = zzgw;
               return var1;
            }
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label221;
         }

         Intent var25;
         try {
            var25 = var0.getApplicationContext().registerReceiver((BroadcastReceiver)null, filter);
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label221;
         }

         if (var25 != null) {
            try {
               int var3 = var25.getIntExtra("level", -1);
               int var2 = var25.getIntExtra("scale", -1);
               zzgw = (float)var3 / (float)var2;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label221;
            }
         }

         try {
            zzgv = SystemClock.elapsedRealtime();
            var1 = zzgw;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label221;
         }

         return var1;
      }

      Throwable var26 = var10000;
      throw var26;
   }
}
