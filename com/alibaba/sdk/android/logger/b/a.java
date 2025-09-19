package com.alibaba.sdk.android.logger.b;

import com.alibaba.sdk.android.logger.LogLevel;
import com.alibaba.sdk.android.logger.interceptor.InterceptorManager;

public class a implements com.alibaba.sdk.android.logger.interceptor.c {
   private String a() {
      StackTraceElement[] var3 = (new Throwable()).getStackTrace();

      for(int var1 = 1; var1 < var3.length; ++var1) {
         if (!var3[var1].getClassName().startsWith("com.alibaba.sdk.android.logger")) {
            StringBuilder var2 = new StringBuilder();
            var2.append("(");
            var2.append(var3[var1].getFileName());
            var2.append(":");
            var2.append(var3[var1].getLineNumber());
            var2.append(")");
            return var2.toString();
         }
      }

      return "";
   }

   public void a(InterceptorManager var1, int var2, LogLevel var3, String var4, String var5) {
      StringBuilder var6 = new StringBuilder();
      var6.append(var5);
      var6.append(this.a());
      var1.toNextLoggerInterceptor(var2, var3, var4, var6.toString());
   }
}
