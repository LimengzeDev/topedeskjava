package com.bumptech.glide.load;

public enum DecodeFormat {
   private static final DecodeFormat[] $VALUES;
   public static final DecodeFormat DEFAULT;
   PREFER_ARGB_8888,
   PREFER_RGB_565;

   static {
      DecodeFormat var0 = new DecodeFormat("PREFER_ARGB_8888", 0);
      PREFER_ARGB_8888 = var0;
      DecodeFormat var1 = new DecodeFormat("PREFER_RGB_565", 1);
      PREFER_RGB_565 = var1;
      $VALUES = new DecodeFormat[]{var0, var1};
      DEFAULT = var0;
   }
}
