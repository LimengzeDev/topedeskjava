package com.tpln.core.utils;

import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(
   d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0010\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\t\u001a\u000e\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0006\u001a\u0010\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0006H\u0002¨\u0006\u000e"},
   d2 = {"formatIntToTimeStr", "", "sec", "", "formatLongToTimeStr", "milliSec", "", "getAgeByData", "selectDate", "Ljava/util/Date;", "secToTime", "time", "unitFormat", "i", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class TimeUtilsKt {
   public static final String formatIntToTimeStr(int var0) {
      int var1;
      if (var0 > 60) {
         int var2 = var0 / 60;
         var1 = var0 % 60;
         var0 = var2;
      } else {
         byte var4 = 0;
         var1 = var0;
         var0 = var4;
      }

      StringCompanionObject var3 = StringCompanionObject.INSTANCE;
      String var5 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{var0, var1}, 2));
      Intrinsics.checkNotNullExpressionValue(var5, "format(format, *args)");
      return var5;
   }

   public static final String formatLongToTimeStr(long var0) {
      int var2 = (int)var0 / 1000;
      int var3;
      if (var2 > 60) {
         var3 = var2 / 60;
         var2 %= 60;
      } else {
         var3 = 0;
      }

      StringCompanionObject var4 = StringCompanionObject.INSTANCE;
      String var5 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{var3, var2}, 2));
      Intrinsics.checkNotNullExpressionValue(var5, "format(format, *args)");
      return var5;
   }

   public static final int getAgeByData(Date var0) {
      byte var2 = 0;
      int var1;
      if (var0 != null) {
         Calendar var9 = Calendar.getInstance();
         var1 = var9.get(1);
         int var4 = var9.get(2) + 1;
         int var7 = var9.get(5);
         var9 = Calendar.getInstance();
         var9.setTime(var0);
         int var8 = var9.get(1);
         int var6 = var9.get(2) + 1;
         int var5 = var9.get(5);
         int var3 = var1 - var8;
         if (var1 == var8 && var4 == var6 && var7 == var5) {
            return 0;
         }

         var1 = var3;
         if (var4 <= var6) {
            label25: {
               if (var4 == var6) {
                  var1 = var3;
                  if (var7 >= var5) {
                     break label25;
                  }
               }

               var1 = var3 - 1;
            }
         }
      } else {
         var1 = 0;
      }

      if (var1 < 0) {
         var1 = var2;
      }

      return var1;
   }

   public static final String secToTime(long var0) {
      if (var0 <= 0L) {
         return "00:00";
      } else {
         long var4 = (long)60;
         long var6 = var0 / var4;
         StringBuilder var10;
         String var11;
         if (var6 < 60L) {
            var10 = new StringBuilder();
            var10.append(unitFormat(var6));
            var10.append(':');
            var10.append(unitFormat(var0 % var4));
            var11 = var10.toString();
         } else {
            long var2 = var6 / var4;
            if (var2 > 99L) {
               return "99:59:59";
            }

            var6 %= var4;
            long var8 = (long)3600;
            var10 = new StringBuilder();
            var10.append(unitFormat(var2));
            var10.append(':');
            var10.append(unitFormat(var6));
            var10.append(':');
            var10.append(unitFormat(var0 - var8 * var2 - var4 * var6));
            var11 = var10.toString();
         }

         return var11;
      }
   }

   private static final String unitFormat(long var0) {
      boolean var3 = false;
      boolean var2 = var3;
      if (0L <= var0) {
         var2 = var3;
         if (var0 < 10L) {
            var2 = true;
         }
      }

      String var5;
      if (var2) {
         StringBuilder var4 = new StringBuilder();
         var4.append('0');
         var4.append(var0);
         var5 = var4.toString();
      } else {
         var5 = String.valueOf(var0);
      }

      return var5;
   }
}
