package com.airbnb.lottie.model.content;

public enum GradientType {
   private static final GradientType[] $VALUES;
   LINEAR,
   RADIAL;

   static {
      GradientType var0 = new GradientType("LINEAR", 0);
      LINEAR = var0;
      GradientType var1 = new GradientType("RADIAL", 1);
      RADIAL = var1;
      $VALUES = new GradientType[]{var0, var1};
   }
}
