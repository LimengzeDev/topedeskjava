package com.google.zxing.aztec.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.aztec.AztecDetectorResult;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.GridSampler;
import com.google.zxing.common.detector.MathUtils;
import com.google.zxing.common.detector.WhiteRectangleDetector;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonDecoder;
import com.google.zxing.common.reedsolomon.ReedSolomonException;

public final class Detector {
   private static final int[] EXPECTED_CORNER_BITS = new int[]{3808, 476, 2107, 1799};
   private boolean compact;
   private final BitMatrix image;
   private int nbCenterLayers;
   private int nbDataBlocks;
   private int nbLayers;
   private int shift;

   public Detector(BitMatrix var1) {
      this.image = var1;
   }

   private static float distance(ResultPoint var0, ResultPoint var1) {
      return MathUtils.distance(var0.getX(), var0.getY(), var1.getX(), var1.getY());
   }

   private static float distance(Point var0, Point var1) {
      return MathUtils.distance(var0.getX(), var0.getY(), var1.getX(), var1.getY());
   }

   private static ResultPoint[] expandSquare(ResultPoint[] var0, int var1, int var2) {
      float var3 = (float)var2 / ((float)var1 * 2.0F);
      float var8 = var0[0].getX();
      float var9 = var0[2].getX();
      float var6 = var0[0].getY();
      float var7 = var0[2].getY();
      float var4 = (var0[0].getX() + var0[2].getX()) / 2.0F;
      float var5 = (var0[0].getY() + var0[2].getY()) / 2.0F;
      var8 = (var8 - var9) * var3;
      var6 = (var6 - var7) * var3;
      ResultPoint var10 = new ResultPoint(var4 + var8, var5 + var6);
      ResultPoint var11 = new ResultPoint(var4 - var8, var5 - var6);
      var8 = var0[1].getX();
      var9 = var0[3].getX();
      var7 = var0[1].getY();
      var6 = var0[3].getY();
      var4 = (var0[1].getX() + var0[3].getX()) / 2.0F;
      var5 = (var0[1].getY() + var0[3].getY()) / 2.0F;
      var8 = (var8 - var9) * var3;
      var3 *= var7 - var6;
      return new ResultPoint[]{var10, new ResultPoint(var4 + var8, var5 + var3), var11, new ResultPoint(var4 - var8, var5 - var3)};
   }

