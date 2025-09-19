package com.airbnb.lottie.animation.keyframe;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.ScaleXY;
import java.util.Collections;

public class TransformKeyframeAnimation {
   private BaseKeyframeAnimation<PointF, PointF> anchorPoint;
   private BaseKeyframeAnimation<?, Float> endOpacity;
   private final Matrix matrix = new Matrix();
   private BaseKeyframeAnimation<Integer, Integer> opacity;
   private BaseKeyframeAnimation<?, PointF> position;
   private BaseKeyframeAnimation<Float, Float> rotation;
   private BaseKeyframeAnimation<ScaleXY, ScaleXY> scale;
   private FloatKeyframeAnimation skew;
   private FloatKeyframeAnimation skewAngle;
   private final Matrix skewMatrix1;
   private final Matrix skewMatrix2;
   private final Matrix skewMatrix3;
   private final float[] skewValues;
   private BaseKeyframeAnimation<?, Float> startOpacity;

   public TransformKeyframeAnimation(AnimatableTransform var1) {
      BaseKeyframeAnimation var2;
      if (var1.getAnchorPoint() == null) {
         var2 = null;
      } else {
         var2 = var1.getAnchorPoint().createAnimation();
      }

      this.anchorPoint = var2;
      if (var1.getPosition() == null) {
         var2 = null;
      } else {
         var2 = var1.getPosition().createAnimation();
      }

      this.position = var2;
      if (var1.getScale() == null) {
         var2 = null;
      } else {
         var2 = var1.getScale().createAnimation();
      }

      this.scale = var2;
      if (var1.getRotation() == null) {
         var2 = null;
      } else {
         var2 = var1.getRotation().createAnimation();
      }

      this.rotation = var2;
      FloatKeyframeAnimation var3;
      if (var1.getSkew() == null) {
         var3 = null;
      } else {
         var3 = (FloatKeyframeAnimation)var1.getSkew().createAnimation();
      }

      this.skew = var3;
      if (var3 != null) {
         this.skewMatrix1 = new Matrix();
         this.skewMatrix2 = new Matrix();
         this.skewMatrix3 = new Matrix();
         this.skewValues = new float[9];
      } else {
         this.skewMatrix1 = null;
         this.skewMatrix2 = null;
         this.skewMatrix3 = null;
         this.skewValues = null;
      }

      if (var1.getSkewAngle() == null) {
         var3 = null;
      } else {
         var3 = (FloatKeyframeAnimation)var1.getSkewAngle().createAnimation();
      }

      this.skewAngle = var3;
      if (var1.getOpacity() != null) {
         this.opacity = var1.getOpacity().createAnimation();
      }

      if (var1.getStartOpacity() != null) {
         this.startOpacity = var1.getStartOpacity().createAnimation();
      } else {
         this.startOpacity = null;
      }

      if (var1.getEndOpacity() != null) {
         this.endOpacity = var1.getEndOpacity().createAnimation();
      } else {
         this.endOpacity = null;
      }

   }

   private void clearSkewValues() {
      for(int var1 = 0; var1 < 9; ++var1) {
         this.skewValues[var1] = 0.0F;
      }

   }

   public void addAnimationsToLayer(BaseLayer var1) {
      var1.addAnimation(this.opacity);
      var1.addAnimation(this.startOpacity);
      var1.addAnimation(this.endOpacity);
      var1.addAnimation(this.anchorPoint);
      var1.addAnimation(this.position);
      var1.addAnimation(this.scale);
      var1.addAnimation(this.rotation);
      var1.addAnimation(this.skew);
      var1.addAnimation(this.skewAngle);
   }

   public void addListener(BaseKeyframeAnimation.AnimationListener var1) {
      BaseKeyframeAnimation var2 = this.opacity;
      if (var2 != null) {
         var2.addUpdateListener(var1);
      }

      var2 = this.startOpacity;
      if (var2 != null) {
         var2.addUpdateListener(var1);
      }

      var2 = this.endOpacity;
      if (var2 != null) {
         var2.addUpdateListener(var1);
      }

      var2 = this.anchorPoint;
      if (var2 != null) {
         var2.addUpdateListener(var1);
      }

      var2 = this.position;
      if (var2 != null) {
         var2.addUpdateListener(var1);
      }

      var2 = this.scale;
      if (var2 != null) {
         var2.addUpdateListener(var1);
      }

      var2 = this.rotation;
      if (var2 != null) {
         var2.addUpdateListener(var1);
      }

      FloatKeyframeAnimation var3 = this.skew;
      if (var3 != null) {
         var3.addUpdateListener(var1);
      }

      var3 = this.skewAngle;
      if (var3 != null) {
         var3.addUpdateListener(var1);
      }

   }

