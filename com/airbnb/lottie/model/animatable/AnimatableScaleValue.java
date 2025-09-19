package com.airbnb.lottie.model.animatable;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ScaleKeyframeAnimation;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.ScaleXY;
import java.util.List;

public class AnimatableScaleValue extends BaseAnimatableValue<ScaleXY, ScaleXY> {
   public AnimatableScaleValue(ScaleXY var1) {
      super((Object)var1);
   }

   public AnimatableScaleValue(List<Keyframe<ScaleXY>> var1) {
      super(var1);
   }

   public BaseKeyframeAnimation<ScaleXY, ScaleXY> createAnimation() {
      return new ScaleKeyframeAnimation(this.keyframes);
   }
}
