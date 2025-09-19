package com.tpln.view.widget.magicindicator.buildins;

import android.content.Context;

public final class UIUtil {
   public static int dip2px(Context var0, double var1) {
      return (int)(var1 * (double)var0.getResources().getDisplayMetrics().density + 0.5);
   }

   public static int getScreenWidth(Context var0) {
      return var0.getResources().getDisplayMetrics().widthPixels;
   }
}
