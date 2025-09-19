package com.alibaba.sdk.android.httpdns.k;

import android.text.TextUtils;

public class m implements g.a {
   private int a;
   private final com.alibaba.sdk.android.httpdns.h.c a;
   private com.alibaba.sdk.android.httpdns.i.i a;

   public m(int var1, com.alibaba.sdk.android.httpdns.h.c var2) {
      this.a = var2;
      this.a = var1;
   }

   public void a(e var1) {
      com.alibaba.sdk.android.httpdns.i.i var2 = new com.alibaba.sdk.android.httpdns.i.i();
      this.a = var2;
      var2.d(this.a);
   }

   public void a(e var1, Object var2) {
      com.alibaba.sdk.android.httpdns.i.i var3 = this.a;
      if (var3 != null && this.a != null) {
         var3.a((int)(System.currentTimeMillis() - this.a.a()));
         this.a.c(200);
         this.a.b((com.alibaba.sdk.android.httpdns.i.f)this.a);
         this.a = null;
      }

   }

   public void a(e var1, Throwable var2) {
      com.alibaba.sdk.android.httpdns.i.i var4 = this.a;
      if (var4 != null && this.a != null) {
         var4.a((int)(System.currentTimeMillis() - this.a.a()));
         if (var2 instanceof c) {
            this.a.c(((c)var2).a());
            String var6 = var2.getMessage();
            com.alibaba.sdk.android.httpdns.i.i var3 = this.a;
            String var5 = var6;
            if (TextUtils.isEmpty(var6)) {
               var5 = "Unknown";
            }

            var3.b(var5);
         } else {
            this.a.c(-1);
            var4 = this.a;
            StringBuilder var7 = new StringBuilder();
            var7.append(var2.getClass().getSimpleName());
            var7.append(":");
            var7.append(var2.getMessage());
            var4.b(var7.toString());
         }

         this.a.b((com.alibaba.sdk.android.httpdns.i.f)this.a);
         this.a = null;
      }

   }
}
