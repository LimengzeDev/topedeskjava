package com.google.zxing.pdf417.decoder;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

final class BoundingBox {
   private final ResultPoint bottomLeft;
   private final ResultPoint bottomRight;
   private final BitMatrix image;
   private final int maxX;
   private final int maxY;
   private final int minX;
   private final int minY;
   private final ResultPoint topLeft;
   private final ResultPoint topRight;

   BoundingBox(BitMatrix var1, ResultPoint var2, ResultPoint var3, ResultPoint var4, ResultPoint var5) throws NotFoundException {
      boolean var7 = false;
      boolean var6;
      if (var2 != null && var3 != null) {
         var6 = false;
      } else {
         var6 = true;
      }

      if (var4 == null || var5 == null) {
         var7 = true;
      }

      if (var6 && var7) {
         throw NotFoundException.getNotFoundInstance();
      } else {
         ResultPoint var8;
         ResultPoint var9;
         if (var6) {
            var8 = new ResultPoint(0.0F, var4.getY());
            var9 = new ResultPoint(0.0F, var5.getY());
         } else {
            var8 = var2;
            var9 = var3;
            if (var7) {
               var4 = new ResultPoint((float)(var1.getWidth() - 1), var2.getY());
               var5 = new ResultPoint((float)(var1.getWidth() - 1), var3.getY());
               var9 = var3;
               var8 = var2;
            }
         }

         this.image = var1;
         this.topLeft = var8;
         this.bottomLeft = var9;
         this.topRight = var4;
         this.bottomRight = var5;
         this.minX = (int)Math.min(var8.getX(), var9.getX());
         this.maxX = (int)Math.max(var4.getX(), var5.getX());
         this.minY = (int)Math.min(var8.getY(), var4.getY());
         this.maxY = (int)Math.max(var9.getY(), var5.getY());
      }
   }

   BoundingBox(BoundingBox var1) {
      this.image = var1.image;
      this.topLeft = var1.getTopLeft();
      this.bottomLeft = var1.getBottomLeft();
      this.topRight = var1.getTopRight();
      this.bottomRight = var1.getBottomRight();
      this.minX = var1.getMinX();
      this.maxX = var1.getMaxX();
      this.minY = var1.getMinY();
      this.maxY = var1.getMaxY();
   }

   static BoundingBox merge(BoundingBox var0, BoundingBox var1) throws NotFoundException {
      if (var0 == null) {
         return var1;
      } else {
         return var1 == null ? var0 : new BoundingBox(var0.image, var0.topLeft, var0.bottomLeft, var1.topRight, var1.bottomRight);
      }
   }

   BoundingBox addMissingRows(int var1, int var2, boolean var3) throws NotFoundException {
      ResultPoint var5;
      ResultPoint var6;
      ResultPoint var7;
      ResultPoint var8;
      ResultPoint var9;
      label43: {
         var5 = this.topLeft;
         var6 = this.bottomLeft;
         var7 = this.topRight;
         var9 = this.bottomRight;
         if (var1 > 0) {
            if (var3) {
               var8 = var5;
            } else {
               var8 = var7;
            }

            int var4 = (int)var8.getY() - var1;
            var1 = var4;
            if (var4 < 0) {
               var1 = 0;
            }

            var8 = new ResultPoint(var8.getX(), (float)var1);
            if (!var3) {
               var7 = var8;
               var8 = var5;
               break label43;
            }

            var5 = var8;
         }

         var8 = var5;
      }

      if (var2 > 0) {
         if (var3) {
            var5 = this.bottomLeft;
         } else {
            var5 = this.bottomRight;
         }

         var2 += (int)var5.getY();
         var1 = var2;
         if (var2 >= this.image.getHeight()) {
            var1 = this.image.getHeight() - 1;
         }

         var5 = new ResultPoint(var5.getX(), (float)var1);
         if (!var3) {
            var9 = var6;
            var6 = var5;
            return new BoundingBox(this.image, var8, var9, var7, var6);
         }
      } else {
         var5 = var6;
      }

      var6 = var9;
      var9 = var5;
      return new BoundingBox(this.image, var8, var9, var7, var6);
   }

   ResultPoint getBottomLeft() {
      return this.bottomLeft;
   }

   ResultPoint getBottomRight() {
      return this.bottomRight;
   }

   int getMaxX() {
      return this.maxX;
   }

   int getMaxY() {
      return this.maxY;
   }

   int getMinX() {
      return this.minX;
   }

   int getMinY() {
      return this.minY;
   }

   ResultPoint getTopLeft() {
      return this.topLeft;
   }

   ResultPoint getTopRight() {
      return this.topRight;
   }
}
