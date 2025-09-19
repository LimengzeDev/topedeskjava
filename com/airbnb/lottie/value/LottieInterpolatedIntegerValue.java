package com.airbnb.lottie.value;

import android.view.animation.Interpolator;
import com.airbnb.lottie.utils.MiscUtils;

public class LottieInterpolatedIntegerValue extends LottieInterpolatedValue<Integer> {
   public LottieInterpolatedIntegerValue(Integer var1, Integer var2) {
      super(var1, var2);
   }

   public LottieInterpolatedIntegerValue(Integer var1, Integer var2, Interpolator var3) {
      super(var1, var2, var3);
   }

   Integer interpolateValue(Integer var1, Integer var2, float var3) {
      return MiscUtils.lerp(var1, var2, var3);
   }
}
