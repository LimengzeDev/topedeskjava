package com.googlecode.mp4parser.util;

import android.util.Log;

public class AndroidLogger extends Logger {
   private static final String TAG = "isoparser";
   String name;

   public AndroidLogger(String var1) {
      this.name = var1;
   }

   public void logDebug(String var1) {
      StringBuilder var2 = new StringBuilder(String.valueOf(this.name));
      var2.append(":");
      var2.append(var1);
      Log.d("isoparser", var2.toString());
   }

   public void logError(String var1) {
      StringBuilder var2 = new StringBuilder(String.valueOf(this.name));
      var2.append(":");
      var2.append(var1);
      Log.e("isoparser", var2.toString());
   }

   public void logWarn(String var1) {
      StringBuilder var2 = new StringBuilder(String.valueOf(this.name));
      var2.append(":");
      var2.append(var1);
      Log.w("isoparser", var2.toString());
   }
}
