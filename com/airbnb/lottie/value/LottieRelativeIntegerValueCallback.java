package com.airbnb.lottie.value;

import com.airbnb.lottie.utils.MiscUtils;

public class LottieRelativeIntegerValueCallback extends LottieValueCallback<Integer> {
   public Integer getOffset(LottieFrameInfo<Integer> var1) {
      if (this.value != null) {
         return (Integer)this.value;
      } else {
         throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
      }
   }

   public Integer getValue(LottieFrameInfo<Integer> var1) {
      return MiscUtils.lerp((Integer)var1.getStartValue(), (Integer)var1.getEndValue(), var1.getInterpolatedKeyframeProgress()) + this.getOffset(var1);
   }
}
