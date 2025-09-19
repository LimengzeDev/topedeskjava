package com.alibaba.sdk.android.logger.interceptor;

import com.alibaba.sdk.android.logger.LogLevel;
import java.util.ArrayList;

public class InterceptorManager {
   private ArrayList<ILogInterceptor> a = new ArrayList();
   private ArrayList<c> b = new ArrayList();
   private a c;
   private b d;

   public InterceptorManager(a var1, b var2) {
      this.c = var1;
      this.d = var2;
   }

   public InterceptorManager a() {
      InterceptorManager var1 = new InterceptorManager(this.c, this.d);
      var1.a.addAll(this.a);
      var1.b.addAll(this.b);
      return var1;
   }

   public void a(LogLevel var1, String var2, Object[] var3) {
      this.toNextLogInterceptor(-1, var1, var2, var3);
   }

   public void a(ILogInterceptor var1) {
      this.a.add(var1);
   }

   public void a(c var1) {
      this.b.add(var1);
   }

   public void toNextLogInterceptor(int var1, LogLevel var2, String var3, Object[] var4) {
      ++var1;
      if (var1 >= this.a.size()) {
         this.c.handle(this, var1, var2, var3, var4);
      } else {
         ((ILogInterceptor)this.a.get(var1)).handle(this, var1, var2, var3, var4);
      }

   }

   public void toNextLoggerInterceptor(int var1, LogLevel var2, String var3, String var4) {
      ++var1;
      if (var1 >= this.b.size()) {
         this.d.a(this, var1, var2, var3, var4);
      } else {
         ((c)this.b.get(var1)).a(this, var1, var2, var3, var4);
      }

   }
}
