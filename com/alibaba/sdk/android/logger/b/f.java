package com.alibaba.sdk.android.logger.b;

import com.alibaba.sdk.android.logger.ILog;
import com.alibaba.sdk.android.logger.LogLevel;
import com.alibaba.sdk.android.logger.interceptor.InterceptorManager;

public class f implements ILog {
   private String a;
   private InterceptorManager b;

   public f(String var1, InterceptorManager var2) {
      this.a = var1;
      this.b = var2;
   }

   public void d(String var1) {
      this.d(var1);
   }

   public void d(Object... var1) {
      this.b.a(LogLevel.DEBUG, this.a, var1);
   }

   public void e(String var1) {
      this.e(var1);
   }

   public void e(String var1, Throwable var2) {
      this.e(var1, var2);
   }

   public void e(Object... var1) {
      this.b.a(LogLevel.ERROR, this.a, var1);
   }

   public void i(String var1) {
      this.i(var1);
   }

   public void i(Object... var1) {
      this.b.a(LogLevel.INFO, this.a, var1);
   }

   public void w(String var1) {
      this.w(var1);
   }

   public void w(String var1, Throwable var2) {
      this.w(var1, var2);
   }

   public void w(Object... var1) {
      this.b.a(LogLevel.WARN, this.a, var1);
   }
}
