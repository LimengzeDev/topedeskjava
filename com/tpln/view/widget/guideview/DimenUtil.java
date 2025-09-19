package com.tpln.view.widget.guideview;

import android.content.Context;

public class DimenUtil {
   public static int dp2px(Context var0, float var1) {
      return (int)(var1 * var0.getApplicationContext().getResources().getDisplayMetrics().scaledDensity + 0.5F);
   }

   public static int px2dp(Context var0, float var1) {
      return (int)(var1 / var0.getApplicationContext().getResources().getDisplayMetrics().scaledDensity + 0.5F);
   }

   public static int px2sp(Context var0, float var1) {
      return (int)(var1 / var0.getApplicationContext().getResources().getDisplayMetrics().density + 0.5F);
   }

   public static int sp2px(Context var0, float var1) {
      return (int)(var1 * var0.getApplicationContext().getResources().getDisplayMetrics().scaledDensity + 0.5F);
   }
}
