package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;

public class PointKeyframeAnimation extends KeyframeAnimation<PointF> {
   private final PointF point = new PointF();

   public PointKeyframeAnimation(List<Keyframe<PointF>> var1) {
      super(var1);
   }

   public PointF getValue(Keyframe<PointF> var1, float var2) {
      return this.getValue(var1, var2, var2, var2);
   }

   protected PointF getValue(Keyframe<PointF> var1, float var2, float var3, float var4) {
      if (var1.startValue != null && var1.endValue != null) {
         PointF var5 = (PointF)var1.startValue;
         PointF var6 = (PointF)var1.endValue;
         if (this.valueCallback != null) {
            PointF var7 = (PointF)this.valueCallback.getValueInternal(var1.startFrame, var1.endFrame, var5, var6, var2, this.getLinearCurrentKeyframeProgress(), this.getProgress());
            if (var7 != null) {
               return var7;
            }
         }

         this.point.set(var5.x + var3 * (var6.x - var5.x), var5.y + var4 * (var6.y - var5.y));
         return this.point;
      } else {
         throw new IllegalStateException("Missing values for keyframe.");
      }
   }
}
