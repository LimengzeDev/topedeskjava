package com.google.android.gms.common.stats;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import java.util.List;

public class StatsUtils {
   public static String getEventKey(Context var0, Intent var1) {
      long var2 = (long)System.identityHashCode(var0);
      return String.valueOf((long)System.identityHashCode(var1) | var2 << 32);
   }

   public static String getEventKey(PowerManager.WakeLock var0, String var1) {
      String var2 = String.valueOf(String.valueOf((long)Process.myPid() << 32 | (long)System.identityHashCode(var0)));
      String var3 = var1;
      if (TextUtils.isEmpty(var1)) {
         var3 = "";
      }

      var3 = String.valueOf(var3);
      return var3.length() != 0 ? var2.concat(var3) : new String(var2);
   }

   static List<String> zza(List<String> var0) {
      List var1 = var0;
      if (var0 != null) {
         var1 = var0;
         if (var0.size() == 1) {
            var1 = var0;
            if ("com.google.android.gms".equals(var0.get(0))) {
               var1 = null;
            }
         }
      }

      return var1;
   }

   static String zzi(String var0) {
      String var1 = var0;
      if ("com.google.android.gms".equals(var0)) {
         var1 = null;
      }

      return var1;
   }
}
