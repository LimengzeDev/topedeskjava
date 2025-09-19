package com.image.crop.widget;

class Log {
   private static final String TAG = "android-crop";

   public static void e(String var0) {
      android.util.Log.e("android-crop", var0);
   }

   public static void e(String var0, Throwable var1) {
      android.util.Log.e("android-crop", var0, var1);
   }
}
