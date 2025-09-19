package com.airbnb.lottie.model.animatable;

import android.graphics.PointF;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.PathKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.PointKeyframeAnimation;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;

public class AnimatablePathValue implements AnimatableValue<PointF, PointF> {
   private final List<Keyframe<PointF>> keyframes;

   public AnimatablePathValue(List<Keyframe<PointF>> var1) {
      this.keyframes = var1;
   }

   public BaseKeyframeAnimation<PointF, PointF> createAnimation() {
      return (BaseKeyframeAnimation)(((Keyframe)this.keyframes.get(0)).isStatic() ? new PointKeyframeAnimation(this.keyframes) : new PathKeyframeAnimation(this.keyframes));
   }

   public List<Keyframe<PointF>> getKeyframes() {
      return this.keyframes;
   }

   public boolean isStatic() {
      int var1 = this.keyframes.size();
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 == 1) {
         var2 = var3;
         if (((Keyframe)this.keyframes.get(0)).isStatic()) {
            var2 = true;
         }
      }

      return var2;
   }
}
