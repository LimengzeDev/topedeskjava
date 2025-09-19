package com.airbnb.lottie.model.animatable;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;

public class AnimatableFloatValue extends BaseAnimatableValue<Float, Float> {
   public AnimatableFloatValue(List<Keyframe<Float>> var1) {
      super(var1);
   }

   public BaseKeyframeAnimation<Float, Float> createAnimation() {
      return new FloatKeyframeAnimation(this.keyframes);
   }
}
