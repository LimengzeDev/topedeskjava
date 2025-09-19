package com.airbnb.lottie.value;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.utils.MiscUtils;

public class LottieInterpolatedPointValue extends LottieInterpolatedValue<PointF> {
   private final PointF point = new PointF();

   public LottieInterpolatedPointValue(PointF var1, PointF var2) {
      super(var1, var2);
   }

   public LottieInterpolatedPointValue(PointF var1, PointF var2, Interpolator var3) {
      super(var1, var2, var3);
   }

   PointF interpolateValue(PointF var1, PointF var2, float var3) {
      this.point.set(MiscUtils.lerp(var1.x, var2.x, var3), MiscUtils.lerp(var1.y, var2.y, var3));
      return this.point;
   }
}
