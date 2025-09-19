package com.alibaba.sdk.android.httpdns.n;

import com.alibaba.sdk.android.httpdns.NetType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;

public class b {
   private com.alibaba.sdk.android.httpdns.f.b a;

   public b(com.alibaba.sdk.android.httpdns.f.b var1) {
      this.a = var1;
   }

   public void a(com.alibaba.sdk.android.httpdns.c.b var1) {
      StringBuilder var2;
      String[] var11;
      if (var1.b() != null && var1.b().length > 1) {
         if (HttpDnsLog.a()) {
            var2 = new StringBuilder();
            var2.append("start ranking server ips: ");
            var2.append(Arrays.toString(var1.b()));
            var2.append(", ports: ");
            var2.append(Arrays.toString(var1.b()));
            HttpDnsLog.a(var2.toString());
         }

         try {
            ExecutorService var6 = this.a.c();
            String var5 = this.a.e();
            var11 = var1.b();
            int[] var3 = var1.b();
            a var7 = new a(this) {
               final b a;

               {
                  this.a = var1;
               }

               public void a(String[] var1, int[] var2) {
                  this.a.a.a().a(var1, var2);
               }
            };
            c var4 = new c(var5, var11, var3, var7);
            var6.execute(var4);
         } catch (Exception var9) {
         }
      }

      if (var1.a() != null && var1.a().length > 1 && this.a.a().getNetType(this.a.a()) == NetType.v6) {
         if (HttpDnsLog.a()) {
            var2 = new StringBuilder();
            var2.append("start ranking server ipv6s: ");
            var2.append(Arrays.toString(var1.a()));
            var2.append(", ports: ");
            var2.append(Arrays.toString(var1.a()));
            HttpDnsLog.a(var2.toString());
         }

         try {
            ExecutorService var14 = this.a.c();
            String var13 = this.a.e();
            var11 = var1.a();
            int[] var10 = var1.a();
            a var15 = new a(this) {
               final b a;

               {
                  this.a = var1;
               }

               public void a(String[] var1, int[] var2) {
                  this.a.a.a().b(var1, var2);
               }
            };
            c var12 = new c(var13, var11, var10, var15);
            var14.execute(var12);
         } catch (Exception var8) {
         }
      }

   }
}
