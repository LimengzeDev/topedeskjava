package com.tpln.view.widget.magicindicator.buildins;

public class ArgbEvaluatorHolder {
   public static int eval(float var0, int var1, int var2) {
      int var5 = var1 >> 24 & 255;
      int var3 = var1 >> 16 & 255;
      int var4 = var1 >> 8 & 255;
      var1 &= 255;
      return var5 + (int)((float)((var2 >> 24 & 255) - var5) * var0) << 24 | var3 + (int)((float)((var2 >> 16 & 255) - var3) * var0) << 16 | var4 + (int)((float)((var2 >> 8 & 255) - var4) * var0) << 8 | var1 + (int)(var0 * (float)((var2 & 255) - var1));
   }
}
