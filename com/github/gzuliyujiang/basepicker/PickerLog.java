package com.github.gzuliyujiang.basepicker;

import android.util.Log;

public final class PickerLog {
   private static final String TAG = "AndroidPicker";
   private static boolean enable;

   private PickerLog() {
   }

   public static void enable() {
      enable = true;
   }

   public static void print(Object var0) {
      if (enable) {
         Log.d("AndroidPicker", var0.toString());
      }
   }
}
