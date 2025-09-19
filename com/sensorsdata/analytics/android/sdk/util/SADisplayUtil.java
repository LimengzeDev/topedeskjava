package com.sensorsdata.analytics.android.sdk.util;

import android.content.Context;

public class SADisplayUtil {
   public static int dip2px(Context var0, float var1) {
      return (int)(var1 * var0.getResources().getDisplayMetrics().density + 0.5F);
   }
}
