package androidx.constraintlayout.motion.utils;

import java.lang.reflect.Array;

public class MonotonicCurveFit extends CurveFit {
   private static final String TAG = "MonotonicCurveFit";
   private double[] mT;
   private double[][] mTangent;
   private double[][] mY;

   public MonotonicCurveFit(double[] var1, double[][] var2) {
      Class var16 = Double.TYPE;
      super();
      int var14 = var1.length;
      int var13 = var2[0].length;
      int var12 = var14 - 1;
      double[][] var15 = (double[][])Array.newInstance(var16, new int[]{var12, var13});
      double[][] var17 = (double[][])Array.newInstance(var16, new int[]{var14, var13});

      double var3;
      double var5;
      int var9;
      int var10;
      int var11;
      for(var9 = 0; var9 < var13; ++var9) {
         for(var10 = 0; var10 < var12; var10 = var11) {
            var11 = var10 + 1;
            var5 = var1[var11];
            var3 = var1[var10];
            var15[var10][var9] = (var2[var11][var9] - var2[var10][var9]) / (var5 - var3);
            if (var10 == 0) {
               var17[var10][var9] = var15[var10][var9];
            } else {
               var17[var10][var9] = (var15[var10 - 1][var9] + var15[var10][var9]) * 0.5;
            }
         }

         var17[var12][var9] = var15[var14 - 2][var9];
      }

      for(var9 = 0; var9 < var12; ++var9) {
         for(var10 = 0; var10 < var13; ++var10) {
            if (var15[var9][var10] == 0.0) {
               var17[var9][var10] = 0.0;
               var17[var9 + 1][var10] = 0.0;
            } else {
               var3 = var17[var9][var10] / var15[var9][var10];
               var11 = var9 + 1;
               var5 = var17[var11][var10] / var15[var9][var10];
               double var7 = Math.hypot(var3, var5);
               if (var7 > 9.0) {
                  var7 = 3.0 / var7;
                  var17[var9][var10] = var3 * var7 * var15[var9][var10];
                  var17[var11][var10] = var7 * var5 * var15[var9][var10];
               }
            }
         }
      }

      this.mT = var1;
      this.mY = var2;
      this.mTangent = var17;
   }

   private static double diff(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var14 = var2 * var2;
      double var12 = var2 * 6.0;
      double var16 = 3.0 * var0;
      return -6.0 * var14 * var6 + var12 * var6 + 6.0 * var14 * var4 - var12 * var4 + var16 * var10 * var14 + var16 * var8 * var14 - 2.0 * var0 * var10 * var2 - 4.0 * var0 * var8 * var2 + var0 * var8;
   }

   private static double interpolate(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var16 = var2 * var2;
      double var14 = var16 * var2;
      double var12 = 3.0 * var16;
      double var18 = var0 * var10;
      var10 = var0 * var8;
      return -2.0 * var14 * var6 + var12 * var6 + var14 * 2.0 * var4 - var12 * var4 + var4 + var18 * var14 + var14 * var10 - var18 * var16 - var0 * 2.0 * var8 * var16 + var10 * var2;
   }

   public double getPos(double var1, int var3) {
      double[] var13 = this.mT;
      int var11 = var13.length;
      int var10 = 0;
      if (var1 <= var13[0]) {
         return this.mY[0][var3];
      } else {
         int var12 = var11 - 1;
         if (var1 >= var13[var12]) {
            return this.mY[var12][var3];
         } else {
            while(var10 < var12) {
               var13 = this.mT;
               if (var1 == var13[var10]) {
                  return this.mY[var10][var3];
               }

               var11 = var10 + 1;
               if (var1 < var13[var11]) {
                  double var4 = var13[var11] - var13[var10];
                  double var8 = (var1 - var13[var10]) / var4;
                  double[][] var14 = this.mY;
                  double var6 = var14[var10][var3];
                  var1 = var14[var11][var3];
                  var14 = this.mTangent;
                  return interpolate(var4, var8, var6, var1, var14[var10][var3], var14[var11][var3]);
               }

               var10 = var11;
            }

            return 0.0;
         }
      }
   }

