package com.google.zxing.pdf417.detector;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class Detector {
   private static final int BARCODE_MIN_HEIGHT = 10;
   private static final int[] INDEXES_START_PATTERN = new int[]{0, 4, 1, 5};
   private static final int[] INDEXES_STOP_PATTERN = new int[]{6, 2, 7, 3};
   private static final float MAX_AVG_VARIANCE = 0.42F;
   private static final float MAX_INDIVIDUAL_VARIANCE = 0.8F;
   private static final int MAX_PATTERN_DRIFT = 5;
   private static final int MAX_PIXEL_DRIFT = 3;
   private static final int ROW_STEP = 5;
   private static final int SKIPPED_ROW_COUNT_MAX = 25;
   private static final int[] START_PATTERN = new int[]{8, 1, 1, 1, 1, 1, 1, 3};
   private static final int[] STOP_PATTERN = new int[]{7, 1, 1, 3, 1, 1, 1, 2, 1};

   private Detector() {
   }

   private static void copyToResult(ResultPoint[] var0, ResultPoint[] var1, int[] var2) {
      for(int var3 = 0; var3 < var2.length; ++var3) {
         var0[var2[var3]] = var1[var3];
      }

   }

   public static PDF417DetectorResult detect(BinaryBitmap var0, Map<DecodeHintType, ?> var1, boolean var2) throws NotFoundException {
      BitMatrix var3 = var0.getBlackMatrix();
      List var4 = detect(var2, var3);
      BitMatrix var6 = var3;
      List var5 = var4;
      if (var4.isEmpty()) {
         var6 = var3.clone();
         var6.rotate180();
         var5 = detect(var2, var6);
      }

      return new PDF417DetectorResult(var6, var5);
   }

   private static List<ResultPoint[]> detect(boolean var0, BitMatrix var1) {
      ArrayList var7 = new ArrayList();
      int var3 = 0;

      label46:
      while(true) {
         int var4 = 0;

         int var6;
         for(boolean var5 = false; var3 < var1.getHeight(); var3 = var6) {
            ResultPoint[] var8 = findVertices(var1, var3, var4);
            if (var8[0] == null && var8[3] == null) {
               if (!var5) {
                  return var7;
               }

               Iterator var9 = var7.iterator();

               while(var9.hasNext()) {
                  var8 = (ResultPoint[])var9.next();
                  var4 = var3;
                  if (var8[1] != null) {
                     var4 = (int)Math.max((float)var3, var8[1].getY());
                  }

                  var3 = var4;
                  if (var8[3] != null) {
                     var3 = Math.max(var4, (int)var8[3].getY());
                  }
               }

               var3 += 5;
               continue label46;
            }

            var7.add(var8);
            if (!var0) {
               return var7;
            }

            float var2;
            if (var8[2] != null) {
               var3 = (int)var8[2].getX();
               var2 = var8[2].getY();
            } else {
               var3 = (int)var8[4].getX();
               var2 = var8[4].getY();
            }

            var6 = (int)var2;
            var4 = var3;
            var5 = true;
         }

         return var7;
      }
   }

   private static int[] findGuardPattern(BitMatrix var0, int var1, int var2, int var3, boolean var4, int[] var5, int[] var6) {
      Arrays.fill(var6, 0, var6.length, 0);

      int var7;
      for(var7 = 0; var0.get(var1, var2) && var1 > 0 && var7 < 3; ++var7) {
         --var1;
      }

      int var10 = var5.length;
      int var9 = 0;
      var7 = var1;
      int var8 = var1;

      for(var1 = var9; var8 < var3; ++var8) {
         if (var0.get(var8, var2) != var4) {
            int var10002 = var6[var1]++;
         } else {
            if (var1 == var10 - 1) {
               if (patternMatchVariance(var6, var5, 0.8F) < 0.42F) {
                  return new int[]{var7, var8};
               }

               var7 += var6[0] + var6[1];
               var9 = var1 - 1;
               System.arraycopy(var6, 2, var6, 0, var9);
               var6[var9] = 0;
               var6[var1] = 0;
               --var1;
            } else {
               ++var1;
            }

            var6[var1] = 1;
            var4 ^= true;
         }
      }

      if (var1 == var10 - 1 && patternMatchVariance(var6, var5, 0.8F) < 0.42F) {
         return new int[]{var7, var8 - 1};
      } else {
         return null;
      }
   }

   private static ResultPoint[] findRowsWithPattern(BitMatrix var0, int var1, int var2, int var3, int var4, int[] var5) {
      ResultPoint[] var13 = new ResultPoint[4];
      int[] var12 = new int[var5.length];

      float var6;
      float var7;
      int[] var10;
      int[] var11;
      boolean var14;
      while(true) {
         if (var3 >= var1) {
            boolean var8 = false;
            var4 = var3;
            var14 = var8;
            break;
         }

         var10 = findGuardPattern(var0, var4, var3, var2, false, var5, var12);
         if (var10 != null) {
            while(var3 > 0) {
               --var3;
               var11 = findGuardPattern(var0, var4, var3, var2, false, var5, var12);
               if (var11 == null) {
                  ++var3;
                  break;
               }

               var10 = var11;
            }

            var7 = (float)var10[0];
            var6 = (float)var3;
            var13[0] = new ResultPoint(var7, var6);
            var13[1] = new ResultPoint((float)var10[1], var6);
            var4 = var3;
            var14 = true;
            break;
         }

         var3 += 5;
      }

      int var9 = var4 + 1;
      int var15 = var9;
      if (var14) {
         var10 = new int[]{(int)var13[0].getX(), (int)var13[1].getX()};
         var15 = var9;

         for(var3 = 0; var15 < var1; ++var15) {
            var9 = var10[0];
            var11 = findGuardPattern(var0, var9, var15, var2, false, var5, var12);
            if (var11 != null && Math.abs(var10[0] - var11[0]) < 5 && Math.abs(var10[1] - var11[1]) < 5) {
               var10 = var11;
               var3 = 0;
            } else {
               if (var3 > 25) {
                  break;
               }

               ++var3;
            }
         }

         var15 -= var3 + 1;
         var7 = (float)var10[0];
         var6 = (float)var15;
         var13[2] = new ResultPoint(var7, var6);
         var13[3] = new ResultPoint((float)var10[1], var6);
      }

      if (var15 - var4 < 10) {
         Arrays.fill(var13, (Object)null);
      }

      return var13;
   }

   private static ResultPoint[] findVertices(BitMatrix var0, int var1, int var2) {
      int var3 = var0.getHeight();
      int var4 = var0.getWidth();
      ResultPoint[] var5 = new ResultPoint[8];
      copyToResult(var5, findRowsWithPattern(var0, var3, var4, var1, var2, START_PATTERN), INDEXES_START_PATTERN);
      if (var5[4] != null) {
         var2 = (int)var5[4].getX();
         var1 = (int)var5[4].getY();
      }

      copyToResult(var5, findRowsWithPattern(var0, var3, var4, var1, var2, STOP_PATTERN), INDEXES_STOP_PATTERN);
      return var5;
   }

   private static float patternMatchVariance(int[] var0, int[] var1, float var2) {
      int var12 = var0.length;
      byte var11 = 0;
      int var9 = 0;
      int var10 = 0;

      int var8;
      for(var8 = 0; var9 < var12; ++var9) {
         var10 += var0[var9];
         var8 += var1[var9];
      }

      if (var10 < var8) {
         return Float.POSITIVE_INFINITY;
      } else {
         float var5 = (float)var10;
         float var6 = var5 / (float)var8;
         float var3 = 0.0F;

         for(var8 = var11; var8 < var12; ++var8) {
            var9 = var0[var8];
            float var4 = (float)var1[var8] * var6;
            float var7 = (float)var9;
            if (var7 > var4) {
               var4 = var7 - var4;
            } else {
               var4 -= var7;
            }

            if (var4 > var2 * var6) {
               return Float.POSITIVE_INFINITY;
            }

            var3 += var4;
         }

         return var3 / var5;
      }
   }
}
