package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ColorKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.value.LottieValueCallback;

public class StrokeContent extends BaseStrokeContent {
   private final BaseKeyframeAnimation<Integer, Integer> colorAnimation;
   private BaseKeyframeAnimation<ColorFilter, ColorFilter> colorFilterAnimation;
   private final boolean hidden;
   private final BaseLayer layer;
   private final String name;

   public StrokeContent(LottieDrawable var1, BaseLayer var2, ShapeStroke var3) {
      super(var1, var2, var3.getCapType().toPaintCap(), var3.getJoinType().toPaintJoin(), var3.getMiterLimit(), var3.getOpacity(), var3.getWidth(), var3.getLineDashPattern(), var3.getDashOffset());
      this.layer = var2;
      this.name = var3.getName();
      this.hidden = var3.isHidden();
      BaseKeyframeAnimation var4 = var3.getColor().createAnimation();
      this.colorAnimation = var4;
      var4.addUpdateListener(this);
      var2.addAnimation(var4);
   }

   public <T> void addValueCallback(T var1, LottieValueCallback<T> var2) {
      super.addValueCallback(var1, var2);
      if (var1 == LottieProperty.STROKE_COLOR) {
         this.colorAnimation.setValueCallback(var2);
      } else if (var1 == LottieProperty.COLOR_FILTER) {
         BaseKeyframeAnimation var3 = this.colorFilterAnimation;
         if (var3 != null) {
            this.layer.removeAnimation(var3);
         }

         if (var2 == null) {
            this.colorFilterAnimation = null;
         } else {
            ValueCallbackKeyframeAnimation var4 = new ValueCallbackKeyframeAnimation(var2);
            this.colorFilterAnimation = var4;
            var4.addUpdateListener(this);
            this.layer.addAnimation(this.colorAnimation);
         }
      }

   }

   public void draw(Canvas var1, Matrix var2, int var3) {
      if (!this.hidden) {
         this.paint.setColor(((ColorKeyframeAnimation)this.colorAnimation).getIntValue());
         if (this.colorFilterAnimation != null) {
            this.paint.setColorFilter((ColorFilter)this.colorFilterAnimation.getValue());
         }

         super.draw(var1, var2, var3);
      }
   }

   public String getName() {
      return this.name;
   }
}
