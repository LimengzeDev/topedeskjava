package io.netty.util.internal.shaded.org.jctools.util;

public final class Pow2 {
   public static final int MAX_POW2 = 1073741824;

   public static long align(long var0, int var2) {
      if (isPowerOfTwo(var2)) {
         --var2;
         return var0 + (long)var2 & (long)(~var2);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("alignment must be a power of 2:");
         var3.append(var2);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public static boolean isPowerOfTwo(int var0) {
      boolean var1;
      if ((var0 & var0 - 1) == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static int roundToPowerOfTwo(int var0) {
      StringBuilder var1;
      if (var0 <= 1073741824) {
         if (var0 >= 0) {
            return 1 << 32 - Integer.numberOfLeadingZeros(var0 - 1);
         } else {
            var1 = new StringBuilder();
            var1.append("Given value:");
            var1.append(var0);
            var1.append(". Expecting value >= 0.");
            throw new IllegalArgumentException(var1.toString());
         }
      } else {
         var1 = new StringBuilder();
         var1.append("There is no larger power of 2 int for value:");
         var1.append(var0);
         var1.append(" since it exceeds 2^31.");
         throw new IllegalArgumentException(var1.toString());
      }
   }
}
