package com.google.android.material.progressindicator;

import android.content.ContentResolver;
import android.os.Build.VERSION;
import android.provider.Settings.Global;
import android.provider.Settings.System;

public class AnimatorDurationScaleProvider {
   private static float defaultSystemAnimatorDurationScale;

   public static void setDefaultSystemAnimatorDurationScale(float var0) {
      defaultSystemAnimatorDurationScale = var0;
   }

   public float getSystemAnimatorDurationScale(ContentResolver var1) {
      if (VERSION.SDK_INT >= 17) {
         return Global.getFloat(var1, "animator_duration_scale", 1.0F);
      } else {
         return VERSION.SDK_INT == 16 ? System.getFloat(var1, "animator_duration_scale", 1.0F) : defaultSystemAnimatorDurationScale;
      }
   }
}
