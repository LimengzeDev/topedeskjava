package me.jessyan.autosize.utils;

import android.util.Log;

public class AutoSizeLog {
   private static final String TAG = "AndroidAutoSize";
   private static boolean debug;

   private AutoSizeLog() {
      throw new IllegalStateException("you can't instantiate me!");
   }

   public static void d(String var0) {
      if (debug) {
         Log.d("AndroidAutoSize", var0);
      }

   }

   public static void e(String var0) {
      if (debug) {
         Log.e("AndroidAutoSize", var0);
      }

   }

   public static boolean isDebug() {
      return debug;
   }

   public static void setDebug(boolean var0) {
      debug = var0;
   }

   public static void w(String var0) {
      if (debug) {
         Log.w("AndroidAutoSize", var0);
      }

   }
}
