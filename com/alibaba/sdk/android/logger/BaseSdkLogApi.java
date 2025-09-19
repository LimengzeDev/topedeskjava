package com.alibaba.sdk.android.logger;

import com.alibaba.sdk.android.logger.a.a;
import com.alibaba.sdk.android.logger.b.b;
import com.alibaba.sdk.android.logger.b.c;
import com.alibaba.sdk.android.logger.b.e;
import com.alibaba.sdk.android.logger.b.f;
import com.alibaba.sdk.android.logger.b.g;
import com.alibaba.sdk.android.logger.b.h;
import com.alibaba.sdk.android.logger.interceptor.ILogInterceptor;
import com.alibaba.sdk.android.logger.interceptor.InterceptorManager;

public class BaseSdkLogApi {
   private g a;
   private e b;
   private a c = new a();
   private InterceptorManager d;
   private b e = new b();

   public BaseSdkLogApi(String var1, boolean var2) {
      this.a = new g(var1);
      this.b = new e(this.e);
      InterceptorManager var3 = new InterceptorManager(new com.alibaba.sdk.android.logger.interceptor.a(new h(this.c)), new com.alibaba.sdk.android.logger.interceptor.b(this.b));
      this.d = var3;
      var3.a((ILogInterceptor)(new c(this.b)));
      if (var2) {
         this.e.a(LogLevel.DEBUG);
         this.d.a((com.alibaba.sdk.android.logger.interceptor.c)(new com.alibaba.sdk.android.logger.b.a()));
      }

   }

   public void addILogger(ILogger var1) {
      this.b.b(var1);
   }

   public <T> void addObjectFormat(Class<T> var1, IObjectLogFormat<T> var2) {
      this.c.a(var1, var2);
   }

   public void enable(boolean var1) {
      this.e.a(var1);
   }

   public LogBuilder getLogBuilder(Object var1) {
      return new LogBuilder(this.d, var1, this.a);
   }

   public ILog getLogger(Object var1) {
      return new f(this.a.a(var1), this.d);
   }

   public void removeILogger(ILogger var1) {
      this.b.c(var1);
   }

   public void setILogger(ILogger var1) {
      this.b.a(var1);
   }

   public void setLevel(LogLevel var1) {
      this.e.a(var1);
   }
}
