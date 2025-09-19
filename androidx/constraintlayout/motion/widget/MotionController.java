package androidx.constraintlayout.motion.widget;

import android.graphics.RectF;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import androidx.constraintlayout.motion.utils.CurveFit;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.motion.utils.VelocityMatrix;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public class MotionController {
   private static final boolean DEBUG = false;
   public static final int DRAW_PATH_AS_CONFIGURED = 4;
   public static final int DRAW_PATH_BASIC = 1;
   public static final int DRAW_PATH_CARTESIAN = 3;
   public static final int DRAW_PATH_NONE = 0;
   public static final int DRAW_PATH_RECTANGLE = 5;
   public static final int DRAW_PATH_RELATIVE = 2;
   public static final int DRAW_PATH_SCREEN = 6;
   private static final boolean FAVOR_FIXED_SIZE_VIEWS = false;
   public static final int HORIZONTAL_PATH_X = 2;
   public static final int HORIZONTAL_PATH_Y = 3;
   public static final int PATH_PERCENT = 0;
   public static final int PATH_PERPENDICULAR = 1;
   private static final String TAG = "MotionController";
   public static final int VERTICAL_PATH_X = 4;
   public static final int VERTICAL_PATH_Y = 5;
   private int MAX_DIMENSION = 4;
   String[] attributeTable;
   private CurveFit mArcSpline;
   private int[] mAttributeInterpCount;
   private String[] mAttributeNames;
   private HashMap<String, SplineSet> mAttributesMap;
   String mConstraintTag;
   private int mCurveFitType = -1;
   private HashMap<String, KeyCycleOscillator> mCycleMap;
   private MotionPaths mEndMotionPath = new MotionPaths();
   private MotionConstrainedPoint mEndPoint = new MotionConstrainedPoint();
   int mId;
   private double[] mInterpolateData;
   private int[] mInterpolateVariables;
   private double[] mInterpolateVelocity;
   private ArrayList<Key> mKeyList = new ArrayList();
   private KeyTrigger[] mKeyTriggers;
   private ArrayList<MotionPaths> mMotionPaths = new ArrayList();
   float mMotionStagger = Float.NaN;
   private int mPathMotionArc;
   private CurveFit[] mSpline;
   float mStaggerOffset = 0.0F;
   float mStaggerScale = 1.0F;
   private MotionPaths mStartMotionPath = new MotionPaths();
   private MotionConstrainedPoint mStartPoint = new MotionConstrainedPoint();
   private HashMap<String, TimeCycleSplineSet> mTimeCycleAttributesMap;
   private float[] mValuesBuff = new float[4];
   private float[] mVelocity = new float[1];
   View mView;

   MotionController(View var1) {
      this.mPathMotionArc = Key.UNSET;
      this.setView(var1);
   }

   private float getAdjustedPosition(float var1, float[] var2) {
      float var7 = 0.0F;
      float var8 = 1.0F;
      float var5;
      float var6;
      if (var2 != null) {
         var2[0] = 1.0F;
         var5 = var1;
      } else {
         float var9 = this.mStaggerScale;
         var5 = var1;
         if ((double)var9 != 1.0) {
            float var10 = this.mStaggerOffset;
            var6 = var1;
            if (var1 < var10) {
               var6 = 0.0F;
            }

            var5 = var6;
            if (var6 > var10) {
               var5 = var6;
               if ((double)var6 < 1.0) {
                  var5 = (var6 - var10) * var9;
               }
            }
         }
      }

      Easing var11 = this.mStartMotionPath.mKeyFrameEasing;
      var1 = Float.NaN;
      Iterator var12 = this.mMotionPaths.iterator();
      var6 = var7;

      while(var12.hasNext()) {
         MotionPaths var13 = (MotionPaths)var12.next();
         if (var13.mKeyFrameEasing != null) {
            if (var13.time < var5) {
               var11 = var13.mKeyFrameEasing;
               var6 = var13.time;
            } else if (Float.isNaN(var1)) {
               var1 = var13.time;
            }
         }
      }

      var7 = var5;
      if (var11 != null) {
         if (Float.isNaN(var1)) {
            var1 = var8;
         }

         var1 -= var6;
         double var3 = (double)((var5 - var6) / var1);
         var1 = (float)var11.get(var3) * var1 + var6;
         var7 = var1;
         if (var2 != null) {
            var2[0] = (float)var11.getDiff(var3);
            var7 = var1;
         }
      }

      return var7;
   }

   private float getPreCycleDistance() {
      float[] var16 = new float[2];
      float var11 = 1.0F / (float)99;
      double var1 = 0.0;
      double var3 = 0.0;
      int var13 = 0;

      float var7;
      float var8;
      for(var8 = 0.0F; var13 < 100; var8 = var7) {
         float var12 = (float)var13 * var11;
         double var5 = (double)var12;
         Easing var14 = this.mStartMotionPath.mKeyFrameEasing;
         var7 = Float.NaN;
         Iterator var15 = this.mMotionPaths.iterator();
         float var9 = 0.0F;

         while(var15.hasNext()) {
            MotionPaths var17 = (MotionPaths)var15.next();
            if (var17.mKeyFrameEasing != null) {
               if (var17.time < var12) {
                  var14 = var17.mKeyFrameEasing;
                  var9 = var17.time;
               } else if (Float.isNaN(var7)) {
                  var7 = var17.time;
               }
            }
         }

         if (var14 != null) {
            float var10 = var7;
            if (Float.isNaN(var7)) {
               var10 = 1.0F;
            }

            var7 = var10 - var9;
            var5 = (double)((float)var14.get((double)((var12 - var9) / var7)) * var7 + var9);
         }

         this.mSpline[0].getPos(var5, this.mInterpolateData);
         this.mStartMotionPath.getCenter(this.mInterpolateVariables, this.mInterpolateData, var16, 0);
         var7 = var8;
         if (var13 > 0) {
            var7 = (float)((double)var8 + Math.hypot(var3 - (double)var16[1], var1 - (double)var16[0]));
         }

         var1 = (double)var16[0];
         var3 = (double)var16[1];
         ++var13;
      }

      return var8;
   }

   private void insertKey(MotionPaths var1) {
      int var2 = Collections.binarySearch(this.mMotionPaths, var1);
      if (var2 == 0) {
         StringBuilder var3 = new StringBuilder();
         var3.append(" KeyPath positon \"");
         var3.append(var1.position);
         var3.append("\" outside of range");
         Log.e("MotionController", var3.toString());
      }

      this.mMotionPaths.add(-var2 - 1, var1);
   }

   private void readView(MotionPaths var1) {
      var1.setBounds((float)((int)this.mView.getX()), (float)((int)this.mView.getY()), (float)this.mView.getWidth(), (float)this.mView.getHeight());
   }

   void addKey(Key var1) {
      this.mKeyList.add(var1);
   }

   void addKeys(ArrayList<Key> var1) {
      this.mKeyList.addAll(var1);
   }

   void buildBounds(float[] var1, int var2) {
      float var9 = 1.0F / (float)(var2 - 1);
      HashMap var13 = this.mAttributesMap;
      SplineSet var16;
      if (var13 != null) {
         var16 = (SplineSet)var13.get("translationX");
      }

      var13 = this.mAttributesMap;
      if (var13 != null) {
         var16 = (SplineSet)var13.get("translationY");
      }

      var13 = this.mCycleMap;
      KeyCycleOscillator var18;
      if (var13 != null) {
         var18 = (KeyCycleOscillator)var13.get("translationX");
      }

      var13 = this.mCycleMap;
      if (var13 != null) {
         var18 = (KeyCycleOscillator)var13.get("translationY");
      }

      for(int var12 = 0; var12 < var2; ++var12) {
         float var7 = (float)var12 * var9;
         float var10 = this.mStaggerScale;
         float var8 = 0.0F;
         float var5 = var7;
         float var6;
         if (var10 != 1.0F) {
            float var11 = this.mStaggerOffset;
            var6 = var7;
            if (var7 < var11) {
               var6 = 0.0F;
            }

            var5 = var6;
            if (var6 > var11) {
               var5 = var6;
               if ((double)var6 < 1.0) {
                  var5 = (var6 - var11) * var10;
               }
            }
         }

         double var3 = (double)var5;
         Easing var19 = this.mStartMotionPath.mKeyFrameEasing;
         var6 = Float.NaN;
         Iterator var14 = this.mMotionPaths.iterator();
         var7 = var8;

         while(var14.hasNext()) {
            MotionPaths var15 = (MotionPaths)var14.next();
            if (var15.mKeyFrameEasing != null) {
               if (var15.time < var5) {
                  var19 = var15.mKeyFrameEasing;
                  var7 = var15.time;
               } else if (Float.isNaN(var6)) {
                  var6 = var15.time;
               }
            }
         }

         if (var19 != null) {
            var8 = var6;
            if (Float.isNaN(var6)) {
               var8 = 1.0F;
            }

            var6 = var8 - var7;
            var3 = (double)((float)var19.get((double)((var5 - var7) / var6)) * var6 + var7);
         }

         this.mSpline[0].getPos(var3, this.mInterpolateData);
         CurveFit var20 = this.mArcSpline;
         if (var20 != null) {
            double[] var17 = this.mInterpolateData;
            if (var17.length > 0) {
               var20.getPos(var3, var17);
            }
         }

         this.mStartMotionPath.getBounds(this.mInterpolateVariables, this.mInterpolateData, var1, var12 * 2);
      }

   }

   int buildKeyBounds(float[] var1, int[] var2) {
      if (var1 == null) {
         return 0;
      } else {
         double[] var6 = this.mSpline[0].getTimePoints();
         int var3;
         if (var2 != null) {
            Iterator var5 = this.mMotionPaths.iterator();

            for(var3 = 0; var5.hasNext(); ++var3) {
               var2[var3] = ((MotionPaths)var5.next()).mMode;
            }
         }

         var3 = 0;

         int var4;
         for(var4 = 0; var3 < var6.length; ++var3) {
            this.mSpline[0].getPos(var6[var3], this.mInterpolateData);
            this.mStartMotionPath.getBounds(this.mInterpolateVariables, this.mInterpolateData, var1, var4);
            var4 += 2;
         }

         return var4 / 2;
      }
   }

   int buildKeyFrames(float[] var1, int[] var2) {
      if (var1 == null) {
         return 0;
      } else {
         double[] var5 = this.mSpline[0].getTimePoints();
         int var3;
         if (var2 != null) {
            Iterator var6 = this.mMotionPaths.iterator();

            for(var3 = 0; var6.hasNext(); ++var3) {
               var2[var3] = ((MotionPaths)var6.next()).mMode;
            }
         }

         var3 = 0;

         int var4;
         for(var4 = 0; var3 < var5.length; ++var3) {
            this.mSpline[0].getPos(var5[var3], this.mInterpolateData);
            this.mStartMotionPath.getCenter(this.mInterpolateVariables, this.mInterpolateData, var1, var4);
            var4 += 2;
         }

         return var4 / 2;
      }
   }

   void buildPath(float[] var1, int var2) {
      float var9 = 1.0F / (float)(var2 - 1);
      HashMap var13 = this.mAttributesMap;
      KeyCycleOscillator var16 = null;
      SplineSet var20;
      if (var13 == null) {
         var20 = null;
      } else {
         var20 = (SplineSet)var13.get("translationX");
      }

      HashMap var14 = this.mAttributesMap;
      SplineSet var21;
      if (var14 == null) {
         var21 = null;
      } else {
         var21 = (SplineSet)var14.get("translationY");
      }

      HashMap var15 = this.mCycleMap;
      KeyCycleOscillator var22;
      if (var15 == null) {
         var22 = null;
      } else {
         var22 = (KeyCycleOscillator)var15.get("translationX");
      }

      HashMap var17 = this.mCycleMap;
      if (var17 != null) {
         var16 = (KeyCycleOscillator)var17.get("translationY");
      }

      for(int var11 = 0; var11 < var2; ++var11) {
         float var7 = (float)var11 * var9;
         float var10 = this.mStaggerScale;
         float var6 = var7;
         float var5;
         float var8;
         if (var10 != 1.0F) {
            var8 = this.mStaggerOffset;
            var5 = var7;
            if (var7 < var8) {
               var5 = 0.0F;
            }

            var6 = var5;
            if (var5 > var8) {
               var6 = var5;
               if ((double)var5 < 1.0) {
                  var6 = (var5 - var8) * var10;
               }
            }
         }

         double var3 = (double)var6;
         Easing var23 = this.mStartMotionPath.mKeyFrameEasing;
         var5 = Float.NaN;
         Iterator var18 = this.mMotionPaths.iterator();
         var7 = 0.0F;

         MotionPaths var19;
         while(var18.hasNext()) {
            var19 = (MotionPaths)var18.next();
            if (var19.mKeyFrameEasing != null) {
               if (var19.time < var6) {
                  var23 = var19.mKeyFrameEasing;
                  var7 = var19.time;
               } else if (Float.isNaN(var5)) {
                  var5 = var19.time;
               }
            }
         }

         if (var23 != null) {
            var8 = var5;
            if (Float.isNaN(var5)) {
               var8 = 1.0F;
            }

            var5 = var8 - var7;
            var3 = (double)((float)var23.get((double)((var6 - var7) / var5)) * var5 + var7);
         }

         this.mSpline[0].getPos(var3, this.mInterpolateData);
         CurveFit var25 = this.mArcSpline;
         if (var25 != null) {
            double[] var24 = this.mInterpolateData;
            if (var24.length > 0) {
               var25.getPos(var3, var24);
            }
         }

         var19 = this.mStartMotionPath;
         int[] var26 = this.mInterpolateVariables;
         double[] var27 = this.mInterpolateData;
         int var12 = var11 * 2;
         var19.getCenter(var26, var27, var1, var12);
         if (var22 != null) {
            var1[var12] += var22.get(var6);
         } else if (var20 != null) {
            var1[var12] += var20.get(var6);
         }

         if (var16 != null) {
            ++var12;
            var1[var12] += var16.get(var6);
         } else if (var21 != null) {
            ++var12;
            var1[var12] += var21.get(var6);
         }
      }

   }

   void buildRect(float var1, float[] var2, int var3) {
      var1 = this.getAdjustedPosition(var1, (float[])null);
      this.mSpline[0].getPos((double)var1, this.mInterpolateData);
      this.mStartMotionPath.getRect(this.mInterpolateVariables, this.mInterpolateData, var2, var3);
   }

   void buildRectangles(float[] var1, int var2) {
      float var3 = 1.0F / (float)(var2 - 1);

      for(int var5 = 0; var5 < var2; ++var5) {
         float var4 = this.getAdjustedPosition((float)var5 * var3, (float[])null);
         this.mSpline[0].getPos((double)var4, this.mInterpolateData);
         this.mStartMotionPath.getRect(this.mInterpolateVariables, this.mInterpolateData, var1, var5 * 8);
      }

   }

   int getAttributeValues(String var1, float[] var2, int var3) {
      SplineSet var4 = (SplineSet)this.mAttributesMap.get(var1);
      if (var4 == null) {
         return -1;
      } else {
         for(var3 = 0; var3 < var2.length; ++var3) {
            var2[var3] = var4.get((float)(var3 / (var2.length - 1)));
         }

         return var2.length;
      }
   }

   void getDpDt(float var1, float var2, float var3, float[] var4) {
      var1 = this.getAdjustedPosition(var1, this.mVelocity);
      CurveFit[] var13 = this.mSpline;
      int var12 = 0;
      if (var13 == null) {
         float var9 = this.mEndMotionPath.x - this.mStartMotionPath.x;
         float var8 = this.mEndMotionPath.y - this.mStartMotionPath.y;
         float var7 = this.mEndMotionPath.width;
         var1 = this.mStartMotionPath.width;
         float var10 = this.mEndMotionPath.height;
         float var11 = this.mStartMotionPath.height;
         var4[0] = var9 * (1.0F - var2) + (var7 - var1 + var9) * var2;
         var4[1] = var8 * (1.0F - var3) + (var10 - var11 + var8) * var3;
      } else {
         CurveFit var15 = var13[0];
         double var5 = (double)var1;
         var15.getSlope(var5, this.mInterpolateVelocity);
         this.mSpline[0].getPos(var5, this.mInterpolateData);
         var1 = this.mVelocity[0];

         while(true) {
            double[] var14 = this.mInterpolateVelocity;
            if (var12 >= var14.length) {
               var15 = this.mArcSpline;
               if (var15 != null) {
                  var14 = this.mInterpolateData;
                  if (var14.length > 0) {
                     var15.getPos(var5, var14);
                     this.mArcSpline.getSlope(var5, this.mInterpolateVelocity);
                     this.mStartMotionPath.setDpDt(var2, var3, var4, this.mInterpolateVariables, this.mInterpolateVelocity, this.mInterpolateData);
                  }

                  return;
               } else {
                  this.mStartMotionPath.setDpDt(var2, var3, var4, this.mInterpolateVariables, var14, this.mInterpolateData);
                  return;
               }
            }

            var14[var12] *= (double)var1;
            ++var12;
         }
      }
   }

   public int getDrawPath() {
      int var1 = this.mStartMotionPath.mDrawPath;

      for(Iterator var2 = this.mMotionPaths.iterator(); var2.hasNext(); var1 = Math.max(var1, ((MotionPaths)var2.next()).mDrawPath)) {
      }

      return Math.max(var1, this.mEndMotionPath.mDrawPath);
   }

   float getFinalX() {
      return this.mEndMotionPath.x;
   }

   float getFinalY() {
      return this.mEndMotionPath.y;
   }

   MotionPaths getKeyFrame(int var1) {
      return (MotionPaths)this.mMotionPaths.get(var1);
   }

   public int getKeyFrameInfo(int var1, int[] var2) {
      float[] var8 = new float[2];
      Iterator var9 = this.mKeyList.iterator();
      int var5 = 0;
      int var4 = 0;

      while(true) {
         Key var10;
         do {
            if (!var9.hasNext()) {
               return var5;
            }

            var10 = (Key)var9.next();
         } while(var10.mType != var1 && var1 == -1);

         var2[var4] = 0;
         int var6 = var4 + 1;
         var2[var6] = var10.mType;
         ++var6;
         var2[var6] = var10.mFramePosition;
         float var3 = (float)var10.mFramePosition / 100.0F;
         this.mSpline[0].getPos((double)var3, this.mInterpolateData);
         this.mStartMotionPath.getCenter(this.mInterpolateVariables, this.mInterpolateData, var8, 0);
         ++var6;
         var2[var6] = Float.floatToIntBits(var8[0]);
         int var7 = var6 + 1;
         var2[var7] = Float.floatToIntBits(var8[1]);
         var6 = var7;
         if (var10 instanceof KeyPosition) {
            KeyPosition var11 = (KeyPosition)var10;
            var6 = var7 + 1;
            var2[var6] = var11.mPositionType;
            ++var6;
            var2[var6] = Float.floatToIntBits(var11.mPercentX);
            ++var6;
            var2[var6] = Float.floatToIntBits(var11.mPercentY);
         }

         ++var6;
         var2[var4] = var6 - var4;
         ++var5;
         var4 = var6;
      }
   }

   float getKeyFrameParameter(int var1, float var2, float var3) {
      float var4 = this.mEndMotionPath.x - this.mStartMotionPath.x;
      float var6 = this.mEndMotionPath.y - this.mStartMotionPath.y;
      float var10 = this.mStartMotionPath.x;
      float var9 = this.mStartMotionPath.width / 2.0F;
      float var8 = this.mStartMotionPath.y;
      float var7 = this.mStartMotionPath.height / 2.0F;
      float var5 = (float)Math.hypot((double)var4, (double)var6);
      if ((double)var5 < 1.0E-7) {
         return Float.NaN;
      } else {
         var2 -= var10 + var9;
         var3 -= var8 + var7;
         if ((float)Math.hypot((double)var2, (double)var3) == 0.0F) {
            return 0.0F;
         } else {
            var7 = var2 * var4 + var3 * var6;
            if (var1 != 0) {
               if (var1 != 1) {
                  if (var1 != 2) {
                     if (var1 != 3) {
                        if (var1 != 4) {
                           return var1 != 5 ? 0.0F : var3 / var6;
                        } else {
                           return var2 / var6;
                        }
                     } else {
                        return var3 / var4;
                     }
                  } else {
                     return var2 / var4;
                  }
               } else {
                  return (float)Math.sqrt((double)(var5 * var5 - var7 * var7));
               }
            } else {
               return var7 / var5;
            }
         }
      }
   }

   KeyPositionBase getPositionKeyframe(int var1, int var2, float var3, float var4) {
      RectF var5 = new RectF();
      var5.left = this.mStartMotionPath.x;
      var5.top = this.mStartMotionPath.y;
      var5.right = var5.left + this.mStartMotionPath.width;
      var5.bottom = var5.top + this.mStartMotionPath.height;
      RectF var7 = new RectF();
      var7.left = this.mEndMotionPath.x;
      var7.top = this.mEndMotionPath.y;
      var7.right = var7.left + this.mEndMotionPath.width;
      var7.bottom = var7.top + this.mEndMotionPath.height;
      Iterator var6 = this.mKeyList.iterator();

      while(var6.hasNext()) {
         Key var8 = (Key)var6.next();
         if (var8 instanceof KeyPositionBase) {
            KeyPositionBase var9 = (KeyPositionBase)var8;
            if (var9.intersects(var1, var2, var5, var7, var3, var4)) {
               return var9;
            }
         }
      }

      return null;
   }

   void getPostLayoutDvDp(float var1, int var2, int var3, float var4, float var5, float[] var6) {
      float var10 = this.getAdjustedPosition(var1, this.mVelocity);
      HashMap var16 = this.mAttributesMap;
      KeyCycleOscillator var25 = null;
      SplineSet var28;
      if (var16 == null) {
         var28 = null;
      } else {
         var28 = (SplineSet)var16.get("translationX");
      }

      HashMap var17 = this.mAttributesMap;
      SplineSet var29;
      if (var17 == null) {
         var29 = null;
      } else {
         var29 = (SplineSet)var17.get("translationY");
      }

      HashMap var18 = this.mAttributesMap;
      SplineSet var32;
      if (var18 == null) {
         var32 = null;
      } else {
         var32 = (SplineSet)var18.get("rotation");
      }

      HashMap var19 = this.mAttributesMap;
      SplineSet var33;
      if (var19 == null) {
         var33 = null;
      } else {
         var33 = (SplineSet)var19.get("scaleX");
      }

      HashMap var20 = this.mAttributesMap;
      SplineSet var34;
      if (var20 == null) {
         var34 = null;
      } else {
         var34 = (SplineSet)var20.get("scaleY");
      }

      HashMap var21 = this.mCycleMap;
      KeyCycleOscillator var35;
      if (var21 == null) {
         var35 = null;
      } else {
         var35 = (KeyCycleOscillator)var21.get("translationX");
      }

      HashMap var22 = this.mCycleMap;
      KeyCycleOscillator var36;
      if (var22 == null) {
         var36 = null;
      } else {
         var36 = (KeyCycleOscillator)var22.get("translationY");
      }

      HashMap var23 = this.mCycleMap;
      KeyCycleOscillator var37;
      if (var23 == null) {
         var37 = null;
      } else {
         var37 = (KeyCycleOscillator)var23.get("rotation");
      }

      HashMap var24 = this.mCycleMap;
      KeyCycleOscillator var38;
      if (var24 == null) {
         var38 = null;
      } else {
         var38 = (KeyCycleOscillator)var24.get("scaleX");
      }

      HashMap var26 = this.mCycleMap;
      if (var26 != null) {
         var25 = (KeyCycleOscillator)var26.get("scaleY");
      }

      VelocityMatrix var39 = new VelocityMatrix();
      var39.clear();
      var39.setRotationVelocity(var32, var10);
      var39.setTranslationVelocity(var28, var29, var10);
      var39.setScaleVelocity(var33, var34, var10);
      var39.setRotationVelocity(var37, var10);
      var39.setTranslationVelocity(var35, var36, var10);
      var39.setScaleVelocity(var38, var25, var10);
      CurveFit var27 = this.mArcSpline;
      double var7;
      double[] var31;
      if (var27 != null) {
         var31 = this.mInterpolateData;
         if (var31.length > 0) {
            var7 = (double)var10;
            var27.getPos(var7, var31);
            this.mArcSpline.getSlope(var7, this.mInterpolateVelocity);
            this.mStartMotionPath.setDpDt(var4, var5, var6, this.mInterpolateVariables, this.mInterpolateVelocity, this.mInterpolateData);
         }

         var39.applyTransform(var4, var5, var2, var3, var6);
      } else {
         CurveFit[] var40 = this.mSpline;
         int var15 = 0;
         if (var40 == null) {
            var1 = this.mEndMotionPath.x - this.mStartMotionPath.x;
            float var12 = this.mEndMotionPath.y - this.mStartMotionPath.y;
            float var14 = this.mEndMotionPath.width;
            float var9 = this.mStartMotionPath.width;
            float var11 = this.mEndMotionPath.height;
            float var13 = this.mStartMotionPath.height;
            var6[0] = var1 * (1.0F - var4) + (var14 - var9 + var1) * var4;
            var6[1] = var12 * (1.0F - var5) + (var11 - var13 + var12) * var5;
            var39.clear();
            var39.setRotationVelocity(var32, var10);
            var39.setTranslationVelocity(var28, var29, var10);
            var39.setScaleVelocity(var33, var34, var10);
            var39.setRotationVelocity(var37, var10);
            var39.setTranslationVelocity(var35, var36, var10);
            var39.setScaleVelocity(var38, var25, var10);
            var39.applyTransform(var4, var5, var2, var3, var6);
         } else {
            var1 = this.getAdjustedPosition(var10, this.mVelocity);
            CurveFit var30 = this.mSpline[0];
            var7 = (double)var1;
            var30.getSlope(var7, this.mInterpolateVelocity);
            this.mSpline[0].getPos(var7, this.mInterpolateData);
            var1 = this.mVelocity[0];

            while(true) {
               var31 = this.mInterpolateVelocity;
               if (var15 >= var31.length) {
                  this.mStartMotionPath.setDpDt(var4, var5, var6, this.mInterpolateVariables, var31, this.mInterpolateData);
                  var39.applyTransform(var4, var5, var2, var3, var6);
                  return;
               }

               var31[var15] *= (double)var1;
               ++var15;
            }
         }
      }
   }

   float getStartX() {
      return this.mStartMotionPath.x;
   }

   float getStartY() {
      return this.mStartMotionPath.y;
   }

   public int getkeyFramePositions(int[] var1, float[] var2) {
      Iterator var6 = this.mKeyList.iterator();
      int var4 = 0;

      for(int var5 = 0; var6.hasNext(); ++var4) {
         Key var7 = (Key)var6.next();
         var1[var4] = var7.mFramePosition + var7.mType * 1000;
         float var3 = (float)var7.mFramePosition / 100.0F;
         this.mSpline[0].getPos((double)var3, this.mInterpolateData);
         this.mStartMotionPath.getCenter(this.mInterpolateVariables, this.mInterpolateData, var2, var5);
         var5 += 2;
      }

      return var4;
   }

   boolean interpolate(View var1, float var2, long var3, KeyCache var5) {
      float var8 = this.getAdjustedPosition(var2, (float[])null);
      HashMap var26 = this.mAttributesMap;
      if (var26 != null) {
         Iterator var34 = var26.values().iterator();

         while(var34.hasNext()) {
            ((SplineSet)var34.next()).setProperty(var1, var8);
         }
      }

      var26 = this.mTimeCycleAttributesMap;
      boolean var24;
      Iterator var27;
      TimeCycleSplineSet.PathRotate var35;
      if (var26 != null) {
         var27 = var26.values().iterator();
         var35 = null;
         var24 = false;

         while(var27.hasNext()) {
            TimeCycleSplineSet var28 = (TimeCycleSplineSet)var27.next();
            if (var28 instanceof TimeCycleSplineSet.PathRotate) {
               var35 = (TimeCycleSplineSet.PathRotate)var28;
            } else {
               var24 |= var28.setProperty(var1, var8, var3, var5);
            }
         }
      } else {
         var35 = null;
         var24 = false;
      }

      CurveFit[] var36 = this.mSpline;
      int var20;
      boolean var25;
      if (var36 != null) {
         CurveFit var37 = var36[0];
         double var6 = (double)var8;
         var37.getPos(var6, this.mInterpolateData);
         this.mSpline[0].getSlope(var6, this.mInterpolateVelocity);
         var37 = this.mArcSpline;
         if (var37 != null) {
            double[] var38 = this.mInterpolateData;
            if (var38.length > 0) {
               var37.getPos(var6, var38);
               this.mArcSpline.getSlope(var6, this.mInterpolateVelocity);
            }
         }

         this.mStartMotionPath.setView(var1, this.mInterpolateVariables, this.mInterpolateData, this.mInterpolateVelocity, (double[])null);
         HashMap var39 = this.mAttributesMap;
         if (var39 != null) {
            var27 = var39.values().iterator();

            while(var27.hasNext()) {
               SplineSet var41 = (SplineSet)var27.next();
               if (var41 instanceof SplineSet.PathRotate) {
                  SplineSet.PathRotate var44 = (SplineSet.PathRotate)var41;
                  double[] var29 = this.mInterpolateVelocity;
                  var44.setPathRotate(var1, var8, var29[0], var29[1]);
               }
            }
         }

         if (var35 != null) {
            double[] var43 = this.mInterpolateVelocity;
            var24 |= var35.setPathRotate(var1, var5, var8, var3, var43[0], var43[1]);
         }

         var20 = 1;

         label85:
         while(true) {
            CurveFit[] var30 = this.mSpline;
            if (var20 >= var30.length) {
               if (this.mStartPoint.mVisibilityMode == 0) {
                  if (var8 <= 0.0F) {
                     var1.setVisibility(this.mStartPoint.visibility);
                  } else if (var8 >= 1.0F) {
                     var1.setVisibility(this.mEndPoint.visibility);
                  } else if (this.mEndPoint.visibility != this.mStartPoint.visibility) {
                     var1.setVisibility(0);
                  }
               }

               var25 = var24;
               if (this.mKeyTriggers != null) {
                  var20 = 0;

                  while(true) {
                     KeyTrigger[] var31 = this.mKeyTriggers;
                     var25 = var24;
                     if (var20 >= var31.length) {
                        break label85;
                     }

                     var31[var20].conditionallyFire(var8, var1);
                     ++var20;
                  }
               }
               break;
            }

            var30[var20].getPos(var6, this.mValuesBuff);
            ((ConstraintAttribute)this.mStartMotionPath.attributes.get(this.mAttributeNames[var20 - 1])).setInterpolatedValue(var1, this.mValuesBuff);
            ++var20;
         }
      } else {
         float var19 = this.mStartMotionPath.x;
         float var18 = this.mEndMotionPath.x;
         float var17 = this.mStartMotionPath.x;
         float var15 = this.mStartMotionPath.y;
         float var14 = this.mEndMotionPath.y;
         float var16 = this.mStartMotionPath.y;
         float var12 = this.mStartMotionPath.width;
         float var13 = this.mEndMotionPath.width;
         var2 = this.mStartMotionPath.width;
         float var11 = this.mStartMotionPath.height;
         float var9 = this.mEndMotionPath.height;
         float var10 = this.mStartMotionPath.height;
         var17 = var19 + (var18 - var17) * var8 + 0.5F;
         int var21 = (int)var17;
         var14 = var15 + (var14 - var16) * var8 + 0.5F;
         var20 = (int)var14;
         int var22 = (int)(var17 + var12 + (var13 - var2) * var8);
         int var23 = (int)(var14 + var11 + (var9 - var10) * var8);
         if (this.mEndMotionPath.width != this.mStartMotionPath.width || this.mEndMotionPath.height != this.mStartMotionPath.height) {
            var1.measure(MeasureSpec.makeMeasureSpec(var22 - var21, 1073741824), MeasureSpec.makeMeasureSpec(var23 - var20, 1073741824));
         }

         var1.layout(var21, var20, var22, var23);
         var25 = var24;
      }

      HashMap var32 = this.mCycleMap;
      if (var32 != null) {
         Iterator var33 = var32.values().iterator();

         while(var33.hasNext()) {
            KeyCycleOscillator var40 = (KeyCycleOscillator)var33.next();
            if (var40 instanceof KeyCycleOscillator.PathRotateSet) {
               KeyCycleOscillator.PathRotateSet var45 = (KeyCycleOscillator.PathRotateSet)var40;
               double[] var42 = this.mInterpolateVelocity;
               var45.setPathRotate(var1, var8, var42[0], var42[1]);
            } else {
               var40.setProperty(var1, var8);
            }
         }
      }

      return var25;
   }

   String name() {
      return this.mView.getContext().getResources().getResourceEntryName(this.mView.getId());
   }

   void positionKeyframe(View var1, KeyPositionBase var2, float var3, float var4, String[] var5, float[] var6) {
      RectF var7 = new RectF();
      var7.left = this.mStartMotionPath.x;
      var7.top = this.mStartMotionPath.y;
      var7.right = var7.left + this.mStartMotionPath.width;
      var7.bottom = var7.top + this.mStartMotionPath.height;
      RectF var8 = new RectF();
      var8.left = this.mEndMotionPath.x;
      var8.top = this.mEndMotionPath.y;
      var8.right = var8.left + this.mEndMotionPath.width;
      var8.bottom = var8.top + this.mEndMotionPath.height;
      var2.positionAttributes(var1, var7, var8, var3, var4, var5, var6);
   }

   public void setDrawPath(int var1) {
      this.mStartMotionPath.mDrawPath = var1;
   }

   void setEndState(ConstraintWidget var1, ConstraintSet var2) {
      this.mEndMotionPath.time = 1.0F;
      this.mEndMotionPath.position = 1.0F;
      this.readView(this.mEndMotionPath);
      this.mEndMotionPath.setBounds((float)var1.getX(), (float)var1.getY(), (float)var1.getWidth(), (float)var1.getHeight());
      this.mEndMotionPath.applyParameters(var2.getParameters(this.mId));
      this.mEndPoint.setState(var1, var2, this.mId);
   }

   public void setPathMotionArc(int var1) {
      this.mPathMotionArc = var1;
   }

   void setStartCurrentState(View var1) {
      this.mStartMotionPath.time = 0.0F;
      this.mStartMotionPath.position = 0.0F;
      this.mStartMotionPath.setBounds(var1.getX(), var1.getY(), (float)var1.getWidth(), (float)var1.getHeight());
      this.mStartPoint.setState(var1);
   }

   void setStartState(ConstraintWidget var1, ConstraintSet var2) {
      this.mStartMotionPath.time = 0.0F;
      this.mStartMotionPath.position = 0.0F;
      this.readView(this.mStartMotionPath);
      this.mStartMotionPath.setBounds((float)var1.getX(), (float)var1.getY(), (float)var1.getWidth(), (float)var1.getHeight());
      ConstraintSet.Constraint var3 = var2.getParameters(this.mId);
      this.mStartMotionPath.applyParameters(var3);
      this.mMotionStagger = var3.motion.mMotionStagger;
      this.mStartPoint.setState(var1, var2, this.mId);
   }

   public void setView(View var1) {
      this.mView = var1;
      this.mId = var1.getId();
      ViewGroup.LayoutParams var2 = var1.getLayoutParams();
      if (var2 instanceof ConstraintLayout.LayoutParams) {
         this.mConstraintTag = ((ConstraintLayout.LayoutParams)var2).getConstraintTag();
      }

   }

   public void setup(int var1, int var2, float var3, long var4) {
      Class var16 = Double.TYPE;
      new HashSet();
      HashSet var17 = new HashSet();
      HashSet var13 = new HashSet();
      HashSet var15 = new HashSet();
      HashMap var14 = new HashMap();
      if (this.mPathMotionArc != Key.UNSET) {
         this.mStartMotionPath.mPathMotionArc = this.mPathMotionArc;
      }

      this.mStartPoint.different(this.mEndPoint, var13);
      ArrayList var11 = this.mKeyList;
      ArrayList var12;
      Iterator var18;
      if (var11 != null) {
         var18 = var11.iterator();
         var11 = null;

         while(true) {
            var12 = var11;
            if (!var18.hasNext()) {
               break;
            }

            Key var19 = (Key)var18.next();
            if (var19 instanceof KeyPosition) {
               KeyPosition var24 = (KeyPosition)var19;
               this.insertKey(new MotionPaths(var1, var2, var24, this.mStartMotionPath, this.mEndMotionPath));
               if (var24.mCurveFit != Key.UNSET) {
                  this.mCurveFitType = var24.mCurveFit;
               }
            } else if (var19 instanceof KeyCycle) {
               var19.getAttributeNames(var15);
            } else if (var19 instanceof KeyTimeCycle) {
               var19.getAttributeNames(var17);
            } else if (var19 instanceof KeyTrigger) {
               var12 = var11;
               if (var11 == null) {
                  var12 = new ArrayList();
               }

               var12.add((KeyTrigger)var19);
               var11 = var12;
            } else {
               var19.setInterpolation(var14);
               var19.getAttributeNames(var13);
            }
         }
      } else {
         var12 = null;
      }

      if (var12 != null) {
         this.mKeyTriggers = (KeyTrigger[])var12.toArray(new KeyTrigger[0]);
      }

      Key var20;
      Key var27;
      String var28;
      String var29;
      Iterator var32;
      if (!var13.isEmpty()) {
         this.mAttributesMap = new HashMap();
         var18 = var13.iterator();

         while(var18.hasNext()) {
            var29 = (String)var18.next();
            SplineSet var25;
            if (!var29.startsWith("CUSTOM,")) {
               var25 = SplineSet.makeSpline(var29);
            } else {
               SparseArray var50 = new SparseArray();
               String var21 = var29.split(",")[1];
               Iterator var22 = this.mKeyList.iterator();

               while(var22.hasNext()) {
                  var20 = (Key)var22.next();
                  if (var20.mCustomConstraints != null) {
                     ConstraintAttribute var23 = (ConstraintAttribute)var20.mCustomConstraints.get(var21);
                     if (var23 != null) {
                        var50.append(var20.mFramePosition, var23);
                     }
                  }
               }

               var25 = SplineSet.makeCustomSpline(var29, var50);
            }

            if (var25 != null) {
               var25.setType(var29);
               this.mAttributesMap.put(var29, var25);
            }
         }

         var11 = this.mKeyList;
         if (var11 != null) {
            var32 = var11.iterator();

            while(var32.hasNext()) {
               var27 = (Key)var32.next();
               if (var27 instanceof KeyAttributes) {
                  var27.addValues(this.mAttributesMap);
               }
            }
         }

         this.mStartPoint.addValues(this.mAttributesMap, 0);
         this.mEndPoint.addValues(this.mAttributesMap, 100);

         for(var32 = this.mAttributesMap.keySet().iterator(); var32.hasNext(); ((SplineSet)this.mAttributesMap.get(var28)).setup(var1)) {
            var28 = (String)var32.next();
            if (var14.containsKey(var28)) {
               var1 = (Integer)var14.get(var28);
            } else {
               var1 = 0;
            }
         }
      }

      Iterator var38;
      if (!var17.isEmpty()) {
         if (this.mTimeCycleAttributesMap == null) {
            this.mTimeCycleAttributesMap = new HashMap();
         }

         var32 = var17.iterator();

         label328:
         while(true) {
            String var42;
            do {
               if (!var32.hasNext()) {
                  var11 = this.mKeyList;
                  if (var11 != null) {
                     var38 = var11.iterator();

                     while(var38.hasNext()) {
                        Key var37 = (Key)var38.next();
                        if (var37 instanceof KeyTimeCycle) {
                           ((KeyTimeCycle)var37).addTimeValues(this.mTimeCycleAttributesMap);
                        }
                     }
                  }

                  for(var38 = this.mTimeCycleAttributesMap.keySet().iterator(); var38.hasNext(); ((TimeCycleSplineSet)this.mTimeCycleAttributesMap.get(var29)).setup(var1)) {
                     var29 = (String)var38.next();
                     if (var14.containsKey(var29)) {
                        var1 = (Integer)var14.get(var29);
                     } else {
                        var1 = 0;
                     }
                  }
                  break label328;
               }

               var42 = (String)var32.next();
            } while(this.mTimeCycleAttributesMap.containsKey(var42));

            TimeCycleSplineSet var33;
            if (!var42.startsWith("CUSTOM,")) {
               var33 = TimeCycleSplineSet.makeSpline(var42, var4);
            } else {
               SparseArray var31 = new SparseArray();
               String var47 = var42.split(",")[1];
               Iterator var58 = this.mKeyList.iterator();

               while(var58.hasNext()) {
                  var20 = (Key)var58.next();
                  if (var20.mCustomConstraints != null) {
                     ConstraintAttribute var52 = (ConstraintAttribute)var20.mCustomConstraints.get(var47);
                     if (var52 != null) {
                        var31.append(var20.mFramePosition, var52);
                     }
                  }
               }

               var33 = TimeCycleSplineSet.makeCustomSpline(var42, var31);
            }

            if (var33 != null) {
               var33.setType(var42);
               this.mTimeCycleAttributesMap.put(var42, var33);
            }
         }
      }

      int var9 = this.mMotionPaths.size() + 2;
      MotionPaths[] var44 = new MotionPaths[var9];
      var44[0] = this.mStartMotionPath;
      var44[var9 - 1] = this.mEndMotionPath;
      if (this.mMotionPaths.size() > 0 && this.mCurveFitType == -1) {
         this.mCurveFitType = 0;
      }

      var38 = this.mMotionPaths.iterator();

      for(var1 = 1; var38.hasNext(); ++var1) {
         var44[var1] = (MotionPaths)var38.next();
      }

      HashSet var41 = new HashSet();
      var18 = this.mEndMotionPath.attributes.keySet().iterator();

      StringBuilder var39;
      while(var18.hasNext()) {
         String var30 = (String)var18.next();
         if (this.mStartMotionPath.attributes.containsKey(var30)) {
            var39 = new StringBuilder();
            var39.append("CUSTOM,");
            var39.append(var30);
            if (!var13.contains(var39.toString())) {
               var41.add(var30);
            }
         }
      }

      String[] var43 = (String[])var41.toArray(new String[0]);
      this.mAttributeNames = var43;
      this.mAttributeInterpCount = new int[var43.length];
      var1 = 0;

      while(true) {
         var43 = this.mAttributeNames;
         int[] var40;
         if (var1 >= var43.length) {
            boolean var10;
            if (var44[0].mPathMotionArc != Key.UNSET) {
               var10 = true;
            } else {
               var10 = false;
            }

            int var8 = 18 + this.mAttributeNames.length;
            boolean[] var46 = new boolean[var8];

            for(var1 = 1; var1 < var9; ++var1) {
               var44[var1].different(var44[var1 - 1], var46, this.mAttributeNames, var10);
            }

            var1 = 1;

            int var7;
            for(var7 = 0; var1 < var8; var7 = var2) {
               var2 = var7;
               if (var46[var1]) {
                  var2 = var7 + 1;
               }

               ++var1;
            }

            var40 = new int[var7];
            this.mInterpolateVariables = var40;
            this.mInterpolateData = new double[var40.length];
            this.mInterpolateVelocity = new double[var40.length];
            var1 = 1;

            for(var2 = 0; var1 < var8; var2 = var7) {
               var7 = var2;
               if (var46[var1]) {
                  this.mInterpolateVariables[var2] = var1;
                  var7 = var2 + 1;
               }

               ++var1;
            }

            double[][] var54 = (double[][])Array.newInstance(var16, new int[]{var9, this.mInterpolateVariables.length});
            double[] var51 = new double[var9];

            for(var1 = 0; var1 < var9; ++var1) {
               var44[var1].fillStandard(var54[var1], this.mInterpolateVariables);
               var51[var1] = (double)var44[var1].time;
            }

            var1 = 0;

            while(true) {
               int[] var48 = this.mInterpolateVariables;
               if (var1 >= var48.length) {
                  this.mSpline = new CurveFit[this.mAttributeNames.length + 1];
                  var1 = 0;

                  while(true) {
                     var43 = this.mAttributeNames;
                     double[][] var34;
                     if (var1 >= var43.length) {
                        this.mSpline[0] = CurveFit.get(this.mCurveFitType, var51, var54);
                        if (var44[0].mPathMotionArc != Key.UNSET) {
                           var40 = new int[var9];
                           double[] var59 = new double[var9];
                           var34 = (double[][])Array.newInstance(var16, new int[]{var9, 2});

                           for(var1 = 0; var1 < var9; ++var1) {
                              var40[var1] = var44[var1].mPathMotionArc;
                              var59[var1] = (double)var44[var1].time;
                              var34[var1][0] = (double)var44[var1].x;
                              var34[var1][1] = (double)var44[var1].y;
                           }

                           this.mArcSpline = CurveFit.getArc(var40, var59, var34);
                        }

                        var3 = Float.NaN;
                        this.mCycleMap = new HashMap();
                        if (this.mKeyList != null) {
                           var32 = var15.iterator();

                           while(var32.hasNext()) {
                              var28 = (String)var32.next();
                              KeyCycleOscillator var36 = KeyCycleOscillator.makeSpline(var28);
                              if (var36 != null) {
                                 float var6 = var3;
                                 if (var36.variesByPath()) {
                                    var6 = var3;
                                    if (Float.isNaN(var3)) {
                                       var6 = this.getPreCycleDistance();
                                    }
                                 }

                                 var36.setType(var28);
                                 this.mCycleMap.put(var28, var36);
                                 var3 = var6;
                              }
                           }

                           var32 = this.mKeyList.iterator();

                           while(var32.hasNext()) {
                              var27 = (Key)var32.next();
                              if (var27 instanceof KeyCycle) {
                                 ((KeyCycle)var27).addCycleValues(this.mCycleMap);
                              }
                           }

                           var38 = this.mCycleMap.values().iterator();

                           while(var38.hasNext()) {
                              ((KeyCycleOscillator)var38.next()).setup(var3);
                           }
                        }

                        return;
                     }

                     double[][] var45 = (double[][])null;
                     String var56 = var43[var1];
                     double[] var26 = null;
                     double[][] var55 = null;
                     var2 = 0;

                     for(var8 = 0; var2 < var9; var55 = var45) {
                        double[] var35 = var26;
                        var7 = var8;
                        var45 = var55;
                        if (var44[var2].hasCustomData(var56)) {
                           var45 = var55;
                           if (var55 == null) {
                              var26 = new double[var9];
                              var45 = (double[][])Array.newInstance(var16, new int[]{var9, var44[var2].getCustomDataCount(var56)});
                           }

                           var26[var8] = (double)var44[var2].time;
                           var44[var2].getCustomData(var56, var45[var8], 0);
                           var7 = var8 + 1;
                           var35 = var26;
                        }

                        ++var2;
                        var26 = var35;
                        var8 = var7;
                     }

                     double[] var53 = Arrays.copyOf(var26, var8);
                     var34 = (double[][])Arrays.copyOf(var55, var8);
                     CurveFit[] var57 = this.mSpline;
                     ++var1;
                     var57[var1] = CurveFit.get(this.mCurveFitType, var53, var34);
                  }
               }

               if (var48[var1] < MotionPaths.names.length) {
                  StringBuilder var49 = new StringBuilder();
                  var49.append(MotionPaths.names[this.mInterpolateVariables[var1]]);
                  var49.append(" [");
                  var28 = var49.toString();

                  for(var2 = 0; var2 < var9; ++var2) {
                     var39 = new StringBuilder();
                     var39.append(var28);
                     var39.append(var54[var2][var1]);
                     var28 = var39.toString();
                  }
               }

               ++var1;
            }
         }

         var28 = var43[var1];
         this.mAttributeInterpCount[var1] = 0;

         for(var2 = 0; var2 < var9; ++var2) {
            if (var44[var2].attributes.containsKey(var28)) {
               var40 = this.mAttributeInterpCount;
               var40[var1] += ((ConstraintAttribute)var44[var2].attributes.get(var28)).noOfInterpValues();
               break;
            }
         }

         ++var1;
      }
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(" start: x: ");
      var1.append(this.mStartMotionPath.x);
      var1.append(" y: ");
      var1.append(this.mStartMotionPath.y);
      var1.append(" end: x: ");
      var1.append(this.mEndMotionPath.x);
      var1.append(" y: ");
      var1.append(this.mEndMotionPath.y);
      return var1.toString();
   }
}
