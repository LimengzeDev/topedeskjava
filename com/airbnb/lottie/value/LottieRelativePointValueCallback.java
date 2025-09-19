package com.airbnb.lottie.value;

import android.graphics.PointF;
import com.airbnb.lottie.utils.MiscUtils;

public class LottieRelativePointValueCallback extends LottieValueCallback<PointF> {
   private final PointF point = new PointF();

   public LottieRelativePointValueCallback() {
   }

   public LottieRelativePointValueCallback(PointF var1) {
      super(var1);
   }

   public PointF getOffset(LottieFrameInfo<PointF> var1) {
      if (this.value != null) {
         return (PointF)this.value;
      } else {
         throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
      }
   }

   public final PointF getValue(LottieFrameInfo<PointF> var1) {
      this.point.set(MiscUtils.lerp(((PointF)var1.getStartValue()).x, ((PointF)var1.getEndValue()).x, var1.getInterpolatedKeyframeProgress()), MiscUtils.lerp(((PointF)var1.getStartValue()).y, ((PointF)var1.getEndValue()).y, var1.getInterpolatedKeyframeProgress()));
      PointF var2 = this.getOffset(var1);
      this.point.offset(var2.x, var2.y);
      return this.point;
   }
}
