package com.alibaba.sdk.android.httpdns;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.p.a;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class HTTPDNSResult {
   String extra;
   boolean fromDB;
   boolean fromLocalDns;
   String host;
   String[] ips;
   String[] ipv6s;
   long queryTime;
   int ttl;

   public HTTPDNSResult(String var1) {
      this.host = var1;
      String[] var2 = a.a;
      this.ips = var2;
      this.ipv6s = var2;
      this.extra = "";
      this.queryTime = 0L;
      this.ttl = 0;
      this.fromDB = false;
      this.fromLocalDns = false;
   }

   public HTTPDNSResult(String var1, String[] var2, String[] var3, String var4, boolean var5, boolean var6) {
      this.host = var1;
      this.ips = var2;
      this.ipv6s = var3;
      this.extra = var4;
      this.queryTime = System.currentTimeMillis();
      this.ttl = 60;
      this.fromDB = var6;
      this.fromLocalDns = false;
   }

   public HTTPDNSResult(String var1, String[] var2, String[] var3, String var4, boolean var5, boolean var6, boolean var7) {
      this(var1, var2, var3, var4, var5, var6);
      this.fromLocalDns = var7;
   }

   public static HTTPDNSResult empty(String var0) {
      return new HTTPDNSResult(var0, new String[0], new String[0], "", false, false);
   }

   public String getExtras() {
      return this.extra;
   }

   public String getHost() {
      return this.host;
   }

   public String[] getIps() {
      return this.ips;
   }

   public String[] getIpv6s() {
      return this.ipv6s;
   }

   public int getTtl() {
      return this.ttl;
   }

   public boolean isExpired() {
      boolean var1;
      if (!this.fromLocalDns && Math.abs(System.currentTimeMillis() - this.queryTime) > (long)this.ttl * 1000L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isFromDB() {
      return this.fromDB;
   }

   public boolean isFromLocalDns() {
      return this.fromLocalDns;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("host:");
      var1.append(this.host);
      var1.append(", ips:");
      var1.append(Arrays.toString(this.ips));
      var1.append(", ipv6s:");
      var1.append(Arrays.toString(this.ipv6s));
      var1.append(", extras:");
      var1.append(this.extra);
      var1.append(", expired:");
      var1.append(this.isExpired());
      var1.append(", fromDB:");
      var1.append(this.fromDB);
      var1.append(", from Local Dns:");
      var1.append(this.fromLocalDns);
      return var1.toString();
   }

   public void update(com.alibaba.sdk.android.httpdns.b.a var1) {
      if (var1.c().equals(this.host)) {
         if (var1.b() == RequestIpType.v4.ordinal()) {
            this.ips = var1.a();
         } else if (var1.b() == RequestIpType.v6.ordinal()) {
            this.ipv6s = var1.a();
         }

         String var2;
         if (TextUtils.isEmpty(var1.b())) {
            var2 = "";
         } else {
            var2 = var1.b();
         }

         this.extra = var2;
         this.queryTime = var1.b();
         this.ttl = var1.a();
         this.fromDB = var1.b();
      }

   }

   public void update(List<com.alibaba.sdk.android.httpdns.b.a> var1) {
      long var6 = System.currentTimeMillis();
      Iterator var10 = var1.iterator();
      String var12 = null;
      int var3 = Integer.MAX_VALUE;
      boolean var8 = false;

      String var9;
      while(var10.hasNext()) {
         com.alibaba.sdk.android.httpdns.b.a var11 = (com.alibaba.sdk.android.httpdns.b.a)var10.next();
         if (var11.c().equals(this.host)) {
            if (var11.b() == RequestIpType.v4.ordinal()) {
               this.ips = var11.a();
            } else if (var11.b() == RequestIpType.v6.ordinal()) {
               this.ipv6s = var11.a();
            }

            var9 = var12;
            if (var11.b() != null) {
               var9 = var12;
               if (!var11.b().isEmpty()) {
                  var9 = var11.b();
               }
            }

            long var4 = var6;
            if (var6 > var11.b()) {
               var4 = var11.b();
            }

            int var2 = var3;
            if (var3 > var11.a()) {
               var2 = var11.a();
            }

            var8 |= var11.b();
            var6 = var4;
            var12 = var9;
            var3 = var2;
         }
      }

      var9 = var12;
      if (TextUtils.isEmpty(var12)) {
         var9 = "";
      }

      this.extra = var9;
      this.queryTime = var6;
      this.ttl = var3;
      this.fromDB = var8;
   }
}
