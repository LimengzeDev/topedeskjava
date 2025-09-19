package androidx.constraintlayout.motion.widget;

import android.view.View;
import android.view.View.MeasureSpec;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;

class MotionPaths implements Comparable<MotionPaths> {
   static final int CARTESIAN = 2;
   public static final boolean DEBUG = false;
   static final int OFF_HEIGHT = 4;
   static final int OFF_PATH_ROTATE = 5;
   static final int OFF_POSITION = 0;
   static final int OFF_WIDTH = 3;
   static final int OFF_X = 1;
   static final int OFF_Y = 2;
   public static final boolean OLD_WAY = false;
   static final int PERPENDICULAR = 1;
   static final int SCREEN = 3;
   public static final String TAG = "MotionPaths";
   static String[] names = new String[]{"position", "x", "y", "width", "height", "pathRotate"};
   LinkedHashMap<String, ConstraintAttribute> attributes;
   float height;
   int mDrawPath = 0;
   Easing mKeyFrameEasing;
   int mMode;
   int mPathMotionArc;
   float mPathRotate = Float.NaN;
   float mProgress = Float.NaN;
   double[] mTempDelta;
   double[] mTempValue;
   float position;
   float time;
   float width;
   float x;
   float y;

   public MotionPaths() {
      this.mPathMotionArc = Key.UNSET;
      this.attributes = new LinkedHashMap();
      this.mMode = 0;
      this.mTempValue = new double[18];
      this.mTempDelta = new double[18];
   }

   public MotionPaths(int var1, int var2, KeyPosition var3, MotionPaths var4, MotionPaths var5) {
      this.mPathMotionArc = Key.UNSET;
      this.attributes = new LinkedHashMap();
      this.mMode = 0;
      this.mTempValue = new double[18];
      this.mTempDelta = new double[18];
      int var6 = var3.mPositionType;
      if (var6 != 1) {
         if (var6 != 2) {
            this.initCartesian(var3, var4, var5);
         } else {
            this.initScreen(var1, var2, var3, var4, var5);
         }
      } else {
         this.initPath(var3, var4, var5);
      }
   }

   private boolean diff(float var1, float var2) {
      boolean var5 = Float.isNaN(var1);
      boolean var4 = true;
      boolean var3 = true;
      if (!var5 && !Float.isNaN(var2)) {
         if (!(Math.abs(var1 - var2) > 1.0E-6F)) {
            var3 = false;
         }

         return var3;
      } else {
         if (Float.isNaN(var1) != Float.isNaN(var2)) {
            var3 = var4;
         } else {
            var3 = false;
         }

         return var3;
      }
   }

   private static final float xRotate(float var0, float var1, float var2, float var3, float var4, float var5) {
      return (var4 - var2) * var1 - (var5 - var3) * var0 + var2;
   }

   private static final float yRotate(float var0, float var1, float var2, float var3, float var4, float var5) {
      return (var4 - var2) * var0 + (var5 - var3) * var1 + var3;
   }

   public void applyParameters(ConstraintSet.Constraint var1) {
      this.mKeyFrameEasing = Easing.getInterpolator(var1.motion.mTransitionEasing);
      this.mPathMotionArc = var1.motion.mPathMotionArc;
      this.mPathRotate = var1.motion.mPathRotate;
      this.mDrawPath = var1.motion.mDrawPath;
      this.mProgress = var1.propertySet.mProgress;
      Iterator var2 = var1.mCustomConstraints.keySet().iterator();

      while(var2.hasNext()) {
         String var3 = (String)var2.next();
         ConstraintAttribute var4 = (ConstraintAttribute)var1.mCustomConstraints.get(var3);
         if (var4.getType() != ConstraintAttribute.AttributeType.STRING_TYPE) {
            this.attributes.put(var3, var4);
         }
      }

   }

   public int compareTo(MotionPaths var1) {
      return Float.compare(this.position, var1.position);
   }

