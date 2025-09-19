package com.airbnb.lottie.value;

import android.view.animation.Interpolator;
import com.airbnb.lottie.utils.MiscUtils;

public class LottieInterpolatedFloatValue extends LottieInterpolatedValue<Float> {
   public LottieInterpolatedFloatValue(Float var1, Float var2) {
      super(var1, var2);
   }

   public LottieInterpolatedFloatValue(Float var1, Float var2, Interpolator var3) {
      super(var1, var2, var3);
   }

   Float interpolateValue(Float var1, Float var2, float var3) {
      return MiscUtils.lerp(var1, var2, var3);
   }
}
