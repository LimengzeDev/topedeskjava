package com.squareup.wire.internal;

import java.time.Duration;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0014\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0002j\u0002`\u0003H\u0016¨\u0006\t"},
   d2 = {"Lcom/squareup/wire/internal/DurationJsonFormatter;", "Lcom/squareup/wire/internal/JsonFormatter;", "Ljava/time/Duration;", "Lcom/squareup/wire/Duration;", "()V", "fromString", "value", "", "toStringOrNumber", "wire-runtime"},
   k = 1,
   mv = {1, 4, 0}
)
public final class DurationJsonFormatter implements JsonFormatter<Duration> {
   public static final DurationJsonFormatter INSTANCE = new DurationJsonFormatter();

   private DurationJsonFormatter() {
   }

   public Duration fromString(String var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      CharSequence var11 = (CharSequence)var1;
      int var2 = StringsKt.indexOf$default(var11, 's', 0, false, 6, (Object)null);
      if (var2 != var1.length() - 1) {
         throw (Throwable)(new NumberFormatException());
      } else {
         int var3 = StringsKt.indexOf$default(var11, '.', 0, false, 6, (Object)null);
         Duration var12;
         if (var3 == -1) {
            var1 = var1.substring(0, var2);
            Intrinsics.checkNotNullExpressionValue(var1, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            var12 = Duration.ofSeconds(Long.parseLong(var1));
            Intrinsics.checkNotNullExpressionValue(var12, "Duration.ofSeconds(seconds)");
            return var12;
         } else {
            String var13 = var1.substring(0, var3);
            Intrinsics.checkNotNullExpressionValue(var13, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            long var9 = Long.parseLong(var13);
            ++var3;
            var13 = var1.substring(var3, var2);
            Intrinsics.checkNotNullExpressionValue(var13, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            long var7 = Long.parseLong(var13);
            long var5 = var7;
            if (StringsKt.startsWith$default(var1, "-", false, 2, (Object)null)) {
               var5 = -var7;
            }

            int var4 = var2 - var3;
            var2 = var4;

            while(true) {
               var3 = 9;
               var7 = var5;
               if (var2 >= 9) {
                  while(var3 < var4) {
                     var7 /= (long)10;
                     ++var3;
                  }

                  var12 = Duration.ofSeconds(var9, var7);
                  Intrinsics.checkNotNullExpressionValue(var12, "Duration.ofSeconds(seconds, nanos)");
                  return var12;
               }

               var5 *= (long)10;
               ++var2;
            }
         }
      }
   }

   public String toStringOrNumber(Duration var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      long var4 = var1.getSeconds();
      int var3 = var1.getNano();
      int var2;
      String var8;
      String var9;
      if (var4 < 0L) {
         long var6;
         if (var4 == Long.MIN_VALUE) {
            var6 = 8L;
            var9 = "-922337203685477580";
         } else {
            var6 = -var4;
            var9 = "-";
         }

         var4 = var6;
         var8 = var9;
         var2 = var3;
         if (var3 != 0) {
            var4 = var6 - 1L;
            var2 = 1000000000 - var3;
            var8 = var9;
         }
      } else {
         var8 = "";
         var2 = var3;
      }

      if (var2 == 0) {
         var9 = String.format("%s%ds", Arrays.copyOf(new Object[]{var8, var4}, 2));
         Intrinsics.checkNotNullExpressionValue(var9, "java.lang.String.format(this, *args)");
      } else if (var2 % 1000000 == 0) {
         var9 = String.format("%s%d.%03ds", Arrays.copyOf(new Object[]{var8, var4, (long)var2 / 1000000L}, 3));
         Intrinsics.checkNotNullExpressionValue(var9, "java.lang.String.format(this, *args)");
      } else if (var2 % 1000 == 0) {
         var9 = String.format("%s%d.%06ds", Arrays.copyOf(new Object[]{var8, var4, (long)var2 / 1000L}, 3));
         Intrinsics.checkNotNullExpressionValue(var9, "java.lang.String.format(this, *args)");
      } else {
         var9 = String.format("%s%d.%09ds", Arrays.copyOf(new Object[]{var8, var4, (long)var2 / 1L}, 3));
         Intrinsics.checkNotNullExpressionValue(var9, "java.lang.String.format(this, *args)");
      }

      return var9;
   }
}
