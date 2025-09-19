package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.Collections;

public class SplitDimensionPathKeyframeAnimation extends BaseKeyframeAnimation<PointF, PointF> {
   private final PointF point = new PointF();
   private final PointF pointWithCallbackValues = new PointF();
   private final BaseKeyframeAnimation<Float, Float> xAnimation;
   protected LottieValueCallback<Float> xValueCallback;
   private final BaseKeyframeAnimation<Float, Float> yAnimation;
   protected LottieValueCallback<Float> yValueCallback;

   public SplitDimensionPathKeyframeAnimation(BaseKeyframeAnimation<Float, Float> var1, BaseKeyframeAnimation<Float, Float> var2) {
      super(Collections.emptyList());
      this.xAnimation = var1;
      this.yAnimation = var2;
      this.setProgress(this.getProgress());
   }

   public PointF getValue() {
      return this.getValue((Keyframe)null, 0.0F);
   }

   PointF getValue(Keyframe<PointF> var1, float var2) {
      float var3;
      float var4;
      float var5;
      Float var6;
      Float var7;
      Keyframe var8;
      Float var10;
      label38: {
         LottieValueCallback var9 = this.xValueCallback;
         var7 = null;
         if (var9 != null) {
            var8 = this.xAnimation.getCurrentKeyframe();
            if (var8 != null) {
               var4 = this.xAnimation.getInterpolatedCurrentKeyframeProgress();
               var6 = var8.endFrame;
               var9 = this.xValueCallback;
               var5 = var8.startFrame;
               if (var6 == null) {
                  var3 = var8.startFrame;
               } else {
                  var3 = var6;
               }

               var10 = (Float)var9.getValueInternal(var5, var3, (Float)var8.startValue, (Float)var8.endValue, var2, var2, var4);
               break label38;
            }
         }

         var10 = null;
      }

      var6 = var7;
      if (this.yValueCallback != null) {
         var8 = this.yAnimation.getCurrentKeyframe();
         var6 = var7;
         if (var8 != null) {
            var5 = this.yAnimation.getInterpolatedCurrentKeyframeProgress();
            var7 = var8.endFrame;
            LottieValueCallback var12 = this.yValueCallback;
            var4 = var8.startFrame;
            if (var7 == null) {
               var3 = var8.startFrame;
            } else {
               var3 = var7;
            }

            var6 = (Float)var12.getValueInternal(var4, var3, (Float)var8.startValue, (Float)var8.endValue, var2, var2, var5);
         }
      }

      if (var10 == null) {
         this.pointWithCallbackValues.set(this.point.x, 0.0F);
      } else {
         this.pointWithCallbackValues.set(var10, 0.0F);
      }

      PointF var11;
      if (var6 == null) {
         var11 = this.pointWithCallbackValues;
         var11.set(var11.x, this.point.y);
      } else {
         var11 = this.pointWithCallbackValues;
         var11.set(var11.x, var6);
      }

      return this.pointWithCallbackValues;
   }

   public void setProgress(float var1) {
      this.xAnimation.setProgress(var1);
      this.yAnimation.setProgress(var1);
      this.point.set((Float)this.xAnimation.getValue(), (Float)this.yAnimation.getValue());

      for(int var2 = 0; var2 < this.listeners.size(); ++var2) {
         ((BaseKeyframeAnimation.AnimationListener)this.listeners.get(var2)).onValueChanged();
      }

   }

   public void setXValueCallback(LottieValueCallback<Float> var1) {
      LottieValueCallback var2 = this.xValueCallback;
      if (var2 != null) {
         var2.setAnimation((BaseKeyframeAnimation)null);
      }

      this.xValueCallback = var1;
      if (var1 != null) {
         var1.setAnimation(this);
      }

   }

   public void setYValueCallback(LottieValueCallback<Float> var1) {
      LottieValueCallback var2 = this.yValueCallback;
      if (var2 != null) {
         var2.setAnimation((BaseKeyframeAnimation)null);
      }

      this.yValueCallback = var1;
      if (var1 != null) {
         var1.setAnimation(this);
      }

   }
}
