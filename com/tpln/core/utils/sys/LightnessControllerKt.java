package com.tpln.core.utils.sys;

import android.app.Activity;
import android.content.ContentResolver;
import android.provider.Settings.System;
import android.view.WindowManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0001\u001a\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0003\u001a\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0003¨\u0006\f"},
   d2 = {"getLightness", "", "act", "Landroid/app/Activity;", "isAutoBrightness", "", "setLightness", "", "value", "startAutoBrightness", "activity", "stopAutoBrightness", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class LightnessControllerKt {
   public static final int getLightness(Activity var0) {
      Intrinsics.checkNotNullParameter(var0, "act");
      return System.getInt(var0.getContentResolver(), "screen_brightness", -1);
   }

   public static final boolean isAutoBrightness(Activity var0) {
      Intrinsics.checkNotNullParameter(var0, "act");
      ContentResolver var4 = var0.getContentResolver();
      boolean var2 = false;

      int var1;
      try {
         var1 = System.getInt(var4, "screen_brightness_mode");
      } catch (Exception var3) {
         var3.printStackTrace();
         return var2;
      }

      if (var1 == 1) {
         var2 = true;
      }

      return var2;
   }

   public static final void setLightness(Activity var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "act");

      Exception var10000;
      label32: {
         boolean var10001;
         WindowManager.LayoutParams var3;
         try {
            System.putInt(var0.getContentResolver(), "screen_brightness", var1);
            var3 = var0.getWindow().getAttributes();
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
            break label32;
         }

         int var2 = var1;
         if (var1 <= 0) {
            var2 = 1;
         }

         try {
            var3.screenBrightness = (float)var2 / 255.0F;
            var0.getWindow().setAttributes(var3);
            return;
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      Exception var6 = var10000;
      var6.printStackTrace();
   }

   public static final void startAutoBrightness(Activity var0) {
      Intrinsics.checkNotNullParameter(var0, "activity");
      System.putInt(var0.getContentResolver(), "screen_brightness_mode", 1);
   }

   public static final void stopAutoBrightness(Activity var0) {
      Intrinsics.checkNotNullParameter(var0, "activity");
      System.putInt(var0.getContentResolver(), "screen_brightness_mode", 0);
   }
}
