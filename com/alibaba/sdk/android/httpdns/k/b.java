package com.alibaba.sdk.android.httpdns.k;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import java.util.Iterator;

public class b implements g.a {
   com.alibaba.sdk.android.httpdns.h.c a;
   private com.alibaba.sdk.android.httpdns.i.a a;

   public b(com.alibaba.sdk.android.httpdns.h.c var1) {
      this.a = var1;
   }

   public void a(e var1) {
      this.a = new com.alibaba.sdk.android.httpdns.i.a();
   }

   public void a(e var1, Object var2) {
      com.alibaba.sdk.android.httpdns.i.a var5 = this.a;
      if (var5 != null && this.a != null) {
         var5.a(var1.a(), var1.b(), "http://".equals(var1.c()), var1.b());
         this.a.e(var1.a());
         this.a.a((int)(System.currentTimeMillis() - this.a.a()));
         int var4 = 0;
         int var3 = 0;
         if (var2 instanceof com.alibaba.sdk.android.httpdns.l.a) {
            Iterator var6 = ((com.alibaba.sdk.android.httpdns.l.a)var2).a().iterator();

            while(true) {
               var4 = var3;
               if (!var6.hasNext()) {
                  break;
               }

               com.alibaba.sdk.android.httpdns.l.a.a var8 = (com.alibaba.sdk.android.httpdns.l.a.a)var6.next();
               if (var8.a() == RequestIpType.v4) {
                  var3 |= 1;
               } else if (var8.a() == RequestIpType.v6) {
                  var3 |= 2;
               }
            }
         }

         this.a.b(var4);
         com.alibaba.sdk.android.httpdns.i.a var7 = this.a;
         short var9;
         if (var4 == 0) {
            var9 = 204;
         } else {
            var9 = 200;
         }

         var7.c(var9);
         this.a.b((com.alibaba.sdk.android.httpdns.i.f)this.a);
         this.a = null;
      }

   }

   public void a(e var1, Throwable var2) {
      com.alibaba.sdk.android.httpdns.i.a var3 = this.a;
      if (var3 != null && this.a != null) {
         var3.a(var1.a(), var1.b(), "http://".equals(var1.c()), var1.b());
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
            com.alibaba.sdk.android.httpdns.i.a var5 = this.a;
            StringBuilder var7 = new StringBuilder();
            var7.append(var2.getClass().getSimpleName());
            var7.append(":");
            var7.append(var2.getMessage());
            var5.b(var7.toString());
         }

         this.a.b((com.alibaba.sdk.android.httpdns.i.f)this.a);
         this.a = null;
      }

   }
}