   void different(MotionPaths var1, boolean[] var2, String[] var3, boolean var4) {
      var2[0] |= this.diff(this.position, var1.position);
      var2[1] |= this.diff(this.x, var1.x) | var4;
      boolean var5 = var2[2];
      var2[2] = var4 | this.diff(this.y, var1.y) | var5;
      var2[3] |= this.diff(this.width, var1.width);
      var4 = var2[4];
      var2[4] = this.diff(this.height, var1.height) | var4;
   }

   void fillStandard(double[] var1, int[] var2) {
      float var8 = this.position;
      int var9 = 0;
      float var5 = this.x;
      float var7 = this.y;
      float var3 = this.width;
      float var6 = this.height;
      float var4 = this.mPathRotate;

      int var11;
      for(int var10 = 0; var9 < var2.length; var10 = var11) {
         var11 = var10;
         if (var2[var9] < 6) {
            var11 = var2[var9];
            var1[var10] = (double)(new float[]{var8, var5, var7, var3, var6, var4})[var11];
            var11 = var10 + 1;
         }

         ++var9;
      }

   }

   void getBounds(int[] var1, double[] var2, float[] var3, int var4) {
      float var6 = this.width;
      float var5 = this.height;

      for(int var8 = 0; var8 < var1.length; ++var8) {
         float var7 = (float)var2[var8];
         int var9 = var1[var8];
         if (var9 != 3) {
            if (var9 == 4) {
               var5 = var7;
            }
         } else {
            var6 = var7;
         }
      }

      var3[var4] = var6;
      var3[var4 + 1] = var5;
   }

   void getCenter(int[] var1, double[] var2, float[] var3, int var4) {
      float var9 = this.x;
      float var8 = this.y;
      float var7 = this.width;
      float var6 = this.height;

      for(int var10 = 0; var10 < var1.length; ++var10) {
         float var5 = (float)var2[var10];
         int var11 = var1[var10];
         if (var11 != 1) {
            if (var11 != 2) {
               if (var11 != 3) {
                  if (var11 == 4) {
                     var6 = var5;
                  }
               } else {
                  var7 = var5;
               }
            } else {
               var8 = var5;
            }
         } else {
            var9 = var5;
         }
      }

      var3[var4] = var9 + var7 / 2.0F + 0.0F;
      var3[var4 + 1] = var8 + var6 / 2.0F + 0.0F;
   }

   int getCustomData(String var1, double[] var2, int var3) {
      ConstraintAttribute var7 = (ConstraintAttribute)this.attributes.get(var1);
      if (var7.noOfInterpValues() == 1) {
         var2[var3] = (double)var7.getValueToInterpolate();
         return 1;
      } else {
         int var5 = var7.noOfInterpValues();
         float[] var6 = new float[var5];
         var7.getValuesToInterpolate(var6);

         for(int var4 = 0; var4 < var5; ++var3) {
            var2[var3] = (double)var6[var4];
            ++var4;
         }

         return var5;
      }
   }

   int getCustomDataCount(String var1) {
      return ((ConstraintAttribute)this.attributes.get(var1)).noOfInterpValues();
   }

   void getRect(int[] var1, double[] var2, float[] var3, int var4) {
      float var9 = this.x;
      float var7 = this.y;
      float var8 = this.width;
      float var6 = this.height;

      float var5;
      int var10;
      int var11;
      for(var10 = 0; var10 < var1.length; ++var10) {
         var5 = (float)var2[var10];
         var11 = var1[var10];
         if (var11 != 1) {
            if (var11 != 2) {
               if (var11 != 3) {
                  if (var11 == 4) {
                     var6 = var5;
                  }
               } else {
                  var8 = var5;
               }
            } else {
               var7 = var5;
            }
         } else {
            var9 = var5;
         }
      }

      var5 = var8 + var9;
      var6 += var7;
      Float.isNaN(Float.NaN);
      Float.isNaN(Float.NaN);
      var10 = var4 + 1;
      var3[var4] = var9 + 0.0F;
      var11 = var10 + 1;
      var3[var10] = var7 + 0.0F;
      var4 = var11 + 1;
      var3[var11] = var5 + 0.0F;
      var10 = var4 + 1;
      var3[var4] = var7 + 0.0F;
      var4 = var10 + 1;
      var3[var10] = var5 + 0.0F;
      var10 = var4 + 1;
      var3[var4] = var6 + 0.0F;
      var3[var10] = var9 + 0.0F;
      var3[var10 + 1] = var6 + 0.0F;
   }