   public <T> boolean applyValueCallback(T var1, LottieValueCallback<T> var2) {
      BaseKeyframeAnimation var4;
      if (var1 == LottieProperty.TRANSFORM_ANCHOR_POINT) {
         var4 = this.anchorPoint;
         if (var4 == null) {
            this.anchorPoint = new ValueCallbackKeyframeAnimation(var2, new PointF());
         } else {
            var4.setValueCallback(var2);
         }
      } else if (var1 == LottieProperty.TRANSFORM_POSITION) {
         var4 = this.position;
         if (var4 == null) {
            this.position = new ValueCallbackKeyframeAnimation(var2, new PointF());
         } else {
            var4.setValueCallback(var2);
         }
      } else {
         BaseKeyframeAnimation var3;
         if (var1 == LottieProperty.TRANSFORM_POSITION_X) {
            var3 = this.position;
            if (var3 instanceof SplitDimensionPathKeyframeAnimation) {
               ((SplitDimensionPathKeyframeAnimation)var3).setXValueCallback(var2);
               return true;
            }
         }

         if (var1 == LottieProperty.TRANSFORM_POSITION_Y) {
            var3 = this.position;
            if (var3 instanceof SplitDimensionPathKeyframeAnimation) {
               ((SplitDimensionPathKeyframeAnimation)var3).setYValueCallback(var2);
               return true;
            }
         }

         if (var1 == LottieProperty.TRANSFORM_SCALE) {
            var4 = this.scale;
            if (var4 == null) {
               this.scale = new ValueCallbackKeyframeAnimation(var2, new ScaleXY());
            } else {
               var4.setValueCallback(var2);
            }
         } else if (var1 == LottieProperty.TRANSFORM_ROTATION) {
            var4 = this.rotation;
            if (var4 == null) {
               this.rotation = new ValueCallbackKeyframeAnimation(var2, 0.0F);
            } else {
               var4.setValueCallback(var2);
            }
         } else if (var1 == LottieProperty.TRANSFORM_OPACITY) {
            var4 = this.opacity;
            if (var4 == null) {
               this.opacity = new ValueCallbackKeyframeAnimation(var2, 100);
            } else {
               var4.setValueCallback(var2);
            }
         } else if (var1 == LottieProperty.TRANSFORM_START_OPACITY) {
            var4 = this.startOpacity;
            if (var4 == null) {
               this.startOpacity = new ValueCallbackKeyframeAnimation(var2, 100.0F);
            } else {
               var4.setValueCallback(var2);
            }
         } else if (var1 == LottieProperty.TRANSFORM_END_OPACITY) {
            var4 = this.endOpacity;
            if (var4 == null) {
               this.endOpacity = new ValueCallbackKeyframeAnimation(var2, 100.0F);
            } else {
               var4.setValueCallback(var2);
            }
         } else if (var1 == LottieProperty.TRANSFORM_SKEW) {
            if (this.skew == null) {
               this.skew = new FloatKeyframeAnimation(Collections.singletonList(new Keyframe(0.0F)));
            }

            this.skew.setValueCallback(var2);
         } else {
            if (var1 != LottieProperty.TRANSFORM_SKEW_ANGLE) {
               return false;
            }

            if (this.skewAngle == null) {
               this.skewAngle = new FloatKeyframeAnimation(Collections.singletonList(new Keyframe(0.0F)));
            }

            this.skewAngle.setValueCallback(var2);
         }
      }

      return true;
   }

   public BaseKeyframeAnimation<?, Float> getEndOpacity() {
      return this.endOpacity;
   }

