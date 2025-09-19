package com.google.zxing.qrcode.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

final class AlignmentPatternFinder {
   private final int[] crossCheckStateCount;
   private final int height;
   private final BitMatrix image;
   private final float moduleSize;
   private final List<AlignmentPattern> possibleCenters;
   private final ResultPointCallback resultPointCallback;
   private final int startX;
   private final int startY;
   private final int width;

   AlignmentPatternFinder(BitMatrix var1, int var2, int var3, int var4, int var5, float var6, ResultPointCallback var7) {
      this.image = var1;
      this.possibleCenters = new ArrayList(5);
      this.startX = var2;
      this.startY = var3;
      this.width = var4;
      this.height = var5;
      this.moduleSize = var6;
      this.crossCheckStateCount = new int[3];
      this.resultPointCallback = var7;
   }

   private static float centerFromEnd(int[] var0, int var1) {
      return (float)(var1 - var0[2]) - (float)var0[1] / 2.0F;
   }

   private float crossCheckVertical(int var1, int var2, int var3, int var4) {
      BitMatrix var7 = this.image;
      int var6 = var7.getHeight();
      int[] var8 = this.crossCheckStateCount;
      var8[0] = 0;
      var8[1] = 0;
      var8[2] = 0;

      int var10002;
      int var5;
      for(var5 = var1; var5 >= 0 && var7.get(var2, var5) && var8[1] <= var3; --var5) {
         var10002 = var8[1]++;
      }

      if (var5 >= 0 && var8[1] <= var3) {
         while(var5 >= 0 && !var7.get(var2, var5) && var8[0] <= var3) {
            var10002 = var8[0]++;
            --var5;
         }

         if (var8[0] > var3) {
            return Float.NaN;
         }

         ++var1;

         while(var1 < var6 && var7.get(var2, var1) && var8[1] <= var3) {
            var10002 = var8[1]++;
            ++var1;
         }

         if (var1 != var6 && var8[1] <= var3) {
            while(var1 < var6 && !var7.get(var2, var1) && var8[2] <= var3) {
               var10002 = var8[2]++;
               ++var1;
            }

            if (var8[2] > var3) {
               return Float.NaN;
            }

            if (Math.abs(var8[0] + var8[1] + var8[2] - var4) * 5 >= var4 * 2) {
               return Float.NaN;
            }

            if (this.foundPatternCross(var8)) {
               return centerFromEnd(var8, var1);
            }
         }
      }

      return Float.NaN;
   }

   private boolean foundPatternCross(int[] var1) {
      float var3 = this.moduleSize;
      float var2 = var3 / 2.0F;

      for(int var4 = 0; var4 < 3; ++var4) {
         if (Math.abs(var3 - (float)var1[var4]) >= var2) {
            return false;
         }
      }

      return true;
   }

   private AlignmentPattern handlePossibleCenter(int[] var1, int var2, int var3) {
      int var8 = var1[0];
      int var7 = var1[1];
      int var9 = var1[2];
      float var5 = centerFromEnd(var1, var3);
      float var4 = this.crossCheckVertical(var2, (int)var5, var1[1] * 2, var8 + var7 + var9);
      if (!Float.isNaN(var4)) {
         float var6 = (float)(var1[0] + var1[1] + var1[2]) / 3.0F;
         Iterator var10 = this.possibleCenters.iterator();

         AlignmentPattern var11;
         while(var10.hasNext()) {
            var11 = (AlignmentPattern)var10.next();
            if (var11.aboutEquals(var6, var4, var5)) {
               return var11.combineEstimate(var4, var5, var6);
            }
         }

         var11 = new AlignmentPattern(var5, var4, var6);
         this.possibleCenters.add(var11);
         ResultPointCallback var12 = this.resultPointCallback;
         if (var12 != null) {
            var12.foundPossibleResultPoint(var11);
         }
      }

      return null;
   }

   AlignmentPattern find() throws NotFoundException {
      int var5 = this.startX;
      int var7 = this.height;
      int var6 = this.width + var5;
      int var9 = this.startY;
      int var8 = var7 / 2;
      int[] var11 = new int[3];

      for(int var3 = 0; var3 < var7; ++var3) {
         int var1;
         if ((var3 & 1) == 0) {
            var1 = (var3 + 1) / 2;
         } else {
            var1 = -((var3 + 1) / 2);
         }

         int var10 = var1 + var9 + var8;
         var11[0] = 0;
         var11[1] = 0;
         var11[2] = 0;

         int var2;
         for(var2 = var5; var2 < var6 && !this.image.get(var2, var10); ++var2) {
         }

         var1 = 0;

         AlignmentPattern var12;
         for(int var4 = var2; var4 < var6; ++var4) {
            int var10002;
            if (this.image.get(var4, var10)) {
               if (var1 == 1) {
                  var10002 = var11[1]++;
               } else if (var1 == 2) {
                  if (this.foundPatternCross(var11)) {
                     var12 = this.handlePossibleCenter(var11, var10, var4);
                     if (var12 != null) {
                        return var12;
                     }
                  }

                  var11[0] = var11[2];
                  var11[1] = 1;
                  var11[2] = 0;
                  var1 = 1;
               } else {
                  ++var1;
                  var10002 = var11[var1]++;
               }
            } else {
               var2 = var1;
               if (var1 == 1) {
                  var2 = var1 + 1;
               }

               var10002 = var11[var2]++;
               var1 = var2;
            }
         }

         if (this.foundPatternCross(var11)) {
            var12 = this.handlePossibleCenter(var11, var10, var6);
            if (var12 != null) {
               return var12;
            }
         }
      }

      if (!this.possibleCenters.isEmpty()) {
         return (AlignmentPattern)this.possibleCenters.get(0);
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }
}
