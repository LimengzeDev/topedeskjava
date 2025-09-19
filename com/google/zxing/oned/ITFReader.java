package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.Map;

public final class ITFReader extends OneDReader {
   private static final int[] DEFAULT_ALLOWED_LENGTHS = new int[]{6, 8, 10, 12, 14};
   private static final int[][] END_PATTERN_REVERSED = new int[][]{{1, 1, 2}, {1, 1, 3}};
   private static final float MAX_AVG_VARIANCE = 0.38F;
   private static final float MAX_INDIVIDUAL_VARIANCE = 0.5F;
   private static final int N = 1;
   private static final int[][] PATTERNS;
   private static final int[] START_PATTERN = new int[]{1, 1, 1, 1};
   private static final int W = 3;
   private static final int w = 2;
   private int narrowLineWidth = -1;

   static {
      int[] var0 = new int[]{1, 1, 2, 2, 1};
      int[] var2 = new int[]{2, 2, 1, 1, 1};
      int[] var1 = new int[]{1, 1, 2, 1, 2};
      PATTERNS = new int[][]{var0, {2, 1, 1, 1, 2}, {1, 2, 1, 1, 2}, var2, var1, {2, 1, 2, 1, 1}, {1, 2, 2, 1, 1}, {1, 1, 1, 2, 2}, {2, 1, 1, 2, 1}, {1, 2, 1, 2, 1}, {1, 1, 3, 3, 1}, {3, 1, 1, 1, 3}, {1, 3, 1, 1, 3}, {3, 3, 1, 1, 1}, {1, 1, 3, 1, 3}, {3, 1, 3, 1, 1}, {1, 3, 3, 1, 1}, {1, 1, 1, 3, 3}, {3, 1, 1, 3, 1}, {1, 3, 1, 3, 1}};
   }

   private static int decodeDigit(int[] var0) throws NotFoundException {
      int var6 = PATTERNS.length;
      float var2 = 0.38F;
      int var4 = 0;

      float var1;
      int var5;
      for(var5 = -1; var4 < var6; var2 = var1) {
         float var3 = patternMatchVariance(var0, PATTERNS[var4], 0.5F);
         if (var3 < var2) {
            var5 = var4;
            var1 = var3;
         } else {
            var1 = var2;
            if (var3 == var2) {
               var5 = -1;
               var1 = var2;
            }
         }

         ++var4;
      }

      if (var5 >= 0) {
         return var5 % 10;
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }

   private int[] decodeEnd(BitArray param1) throws NotFoundException {
      // $FF: Couldn't be decompiled
   }

   private static void decodeMiddle(BitArray var0, int var1, int var2, StringBuilder var3) throws NotFoundException {
      int[] var8 = new int[10];
      int[] var9 = new int[5];
      int[] var7 = new int[5];

      while(var1 < var2) {
         recordPattern(var0, var1, var8);
         byte var6 = 0;

         int var4;
         int var5;
         for(var4 = 0; var4 < 5; ++var4) {
            var5 = var4 * 2;
            var9[var4] = var8[var5];
            var7[var4] = var8[var5 + 1];
         }

         var3.append((char)(decodeDigit(var9) + 48));
         var3.append((char)(decodeDigit(var7) + 48));
         var5 = var1;
         var4 = var6;

         while(true) {
            var1 = var5;
            if (var4 >= 10) {
               break;
            }

            var5 += var8[var4];
            ++var4;
         }
      }

   }

   private int[] decodeStart(BitArray var1) throws NotFoundException {
      int[] var2 = findGuardPattern(var1, skipWhiteSpace(var1), START_PATTERN);
      this.narrowLineWidth = (var2[1] - var2[0]) / 4;
      this.validateQuietZone(var1, var2[0]);
      return var2;
   }

   private static int[] findGuardPattern(BitArray var0, int var1, int[] var2) throws NotFoundException {
      int var6 = var2.length;
      int[] var9 = new int[var6];
      int var7 = var0.getSize();
      boolean var8 = false;
      int var3 = 0;
      int var4 = var1;

      for(var1 = var1; var4 < var7; ++var4) {
         if (var0.get(var4) != var8) {
            int var10002 = var9[var3]++;
         } else {
            if (var3 == var6 - 1) {
               if (patternMatchVariance(var9, var2, 0.5F) < 0.38F) {
                  return new int[]{var1, var4};
               }

               var1 += var9[0] + var9[1];
               int var5 = var3 - 1;
               System.arraycopy(var9, 2, var9, 0, var5);
               var9[var5] = 0;
               var9[var3] = 0;
               --var3;
            } else {
               ++var3;
            }

            var9[var3] = 1;
            var8 ^= true;
         }
      }

      throw NotFoundException.getNotFoundInstance();
   }

   private static int skipWhiteSpace(BitArray var0) throws NotFoundException {
      int var2 = var0.getSize();
      int var1 = var0.getNextSet(0);
      if (var1 != var2) {
         return var1;
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }

   private void validateQuietZone(BitArray var1, int var2) throws NotFoundException {
      int var3 = this.narrowLineWidth * 10;
      if (var3 >= var2) {
         var3 = var2;
      }

      --var2;

      while(var3 > 0 && var2 >= 0 && !var1.get(var2)) {
         --var3;
         --var2;
      }

      if (var3 != 0) {
         throw NotFoundException.getNotFoundInstance();
      }
   }

   public Result decodeRow(int var1, BitArray var2, Map<DecodeHintType, ?> var3) throws FormatException, NotFoundException {
      int[] var14 = this.decodeStart(var2);
      int[] var13 = this.decodeEnd(var2);
      StringBuilder var12 = new StringBuilder(20);
      decodeMiddle(var2, var14[1], var13[0], var12);
      String var21 = var12.toString();
      int[] var15;
      if (var3 != null) {
         var15 = (int[])var3.get(DecodeHintType.ALLOWED_LENGTHS);
      } else {
         var15 = null;
      }

      int[] var16 = var15;
      if (var15 == null) {
         var16 = DEFAULT_ALLOWED_LENGTHS;
      }

      int var10 = var21.length();
      int var11 = var16.length;
      int var8 = 0;
      int var7 = 0;

      boolean var19;
      while(true) {
         if (var8 >= var11) {
            var19 = false;
            break;
         }

         int var9 = var16[var8];
         if (var10 == var9) {
            var19 = true;
            break;
         }

         int var6 = var7;
         if (var9 > var7) {
            var6 = var9;
         }

         ++var8;
         var7 = var6;
      }

      boolean var20 = var19;
      if (!var19) {
         var20 = var19;
         if (var10 > var7) {
            var20 = true;
         }
      }

      if (var20) {
         float var4 = (float)var14[1];
         float var5 = (float)var1;
         ResultPoint var17 = new ResultPoint(var4, var5);
         ResultPoint var22 = new ResultPoint((float)var13[0], var5);
         BarcodeFormat var18 = BarcodeFormat.ITF;
         return new Result(var21, (byte[])null, new ResultPoint[]{var17, var22}, var18);
      } else {
         throw FormatException.getFormatInstance();
      }
   }
}
