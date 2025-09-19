package com.airbnb.lottie.model.content;

import com.airbnb.lottie.model.animatable.AnimatableFloatValue;

public class BlurEffect {
   final AnimatableFloatValue blurriness;

   public BlurEffect(AnimatableFloatValue var1) {
      this.blurriness = var1;
   }

   public AnimatableFloatValue getBlurriness() {
      return this.blurriness;
   }
}
