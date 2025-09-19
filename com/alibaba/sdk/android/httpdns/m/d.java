package com.alibaba.sdk.android.httpdns.m;

import com.alibaba.sdk.android.httpdns.k.i;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;

public class d {
   private final com.alibaba.sdk.android.httpdns.f.b a;
   private final c a;
   private final b a;
   private final f a;

   public d(com.alibaba.sdk.android.httpdns.f.b var1, b var2) {
      this.a = var1;
      this.a = var2;
      this.a = new c();
      this.a = new f();
   }

   private void a(String var1, String[] var2, int[] var3, String[] var4, int[] var5) {
      boolean var6 = CommonUtil.regionEquals(this.a.a().a(), var1);
      if (this.a.a().b(var1, var2, var3, var4, var5)) {
         b var7 = this.a;
         if (var7 != null) {
            var7.a(var6 ^ true);
         }
      }

   }

   public void a(int var1) {
      this.a(this.a.d(), var1);
   }

   public void a(String var1, int var2) {
      String[] var3 = this.a.a(var1);
      int[] var4 = this.a.a(var1);
      String[] var5 = this.a.b(var1);
      int[] var6 = this.a.b(var1);
      if (var3 == null && var5 == null) {
         if (this.a.a(var1)) {
            h.a(this.a, var1, var2, new i<g>(this, var1) {
               final d a;
               final String a;

               {
                  this.a = var1;
                  this.a = var2;
               }

               public void a(g var1) {
                  if (!var1.a()) {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("disable service by server response ");
                     var2.append(var1.toString());
                     HttpDnsLog.c(var2.toString());
                     this.a.a.c(false);
                  } else {
                     if (!this.a.a.c()) {
                        this.a.a.c(true);
                     }

                     if (var1.a() != null) {
                        this.a.a(this.a, var1.a(), var1.b(), var1.b(), var1.a());
                        this.a.a.a(this.a, var1.a(), var1.b(), var1.b(), var1.a());
                     }

                     if (this.a.a.a().b(var1.a())) {
                        this.a.a.a();
                     }

                     this.a.a.a(this.a);
                  }
               }

               public void a(Throwable var1) {
                  HttpDnsLog.b("update server ips fail", var1);
                  this.a.a.a(this.a);
               }
            });
         }

      } else {
         this.a(var1, var3, var4, var5, var6);
      }
   }

   public interface b {
      void a(boolean var1);
   }
}
