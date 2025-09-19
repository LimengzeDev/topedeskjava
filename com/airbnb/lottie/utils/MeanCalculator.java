package com.airbnb.lottie.utils;

public class MeanCalculator {
   private int n;
   private float sum;

   public void add(float var1) {
      var1 += this.sum;
      this.sum = var1;
      int var2 = this.n + 1;
      this.n = var2;
      if (var2 == Integer.MAX_VALUE) {
         this.sum = var1 / 2.0F;
         this.n = var2 / 2;
      }

   }

   public float getMean() {
      int var1 = this.n;
      return var1 == 0 ? 0.0F : this.sum / (float)var1;
   }
}
