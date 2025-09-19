package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;

public class DropShadowEffect {
   private final AnimatableColorValue color;
   private final AnimatableFloatValue direction;
   private final AnimatableFloatValue distance;
   private final AnimatableFloatValue opacity;
   private final AnimatableFloatValue radius;

   DropShadowEffect(AnimatableColorValue var1, AnimatableFloatValue var2, AnimatableFloatValue var3, AnimatableFloatValue var4, AnimatableFloatValue var5) {
      this.color = var1;
      this.opacity = var2;
      this.direction = var3;
      this.distance = var4;
      this.radius = var5;
   }

   public AnimatableColorValue getColor() {
      return this.color;
   }

   public AnimatableFloatValue getDirection() {
      return this.direction;
   }

   public AnimatableFloatValue getDistance() {
      return this.distance;
   }

   public AnimatableFloatValue getOpacity() {
      return this.opacity;
   }

   public AnimatableFloatValue getRadius() {
      return this.radius;
   }
}
