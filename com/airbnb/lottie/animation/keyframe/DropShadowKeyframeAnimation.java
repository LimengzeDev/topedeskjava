package com.airbnb.lottie.animation.keyframe;

import android.graphics.Color;
import android.graphics.Paint;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.parser.DropShadowEffect;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;

public class DropShadowKeyframeAnimation implements BaseKeyframeAnimation.AnimationListener {
   private static final double DEG_TO_RAD = 0.017453292519943295;
   private final BaseKeyframeAnimation<Integer, Integer> color;
   private final BaseKeyframeAnimation<Float, Float> direction;
   private final BaseKeyframeAnimation<Float, Float> distance;
   private boolean isDirty = true;
   private final BaseKeyframeAnimation.AnimationListener listener;
   private final BaseKeyframeAnimation<Float, Float> opacity;
   private final BaseKeyframeAnimation<Float, Float> radius;

   public DropShadowKeyframeAnimation(BaseKeyframeAnimation.AnimationListener var1, BaseLayer var2, DropShadowEffect var3) {
      this.listener = var1;
      BaseKeyframeAnimation var4 = var3.getColor().createAnimation();
      this.color = var4;
      var4.addUpdateListener(this);
      var2.addAnimation(var4);
      var4 = var3.getOpacity().createAnimation();
      this.opacity = var4;
      var4.addUpdateListener(this);
      var2.addAnimation(var4);
      var4 = var3.getDirection().createAnimation();
      this.direction = var4;
      var4.addUpdateListener(this);
      var2.addAnimation(var4);
      var4 = var3.getDistance().createAnimation();
      this.distance = var4;
      var4.addUpdateListener(this);
      var2.addAnimation(var4);
      var4 = var3.getRadius().createAnimation();
      this.radius = var4;
      var4.addUpdateListener(this);
      var2.addAnimation(var4);
   }

   public void applyTo(Paint var1) {
      if (this.isDirty) {
         this.isDirty = false;
         double var2 = (double)(Float)this.direction.getValue() * 0.017453292519943295;
         float var4 = (Float)this.distance.getValue();
         float var6 = (float)Math.sin(var2);
         float var5 = (float)Math.cos(var2 + Math.PI);
         int var7 = (Integer)this.color.getValue();
         var7 = Color.argb(Math.round((Float)this.opacity.getValue()), Color.red(var7), Color.green(var7), Color.blue(var7));
         var1.setShadowLayer((Float)this.radius.getValue(), var6 * var4, var5 * var4, var7);
      }
   }

   public void onValueChanged() {
      this.isDirty = true;
      this.listener.onValueChanged();
   }

   public void setColorCallback(LottieValueCallback<Integer> var1) {
      this.color.setValueCallback(var1);
   }

   public void setDirectionCallback(LottieValueCallback<Float> var1) {
      this.direction.setValueCallback(var1);
   }

   public void setDistanceCallback(LottieValueCallback<Float> var1) {
      this.distance.setValueCallback(var1);
   }

   public void setOpacityCallback(LottieValueCallback<Float> var1) {
      if (var1 == null) {
         this.opacity.setValueCallback((LottieValueCallback)null);
      } else {
         this.opacity.setValueCallback(new LottieValueCallback<Float>(this, var1) {
            final DropShadowKeyframeAnimation this$0;
            final LottieValueCallback val$callback;

            {
               this.this$0 = var1;
               this.val$callback = var2;
            }

            public Float getValue(LottieFrameInfo<Float> var1) {
               Float var2 = (Float)this.val$callback.getValue(var1);
               return var2 == null ? null : var2 * 2.55F;
            }
         });
      }
   }

   public void setRadiusCallback(LottieValueCallback<Float> var1) {
      this.radius.setValueCallback(var1);
   }
}
