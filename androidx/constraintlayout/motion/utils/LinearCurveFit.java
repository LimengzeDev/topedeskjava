package androidx.constraintlayout.motion.utils;

public class LinearCurveFit extends CurveFit {
   private static final String TAG = "LinearCurveFit";
   private double[] mT;
   private double mTotalLength = Double.NaN;
   private double[][] mY;

   public LinearCurveFit(double[] var1, double[][] var2) {
      int var11 = var1.length;
      var11 = var2[0].length;
      this.mT = var1;
      this.mY = var2;
      if (var11 > 2) {
         double var5 = 0.0;
         double var3 = 0.0;

         double var7;
         for(var11 = 0; var11 < var1.length; var3 = var7) {
            double var9 = var2[var11][0];
            var7 = var2[var11][0];
            if (var11 > 0) {
               Math.hypot(var9 - var5, var7 - var3);
            }

            ++var11;
            var5 = var9;
         }

         this.mTotalLength = 0.0;
      }

   }

   private double getLength2D(double var1) {
      if (Double.isNaN(this.mTotalLength)) {
         return 0.0;
      } else {
         double[] var22 = this.mT;
         int var19 = var22.length;
         if (var1 <= var22[0]) {
            return 0.0;
         } else {
            int var21 = var19 - 1;
            if (var1 >= var22[var21]) {
               return this.mTotalLength;
            } else {
               double var5 = 0.0;
               double var9 = 0.0;
               double var7 = var9;

               double var3;
               for(var19 = 0; var19 < var21; var5 = var3) {
                  double[][] var23 = this.mY;
                  double var13 = var23[var19][0];
                  double var11 = var23[var19][1];
                  var3 = var5;
                  if (var19 > 0) {
                     var3 = var5 + Math.hypot(var13 - var9, var11 - var7);
                  }

                  var22 = this.mT;
                  if (var1 == var22[var19]) {
                     return var3;
                  }

                  int var20 = var19 + 1;
                  if (var1 < var22[var20]) {
                     var7 = var22[var20];
                     var5 = var22[var19];
                     var1 = (var1 - var22[var19]) / (var7 - var5);
                     var23 = this.mY;
                     var9 = var23[var19][0];
                     double var15 = var23[var20][0];
                     double var17 = var23[var19][1];
                     var5 = var23[var20][1];
                     var7 = 1.0 - var1;
                     return var3 + Math.hypot(var11 - (var17 * var7 + var5 * var1), var13 - (var9 * var7 + var15 * var1));
                  }

                  var19 = var20;
                  var9 = var13;
                  var7 = var11;
               }

               return 0.0;
            }
         }
      }
   }

   public double getPos(double var1, int var3) {
      double[] var11 = this.mT;
      int var9 = var11.length;
      int var8 = 0;
      if (var1 <= var11[0]) {
         return this.mY[0][var3];
      } else {
         int var10 = var9 - 1;
         if (var1 >= var11[var10]) {
            return this.mY[var10][var3];
         } else {
            while(var8 < var10) {
               var11 = this.mT;
               if (var1 == var11[var8]) {
                  return this.mY[var8][var3];
               }

               var9 = var8 + 1;
               if (var1 < var11[var9]) {
                  double var6 = var11[var9];
                  double var4 = var11[var8];
                  var1 = (var1 - var11[var8]) / (var6 - var4);
                  double[][] var12 = this.mY;
                  return var12[var8][var3] * (1.0 - var1) + var12[var9][var3] * var1;
               }

               var8 = var9;
            }

            return 0.0;
         }
      }
   }

