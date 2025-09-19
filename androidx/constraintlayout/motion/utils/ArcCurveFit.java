package androidx.constraintlayout.motion.utils;

import java.util.Arrays;

class ArcCurveFit extends CurveFit {
   public static final int ARC_START_FLIP = 3;
   public static final int ARC_START_HORIZONTAL = 2;
   public static final int ARC_START_LINEAR = 0;
   public static final int ARC_START_VERTICAL = 1;
   private static final int START_HORIZONTAL = 2;
   private static final int START_LINEAR = 3;
   private static final int START_VERTICAL = 1;
   Arc[] mArcs;
   private final double[] mTime;

   public ArcCurveFit(int[] var1, double[] var2, double[][] var3) {
      this.mTime = var2;
      this.mArcs = new Arc[var2.length - 1];
      int var8 = 0;
      byte var7 = 1;
      byte var6 = 1;

      while(true) {
         Arc[] var10 = this.mArcs;
         if (var8 >= var10.length) {
            return;
         }

         int var9 = var1[var8];
         if (var9 != 0) {
            if (var9 != 1) {
               if (var9 != 2) {
                  if (var9 == 3) {
                     if (var7 == 1) {
                        var7 = 2;
                     } else {
                        var7 = 1;
                     }

                     var6 = var7;
                  }
               } else {
                  var7 = 2;
                  var6 = 2;
               }
            } else {
               var7 = 1;
               var6 = 1;
            }
         } else {
            var6 = 3;
         }

         double var4 = var2[var8];
         var9 = var8 + 1;
         var10[var8] = new Arc(var6, var4, var2[var9], var3[var8][0], var3[var8][1], var3[var9][0], var3[var9][1]);
         var8 = var9;
      }
   }

   public double getPos(double var1, int var3) {
      Arc[] var8 = this.mArcs;
      byte var7 = 0;
      double var4;
      int var6;
      if (var1 < var8[0].mTime1) {
         var4 = this.mArcs[0].mTime1;
         var6 = var7;
      } else {
         var8 = this.mArcs;
         var6 = var7;
         var4 = var1;
         if (var1 > var8[var8.length - 1].mTime2) {
            var8 = this.mArcs;
            var4 = var8[var8.length - 1].mTime2;
            var6 = var7;
         }
      }

      while(true) {
         var8 = this.mArcs;
         if (var6 >= var8.length) {
            return Double.NaN;
         }

         if (var4 <= var8[var6].mTime2) {
            if (this.mArcs[var6].linear) {
               if (var3 == 0) {
                  return this.mArcs[var6].getLinearX(var4);
               }

               return this.mArcs[var6].getLinearY(var4);
            }

            this.mArcs[var6].setPoint(var4);
            if (var3 == 0) {
               return this.mArcs[var6].getX();
            }

            return this.mArcs[var6].getY();
         }

         ++var6;
      }
   }

   public void getPos(double var1, double[] var3) {
      double var4 = var1;
      if (var1 < this.mArcs[0].mTime1) {
         var4 = this.mArcs[0].mTime1;
      }

      Arc[] var7 = this.mArcs;
      var1 = var4;
      if (var4 > var7[var7.length - 1].mTime2) {
         var7 = this.mArcs;
         var1 = var7[var7.length - 1].mTime2;
      }

      int var6 = 0;

      while(true) {
         var7 = this.mArcs;
         if (var6 >= var7.length) {
            return;
         }

         if (var1 <= var7[var6].mTime2) {
            if (this.mArcs[var6].linear) {
               var3[0] = this.mArcs[var6].getLinearX(var1);
               var3[1] = this.mArcs[var6].getLinearY(var1);
               return;
            }

            this.mArcs[var6].setPoint(var1);
            var3[0] = this.mArcs[var6].getX();
            var3[1] = this.mArcs[var6].getY();
            return;
         }

         ++var6;
      }
   }

   public void getPos(double var1, float[] var3) {
      double var4;
      Arc[] var7;
      if (var1 < this.mArcs[0].mTime1) {
         var4 = this.mArcs[0].mTime1;
      } else {
         var7 = this.mArcs;
         var4 = var1;
         if (var1 > var7[var7.length - 1].mTime2) {
            var7 = this.mArcs;
            var4 = var7[var7.length - 1].mTime2;
         }
      }

      int var6 = 0;

      while(true) {
         var7 = this.mArcs;
         if (var6 >= var7.length) {
            return;
         }

         if (var4 <= var7[var6].mTime2) {
            if (this.mArcs[var6].linear) {
               var3[0] = (float)this.mArcs[var6].getLinearX(var4);
               var3[1] = (float)this.mArcs[var6].getLinearY(var4);
               return;
            }

            this.mArcs[var6].setPoint(var4);
            var3[0] = (float)this.mArcs[var6].getX();
            var3[1] = (float)this.mArcs[var6].getY();
            return;
         }

         ++var6;
      }
   }

