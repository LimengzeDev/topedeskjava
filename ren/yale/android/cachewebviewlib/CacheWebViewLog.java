package ren.yale.android.cachewebviewlib;

import android.util.Log;

class CacheWebViewLog {
   private static final String TAG = "CacheWebView";

   public static void d(String var0) {
      Log.d("CacheWebView", var0);
   }

   public static void d(String var0, boolean var1) {
      if (var1) {
         d(var0);
      }

   }
}
