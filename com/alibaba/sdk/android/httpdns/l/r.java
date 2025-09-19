package com.alibaba.sdk.android.httpdns.l;

import java.util.concurrent.ExecutorService;

public class r implements i {
   private int a = 30000;
   private long a = 0L;
   private final com.alibaba.sdk.android.httpdns.f.b a;
   private final s a;
   private final com.alibaba.sdk.android.httpdns.m.d a;

   public r(com.alibaba.sdk.android.httpdns.f.b var1, com.alibaba.sdk.android.httpdns.m.d var2, s var3) {
      this.a = var2;
      this.a = var3;
      this.a = var1;
   }

   public void a() {
      this.a = 0L;
   }

   public void a(com.alibaba.sdk.android.httpdns.f.b var1, com.alibaba.sdk.android.httpdns.k.e var2, com.alibaba.sdk.android.httpdns.k.i<l> var3) {
      long var4 = System.currentTimeMillis();
      if (var4 - this.a < (long)this.a) {
         var3.a((Throwable)com.alibaba.sdk.android.httpdns.p.a.a);
      } else {
         this.a = var4;
         com.alibaba.sdk.android.httpdns.k.g var10 = new com.alibaba.sdk.android.httpdns.k.g(new com.alibaba.sdk.android.httpdns.k.g(new com.alibaba.sdk.android.httpdns.k.d(var2, new o()), new com.alibaba.sdk.android.httpdns.k.l(this.a.a())), new p(var1, this.a, this.a));

         try {
            ExecutorService var6 = var1.b();
            com.alibaba.sdk.android.httpdns.k.f var9 = new com.alibaba.sdk.android.httpdns.k.f(var10, var3);
            var6.execute(var9);
         } catch (Throwable var8) {
            var3.a(var8);
            return;
         }

      }
   }
}
