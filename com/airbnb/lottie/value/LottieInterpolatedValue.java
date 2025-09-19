package com.airbnb.lottie.value;

import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

abstract class LottieInterpolatedValue<T> extends LottieValueCallback<T> {
   private final T endValue;
   private final Interpolator interpolator;
   private final T startValue;

   LottieInterpolatedValue(T var1, T var2) {
      this(var1, var2, new LinearInterpolator());
   }

   LottieInterpolatedValue(T var1, T var2, Interpolator var3) {
      this.startValue = var1;
      this.endValue = var2;
      this.interpolator = var3;
   }

   public T getValue(LottieFrameInfo<T> var1) {
      float var2 = this.interpolator.getInterpolation(var1.getOverallProgress());
      return this.interpolateValue(this.startValue, this.endValue, var2);
   }

   abstract T interpolateValue(T var1, T var2, float var3);
}