   boolean hasCustomData(String var1) {
      return this.attributes.containsKey(var1);
   }

   void initCartesian(KeyPosition var1, MotionPaths var2, MotionPaths var3) {
      float var4 = (float)var1.mFramePosition / 100.0F;
      this.time = var4;
      this.mDrawPath = var1.mDrawPath;
      float var5;
      if (Float.isNaN(var1.mPercentWidth)) {
         var5 = var4;
      } else {
         var5 = var1.mPercentWidth;
      }

      float var6;
      if (Float.isNaN(var1.mPercentHeight)) {
         var6 = var4;
      } else {
         var6 = var1.mPercentHeight;
      }

      float var10 = var3.width;
      float var11 = var2.width;
      float var12 = var3.height;
      float var7 = var2.height;
      this.position = this.time;
      float var14 = var2.x;
      float var18 = var11 / 2.0F;
      float var13 = var2.y;
      float var9 = var7 / 2.0F;
      float var8 = var3.x;
      float var17 = var10 / 2.0F;
      float var15 = var3.y;
      float var16 = var12 / 2.0F;
      var8 = var8 + var17 - (var18 + var14);
      var9 = var15 + var16 - (var13 + var9);
      var5 = (var10 - var11) * var5;
      var10 = var5 / 2.0F;
      this.x = (float)((int)(var14 + var8 * var4 - var10));
      var6 = (var12 - var7) * var6;
      var12 = var6 / 2.0F;
      this.y = (float)((int)(var13 + var9 * var4 - var12));
      this.width = (float)((int)(var11 + var5));
      this.height = (float)((int)(var7 + var6));
      if (Float.isNaN(var1.mPercentX)) {
         var5 = var4;
      } else {
         var5 = var1.mPercentX;
      }

      boolean var19 = Float.isNaN(var1.mAltPercentY);
      var7 = 0.0F;
      if (var19) {
         var6 = 0.0F;
      } else {
         var6 = var1.mAltPercentY;
      }

      if (!Float.isNaN(var1.mPercentY)) {
         var4 = var1.mPercentY;
      }

      if (!Float.isNaN(var1.mAltPercentX)) {
         var7 = var1.mAltPercentX;
      }

      this.mMode = 2;
      this.x = (float)((int)(var2.x + var5 * var8 + var7 * var9 - var10));
      this.y = (float)((int)(var2.y + var8 * var6 + var9 * var4 - var12));
      this.mKeyFrameEasing = Easing.getInterpolator(var1.mTransitionEasing);
      this.mPathMotionArc = var1.mPathMotionArc;
   }

