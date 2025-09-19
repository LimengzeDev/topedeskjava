package com.airbnb.lottie.value;

import com.airbnb.lottie.utils.MiscUtils;

public class LottieRelativeFloatValueCallback extends LottieValueCallback<Float> {
   public LottieRelativeFloatValueCallback() {
   }

   public LottieRelativeFloatValueCallback(Float var1) {
      super(var1);
   }

   public Float getOffset(LottieFrameInfo<Float> var1) {
      if (this.value != null) {
         return (Float)this.value;
      } else {
         throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
      }
   }

   public Float getValue(LottieFrameInfo<Float> var1) {
      return MiscUtils.lerp((Float)var1.getStartValue(), (Float)var1.getEndValue(), var1.getInterpolatedKeyframeProgress()) + this.getOffset(var1);
   }
}
