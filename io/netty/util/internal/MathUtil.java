package io.netty.util.internal;

public final class MathUtil {
   static final boolean $assertionsDisabled = false;

   private MathUtil() {
   }

   public static int compare(int var0, int var1) {
      byte var2;
      if (var0 < var1) {
         var2 = -1;
      } else if (var0 > var1) {
         var2 = 1;
      } else {
         var2 = 0;
      }

      return var2;
   }

   public static int compare(long var0, long var2) {
      long var6;
      int var4 = (var6 = var0 - var2) == 0L ? 0 : (var6 < 0L ? -1 : 1);
      byte var5;
      if (var4 < 0) {
         var5 = -1;
      } else if (var4 > 0) {
         var5 = 1;
      } else {
         var5 = 0;
      }

      return var5;
   }

   public static int findNextPositivePowerOfTwo(int var0) {
      return 1 << 32 - Integer.numberOfLeadingZeros(var0 - 1);
   }

   public static boolean isOutOfBounds(int var0, int var1, int var2) {
      int var3 = var0 + var1;
      boolean var4;
      if ((var0 | var1 | var3 | var2 - var3) < 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   public static int safeFindNextPositivePowerOfTwo(int var0) {
      int var1 = 1073741824;
      if (var0 <= 0) {
         var0 = 1;
      } else if (var0 >= 1073741824) {
         var0 = var1;
      } else {
         var0 = findNextPositivePowerOfTwo(var0);
      }

      return var0;
   }
}
