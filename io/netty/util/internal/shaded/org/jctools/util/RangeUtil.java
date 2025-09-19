package io.netty.util.internal.shaded.org.jctools.util;

public final class RangeUtil {
   public static int checkGreaterThanOrEqual(int var0, int var1, String var2) {
      if (var0 >= var1) {
         return var0;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(var2);
         var3.append(": ");
         var3.append(var0);
         var3.append(" (expected: >= ");
         var3.append(var1);
         var3.append(')');
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public static int checkLessThan(int var0, int var1, String var2) {
      if (var0 < var1) {
         return var0;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(var2);
         var3.append(": ");
         var3.append(var0);
         var3.append(" (expected: < ");
         var3.append(var1);
         var3.append(')');
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public static int checkLessThanOrEqual(int var0, long var1, String var3) {
      if ((long)var0 <= var1) {
         return var0;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append(var3);
         var4.append(": ");
         var4.append(var0);
         var4.append(" (expected: <= ");
         var4.append(var1);
         var4.append(')');
         throw new IllegalArgumentException(var4.toString());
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
}
