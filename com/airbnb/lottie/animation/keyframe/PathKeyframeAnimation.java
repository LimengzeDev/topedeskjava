package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;

public class PathKeyframeAnimation extends KeyframeAnimation<PointF> {
   private final PathMeasure pathMeasure = new PathMeasure();
   private PathKeyframe pathMeasureKeyframe;
   private final PointF point = new PointF();
   private final float[] pos = new float[2];

   public PathKeyframeAnimation(List<? extends Keyframe<PointF>> var1) {
      super(var1);
   }

   public PointF getValue(Keyframe<PointF> var1, float var2) {
      PathKeyframe var3 = (PathKeyframe)var1;
      Path var4 = var3.getPath();
      if (var4 == null) {
         return (PointF)var1.startValue;
      } else {
         if (this.valueCallback != null) {
            PointF var5 = (PointF)this.valueCallback.getValueInternal(var3.startFrame, var3.endFrame, (PointF)var3.startValue, (PointF)var3.endValue, this.getLinearCurrentKeyframeProgress(), var2, this.getProgress());
            if (var5 != null) {
               return var5;
            }
         }

         if (this.pathMeasureKeyframe != var3) {
            this.pathMeasure.setPath(var4, false);
            this.pathMeasureKeyframe = var3;
         }

         PathMeasure var6 = this.pathMeasure;
         var6.getPosTan(var2 * var6.getLength(), this.pos, (float[])null);
         PointF var8 = this.point;
         float[] var7 = this.pos;
         var8.set(var7[0], var7[1]);
         return this.point;
      }
   }
}
