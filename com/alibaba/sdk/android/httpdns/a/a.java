package com.alibaba.sdk.android.httpdns.a;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import java.util.Iterator;
import java.util.List;

public class a {
   private final HTTPDNSResult a;
   private String a;

   public a(String var1) {
      this.a = new HTTPDNSResult(var1);
   }

   public HTTPDNSResult a() {
      return this.a;
   }

   public String a() {
      return this.a;
   }

   public void a(com.alibaba.sdk.android.httpdns.b.a var1) {
      this.a.update(var1);
      this.a = var1.e();
   }

   public void a(List<com.alibaba.sdk.android.httpdns.b.a> var1) {
      this.a.update(var1);
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         com.alibaba.sdk.android.httpdns.b.a var2 = (com.alibaba.sdk.android.httpdns.b.a)var3.next();
         if (var2.c().equals(this.a.getHost()) && !TextUtils.isEmpty(var2.e())) {
            this.a = var2.e();
         }
      }

   }

   public boolean a() {
      return this.a.isExpired();
   }

   public String[] a() {
      return this.a.getIps();
   }

   public String[] b() {
      return this.a.getIpv6s();
   }

   public String toString() {
      return this.a.toString();
   }
}
