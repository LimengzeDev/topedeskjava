package com.alibaba.sdk.android.logger.b;

import com.alibaba.sdk.android.logger.LogLevel;
import com.alibaba.sdk.android.logger.interceptor.ILogInterceptor;
import com.alibaba.sdk.android.logger.interceptor.InterceptorManager;

public class c implements ILogInterceptor {
   private e a;

   public c(e var1) {
      this.a = var1;
   }

   public void handle(InterceptorManager var1, int var2, LogLevel var3, String var4, Object[] var5) {
      if (this.a.a(var3)) {
         var1.toNextLogInterceptor(var2, var3, var4, var5);
      }

   }
}
