package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.ScaleXY;
import java.util.List;

public class ScaleKeyframeAnimation extends KeyframeAnimation<ScaleXY> {
   private final ScaleXY scaleXY = new ScaleXY();

   public ScaleKeyframeAnimation(List<Keyframe<ScaleXY>> var1) {
      super(var1);
   }

   public ScaleXY getValue(Keyframe<ScaleXY> var1, float var2) {
      if (var1.startValue != null && var1.endValue != null) {
         ScaleXY var4 = (ScaleXY)var1.startValue;
         ScaleXY var3 = (ScaleXY)var1.endValue;
         if (this.valueCallback != null) {
            ScaleXY var5 = (ScaleXY)this.valueCallback.getValueInternal(var1.startFrame, var1.endFrame, var4, var3, var2, this.getLinearCurrentKeyframeProgress(), this.getProgress());
            if (var5 != null) {
               return var5;
            }
         }

         this.scaleXY.set(MiscUtils.lerp(var4.getScaleX(), var3.getScaleX(), var2), MiscUtils.lerp(var4.getScaleY(), var3.getScaleY(), var2));
         return this.scaleXY;
      } else {
         throw new IllegalStateException("Missing values for keyframe.");
      }
   }
}