   public double getSlope(double var1, int var3) {
      Arc[] var8 = this.mArcs;
      byte var7 = 0;
      double var4 = var1;
      if (var1 < var8[0].mTime1) {
         var4 = this.mArcs[0].mTime1;
      }

      var8 = this.mArcs;
      int var6 = var7;
      var1 = var4;
      if (var4 > var8[var8.length - 1].mTime2) {
         var8 = this.mArcs;
         var1 = var8[var8.length - 1].mTime2;
         var6 = var7;
      }

      while(true) {
         var8 = this.mArcs;
         if (var6 >= var8.length) {
            return Double.NaN;
         }

         if (var1 <= var8[var6].mTime2) {
            if (this.mArcs[var6].linear) {
               if (var3 == 0) {
                  return this.mArcs[var6].getLinearDX(var1);
               }

               return this.mArcs[var6].getLinearDY(var1);
            }

            this.mArcs[var6].setPoint(var1);
            if (var3 == 0) {
               return this.mArcs[var6].getDX();
            }

            return this.mArcs[var6].getDY();
         }

         ++var6;
      }
   }

   public void getSlope(double var1, double[] var3) {
      double var4;
      Arc[] var7;
      if (var1 < this.mArcs[0].mTime1) {
         var4 = this.mArcs[0].mTime1;
      } else {
         var7 = this.mArcs;
         var4 = var1;
         if (var1 > var7[var7.length - 1].mTime2) {
            var7 = this.mArcs;
            var4 = var7[var7.length - 1].mTime2;
         }
      }

      int var6 = 0;

      while(true) {
         var7 = this.mArcs;
         if (var6 >= var7.length) {
            return;
         }

         if (var4 <= var7[var6].mTime2) {
            if (this.mArcs[var6].linear) {
               var3[0] = this.mArcs[var6].getLinearDX(var4);
               var3[1] = this.mArcs[var6].getLinearDY(var4);
               return;
            }

            this.mArcs[var6].setPoint(var4);
            var3[0] = this.mArcs[var6].getDX();
            var3[1] = this.mArcs[var6].getDY();
            return;
         }

         ++var6;
      }
   }

   public double[] getTimePoints() {
      return this.mTime;
   }

   private static class Arc {
      private static final double EPSILON = 0.001;
      private static final String TAG = "Arc";
      private static double[] ourPercent = new double[91];
      boolean linear;
      double mArcDistance;
      double mArcVelocity;
      double mEllipseA;
      double mEllipseB;
      double mEllipseCenterX;
      double mEllipseCenterY;
      double[] mLut;
      double mOneOverDeltaTime;
      double mTime1;
      double mTime2;
      double mTmpCosAngle;
      double mTmpSinAngle;
      boolean mVertical;
      double mX1;
      double mX2;
      double mY1;
      double mY2;

      Arc(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
         boolean var15 = false;
         this.linear = false;
         byte var14 = 1;
         if (var1 == 1) {
            var15 = true;
         }

         this.mVertical = var15;
         this.mTime1 = var2;
         this.mTime2 = var4;
         this.mOneOverDeltaTime = 1.0 / (var4 - var2);
         if (3 == var1) {
            this.linear = true;
         }

         var4 = var10 - var6;
         var2 = var12 - var8;
         if (!this.linear && !(Math.abs(var4) < 0.001) && !(Math.abs(var2) < 0.001)) {
            this.mLut = new double[101];
            var15 = this.mVertical;
            byte var16;
            if (var15) {
               var16 = -1;
            } else {
               var16 = 1;
            }

            this.mEllipseA = var4 * (double)var16;
            if (var15) {
               var16 = var14;
            } else {
               var16 = -1;
            }

            this.mEllipseB = var2 * (double)var16;
            if (var15) {
               var2 = var10;
            } else {
               var2 = var6;
            }

            this.mEllipseCenterX = var2;
            if (var15) {
               var2 = var8;
            } else {
               var2 = var12;
            }

            this.mEllipseCenterY = var2;
            this.buildTable(var6, var8, var10, var12);
            this.mArcVelocity = this.mArcDistance * this.mOneOverDeltaTime;
         } else {
            this.linear = true;
            this.mX1 = var6;
            this.mX2 = var10;
            this.mY1 = var8;
            this.mY2 = var12;
            var6 = Math.hypot(var2, var4);
            this.mArcDistance = var6;
            this.mArcVelocity = var6 * this.mOneOverDeltaTime;
            var6 = this.mTime2;
            var8 = this.mTime1;
            this.mEllipseCenterX = var4 / (var6 - var8);
            this.mEllipseCenterY = var2 / (var6 - var8);
         }
      }

