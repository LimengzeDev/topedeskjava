package com.google.zxing.datamatrix.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DetectorResult;
import com.google.zxing.common.GridSampler;
import com.google.zxing.common.detector.WhiteRectangleDetector;

public final class Detector {
   private final BitMatrix image;
   private final WhiteRectangleDetector rectangleDetector;

   public Detector(BitMatrix var1) throws NotFoundException {
      this.image = var1;
      this.rectangleDetector = new WhiteRectangleDetector(var1);
   }

   private ResultPoint correctTopRight(ResultPoint[] var1) {
      ResultPoint var10 = var1[0];
      ResultPoint var8 = var1[1];
      ResultPoint var11 = var1[2];
      ResultPoint var12 = var1[3];
      int var6 = this.transitionsBetween(var10, var12);
      ResultPoint var9 = shiftPoint(var10, var8, this.transitionsBetween(var8, var12) + 1 << 2);
      ResultPoint var13 = shiftPoint(var11, var8, var6 + 1 << 2);
      int var7 = this.transitionsBetween(var9, var12);
      var6 = this.transitionsBetween(var13, var12);
      float var5 = var12.getX();
      float var3 = var11.getX();
      float var2 = var8.getX();
      float var4 = (float)(var7 + 1);
      var11 = new ResultPoint(var5 + (var3 - var2) / var4, var12.getY() + (var11.getY() - var8.getY()) / var4);
      var5 = var12.getX();
      var3 = var10.getX();
      var2 = var8.getX();
      var4 = (float)(var6 + 1);
      var8 = new ResultPoint(var5 + (var3 - var2) / var4, var12.getY() + (var10.getY() - var8.getY()) / var4);
      if (!this.isValid(var11)) {
         return this.isValid(var8) ? var8 : null;
      } else if (!this.isValid(var8)) {
         return var11;
      } else {
         return this.transitionsBetween(var9, var11) + this.transitionsBetween(var13, var11) > this.transitionsBetween(var9, var8) + this.transitionsBetween(var13, var8) ? var11 : var8;
      }
   }

   private ResultPoint[] detectSolid1(ResultPoint[] var1) {
      ResultPoint var7 = var1[0];
      ResultPoint var9 = var1[1];
      ResultPoint var8 = var1[3];
      ResultPoint var10 = var1[2];
      int var4 = this.transitionsBetween(var7, var9);
      int var5 = this.transitionsBetween(var9, var8);
      int var3 = this.transitionsBetween(var8, var10);
      int var6 = this.transitionsBetween(var10, var7);
      var1 = new ResultPoint[]{var10, var7, var9, var8};
      int var2 = var4;
      if (var4 > var5) {
         var1[0] = var7;
         var1[1] = var9;
         var1[2] = var8;
         var1[3] = var10;
         var2 = var5;
      }

      if (var2 > var3) {
         var1[0] = var9;
         var1[1] = var8;
         var1[2] = var10;
         var1[3] = var7;
         var2 = var3;
      }

      if (var2 > var6) {
         var1[0] = var8;
         var1[1] = var10;
         var1[2] = var7;
         var1[3] = var9;
      }

      return var1;
   }

   private ResultPoint[] detectSolid2(ResultPoint[] var1) {
      ResultPoint var3 = var1[0];
      ResultPoint var7 = var1[1];
      ResultPoint var6 = var1[2];
      ResultPoint var4 = var1[3];
      int var2 = this.transitionsBetween(var3, var4) + 1 << 2;
      ResultPoint var5 = shiftPoint(var7, var6, var2);
      ResultPoint var8 = shiftPoint(var6, var7, var2);
      if (this.transitionsBetween(var5, var3) < this.transitionsBetween(var8, var4)) {
         var1[0] = var3;
         var1[1] = var7;
         var1[2] = var6;
         var1[3] = var4;
      } else {
         var1[0] = var7;
         var1[1] = var6;
         var1[2] = var4;
         var1[3] = var3;
      }

      return var1;
   }

   private boolean isValid(ResultPoint var1) {
      return var1.getX() >= 0.0F && var1.getX() < (float)this.image.getWidth() && var1.getY() > 0.0F && var1.getY() < (float)this.image.getHeight();
   }

   private static ResultPoint moveAway(ResultPoint var0, float var1, float var2) {
      float var4 = var0.getX();
      float var3 = var0.getY();
      if (var4 < var1) {
         var1 = var4 - 1.0F;
      } else {
         var1 = var4 + 1.0F;
      }

      if (var3 < var2) {
         var2 = var3 - 1.0F;
      } else {
         var2 = var3 + 1.0F;
      }

      return new ResultPoint(var1, var2);
   }

   private static BitMatrix sampleGrid(BitMatrix var0, ResultPoint var1, ResultPoint var2, ResultPoint var3, ResultPoint var4, int var5, int var6) throws NotFoundException {
      GridSampler var9 = GridSampler.getInstance();
      float var8 = (float)var5 - 0.5F;
      float var7 = (float)var6 - 0.5F;
      return var9.sampleGrid(var0, var5, var6, 0.5F, 0.5F, var8, 0.5F, var8, var7, 0.5F, var7, var1.getX(), var1.getY(), var4.getX(), var4.getY(), var3.getX(), var3.getY(), var2.getX(), var2.getY());
   }

