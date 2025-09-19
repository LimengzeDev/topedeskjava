package androidx.core.graphics;

public enum BlendModeCompat {
   private static final BlendModeCompat[] $VALUES;
   CLEAR,
   COLOR,
   COLOR_BURN,
   COLOR_DODGE,
   DARKEN,
   DIFFERENCE,
   DST,
   DST_ATOP,
   DST_IN,
   DST_OUT,
   DST_OVER,
   EXCLUSION,
   HARD_LIGHT,
   HUE,
   LIGHTEN,
   LUMINOSITY,
   MODULATE,
   MULTIPLY,
   OVERLAY,
   PLUS,
   SATURATION,
   SCREEN,
   SOFT_LIGHT,
   SRC,
   SRC_ATOP,
   SRC_IN,
   SRC_OUT,
   SRC_OVER,
   XOR;

   static {
      BlendModeCompat var18 = new BlendModeCompat("CLEAR", 0);
      CLEAR = var18;
      BlendModeCompat var10 = new BlendModeCompat("SRC", 1);
      SRC = var10;
      BlendModeCompat var12 = new BlendModeCompat("DST", 2);
      DST = var12;
      BlendModeCompat var2 = new BlendModeCompat("SRC_OVER", 3);
      SRC_OVER = var2;
      BlendModeCompat var5 = new BlendModeCompat("DST_OVER", 4);
      DST_OVER = var5;
      BlendModeCompat var0 = new BlendModeCompat("SRC_IN", 5);
      SRC_IN = var0;
      BlendModeCompat var25 = new BlendModeCompat("DST_IN", 6);
      DST_IN = var25;
      BlendModeCompat var7 = new BlendModeCompat("SRC_OUT", 7);
      SRC_OUT = var7;
      BlendModeCompat var27 = new BlendModeCompat("DST_OUT", 8);
      DST_OUT = var27;
      BlendModeCompat var21 = new BlendModeCompat("SRC_ATOP", 9);
      SRC_ATOP = var21;
      BlendModeCompat var9 = new BlendModeCompat("DST_ATOP", 10);
      DST_ATOP = var9;
      BlendModeCompat var26 = new BlendModeCompat("XOR", 11);
      XOR = var26;
      BlendModeCompat var8 = new BlendModeCompat("PLUS", 12);
      PLUS = var8;
      BlendModeCompat var4 = new BlendModeCompat("MODULATE", 13);
      MODULATE = var4;
      BlendModeCompat var22 = new BlendModeCompat("SCREEN", 14);
      SCREEN = var22;
      BlendModeCompat var13 = new BlendModeCompat("OVERLAY", 15);
      OVERLAY = var13;
      BlendModeCompat var19 = new BlendModeCompat("DARKEN", 16);
      DARKEN = var19;
      BlendModeCompat var24 = new BlendModeCompat("LIGHTEN", 17);
      LIGHTEN = var24;
      BlendModeCompat var14 = new BlendModeCompat("COLOR_DODGE", 18);
      COLOR_DODGE = var14;
      BlendModeCompat var23 = new BlendModeCompat("COLOR_BURN", 19);
      COLOR_BURN = var23;
      BlendModeCompat var17 = new BlendModeCompat("HARD_LIGHT", 20);
      HARD_LIGHT = var17;
      BlendModeCompat var6 = new BlendModeCompat("SOFT_LIGHT", 21);
      SOFT_LIGHT = var6;
      BlendModeCompat var20 = new BlendModeCompat("DIFFERENCE", 22);
      DIFFERENCE = var20;
      BlendModeCompat var15 = new BlendModeCompat("EXCLUSION", 23);
      EXCLUSION = var15;
      BlendModeCompat var3 = new BlendModeCompat("MULTIPLY", 24);
      MULTIPLY = var3;
      BlendModeCompat var28 = new BlendModeCompat("HUE", 25);
      HUE = var28;
      BlendModeCompat var11 = new BlendModeCompat("SATURATION", 26);
      SATURATION = var11;
      BlendModeCompat var16 = new BlendModeCompat("COLOR", 27);
      COLOR = var16;
      BlendModeCompat var1 = new BlendModeCompat("LUMINOSITY", 28);
      LUMINOSITY = var1;
      $VALUES = new BlendModeCompat[]{var18, var10, var12, var2, var5, var0, var25, var7, var27, var21, var9, var26, var8, var4, var22, var13, var19, var24, var14, var23, var17, var6, var20, var15, var3, var28, var11, var16, var1};
   }
}
