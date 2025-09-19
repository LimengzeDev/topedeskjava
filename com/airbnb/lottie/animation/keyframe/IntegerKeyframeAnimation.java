package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;

public class IntegerKeyframeAnimation extends KeyframeAnimation<Integer> {
   public IntegerKeyframeAnimation(List<Keyframe<Integer>> var1) {
      super(var1);
   }

   public int getIntValue() {
      return this.getIntValue(this.getCurrentKeyframe(), this.getInterpolatedCurrentKeyframeProgress());
   }

   int getIntValue(Keyframe<Integer> var1, float var2) {
      if (var1.startValue != null && var1.endValue != null) {
         if (this.valueCallback != null) {
            Integer var3 = (Integer)this.valueCallback.getValueInternal(var1.startFrame, var1.endFrame, (Integer)var1.startValue, (Integer)var1.endValue, var2, this.getLinearCurrentKeyframeProgress(), this.getProgress());
            if (var3 != null) {
               return var3;
            }
         }

         return MiscUtils.lerp(var1.getStartValueInt(), var1.getEndValueInt(), var2);
      } else {
         throw new IllegalStateException("Missing values for keyframe.");
      }
   }

   Integer getValue(Keyframe<Integer> var1, float var2) {
      return this.getIntValue(var1, var2);
   }
}