   void initPath(KeyPosition var1, MotionPaths var2, MotionPaths var3) {
      float var4 = (float)var1.mFramePosition / 100.0F;
      this.time = var4;
      this.mDrawPath = var1.mDrawPath;
      float var6;
      if (Float.isNaN(var1.mPercentWidth)) {
         var6 = var4;
      } else {
         var6 = var1.mPercentWidth;
      }

      float var5;
      if (Float.isNaN(var1.mPercentHeight)) {
         var5 = var4;
      } else {
         var5 = var1.mPercentHeight;
      }

      float var16 = var3.width;
      float var17 = var2.width;
      float var9 = var3.height;
      float var10 = var2.height;
      this.position = this.time;
      if (!Float.isNaN(var1.mPercentX)) {
         var4 = var1.mPercentX;
      }

      float var14 = var2.x;
      float var8 = var2.width;
      float var20 = var8 / 2.0F;
      float var12 = var2.y;
      float var11 = var2.height;
      float var13 = var11 / 2.0F;
      float var7 = var3.x;
      float var19 = var3.width / 2.0F;
      float var15 = var3.y;
      float var18 = var3.height / 2.0F;
      var7 = var7 + var19 - (var20 + var14);
      var15 = var15 + var18 - (var13 + var12);
      var13 = var7 * var4;
      var16 = (var16 - var17) * var6;
      var6 = var16 / 2.0F;
      this.x = (float)((int)(var14 + var13 - var6));
      var14 = var4 * var15;
      var4 = (var9 - var10) * var5;
      var5 = var4 / 2.0F;
      this.y = (float)((int)(var12 + var14 - var5));
      this.width = (float)((int)(var8 + var16));
      this.height = (float)((int)(var11 + var4));
      if (Float.isNaN(var1.mPercentY)) {
         var4 = 0.0F;
      } else {
         var4 = var1.mPercentY;
      }

      var8 = -var15;
      this.mMode = 1;
      var6 = (float)((int)(var2.x + var13 - var6));
      this.x = var6;
      var5 = (float)((int)(var2.y + var14 - var5));
      this.y = var5;
      this.x = var6 + var8 * var4;
      this.y = var5 + var7 * var4;
      this.mKeyFrameEasing = Easing.getInterpolator(var1.mTransitionEasing);
      this.mPathMotionArc = var1.mPathMotionArc;
   }

   void initScreen(int var1, int var2, KeyPosition var3, MotionPaths var4, MotionPaths var5) {
      float var6 = (float)var3.mFramePosition / 100.0F;
      this.time = var6;
      this.mDrawPath = var3.mDrawPath;
      float var7;
      if (Float.isNaN(var3.mPercentWidth)) {
         var7 = var6;
      } else {
         var7 = var3.mPercentWidth;
      }

      float var8;
      if (Float.isNaN(var3.mPercentHeight)) {
         var8 = var6;
      } else {
         var8 = var3.mPercentHeight;
      }

      float var20 = var5.width;
      float var9 = var4.width;
      float var16 = var5.height;
      float var10 = var4.height;
      this.position = this.time;
      float var15 = var4.x;
      float var17 = var9 / 2.0F;
      float var11 = var4.y;
      float var13 = var10 / 2.0F;
      float var19 = var5.x;
      float var18 = var20 / 2.0F;
      float var14 = var5.y;
      float var12 = var16 / 2.0F;
      var7 = (var20 - var9) * var7;
      this.x = (float)((int)(var15 + (var19 + var18 - (var17 + var15)) * var6 - var7 / 2.0F));
      var8 = (var16 - var10) * var8;
      this.y = (float)((int)(var11 + (var14 + var12 - (var11 + var13)) * var6 - var8 / 2.0F));
      this.width = (float)((int)(var9 + var7));
      this.height = (float)((int)(var10 + var8));
      this.mMode = 3;
      if (!Float.isNaN(var3.mPercentX)) {
         var1 = (int)((float)var1 - this.width);
         this.x = (float)((int)(var3.mPercentX * (float)var1));
      }

      if (!Float.isNaN(var3.mPercentY)) {
         var1 = (int)((float)var2 - this.height);
         this.y = (float)((int)(var3.mPercentY * (float)var1));
      }

      this.mKeyFrameEasing = Easing.getInterpolator(var3.mTransitionEasing);
      this.mPathMotionArc = var3.mPathMotionArc;
   }

   void setBounds(float var1, float var2, float var3, float var4) {
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
   }