   public void getPos(double var1, double[] var3) {
      double[] var14 = this.mT;
      int var9 = var14.length;
      double[][] var15 = this.mY;
      byte var10 = 0;
      int var8 = 0;
      int var12 = var15[0].length;
      if (var1 <= var14[0]) {
         for(var8 = 0; var8 < var12; ++var8) {
            var3[var8] = this.mY[0][var8];
         }

      } else {
         int var13 = var9 - 1;
         if (var1 >= var14[var13]) {
            while(var8 < var12) {
               var3[var8] = this.mY[var13][var8];
               ++var8;
            }

         } else {
            int var11;
            for(var8 = 0; var8 < var13; var8 = var11) {
               if (var1 == this.mT[var8]) {
                  for(var9 = 0; var9 < var12; ++var9) {
                     var3[var9] = this.mY[var8][var9];
                  }
               }

               var14 = this.mT;
               var11 = var8 + 1;
               if (var1 < var14[var11]) {
                  double var4 = var14[var11];
                  double var6 = var14[var8];
                  var1 = (var1 - var14[var8]) / (var4 - var6);

                  for(var9 = var10; var9 < var12; ++var9) {
                     double[][] var16 = this.mY;
                     var3[var9] = var16[var8][var9] * (1.0 - var1) + var16[var11][var9] * var1;
                  }

                  return;
               }
            }

         }
      }
   }

   public void getPos(double var1, float[] var3) {
      double[] var14 = this.mT;
      int var9 = var14.length;
      double[][] var15 = this.mY;
      byte var10 = 0;
      int var8 = 0;
      int var12 = var15[0].length;
      if (var1 <= var14[0]) {
         for(var8 = 0; var8 < var12; ++var8) {
            var3[var8] = (float)this.mY[0][var8];
         }

      } else {
         int var13 = var9 - 1;
         if (var1 >= var14[var13]) {
            while(var8 < var12) {
               var3[var8] = (float)this.mY[var13][var8];
               ++var8;
            }

         } else {
            int var11;
            for(var8 = 0; var8 < var13; var8 = var11) {
               if (var1 == this.mT[var8]) {
                  for(var9 = 0; var9 < var12; ++var9) {
                     var3[var9] = (float)this.mY[var8][var9];
                  }
               }

               var14 = this.mT;
               var11 = var8 + 1;
               if (var1 < var14[var11]) {
                  double var6 = var14[var11];
                  double var4 = var14[var8];
                  var1 = (var1 - var14[var8]) / (var6 - var4);

                  for(var9 = var10; var9 < var12; ++var9) {
                     double[][] var16 = this.mY;
                     var3[var9] = (float)(var16[var8][var9] * (1.0 - var1) + var16[var11][var9] * var1);
                  }

                  return;
               }
            }

         }
      }
   }

   public double getSlope(double var1, int var3) {
      double[] var12 = this.mT;
      int var10 = var12.length;
      int var9 = 0;
      double var4;
      int var8;
      if (var1 < var12[0]) {
         var4 = var12[0];
         var8 = var9;
      } else {
         int var11 = var10 - 1;
         var8 = var9;
         var4 = var1;
         if (var1 >= var12[var11]) {
            var4 = var12[var11];
            var8 = var9;
         }
      }

      while(var8 < var10 - 1) {
         var12 = this.mT;
         var9 = var8 + 1;
         if (var4 <= var12[var9]) {
            var4 = var12[var9];
            var1 = var12[var8];
            double var10000 = var12[var8];
            double[][] var13 = this.mY;
            double var6 = var13[var8][var3];
            return (var13[var9][var3] - var6) / (var4 - var1);
         }

         var8 = var9;
      }

      return 0.0;
   }

   public void getSlope(double var1, double[] var3) {
      double[] var14 = this.mT;
      int var12 = var14.length;
      double[][] var13 = this.mY;
      int var9 = 0;
      int var11 = var13[0].length;
      double var4;
      int var8;
      if (var1 <= var14[0]) {
         var4 = var14[0];
      } else {
         var8 = var12 - 1;
         var4 = var1;
         if (var1 >= var14[var8]) {
            var4 = var14[var8];
         }
      }

      int var10;
      for(var8 = 0; var8 < var12 - 1; var8 = var10) {
         double[] var15 = this.mT;
         var10 = var8 + 1;
         if (var4 <= var15[var10]) {
            var4 = var15[var10];
            var1 = var15[var8];

            for(double var10000 = var15[var8]; var9 < var11; ++var9) {
               var13 = this.mY;
               double var6 = var13[var8][var9];
               var3[var9] = (var13[var10][var9] - var6) / (var4 - var1);
            }

            return;
         }
      }

   }

   public double[] getTimePoints() {
      return this.mT;
   }
}
