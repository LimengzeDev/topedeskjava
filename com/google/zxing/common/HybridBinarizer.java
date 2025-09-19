package com.google.zxing.common;

import com.google.zxing.Binarizer;
import com.google.zxing.LuminanceSource;
import com.google.zxing.NotFoundException;

public final class HybridBinarizer extends GlobalHistogramBinarizer {
   private static final int BLOCK_SIZE = 8;
   private static final int BLOCK_SIZE_MASK = 7;
   private static final int BLOCK_SIZE_POWER = 3;
   private static final int MINIMUM_DIMENSION = 40;
   private static final int MIN_DYNAMIC_RANGE = 24;
   private BitMatrix matrix;

   public HybridBinarizer(LuminanceSource var1) {
      super(var1);
   }

   private static int[][] calculateBlackPoints(byte[] var0, int var1, int var2, int var3, int var4) {
      int var17 = var4 - 8;
      int var16 = var3 - 8;
      int[][] var18 = new int[var2][var1];

      for(int var9 = 0; var9 < var2; ++var9) {
         var4 = var9 << 3;
         int var10 = var4;
         if (var4 > var17) {
            var10 = var17;
         }

         for(int var11 = 0; var11 < var1; ++var11) {
            int var5 = var11 << 3;
            var4 = var5;
            if (var5 > var16) {
               var4 = var16;
            }

            var4 += var10 * var3;
            int var12 = 255;
            var5 = 0;
            int var6 = 0;

            int var7;
            int var8;
            for(var7 = 0; var5 < 8; var6 = var8) {
               int var13;
               int var14;
               for(var8 = 0; var8 < 8; var6 = var14) {
                  var13 = var0[var4 + var8] & 255;
                  var14 = var6 + var13;
                  var6 = var12;
                  if (var13 < var12) {
                     var6 = var13;
                  }

                  var12 = var7;
                  if (var13 > var7) {
                     var12 = var13;
                  }

                  ++var8;
                  var7 = var12;
                  var12 = var6;
               }

               var13 = var4;
               var14 = var5;
               var8 = var6;
               if (var7 - var12 > 24) {
                  var13 = var5;
                  int var15 = var4;

                  while(true) {
                     var4 = var13 + 1;
                     var5 = var15 + var3;
                     var13 = var5;
                     var14 = var4;
                     var8 = var6;
                     if (var4 >= 8) {
                        break;
                     }

                     var14 = 0;
                     var8 = var6;

                     while(true) {
                        var15 = var5;
                        var13 = var4;
                        var6 = var8;
                        if (var14 >= 8) {
                           break;
                        }

                        var8 += var0[var5 + var14] & 255;
                        ++var14;
                     }
                  }
               }

               var5 = var14 + 1;
               var4 = var13 + var3;
            }

            var4 = var6 >> 6;
            if (var7 - var12 <= 24) {
               var5 = var12 / 2;
               var4 = var5;
               if (var9 > 0) {
                  var4 = var5;
                  if (var11 > 0) {
                     var6 = var9 - 1;
                     var7 = var18[var6][var11];
                     int[] var19 = var18[var9];
                     var4 = var11 - 1;
                     var6 = (var7 + var19[var4] * 2 + var18[var6][var4]) / 4;
                     var4 = var5;
                     if (var12 < var6) {
                        var4 = var6;
                     }
                  }
               }
            }

            var18[var9][var11] = var4;
         }
      }

      return var18;
   }

   private static void calculateThresholdForBlock(byte[] var0, int var1, int var2, int var3, int var4, int[][] var5, BitMatrix var6) {
      int var12 = var4 - 8;
      int var13 = var3 - 8;

      for(var4 = 0; var4 < var2; ++var4) {
         int var7 = var4 << 3;
         if (var7 > var12) {
            var7 = var12;
         }

         int var14 = cap(var4, var2 - 3);

         for(int var8 = 0; var8 < var1; ++var8) {
            int var9 = var8 << 3;
            if (var9 > var13) {
               var9 = var13;
            }

            int var15 = cap(var8, var1 - 3);
            int var10 = -2;

            int var11;
            for(var11 = 0; var10 <= 2; ++var10) {
               int[] var16 = var5[var14 + var10];
               var11 += var16[var15 - 2] + var16[var15 - 1] + var16[var15] + var16[var15 + 1] + var16[2 + var15];
            }

            thresholdBlock(var0, var9, var7, var11 / 25, var3, var6);
         }
      }

   }

   private static int cap(int var0, int var1) {
      if (var0 < 2) {
         return 2;
      } else {
         return var0 > var1 ? var1 : var0;
      }
   }

   private static void thresholdBlock(byte[] var0, int var1, int var2, int var3, int var4, BitMatrix var5) {
      int var7 = var2 * var4 + var1;

      for(int var6 = 0; var6 < 8; var7 += var4) {
         for(int var8 = 0; var8 < 8; ++var8) {
            if ((var0[var7 + var8] & 255) <= var3) {
               var5.set(var1 + var8, var2 + var6);
            }
         }

         ++var6;
      }

   }

   public Binarizer createBinarizer(LuminanceSource var1) {
      return new HybridBinarizer(var1);
   }

   public BitMatrix getBlackMatrix() throws NotFoundException {
      BitMatrix var6 = this.matrix;
      if (var6 != null) {
         return var6;
      } else {
         LuminanceSource var9 = this.getLuminanceSource();
         int var4 = var9.getWidth();
         int var5 = var9.getHeight();
         if (var4 >= 40 && var5 >= 40) {
            byte[] var8 = var9.getMatrix();
            int var2 = var4 >> 3;
            int var1 = var2;
            if ((var4 & 7) != 0) {
               var1 = var2 + 1;
            }

            int var3 = var5 >> 3;
            var2 = var3;
            if ((var5 & 7) != 0) {
               var2 = var3 + 1;
            }

            int[][] var10 = calculateBlackPoints(var8, var1, var2, var4, var5);
            BitMatrix var7 = new BitMatrix(var4, var5);
            calculateThresholdForBlock(var8, var1, var2, var4, var5, var10, var7);
            this.matrix = var7;
         } else {
            this.matrix = super.getBlackMatrix();
         }

         return this.matrix;
      }
   }
}