   private void extractParameters(ResultPoint[] var1) throws NotFoundException {
      int var2 = 0;
      if (this.isValid(var1[0]) && this.isValid(var1[1]) && this.isValid(var1[2]) && this.isValid(var1[3])) {
         int var3 = this.nbCenterLayers * 2;
         int[] var8 = new int[]{this.sampleLine(var1[0], var1[1], var3), this.sampleLine(var1[1], var1[2], var3), this.sampleLine(var1[2], var1[3], var3), this.sampleLine(var1[3], var1[0], var3)};
         this.shift = getRotation(var8, var3);

         long var4;
         for(var4 = 0L; var2 < 4; ++var2) {
            var3 = var8[(this.shift + var2) % 4];
            long var6;
            if (this.compact) {
               var4 <<= 7;
               var6 = (long)(var3 >> 1 & 127);
            } else {
               var4 <<= 10;
               var6 = (long)((var3 >> 2 & 992) + (var3 >> 1 & 31));
            }

            var4 += var6;
         }

         var2 = getCorrectedParameterData(var4, this.compact);
         if (this.compact) {
            this.nbLayers = (var2 >> 6) + 1;
            this.nbDataBlocks = (var2 & 63) + 1;
         } else {
            this.nbLayers = (var2 >> 11) + 1;
            this.nbDataBlocks = (var2 & 2047) + 1;
         }
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }

   private ResultPoint[] getBullsEyeCorners(Point var1) throws NotFoundException {
      this.nbCenterLayers = 1;
      Point var6 = var1;
      Point var7 = var1;
      Point var8 = var1;

      boolean var5;
      Point var9;
      for(var5 = true; this.nbCenterLayers < 9; var7 = var9) {
         Point var11 = this.getFirstDifferent(var1, var5, 1, -1);
         Point var10 = this.getFirstDifferent(var6, var5, 1, 1);
         var9 = this.getFirstDifferent(var7, var5, -1, 1);
         Point var12 = this.getFirstDifferent(var8, var5, -1, -1);
         if (this.nbCenterLayers > 2) {
            double var2 = (double)(distance(var12, var11) * (float)this.nbCenterLayers / (distance(var8, var1) * (float)(this.nbCenterLayers + 2)));
            if (var2 < 0.75 || var2 > 1.25 || !this.isWhiteOrBlackRectangle(var11, var10, var9, var12)) {
               break;
            }
         }

         var5 ^= true;
         ++this.nbCenterLayers;
         var8 = var12;
         var1 = var11;
         var6 = var10;
      }

      int var4 = this.nbCenterLayers;
      if (var4 != 5 && var4 != 7) {
         throw NotFoundException.getNotFoundInstance();
      } else {
         if (var4 == 5) {
            var5 = true;
         } else {
            var5 = false;
         }

         this.compact = var5;
         ResultPoint var13 = new ResultPoint((float)var1.getX() + 0.5F, (float)var1.getY() - 0.5F);
         ResultPoint var14 = new ResultPoint((float)var6.getX() + 0.5F, (float)var6.getY() + 0.5F);
         ResultPoint var15 = new ResultPoint((float)var7.getX() - 0.5F, (float)var7.getY() + 0.5F);
         ResultPoint var16 = new ResultPoint((float)var8.getX() - 0.5F, (float)var8.getY() - 0.5F);
         var4 = this.nbCenterLayers;
         return expandSquare(new ResultPoint[]{var13, var14, var15, var16}, var4 * 2 - 3, var4 * 2);
      }
   }

   private int getColor(Point var1, Point var2) {
      float var5 = distance(var1, var2);
      float var6 = (float)(var2.getX() - var1.getX()) / var5;
      float var7 = (float)(var2.getY() - var1.getY()) / var5;
      float var4 = (float)var1.getX();
      float var3 = (float)var1.getY();
      boolean var13 = this.image.get(var1.getX(), var1.getY());
      int var11 = (int)Math.ceil((double)var5);
      boolean var12 = false;
      int var9 = 0;

      int var8;
      int var10;
      for(var8 = 0; var9 < var11; var8 = var10) {
         var4 += var6;
         var3 += var7;
         var10 = var8;
         if (this.image.get(MathUtils.round(var4), MathUtils.round(var3)) != var13) {
            var10 = var8 + 1;
         }

         ++var9;
      }

      var3 = (float)var8 / var5;
      if (var3 > 0.1F && var3 < 0.9F) {
         return 0;
      } else {
         if (var3 <= 0.1F) {
            var12 = true;
         }

         if (var12 == var13) {
            return 1;
         } else {
            return -1;
         }
      }
   }

   private static int getCorrectedParameterData(long var0, boolean var2) throws NotFoundException {
      byte var3;
      int var4;
      if (var2) {
         var4 = 7;
         var3 = 2;
      } else {
         var4 = 10;
         var3 = 4;
      }

      int[] var6 = new int[var4];

      int var5;
      for(var5 = var4 - 1; var5 >= 0; --var5) {
         var6[var5] = (int)var0 & 15;
         var0 >>= 4;
      }

      try {
         ReedSolomonDecoder var7 = new ReedSolomonDecoder(GenericGF.AZTEC_PARAM);
         var7.decode(var6, var4 - var3);
      } catch (ReedSolomonException var8) {
         throw NotFoundException.getNotFoundInstance();
      }

      var5 = 0;

      for(var4 = 0; var5 < var3; ++var5) {
         var4 = (var4 << 4) + var6[var5];
      }

      return var4;
   }

   private int getDimension() {
      if (this.compact) {
         return this.nbLayers * 4 + 11;
      } else {
         int var1 = this.nbLayers;
         return var1 <= 4 ? var1 * 4 + 15 : var1 * 4 + ((var1 - 4) / 8 + 1) * 2 + 15;
      }
   }

   private Point getFirstDifferent(Point var1, boolean var2, int var3, int var4) {
      int var5 = var1.getX() + var3;
      int var6 = var1.getY();

      while(true) {
         var6 += var4;
         if (!this.isValid(var5, var6) || this.image.get(var5, var6) != var2) {
            var5 -= var3;

            for(var6 -= var4; this.isValid(var5, var6) && this.image.get(var5, var6) == var2; var5 += var3) {
            }

            var5 -= var3;

            for(var3 = var6; this.isValid(var5, var3) && this.image.get(var5, var3) == var2; var3 += var4) {
            }

            return new Point(var5, var3 - var4);
         }

         var5 += var3;
      }
   }

   private Point getMatrixCenter() {
      int var1;
      int var2;
      int var3;
      int var4;
      ResultPoint var5;
      ResultPoint var6;
      ResultPoint var7;
      ResultPoint var8;
      WhiteRectangleDetector var12;
      label22: {
         ResultPoint[] var13;
         try {
            var12 = new WhiteRectangleDetector(this.image);
            var13 = var12.detect();
         } catch (NotFoundException var11) {
            var4 = this.image.getWidth() / 2;
            var2 = this.image.getHeight() / 2;
            var3 = var4 + 7;
            var1 = var2 - 7;
            var5 = this.getFirstDifferent(new Point(var3, var1), false, 1, -1).toResultPoint();
            var2 += 7;
            var6 = this.getFirstDifferent(new Point(var3, var2), false, 1, 1).toResultPoint();
            var3 = var4 - 7;
            var7 = this.getFirstDifferent(new Point(var3, var2), false, -1, 1).toResultPoint();
            ResultPoint var9 = this.getFirstDifferent(new Point(var3, var1), false, -1, -1).toResultPoint();
            var8 = var5;
            var5 = var9;
            break label22;
         }

         var8 = var13[0];
         var6 = var13[1];
         var7 = var13[2];
         var5 = var13[3];
      }

      var2 = MathUtils.round((var8.getX() + var5.getX() + var6.getX() + var7.getX()) / 4.0F);
      var4 = MathUtils.round((var8.getY() + var5.getY() + var6.getY() + var7.getY()) / 4.0F);

      ResultPoint[] var14;
      try {
         var12 = new WhiteRectangleDetector(this.image, 15, var2, var4);
         var14 = var12.detect();
      } catch (NotFoundException var10) {
         var3 = var2 + 7;
         var1 = var4 - 7;
         var8 = this.getFirstDifferent(new Point(var3, var1), false, 1, -1).toResultPoint();
         var4 += 7;
         var6 = this.getFirstDifferent(new Point(var3, var4), false, 1, 1).toResultPoint();
         var2 -= 7;
         var5 = this.getFirstDifferent(new Point(var2, var4), false, -1, 1).toResultPoint();
         var7 = this.getFirstDifferent(new Point(var2, var1), false, -1, -1).toResultPoint();
         return new Point(MathUtils.round((var8.getX() + var7.getX() + var6.getX() + var5.getX()) / 4.0F), MathUtils.round((var8.getY() + var7.getY() + var6.getY() + var5.getY()) / 4.0F));
      }

      var8 = var14[0];
      var6 = var14[1];
      var5 = var14[2];
      var7 = var14[3];
      return new Point(MathUtils.round((var8.getX() + var7.getX() + var6.getX() + var5.getX()) / 4.0F), MathUtils.round((var8.getY() + var7.getY() + var6.getY() + var5.getY()) / 4.0F));
   }

   private ResultPoint[] getMatrixCornerPoints(ResultPoint[] var1) {
      return expandSquare(var1, this.nbCenterLayers * 2, this.getDimension());
   }

   private static int getRotation(int[] var0, int var1) throws NotFoundException {
      int var5 = var0.length;
      byte var4 = 0;
      int var3 = 0;

      int var2;
      for(var2 = 0; var3 < var5; ++var3) {
         int var6 = var0[var3];
         var2 = (var2 << 3) + (var6 >> var1 - 2 << 1) + (var6 & 1);
      }

      for(var1 = var4; var1 < 4; ++var1) {
         if (Integer.bitCount(EXPECTED_CORNER_BITS[var1] ^ ((var2 & 1) << 11) + (var2 >> 1)) <= 2) {
            return var1;
         }
      }

      throw NotFoundException.getNotFoundInstance();
   }

   private boolean isValid(int var1, int var2) {
      return var1 >= 0 && var1 < this.image.getWidth() && var2 > 0 && var2 < this.image.getHeight();
   }

   private boolean isValid(ResultPoint var1) {
      return this.isValid(MathUtils.round(var1.getX()), MathUtils.round(var1.getY()));
   }

   private boolean isWhiteOrBlackRectangle(Point var1, Point var2, Point var3, Point var4) {
      var1 = new Point(var1.getX() - 3, var1.getY() + 3);
      var2 = new Point(var2.getX() - 3, var2.getY() - 3);
      var3 = new Point(var3.getX() + 3, var3.getY() - 3);
      var4 = new Point(var4.getX() + 3, var4.getY() + 3);
      int var5 = this.getColor(var4, var1);
      if (var5 == 0) {
         return false;
      } else if (this.getColor(var1, var2) != var5) {
         return false;
      } else if (this.getColor(var2, var3) != var5) {
         return false;
      } else {
         return this.getColor(var3, var4) == var5;
      }
   }

   private BitMatrix sampleGrid(BitMatrix var1, ResultPoint var2, ResultPoint var3, ResultPoint var4, ResultPoint var5) throws NotFoundException {
      GridSampler var10 = GridSampler.getInstance();
      int var9 = this.getDimension();
      float var7 = (float)var9 / 2.0F;
      int var8 = this.nbCenterLayers;
      float var6 = var7 - (float)var8;
      var7 += (float)var8;
      return var10.sampleGrid(var1, var9, var9, var6, var6, var7, var6, var7, var7, var6, var7, var2.getX(), var2.getY(), var3.getX(), var3.getY(), var4.getX(), var4.getY(), var5.getX(), var5.getY());
   }

   private int sampleLine(ResultPoint var1, ResultPoint var2, int var3) {
      float var7 = distance(var1, var2);
      float var8 = var7 / (float)var3;
      float var4 = var1.getX();
      float var5 = var1.getY();
      float var6 = (var2.getX() - var1.getX()) * var8 / var7;
      var7 = var8 * (var2.getY() - var1.getY()) / var7;
      int var9 = 0;

      int var10;
      int var11;
      for(var11 = 0; var9 < var3; var11 = var10) {
         BitMatrix var12 = this.image;
         var8 = (float)var9;
         var10 = var11;
         if (var12.get(MathUtils.round(var8 * var6 + var4), MathUtils.round(var8 * var7 + var5))) {
            var10 = var11 | 1 << var3 - var9 - 1;
         }

         ++var9;
      }

      return var11;
   }

   public AztecDetectorResult detect() throws NotFoundException {
      return this.detect(false);
   }

   public AztecDetectorResult detect(boolean var1) throws NotFoundException {
      ResultPoint[] var3 = this.getBullsEyeCorners(this.getMatrixCenter());
      if (var1) {
         ResultPoint var4 = var3[0];
         var3[0] = var3[2];
         var3[2] = var4;
      }

      this.extractParameters(var3);
      BitMatrix var5 = this.image;
      int var2 = this.shift;
      return new AztecDetectorResult(this.sampleGrid(var5, var3[var2 % 4], var3[(var2 + 1) % 4], var3[(var2 + 2) % 4], var3[(var2 + 3) % 4]), this.getMatrixCornerPoints(var3), this.compact, this.nbDataBlocks, this.nbLayers);
   }

   static final class Point {
      private final int x;
      private final int y;

      Point(int var1, int var2) {
         this.x = var1;
         this.y = var2;
      }

      int getX() {
         return this.x;
      }

      int getY() {
         return this.y;
      }

      ResultPoint toResultPoint() {
         return new ResultPoint((float)this.getX(), (float)this.getY());
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("<");
         var1.append(this.x);
         var1.append(' ');
         var1.append(this.y);
         var1.append('>');
         return var1.toString();
      }
   }
}
