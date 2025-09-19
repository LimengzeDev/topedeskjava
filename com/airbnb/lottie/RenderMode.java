package com.airbnb.lottie;

public enum RenderMode {
   private static final RenderMode[] $VALUES;
   AUTOMATIC,
   HARDWARE,
   SOFTWARE;

   static {
      RenderMode var0 = new RenderMode("AUTOMATIC", 0);
      AUTOMATIC = var0;
      RenderMode var1 = new RenderMode("HARDWARE", 1);
      HARDWARE = var1;
      RenderMode var2 = new RenderMode("SOFTWARE", 2);
      SOFTWARE = var2;
      $VALUES = new RenderMode[]{var0, var1, var2};
   }
}
