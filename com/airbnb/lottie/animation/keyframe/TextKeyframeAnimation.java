package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;

public class TextKeyframeAnimation extends KeyframeAnimation<DocumentData> {
   public TextKeyframeAnimation(List<Keyframe<DocumentData>> var1) {
      super(var1);
   }

   DocumentData getValue(Keyframe<DocumentData> var1, float var2) {
      return var2 == 1.0F && var1.endValue != null ? (DocumentData)var1.endValue : (DocumentData)var1.startValue;
   }
}
