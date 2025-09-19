package com.google.android.gms.common.stats;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.List;

public class WakeLockTracker {
   private static WakeLockTracker zzgc = new WakeLockTracker();
   private static Boolean zzgd;
   private static boolean zzge = false;

   public static WakeLockTracker getInstance() {
      return zzgc;
   }

   private static void zza(Context var0, WakeLockEvent var1) {
      try {
         Intent var2 = new Intent();
         var0.startService(var2.setComponent(LoggingConstants.zzfg).putExtra("com.google.android.gms.common.stats.EXTRA_LOG_EVENT", var1));
      } catch (Exception var3) {
         Log.wtf("WakeLockTracker", var3);
      }
   }

   private static boolean zzw() {
      if (zzgd == null) {
         zzgd = false;
      }

      return zzgd;
   }

   public void registerAcquireEvent(Context var1, Intent var2, String var3, String var4, String var5, int var6, String var7) {
      List var8 = Arrays.asList(var7);
      this.registerEvent(var1, var2.getStringExtra("WAKE_LOCK_KEY"), 7, var3, var4, var5, var6, var8);
   }

   public void registerDeadlineEvent(Context var1, String var2, String var3, String var4, int var5, List<String> var6, boolean var7, long var8) {
      if (zzw()) {
         zza(var1, new WakeLockEvent(System.currentTimeMillis(), 16, var2, var5, StatsUtils.zza(var6), (String)null, var8, com.google.android.gms.common.util.zza.zzg(var1), var3, StatsUtils.zzi(var1.getPackageName()), com.google.android.gms.common.util.zza.zzh(var1), 0L, var4, var7));
      }
   }

   public void registerEvent(Context var1, String var2, int var3, String var4, String var5, String var6, int var7, List<String> var8) {
      this.registerEvent(var1, var2, var3, var4, var5, var6, var7, var8, 0L);
   }

   public void registerEvent(Context var1, String var2, int var3, String var4, String var5, String var6, int var7, List<String> var8, long var9) {
      if (zzw()) {
         if (TextUtils.isEmpty(var2)) {
            String var11 = String.valueOf(var2);
            if (var11.length() != 0) {
               var11 = "missing wakeLock key. ".concat(var11);
            } else {
               var11 = new String("missing wakeLock key. ");
            }

            Log.e("WakeLockTracker", var11);
         } else {
            if (7 == var3 || 8 == var3 || 10 == var3 || 11 == var3) {
               zza(var1, new WakeLockEvent(System.currentTimeMillis(), var3, var4, var7, StatsUtils.zza(var8), var2, SystemClock.elapsedRealtime(), com.google.android.gms.common.util.zza.zzg(var1), var5, StatsUtils.zzi(var1.getPackageName()), com.google.android.gms.common.util.zza.zzh(var1), var9, var6, false));
            }

         }
      }
   }

   public void registerReleaseEvent(Context var1, Intent var2) {
      this.registerEvent(var1, var2.getStringExtra("WAKE_LOCK_KEY"), 8, (String)null, (String)null, (String)null, 0, (List)null);
   }
}