   public Matrix getMatrix() {
      this.matrix.reset();
      BaseKeyframeAnimation var5 = this.position;
      PointF var7;
      if (var5 != null) {
         var7 = (PointF)var5.getValue();
         if (var7.x != 0.0F || var7.y != 0.0F) {
            this.matrix.preTranslate(var7.x, var7.y);
         }
      }

      var5 = this.rotation;
      float var1;
      if (var5 != null) {
         if (var5 instanceof ValueCallbackKeyframeAnimation) {
            var1 = (Float)var5.getValue();
         } else {
            var1 = ((FloatKeyframeAnimation)var5).getFloatValue();
         }

         if (var1 != 0.0F) {
            this.matrix.preRotate(var1);
         }
      }

      FloatKeyframeAnimation var8 = this.skew;
      if (var8 != null) {
         FloatKeyframeAnimation var6 = this.skewAngle;
         if (var6 == null) {
            var1 = 0.0F;
         } else {
            var1 = (float)Math.cos(Math.toRadians((double)(-var6.getFloatValue() + 90.0F)));
         }

         var6 = this.skewAngle;
         float var2;
         if (var6 == null) {
            var2 = 1.0F;
         } else {
            var2 = (float)Math.sin(Math.toRadians((double)(-var6.getFloatValue() + 90.0F)));
         }

         float var4 = (float)Math.tan(Math.toRadians((double)var8.getFloatValue()));
         this.clearSkewValues();
         float[] var9 = this.skewValues;
         var9[0] = var1;
         var9[1] = var2;
         float var3 = -var2;
         var9[3] = var3;
         var9[4] = var1;
         var9[8] = 1.0F;
         this.skewMatrix1.setValues(var9);
         this.clearSkewValues();
         var9 = this.skewValues;
         var9[0] = 1.0F;
         var9[3] = var4;
         var9[4] = 1.0F;
         var9[8] = 1.0F;
         this.skewMatrix2.setValues(var9);
         this.clearSkewValues();
         var9 = this.skewValues;
         var9[0] = var1;
         var9[1] = var3;
         var9[3] = var2;
         var9[4] = var1;
         var9[8] = 1.0F;
         this.skewMatrix3.setValues(var9);
         this.skewMatrix2.preConcat(this.skewMatrix1);
         this.skewMatrix3.preConcat(this.skewMatrix2);
         this.matrix.preConcat(this.skewMatrix3);
      }

      var5 = this.scale;
      if (var5 != null) {
         ScaleXY var10 = (ScaleXY)var5.getValue();
         if (var10.getScaleX() != 1.0F || var10.getScaleY() != 1.0F) {
            this.matrix.preScale(var10.getScaleX(), var10.getScaleY());
         }
      }

      var5 = this.anchorPoint;
      if (var5 != null) {
         var7 = (PointF)var5.getValue();
         if (var7.x != 0.0F || var7.y != 0.0F) {
            this.matrix.preTranslate(-var7.x, -var7.y);
         }
      }

      return this.matrix;
   }

   public Matrix getMatrixForRepeater(float var1) {
      BaseKeyframeAnimation var9 = this.position;
      Object var11 = null;
      PointF var15;
      if (var9 == null) {
         var15 = null;
      } else {
         var15 = (PointF)var9.getValue();
      }

      BaseKeyframeAnimation var10 = this.scale;
      ScaleXY var12;
      if (var10 == null) {
         var12 = null;
      } else {
         var12 = (ScaleXY)var10.getValue();
      }

      this.matrix.reset();
      if (var15 != null) {
         this.matrix.preTranslate(var15.x * var1, var15.y * var1);
      }

      if (var12 != null) {
         Matrix var13 = this.matrix;
         double var2 = (double)var12.getScaleX();
         double var4 = (double)var1;
         var13.preScale((float)Math.pow(var2, var4), (float)Math.pow((double)var12.getScaleY(), var4));
      }

      var9 = this.rotation;
      if (var9 != null) {
         float var8 = (Float)var9.getValue();
         var9 = this.anchorPoint;
         if (var9 == null) {
            var15 = (PointF)var11;
         } else {
            var15 = (PointF)var9.getValue();
         }

         Matrix var14 = this.matrix;
         float var7 = 0.0F;
         float var6;
         if (var15 == null) {
            var6 = 0.0F;
         } else {
            var6 = var15.x;
         }

         if (var15 != null) {
            var7 = var15.y;
         }

         var14.preRotate(var8 * var1, var6, var7);
      }

      return this.matrix;
   }

   public BaseKeyframeAnimation<?, Integer> getOpacity() {
      return this.opacity;
   }

   public BaseKeyframeAnimation<?, Float> getStartOpacity() {
      return this.startOpacity;
   }

   public void setProgress(float var1) {
      BaseKeyframeAnimation var2 = this.opacity;
      if (var2 != null) {
         var2.setProgress(var1);
      }

      var2 = this.startOpacity;
      if (var2 != null) {
         var2.setProgress(var1);
      }

      var2 = this.endOpacity;
      if (var2 != null) {
         var2.setProgress(var1);
      }

      var2 = this.anchorPoint;
      if (var2 != null) {
         var2.setProgress(var1);
      }

      var2 = this.position;
      if (var2 != null) {
         var2.setProgress(var1);
      }

      var2 = this.scale;
      if (var2 != null) {
         var2.setProgress(var1);
      }

      var2 = this.rotation;
      if (var2 != null) {
         var2.setProgress(var1);
      }

      FloatKeyframeAnimation var3 = this.skew;
      if (var3 != null) {
         var3.setProgress(var1);
      }

      var3 = this.skewAngle;
      if (var3 != null) {
         var3.setProgress(var1);
      }

   }
}