   void setDpDt(float var1, float var2, float[] var3, int[] var4, double[] var5, double[] var6) {
      int var14 = 0;
      float var13 = 0.0F;
      float var12 = 0.0F;
      float var11 = 0.0F;

      float var9;
      float var10;
      for(var10 = 0.0F; var14 < var4.length; ++var14) {
         var9 = (float)var5[var14];
         double var10000 = var6[var14];
         int var15 = var4[var14];
         if (var15 != 1) {
            if (var15 != 2) {
               if (var15 != 3) {
                  if (var15 == 4) {
                     var10 = var9;
                  }
               } else {
                  var12 = var9;
               }
            } else {
               var11 = var9;
            }
         } else {
            var13 = var9;
         }
      }

      var9 = var13 - 0.0F * var12 / 2.0F;
      var11 -= 0.0F * var10 / 2.0F;
      var3[0] = var9 * (1.0F - var1) + (var12 * 1.0F + var9) * var1 + 0.0F;
      var3[1] = var11 * (1.0F - var2) + (var10 * 1.0F + var11) * var2 + 0.0F;
   }

   void setView(View var1, int[] var2, double[] var3, double[] var4, double[] var5) {
      float var9 = this.x;
      float var16 = this.y;
      float var15 = this.width;
      float var13 = this.height;
      int var19;
      if (var2.length != 0 && this.mTempValue.length <= var2[var2.length - 1]) {
         var19 = var2[var2.length - 1] + 1;
         this.mTempValue = new double[var19];
         this.mTempDelta = new double[var19];
      }

      Arrays.fill(this.mTempValue, Double.NaN);

      for(var19 = 0; var19 < var2.length; ++var19) {
         this.mTempValue[var2[var19]] = var3[var19];
         this.mTempDelta[var2[var19]] = var4[var19];
      }

      var19 = 0;
      float var18 = Float.NaN;
      float var17 = 0.0F;
      float var14 = 0.0F;
      float var11 = 0.0F;
      float var12 = 0.0F;

      while(true) {
         double[] var27 = this.mTempValue;
         float var8;
         float var10;
         if (var19 >= var27.length) {
            if (Float.isNaN(var18)) {
               if (!Float.isNaN(Float.NaN)) {
                  var1.setRotation(Float.NaN);
               }
            } else {
               var8 = Float.NaN;
               if (Float.isNaN(Float.NaN)) {
                  var8 = 0.0F;
               }

               var10 = var14 / 2.0F;
               var12 /= 2.0F;
               var1.setRotation((float)((double)var8 + (double)var18 + Math.toDegrees(Math.atan2((double)(var11 + var12), (double)(var17 + var10)))));
            }

            var8 = var9 + 0.5F;
            int var22 = (int)var8;
            var9 = var16 + 0.5F;
            int var20 = (int)var9;
            int var21 = (int)(var8 + var15);
            int var23 = (int)(var9 + var13);
            int var24 = var21 - var22;
            int var25 = var23 - var20;
            boolean var28;
            if (var24 == var1.getMeasuredWidth() && var25 == var1.getMeasuredHeight()) {
               var28 = false;
            } else {
               var28 = true;
            }

            if (var28) {
               var1.measure(MeasureSpec.makeMeasureSpec(var24, 1073741824), MeasureSpec.makeMeasureSpec(var25, 1073741824));
            }

            var1.layout(var22, var20, var21, var23);
            return;
         }

         boolean var26 = Double.isNaN(var27[var19]);
         double var6 = 0.0;
         if (!var26 || var5 != null && var5[var19] != 0.0) {
            if (var5 != null) {
               var6 = var5[var19];
            }

            if (!Double.isNaN(this.mTempValue[var19])) {
               var6 += this.mTempValue[var19];
            }

            var8 = (float)var6;
            var10 = (float)this.mTempDelta[var19];
            if (var19 != 1) {
               if (var19 != 2) {
                  if (var19 != 3) {
                     if (var19 != 4) {
                        if (var19 == 5) {
                           var18 = var8;
                        }
                     } else {
                        var13 = var8;
                        var12 = var10;
                     }
                  } else {
                     var15 = var8;
                     var14 = var10;
                  }
               } else {
                  var16 = var8;
                  var11 = var10;
               }
            } else {
               var17 = var10;
               var9 = var8;
            }
         }

         ++var19;
      }
   }
}
