package com.orhanobut.logger;

import android.util.Log;

public class LogcatLogStrategy implements LogStrategy {
   static final String DEFAULT_TAG = "NO_TAG";

   public void log(int var1, String var2, String var3) {
      Utils.checkNotNull(var3);
      String var4 = var2;
      if (var2 == null) {
         var4 = "NO_TAG";
      }

      Log.println(var1, var4, var3);
   }
}
