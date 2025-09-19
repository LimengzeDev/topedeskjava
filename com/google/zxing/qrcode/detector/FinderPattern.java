package com.google.zxing.qrcode.detector;

import com.google.zxing.ResultPoint;

public final class FinderPattern extends ResultPoint {
   private final int count;
   private final float estimatedModuleSize;

   FinderPattern(float var1, float var2, float var3) {
      this(var1, var2, var3, 1);
   }

   private FinderPattern(float var1, float var2, float var3, int var4) {
      super(var1, var2);
      this.estimatedModuleSize = var3;
      this.count = var4;
   }

   boolean aboutEquals(float var1, float var2, float var3) {
      if (Math.abs(var2 - this.getY()) <= var1 && Math.abs(var3 - this.getX()) <= var1) {
         var1 = Math.abs(var1 - this.estimatedModuleSize);
         return var1 <= 1.0F || var1 <= this.estimatedModuleSize;
      } else {
         return false;
      }
   }

   FinderPattern combineEstimate(float var1, float var2, float var3) {
      int var8 = this.count;
      int var7 = var8 + 1;
      float var4 = (float)var8;
      float var5 = this.getX();
      float var6 = (float)var7;
      return new FinderPattern((var4 * var5 + var2) / var6, ((float)this.count * this.getY() + var1) / var6, ((float)this.count * this.estimatedModuleSize + var3) / var6, var7);
   }

   int getCount() {
      return this.count;
   }

   public float getEstimatedModuleSize() {
      return this.estimatedModuleSize;
   }
}
