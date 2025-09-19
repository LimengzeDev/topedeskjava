package com.google.zxing.common.detector;

public final class MathUtils {
   private MathUtils() {
   }

   public static float distance(float var0, float var1, float var2, float var3) {
      double var6 = (double)(var0 - var2);
      double var4 = (double)(var1 - var3);
      return (float)Math.sqrt(var6 * var6 + var4 * var4);
   }

   public static float distance(int var0, int var1, int var2, int var3) {
      double var6 = (double)(var0 - var2);
      double var4 = (double)(var1 - var3);
      return (float)Math.sqrt(var6 * var6 + var4 * var4);
   }

   public static int round(float var0) {
      float var1;
      if (var0 < 0.0F) {
         var1 = -0.5F;
      } else {
         var1 = 0.5F;
      }

      return (int)(var0 + var1);
   }

   public static int sum(int[] var0) {
      int var3 = var0.length;
      int var2 = 0;

      int var1;
      for(var1 = 0; var2 < var3; ++var2) {
         var1 += var0[var2];
      }

      return var1;
   }
}
