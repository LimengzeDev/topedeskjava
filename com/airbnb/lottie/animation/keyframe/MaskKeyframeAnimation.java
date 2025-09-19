package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.content.ShapeData;
import java.util.ArrayList;
import java.util.List;

public class MaskKeyframeAnimation {
   private final List<BaseKeyframeAnimation<ShapeData, Path>> maskAnimations;
   private final List<Mask> masks;
   private final List<BaseKeyframeAnimation<Integer, Integer>> opacityAnimations;

   public MaskKeyframeAnimation(List<Mask> var1) {
      this.masks = var1;
      this.maskAnimations = new ArrayList(var1.size());
      this.opacityAnimations = new ArrayList(var1.size());

      for(int var2 = 0; var2 < var1.size(); ++var2) {
         this.maskAnimations.add(((Mask)var1.get(var2)).getMaskPath().createAnimation());
         AnimatableIntegerValue var3 = ((Mask)var1.get(var2)).getOpacity();
         this.opacityAnimations.add(var3.createAnimation());
      }

   }

   public List<BaseKeyframeAnimation<ShapeData, Path>> getMaskAnimations() {
      return this.maskAnimations;
   }

   public List<Mask> getMasks() {
      return this.masks;
   }

   public List<BaseKeyframeAnimation<Integer, Integer>> getOpacityAnimations() {
      return this.opacityAnimations;
   }
}
