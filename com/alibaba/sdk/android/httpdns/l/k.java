package com.alibaba.sdk.android.httpdns.l;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

public class k {
   private final com.alibaba.sdk.android.httpdns.f.b a;
   private final com.alibaba.sdk.android.httpdns.f.h a;
   private final d a;
   private final com.alibaba.sdk.android.httpdns.m.d a;
   private final HashMap<String, String> a;

   public k(com.alibaba.sdk.android.httpdns.f.b var1, com.alibaba.sdk.android.httpdns.m.d var2, com.alibaba.sdk.android.httpdns.f.h var3) {
      this.a = var1;
      this.a = var2;
      this.a = new d(var1, var2);
      this.a = new HashMap();
      this.a = var3;
   }

   public void a() {
      this.a.c();
   }

   public void a(String var1, RequestIpType var2, Map<String, String> var3, String var4, com.alibaba.sdk.android.httpdns.k.i<l> var5) {
      com.alibaba.sdk.android.httpdns.k.e var7 = j.a(this.a, var1, var2, var3, var4, this.a, this.a);
      var7.b(var1);
      var7.a(var2);
      if (HttpDnsLog.a()) {
         StringBuilder var6 = new StringBuilder();
         var6.append("start resolve ip request for ");
         var6.append(var1);
         var6.append(" ");
         var6.append(var2);
         HttpDnsLog.a(var6.toString());
      }

      this.a.a().a(this.a, var7, var5);
   }

   public void a(ArrayList<String> var1, RequestIpType var2, com.alibaba.sdk.android.httpdns.k.i<a> var3) {
      com.alibaba.sdk.android.httpdns.k.e var4 = j.a(this.a, var1, var2, this.a);
      var4.a(var2);
      if (HttpDnsLog.a()) {
         StringBuilder var5 = new StringBuilder();
         var5.append("start resolve hosts async for ");
         var5.append(var1.toString());
         var5.append(" ");
         var5.append(var2);
         HttpDnsLog.a(var5.toString());
      }

      com.alibaba.sdk.android.httpdns.k.k var8 = new com.alibaba.sdk.android.httpdns.k.k(new com.alibaba.sdk.android.httpdns.k.g(new com.alibaba.sdk.android.httpdns.k.g(new com.alibaba.sdk.android.httpdns.k.d(var4, new b()), new com.alibaba.sdk.android.httpdns.k.b(this.a.a())), new p(this.a, this.a, this.a)), 1);

      try {
         ExecutorService var9 = this.a.b();
         com.alibaba.sdk.android.httpdns.k.f var10 = new com.alibaba.sdk.android.httpdns.k.f(var8, var3);
         var9.execute(var10);
      } catch (Throwable var7) {
         var3.a(var7);
         return;
      }

   }

   public void a(Map<String, String> var1) {
      this.a.clear();
      if (var1 != null) {
         this.a.putAll(var1);
      }

   }
}
