package io.netty.util.internal;

import java.util.Objects;

public final class ObjectUtil {
   private ObjectUtil() {
   }

   public static <T> T[] checkNonEmpty(T[] var0, String var1) {
      checkNotNull(var0, var1);
      int var2 = var0.length;
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append(".length");
      checkPositive(var2, var3.toString());
      return var0;
   }

   public static <T> T checkNotNull(T var0, String var1) {
      Objects.requireNonNull(var0, var1);
      return var0;
   }

   public static int checkPositive(int var0, String var1) {
      if (var0 > 0) {
         return var0;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1);
         var2.append(": ");
         var2.append(var0);
         var2.append(" (expected: > 0)");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public static long checkPositive(long var0, String var2) {
      if (var0 > 0L) {
         return var0;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(var2);
         var3.append(": ");
         var3.append(var0);
         var3.append(" (expected: > 0)");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public static int checkPositiveOrZero(int var0, String var1) {
      if (var0 >= 0) {
         return var0;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1);
         var2.append(": ");
         var2.append(var0);
         var2.append(" (expected: >= 0)");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public static long checkPositiveOrZero(long var0, String var2) {
      if (var0 >= 0L) {
         return var0;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(var2);
         var3.append(": ");
         var3.append(var0);
         var3.append(" (expected: >= 0)");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public static int intValue(Integer var0, int var1) {
      if (var0 != null) {
         var1 = var0;
      }

      return var1;
   }

   public static long longValue(Long var0, long var1) {
      if (var0 != null) {
         var1 = var0;
      }

      return var1;
   }
}
