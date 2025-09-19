package com.alibaba.sdk.android.httpdns.l;

import com.alibaba.sdk.android.httpdns.RequestIpType;

public class p implements com.alibaba.sdk.android.httpdns.k.g.a {
   private long a;
   private final com.alibaba.sdk.android.httpdns.f.b a;
   private final s a;
   private final com.alibaba.sdk.android.httpdns.m.d a;

   public p(com.alibaba.sdk.android.httpdns.f.b var1, com.alibaba.sdk.android.httpdns.m.d var2, s var3) {
      this.a = var1;
      this.a = var2;
      this.a = var3;
   }

   private boolean a(Throwable var1) {
      return var1 instanceof com.alibaba.sdk.android.httpdns.k.c ? ((com.alibaba.sdk.android.httpdns.k.c)var1).c() : true;
   }

   public void a(com.alibaba.sdk.android.httpdns.k.e var1) {
      this.a = System.currentTimeMillis();
   }

   public void a(com.alibaba.sdk.android.httpdns.k.e var1, Object var2) {
      s var3;
      if (var1.a() == RequestIpType.v6) {
         if (!this.a.a().b(var1.a(), var1.a())) {
            return;
         }

         var3 = this.a;
         if (var3 == null) {
            return;
         }
      } else {
         if (!this.a.a().a(var1.a(), var1.a())) {
            return;
         }

         var3 = this.a;
         if (var3 == null) {
            return;
         }
      }

      var3.b();
   }

   public void a(com.alibaba.sdk.android.httpdns.k.e var1, Throwable var2) {
      long var4 = System.currentTimeMillis();
      long var6 = this.a;
      if (this.a(var2) || var4 - var6 > (long)var1.b()) {
         int var3;
         boolean var8;
         if (var1.a() == RequestIpType.v6) {
            var8 = this.a.a().e(var1.a(), var1.a());
            var1.a(this.a.a().c());
            var3 = this.a.a().b();
         } else {
            var8 = this.a.a().c(var1.a(), var1.a());
            var1.a(this.a.a().b());
            var3 = this.a.a().a();
         }

         var1.a(var3);
         if (var8) {
            com.alibaba.sdk.android.httpdns.m.d var9 = this.a;
            if (var9 != null) {
               var9.a(1);
            }
         }

         s var10 = this.a;
         if (var10 != null) {
            var10.a();
         }
      }

   }
}