   public void getPos(double var1, double[] var3) {
      double[] var17 = this.mT;
      int var11 = var17.length;
      double[][] var16 = this.mY;
      byte var12 = 0;
      int var10 = 0;
      int var14 = var16[0].length;
      if (var1 <= var17[0]) {
         for(var10 = 0; var10 < var14; ++var10) {
            var3[var10] = this.mY[0][var10];
         }

      } else {
         int var15 = var11 - 1;
         if (var1 >= var17[var15]) {
            while(var10 < var14) {
               var3[var10] = this.mY[var15][var10];
               ++var10;
            }

         } else {
            int var13;
            for(var10 = 0; var10 < var15; var10 = var13) {
               if (var1 == this.mT[var10]) {
                  for(var11 = 0; var11 < var14; ++var11) {
                     var3[var11] = this.mY[var10][var11];
                  }
               }

               double[] var18 = this.mT;
               var13 = var10 + 1;
               if (var1 < var18[var13]) {
                  double var4 = var18[var13] - var18[var10];
                  double var6 = (var1 - var18[var10]) / var4;

                  for(var11 = var12; var11 < var14; ++var11) {
                     var16 = this.mY;
                     double var8 = var16[var10][var11];
                     var1 = var16[var13][var11];
                     var16 = this.mTangent;
                     var3[var11] = interpolate(var4, var6, var8, var1, var16[var10][var11], var16[var13][var11]);
                  }

                  return;
               }
            }

         }
      }
   }

   public void getPos(double var1, float[] var3) {
      double[] var17 = this.mT;
      int var11 = var17.length;
      double[][] var16 = this.mY;
      byte var12 = 0;
      int var10 = 0;
      int var14 = var16[0].length;
      if (var1 <= var17[0]) {
         for(var10 = 0; var10 < var14; ++var10) {
            var3[var10] = (float)this.mY[0][var10];
         }

      } else {
         int var15 = var11 - 1;
         if (var1 >= var17[var15]) {
            while(var10 < var14) {
               var3[var10] = (float)this.mY[var15][var10];
               ++var10;
            }

         } else {
            int var13;
            for(var10 = 0; var10 < var15; var10 = var13) {
               if (var1 == this.mT[var10]) {
                  for(var11 = 0; var11 < var14; ++var11) {
                     var3[var11] = (float)this.mY[var10][var11];
                  }
               }

               double[] var18 = this.mT;
               var13 = var10 + 1;
               if (var1 < var18[var13]) {
                  double var4 = var18[var13] - var18[var10];
                  double var8 = (var1 - var18[var10]) / var4;

                  for(var11 = var12; var11 < var14; ++var11) {
                     var16 = this.mY;
                     double var6 = var16[var10][var11];
                     var1 = var16[var13][var11];
                     var16 = this.mTangent;
                     var3[var11] = (float)interpolate(var4, var8, var6, var1, var16[var10][var11], var16[var13][var11]);
                  }

                  return;
               }
            }

         }
      }
   }

   public double getSlope(double var1, int var3) {
      double[] var13 = this.mT;
      int var12 = var13.length;
      int var10 = 0;
      int var11;
      if (var1 < var13[0]) {
         var1 = var13[0];
      } else {
         var11 = var12 - 1;
         if (var1 >= var13[var11]) {
            var1 = var13[var11];
         }
      }

      while(var10 < var12 - 1) {
         var13 = this.mT;
         var11 = var10 + 1;
         if (var1 <= var13[var11]) {
            double var4 = var13[var11] - var13[var10];
            var1 = (var1 - var13[var10]) / var4;
            double[][] var14 = this.mY;
            double var6 = var14[var10][var3];
            double var8 = var14[var11][var3];
            var14 = this.mTangent;
            return diff(var4, var1, var6, var8, var14[var10][var3], var14[var11][var3]) / var4;
         }

         var10 = var11;
      }

      return 0.0;
   }

   public void getSlope(double var1, double[] var3) {
      double[] var16 = this.mT;
      int var14 = var16.length;
      double[][] var15 = this.mY;
      int var11 = 0;
      int var13 = var15[0].length;
      int var10;
      if (var1 <= var16[0]) {
         var1 = var16[0];
      } else {
         var10 = var14 - 1;
         if (var1 >= var16[var10]) {
            var1 = var16[var10];
         }
      }

      int var12;
      for(var10 = 0; var10 < var14 - 1; var10 = var12) {
         double[] var17 = this.mT;
         var12 = var10 + 1;
         if (var1 <= var17[var12]) {
            double var4 = var17[var12] - var17[var10];

            for(double var6 = (var1 - var17[var10]) / var4; var11 < var13; ++var11) {
               var15 = this.mY;
               var1 = var15[var10][var11];
               double var8 = var15[var12][var11];
               var15 = this.mTangent;
               var3[var11] = diff(var4, var6, var1, var8, var15[var10][var11], var15[var12][var11]) / var4;
            }

            return;
         }
      }

   }

   public double[] getTimePoints() {
      return this.mT;
   }
}
