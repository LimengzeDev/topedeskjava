package com.google.zxing.pdf417.decoder;

import com.google.zxing.common.detector.MathUtils;
import com.google.zxing.pdf417.PDF417Common;

final class PDF417CodewordDecoder {
   private static final float[][] RATIOS_TABLE;

   static {
      RATIOS_TABLE = new float[PDF417Common.SYMBOL_TABLE.length][8];

      for(int var1 = 0; var1 < PDF417Common.SYMBOL_TABLE.length; ++var1) {
         int var4 = PDF417Common.SYMBOL_TABLE[var1];
         int var2 = var4 & 1;

         int var5;
         for(int var3 = 0; var3 < 8; var2 = var5) {
            float var0 = 0.0F;

            while(true) {
               var5 = var4 & 1;
               if (var5 != var2) {
                  RATIOS_TABLE[var1][8 - var3 - 1] = var0 / 17.0F;
                  ++var3;
                  break;
               }

               ++var0;
               var4 >>= 1;
            }
         }
      }

   }

   private PDF417CodewordDecoder() {
   }

   private static int getBitValue(int[] var0) {
      long var4 = 0L;

      for(int var1 = 0; var1 < var0.length; ++var1) {
         for(int var2 = 0; var2 < var0[var1]; ++var2) {
            byte var3 = 1;
            if (var1 % 2 != 0) {
               var3 = 0;
            }

            var4 = var4 << 1 | (long)var3;
         }
      }

      return (int)var4;
   }

   private static int getClosestDecodedValue(int[] var0) {
      int var5 = MathUtils.sum(var0);
      float[] var7 = new float[8];
      int var4;
      if (var5 > 1) {
         for(var4 = 0; var4 < 8; ++var4) {
            var7[var4] = (float)var0[var4] / (float)var5;
         }
      }

      float var3 = Float.MAX_VALUE;
      var5 = -1;
      var4 = 0;

      while(true) {
         float[][] var8 = RATIOS_TABLE;
         if (var4 >= var8.length) {
            return var5;
         }

         float var2 = 0.0F;
         float[] var9 = var8[var4];
         int var6 = 0;

         float var1;
         while(true) {
            var1 = var2;
            if (var6 >= 8) {
               break;
            }

            var1 = var9[var6] - var7[var6];
            var2 += var1 * var1;
            var1 = var2;
            if (var2 >= var3) {
               break;
            }

            ++var6;
         }

         var2 = var3;
         if (var1 < var3) {
            var5 = PDF417Common.SYMBOL_TABLE[var4];
            var2 = var1;
         }

         ++var4;
         var3 = var2;
      }
   }

   private static int getDecodedCodewordValue(int[] var0) {
      int var1 = getBitValue(var0);
      return PDF417Common.getCodeword(var1) == -1 ? -1 : var1;
   }

   static int getDecodedValue(int[] var0) {
      int var1 = getDecodedCodewordValue(sampleBitCounts(var0));
      return var1 != -1 ? var1 : getClosestDecodedValue(var0);
   }

   private static int[] sampleBitCounts(int[] var0) {
      float var1 = (float)MathUtils.sum(var0);
      int[] var9 = new int[8];
      int var5 = 0;
      int var8 = 0;

      int var6;
      for(int var4 = 0; var5 < 17; var4 = var6) {
         float var2 = var1 / 34.0F;
         float var3 = (float)var5 * var1 / 17.0F;
         int var7 = var8;
         var6 = var4;
         if ((float)(var0[var4] + var8) <= var2 + var3) {
            var7 = var8 + var0[var4];
            var6 = var4 + 1;
         }

         int var10002 = var9[var6]++;
         ++var5;
         var8 = var7;
      }

      return var9;
   }
}
