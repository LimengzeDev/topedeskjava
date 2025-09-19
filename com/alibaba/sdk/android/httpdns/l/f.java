package com.alibaba.sdk.android.httpdns.l;

import java.util.concurrent.ExecutorService;

public class f implements i {
   private final com.alibaba.sdk.android.httpdns.f.b a;
   private final s a;
   private final com.alibaba.sdk.android.httpdns.m.d a;

   public f(com.alibaba.sdk.android.httpdns.f.b var1, com.alibaba.sdk.android.httpdns.m.d var2, s var3) {
      this.a = var2;
      this.a = var3;
      this.a = var1;
   }

   public void a(com.alibaba.sdk.android.httpdns.f.b var1, com.alibaba.sdk.android.httpdns.k.e var2, com.alibaba.sdk.android.httpdns.k.i<l> var3) {
      com.alibaba.sdk.android.httpdns.k.k var8 = new com.alibaba.sdk.android.httpdns.k.k(new com.alibaba.sdk.android.httpdns.k.g(new com.alibaba.sdk.android.httpdns.k.g(new com.alibaba.sdk.android.httpdns.k.d(var2, new o()), new com.alibaba.sdk.android.httpdns.k.l(this.a.a())), new p(var1, this.a, this.a)), 1);

      try {
         ExecutorService var4 = var1.b();
         com.alibaba.sdk.android.httpdns.k.f var7 = new com.alibaba.sdk.android.httpdns.k.f(var8, var3);
         var4.execute(var7);
      } catch (Throwable var6) {
         var3.a(var6);
         return;
      }

   }
}
