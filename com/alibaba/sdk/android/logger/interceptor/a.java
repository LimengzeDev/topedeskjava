package com.alibaba.sdk.android.logger.interceptor;

import com.alibaba.sdk.android.logger.ILogger;
import com.alibaba.sdk.android.logger.LogLevel;

public class a implements ILogInterceptor {
   private d a;

   public a(d var1) {
      this.a = var1;
   }

   public void handle(InterceptorManager var1, int var2, LogLevel var3, String var4, Object[] var5) {
      this.a.a(var3, var4, var5, new ILogger(this, var1) {
         final InterceptorManager a;
         final a b;

         {
            this.b = var1;
            this.a = var2;
         }

         public void print(LogLevel var1, String var2, String var3) {
            this.a.toNextLoggerInterceptor(-1, var1, var2, var3);
         }
      });
   }
}
