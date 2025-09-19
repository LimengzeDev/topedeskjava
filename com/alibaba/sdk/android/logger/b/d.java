package com.alibaba.sdk.android.logger.b;

import android.util.Log;
import com.alibaba.sdk.android.logger.ILogger;
import com.alibaba.sdk.android.logger.LogLevel;

public class d implements ILogger {
   public void print(LogLevel var1, String var2, String var3) {
      String var5;
      if (var3.length() > 4000) {
         var5 = var3.substring(4000);
         var3 = var3.substring(0, 4000);
      } else {
         var5 = null;
      }

      int var4 = null.a[var1.ordinal()];
      if (var4 != 1) {
         if (var4 != 2) {
            if (var4 != 3) {
               if (var4 == 4) {
                  Log.e(var2, var3);
               }
            } else {
               Log.w(var2, var3);
            }
         } else {
            Log.i(var2, var3);
         }
      } else {
         Log.d(var2, var3);
      }

      if (var5 != null) {
         this.print(var1, var2, var5);
      }

   }
}
