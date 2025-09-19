package com.alibaba.sdk.android.httpdns.m;

import com.alibaba.sdk.android.httpdns.HttpDnsSettings;
import com.alibaba.sdk.android.httpdns.NetType;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.k.i;
import com.alibaba.sdk.android.httpdns.k.k;
import com.alibaba.sdk.android.httpdns.k.m;
import com.alibaba.sdk.android.httpdns.l.j;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;

public class h {
   public static void a(com.alibaba.sdk.android.httpdns.f.b var0, String var1, int var2, i<g> var3) {
      StringBuilder var9 = new StringBuilder();
      var9.append("/");
      var9.append(var0.b());
      var9.append("/ss?platform=android&sdk_version=");
      var9.append("2.5.0");
      var9.append("&region=global");
      var9.append(j.a());
      String var5 = var9.toString();
      HttpDnsSettings.NetworkDetector var10 = var0.a();
      RequestIpType var4;
      a[] var11;
      if (var10 != null && var10.getNetType(var0.a()) == NetType.v6) {
         var11 = a(var0.a().a(), var0.a().a(), var0.b().a(), var0.b().a(), var0.a().a(), var0.a().a());
         var4 = RequestIpType.v6;
      } else {
         var11 = a(var0.a().b(), var0.a().b(), var0.b().b(), var0.b().b(), var0.a().b(), var0.a().b());
         var4 = RequestIpType.v4;
      }

      com.alibaba.sdk.android.httpdns.k.e var13 = new com.alibaba.sdk.android.httpdns.k.e(var0.e(), var11[0].a(), var11[0].a(var0.e()), var5, var0.a(), var4);
      var13.c(var0.f());
      k var12 = new k(new com.alibaba.sdk.android.httpdns.k.g(new com.alibaba.sdk.android.httpdns.k.g(new com.alibaba.sdk.android.httpdns.k.d(var13, new com.alibaba.sdk.android.httpdns.k.j<g>() {
         public g a(String var1, String var2) {
            return g.a(var2);
         }
      }), new m(var2, var0.a())), new e(var11)), var11.length - 1);

      try {
         ExecutorService var14 = var0.c();
         com.alibaba.sdk.android.httpdns.k.f var8 = new com.alibaba.sdk.android.httpdns.k.f(var12, var3);
         var14.execute(var8);
      } catch (Throwable var7) {
         var3.a(var7);
         return;
      }

   }

   private static a[] a(String[] var0, int[] var1, String[] var2, int[] var3, String[] var4, int[] var5) {
      ArrayList var9 = new ArrayList();
      ArrayList var10 = new ArrayList();
      byte var8 = 0;
      int var6;
      int var7;
      if (var0 != null) {
         for(var6 = 0; var6 < var0.length; ++var6) {
            var9.add(var0[var6]);
            if (var1 != null && var1.length > var6) {
               var7 = var1[var6];
            } else {
               var7 = -1;
            }

            var10.add(var7);
         }
      }

      if (var2 != null) {
         for(var6 = 0; var6 < var2.length; ++var6) {
            var9.add(var2[var6]);
            if (var3 != null && var3.length > var6) {
               var7 = var3[var6];
            } else {
               var7 = -1;
            }

            var10.add(var7);
         }
      }

      if (var4 != null) {
         for(var6 = 0; var6 < var4.length; ++var6) {
            var9.add(var4[var6]);
            if (var5 != null && var5.length > var6) {
               var7 = var5[var6];
            } else {
               var7 = -1;
            }

            var10.add(var7);
         }
      }

      a[] var11 = new a[var9.size()];

      for(var6 = var8; var6 < var9.size(); ++var6) {
         var11[var6] = new a((String)var9.get(var6), (Integer)var10.get(var6));
      }

      return var11;
   }
}
