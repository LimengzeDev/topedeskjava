package com.google.zxing.oned.rss;

import com.google.zxing.ResultPoint;

public final class FinderPattern {
   private final ResultPoint[] resultPoints;
   private final int[] startEnd;
   private final int value;

   public FinderPattern(int var1, int[] var2, int var3, int var4, int var5) {
      this.value = var1;
      this.startEnd = var2;
      float var7 = (float)var3;
      float var6 = (float)var5;
      this.resultPoints = new ResultPoint[]{new ResultPoint(var7, var6), new ResultPoint((float)var4, var6)};
   }

   public boolean equals(Object var1) {
      if (!(var1 instanceof FinderPattern)) {
         return false;
      } else {
         FinderPattern var2 = (FinderPattern)var1;
         return this.value == var2.value;
      }
   }

   public ResultPoint[] getResultPoints() {
      return this.resultPoints;
   }

   public int[] getStartEnd() {
      return this.startEnd;
   }

   public int getValue() {
      return this.value;
   }

   public int hashCode() {
      return this.value;
   }
}
