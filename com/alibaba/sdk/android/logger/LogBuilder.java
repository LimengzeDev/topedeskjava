package com.alibaba.sdk.android.logger;

import com.alibaba.sdk.android.logger.b.f;
import com.alibaba.sdk.android.logger.b.g;
import com.alibaba.sdk.android.logger.interceptor.ILogInterceptor;
import com.alibaba.sdk.android.logger.interceptor.InterceptorManager;
import com.alibaba.sdk.android.logger.interceptor.c;
import java.util.ArrayList;
import java.util.Iterator;

public class LogBuilder {
   private Object instanceObject;
   private ArrayList<ILogInterceptor> logInterceptors = new ArrayList();
   private ArrayList<c> loggerInterceptors = new ArrayList();
   private InterceptorManager originInterceptorManager;
   private g tagGenerator;

   public LogBuilder(InterceptorManager var1, Object var2, g var3) {
      this.originInterceptorManager = var1;
      this.instanceObject = var2;
      this.tagGenerator = var3;
   }

   public LogBuilder addLogInterceptor(ILogInterceptor var1) {
      this.logInterceptors.add(var1);
      return this;
   }

   public LogBuilder addLoggerInterceptor(c var1) {
      this.loggerInterceptors.add(var1);
      return this;
   }

   public ILog build() {
      InterceptorManager var1 = this.originInterceptorManager.a();
      Iterator var2 = this.logInterceptors.iterator();

      while(var2.hasNext()) {
         var1.a((ILogInterceptor)var2.next());
      }

      var2 = this.loggerInterceptors.iterator();

      while(var2.hasNext()) {
         var1.a((c)var2.next());
      }

      return new f(this.tagGenerator.a(this.instanceObject), var1);
   }
}
