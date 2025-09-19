package com.alibaba.sdk.android.logger.interceptor;

import com.alibaba.sdk.android.logger.ILogger;
import com.alibaba.sdk.android.logger.LogLevel;

public class b implements c {
   private ILogger a;

   public b(ILogger var1) {
      this.a = var1;
   }

   public void a(InterceptorManager var1, int var2, LogLevel var3, String var4, String var5) {
      this.a.print(var3, var4, var5);
   }
}
