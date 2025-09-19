package com.bumptech.glide.load;

public enum PreferredColorSpace {
   private static final PreferredColorSpace[] $VALUES;
   DISPLAY_P3,
   SRGB;

   static {
      PreferredColorSpace var0 = new PreferredColorSpace("SRGB", 0);
      SRGB = var0;
      PreferredColorSpace var1 = new PreferredColorSpace("DISPLAY_P3", 1);
      DISPLAY_P3 = var1;
      $VALUES = new PreferredColorSpace[]{var0, var1};
   }
}
