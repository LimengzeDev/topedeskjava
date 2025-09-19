package com.alibaba.sdk.android.httpdns.k;

import android.text.TextUtils;

public class l implements g.a {
   private final com.alibaba.sdk.android.httpdns.h.c a;
   private com.alibaba.sdk.android.httpdns.i.g a = null;

   public l(com.alibaba.sdk.android.httpdns.h.c var1) {
      this.a = var1;
   }

   public void a(e var1) {
      this.a = new com.alibaba.sdk.android.httpdns.i.g();
   }

   public void a(e var1, Object var2) {
      com.alibaba.sdk.android.httpdns.i.g var6 = this.a;
      if (var6 != null && this.a != null) {
         var6.a(var1.a(), var1.b(), "http://".equals(var1.c()), var1.b());
         this.a.c(var1.b());
         this.a.e(var1.a());
         this.a.a((int)(System.currentTimeMillis() - this.a.a()));
         int var4 = 0;
         byte var5 = 0;
         short var3;
         if (var2 instanceof com.alibaba.sdk.android.httpdns.l.l) {
            com.alibaba.sdk.android.httpdns.l.l var7 = (com.alibaba.sdk.android.httpdns.l.l)var2;
            var3 = var5;
            if (var7.a() != null) {
               var3 = var5;
               if (var7.a().length > 0) {
                  var3 = 1;
               }
            }

            var4 = var3;
            if (var7.b() != null) {
               var4 = var3;
               if (var7.b().length > 0) {
                  var4 = var3 | 2;
               }
            }

            this.a.a(var7.a(), var7.b());
         }

         this.a.b(var4);
         com.alibaba.sdk.android.httpdns.i.g var8 = this.a;
         if (var4 == 0) {
            var3 = 204;
         } else {
            var3 = 200;
         }

         var8.c(var3);
         this.a.b((com.alibaba.sdk.android.httpdns.i.f)this.a);
         this.a = null;
      }

   }

   public void a(e var1, Throwable var2) {
      com.alibaba.sdk.android.httpdns.i.g var3 = this.a;
      if (var3 != null && this.a != null) {
         var3.a(var1.a(), var1.b(), "http://".equals(var1.c()), var1.b());
         this.a.c(var1.b());
         this.a.e(var1.a());
         this.a.a((int)(System.currentTimeMillis() - this.a.a()));
         this.a.b(0);
         if (var2 instanceof c) {
            this.a.c(((c)var2).a());
            String var6 = var2.getMessage();
            var3 = this.a;
            String var4 = var6;
            if (TextUtils.isEmpty(var6)) {
               var4 = "Unknown";
            }

            var3.b(var4);
         } else {
            this.a.c(-1);
            var3 = this.a;
            StringBuilder var5 = new StringBuilder();
            var5.append(var2.getClass().getSimpleName());
            var5.append(":");
            var5.append(var2.getMessage());
            var3.b(var5.toString());
         }

         this.a.b((com.alibaba.sdk.android.httpdns.i.f)this.a);
         this.a = null;
      }

   }
}