   private static ResultPoint shiftPoint(ResultPoint var0, ResultPoint var1, int var2) {
      float var5 = var1.getX();
      float var4 = var0.getX();
      float var3 = (float)(var2 + 1);
      var4 = (var5 - var4) / var3;
      var3 = (var1.getY() - var0.getY()) / var3;
      return new ResultPoint(var0.getX() + var4, var0.getY() + var3);
   }

   private ResultPoint[] shiftToModuleCenter(ResultPoint[] var1) {
      ResultPoint var8 = var1[0];
      ResultPoint var9 = var1[1];
      ResultPoint var7 = var1[2];
      ResultPoint var12 = var1[3];
      int var4 = this.transitionsBetween(var8, var12);
      ResultPoint var10 = shiftPoint(var8, var9, this.transitionsBetween(var7, var12) + 1 << 2);
      ResultPoint var11 = shiftPoint(var7, var9, var4 + 1 << 2);
      int var5 = this.transitionsBetween(var10, var12) + 1;
      int var6 = this.transitionsBetween(var11, var12) + 1;
      var4 = var5;
      if ((var5 & 1) == 1) {
         var4 = var5 + 1;
      }

      var5 = var6;
      if ((var6 & 1) == 1) {
         var5 = var6 + 1;
      }

      float var3 = (var8.getX() + var9.getX() + var7.getX() + var12.getX()) / 4.0F;
      float var2 = (var8.getY() + var9.getY() + var7.getY() + var12.getY()) / 4.0F;
      var8 = moveAway(var8, var3, var2);
      var9 = moveAway(var9, var3, var2);
      var7 = moveAway(var7, var3, var2);
      var10 = moveAway(var12, var3, var2);
      var5 <<= 2;
      var12 = shiftPoint(var8, var9, var5);
      var4 <<= 2;
      return new ResultPoint[]{shiftPoint(var12, var10, var4), shiftPoint(shiftPoint(var9, var8, var5), var7, var4), shiftPoint(shiftPoint(var7, var10, var5), var9, var4), shiftPoint(shiftPoint(var10, var7, var5), var8, var4)};
   }

   private int transitionsBetween(ResultPoint var1, ResultPoint var2) {
      int var11 = (int)var1.getX();
      int var7 = (int)var1.getY();
      int var6 = (int)var2.getX();
      int var5 = (int)var2.getY();
      int var4 = Math.abs(var5 - var7);
      int var3 = Math.abs(var6 - var11);
      int var13 = 0;
      byte var12 = 1;
      boolean var8;
      if (var4 > var3) {
         var8 = true;
      } else {
         var8 = false;
      }

      var3 = var11;
      var4 = var7;
      int var10 = var6;
      int var9 = var5;
      if (var8) {
         var4 = var11;
         var3 = var7;
         var9 = var6;
         var10 = var5;
      }

      int var16 = Math.abs(var10 - var3);
      int var15 = Math.abs(var9 - var4);
      var7 = -var16 / 2;
      byte var21;
      if (var4 < var9) {
         var21 = 1;
      } else {
         var21 = -1;
      }

      if (var3 >= var10) {
         var12 = -1;
      }

      BitMatrix var20 = this.image;
      if (var8) {
         var5 = var4;
      } else {
         var5 = var3;
      }

      if (var8) {
         var6 = var3;
      } else {
         var6 = var4;
      }

      boolean var18 = var20.get(var5, var6);
      var5 = var13;

      while(true) {
         var13 = var5;
         if (var3 == var10) {
            break;
         }

         var20 = this.image;
         if (var8) {
            var6 = var4;
         } else {
            var6 = var3;
         }

         if (var8) {
            var13 = var3;
         } else {
            var13 = var4;
         }

         boolean var19 = var20.get(var6, var13);
         var6 = var5;
         boolean var17 = var18;
         if (var19 != var18) {
            var6 = var5 + 1;
            var17 = var19;
         }

         int var14 = var7 + var15;
         var5 = var4;
         var7 = var14;
         if (var14 > 0) {
            var13 = var6;
            if (var4 == var9) {
               break;
            }

            var5 = var4 + var21;
            var7 = var14 - var16;
         }

         var3 += var12;
         var4 = var5;
         var5 = var6;
         var18 = var17;
      }

      return var13;
   }

   public DetectorResult detect() throws NotFoundException {
      ResultPoint[] var4 = this.detectSolid2(this.detectSolid1(this.rectangleDetector.detect()));
      var4[3] = this.correctTopRight(var4);
      if (var4[3] == null) {
         throw NotFoundException.getNotFoundInstance();
      } else {
         ResultPoint[] var7 = this.shiftToModuleCenter(var4);
         ResultPoint var8 = var7[0];
         ResultPoint var5 = var7[1];
         ResultPoint var6 = var7[2];
         ResultPoint var9 = var7[3];
         int var2 = this.transitionsBetween(var8, var9) + 1;
         int var3 = this.transitionsBetween(var6, var9) + 1;
         int var1 = var2;
         if ((var2 & 1) == 1) {
            var1 = var2 + 1;
         }

         var2 = var3;
         if ((var3 & 1) == 1) {
            var2 = var3 + 1;
         }

         if (var1 * 4 < var2 * 7 && var2 * 4 < var1 * 7) {
            var3 = Math.max(var1, var2);
            var2 = var3;
         } else {
            var3 = var1;
         }

         return new DetectorResult(sampleGrid(this.image, var8, var5, var6, var9, var3, var2), new ResultPoint[]{var8, var5, var6, var9});
      }
   }
}