      private void buildTable(double var1, double var3, double var5, double var7) {
         int var19 = 0;
         double var9 = 0.0;
         double var13 = 0.0;
         double var11 = 0.0;

         while(true) {
            double[] var22 = ourPercent;
            if (var19 >= var22.length) {
               this.mArcDistance = var9;
               var19 = 0;

               while(true) {
                  var22 = ourPercent;
                  if (var19 >= var22.length) {
                     var19 = 0;

                     while(true) {
                        var22 = this.mLut;
                        if (var19 >= var22.length) {
                           return;
                        }

                        var3 = (double)var19 / (double)(var22.length - 1);
                        int var20 = Arrays.binarySearch(ourPercent, var3);
                        if (var20 >= 0) {
                           this.mLut[var19] = (double)(var20 / (ourPercent.length - 1));
                        } else if (var20 == -1) {
                           this.mLut[var19] = 0.0;
                        } else {
                           int var21 = -var20;
                           var20 = var21 - 2;
                           var1 = (double)var20;
                           var22 = ourPercent;
                           var1 = (var1 + (var3 - var22[var20]) / (var22[var21 - 1] - var22[var20])) / (double)(var22.length - 1);
                           this.mLut[var19] = var1;
                        }

                        ++var19;
                     }
                  }

                  var22[var19] /= var9;
                  ++var19;
               }
            }

            double var17 = Math.toRadians((double)var19 * 90.0 / (double)(var22.length - 1));
            double var15 = Math.sin(var17);
            var17 = Math.cos(var17);
            var15 *= var5 - var1;
            var17 *= var3 - var7;
            if (var19 > 0) {
               var9 += Math.hypot(var15 - var13, var17 - var11);
               ourPercent[var19] = var9;
            }

            ++var19;
            var11 = var17;
            var13 = var15;
         }
      }

      double getDX() {
         double var3 = this.mEllipseA * this.mTmpCosAngle;
         double var5 = -this.mEllipseB;
         double var1 = this.mTmpSinAngle;
         var5 = this.mArcVelocity / Math.hypot(var3, var5 * var1);
         var1 = var3;
         if (this.mVertical) {
            var1 = -var3;
         }

         return var1 * var5;
      }

      double getDY() {
         double var3 = this.mEllipseA;
         double var5 = this.mTmpCosAngle;
         double var1 = -this.mEllipseB * this.mTmpSinAngle;
         var3 = this.mArcVelocity / Math.hypot(var3 * var5, var1);
         if (this.mVertical) {
            var1 = -var1 * var3;
         } else {
            var1 *= var3;
         }

         return var1;
      }

      public double getLinearDX(double var1) {
         return this.mEllipseCenterX;
      }

      public double getLinearDY(double var1) {
         return this.mEllipseCenterY;
      }

      public double getLinearX(double var1) {
         double var7 = this.mTime1;
         double var3 = this.mOneOverDeltaTime;
         double var5 = this.mX1;
         return var5 + (var1 - var7) * var3 * (this.mX2 - var5);
      }

      public double getLinearY(double var1) {
         double var7 = this.mTime1;
         double var5 = this.mOneOverDeltaTime;
         double var3 = this.mY1;
         return var3 + (var1 - var7) * var5 * (this.mY2 - var3);
      }

      double getX() {
         return this.mEllipseCenterX + this.mEllipseA * this.mTmpSinAngle;
      }

      double getY() {
         return this.mEllipseCenterY + this.mEllipseB * this.mTmpCosAngle;
      }

      double lookup(double var1) {
         if (var1 <= 0.0) {
            return 0.0;
         } else if (var1 >= 1.0) {
            return 1.0;
         } else {
            double[] var6 = this.mLut;
            var1 *= (double)(var6.length - 1);
            int var5 = (int)var1;
            double var3 = (double)var5;
            return var6[var5] + (var1 - var3) * (var6[var5 + 1] - var6[var5]);
         }
      }

      void setPoint(double var1) {
         if (this.mVertical) {
            var1 = this.mTime2 - var1;
         } else {
            var1 -= this.mTime1;
         }

         var1 = this.lookup(var1 * this.mOneOverDeltaTime) * 1.5707963267948966;
         this.mTmpSinAngle = Math.sin(var1);
         this.mTmpCosAngle = Math.cos(var1);
      }
   }
}
