package com.alibaba.sdk.android.httpdns.b;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.Arrays;

public class a {
   private int a;
   private long a = -1L;
   private String a;
   private boolean a = false;
   private String[] a;
   private int b;
   private long b;
   private String b;
   private String c;
   private String d;
   private String e;

   public static a a(String var0, String var1, RequestIpType var2, String var3, String var4, String[] var5, int var6, String var7) {
      a var8 = new a();
      var8.a = var0;
      var8.b = var1;
      var8.a = var2.ordinal();
      var8.a = var5;
      var8.b = var6;
      var8.b = System.currentTimeMillis();
      var8.c = var3;
      var8.d = var4;
      var8.e = var7;
      return var8;
   }

   public int a() {
      return this.b;
   }

   public long a() {
      return this.a;
   }

   public String a() {
      return this.d;
   }

   public void a(int var1) {
      this.b = var1;
   }

   public void a(long var1) {
      this.a = var1;
   }

   public void a(String var1) {
      this.d = var1;
   }

   public void a(boolean var1) {
      this.a = var1;
   }

   public void a(String[] var1) {
      this.a = var1;
   }

   public boolean a() {
      boolean var1;
      if (System.currentTimeMillis() > this.b + (long)this.b * 1000L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String[] a() {
      return this.a;
   }

   public int b() {
      return this.a;
   }

   public long b() {
      return this.b;
   }

   public String b() {
      return this.c;
   }

   public void b(int var1) {
      this.a = var1;
   }

   public void b(long var1) {
      this.b = var1;
   }

   public void b(String var1) {
      this.c = var1;
   }

   public boolean b() {
      return this.a;
   }

   public String c() {
      return this.b;
   }

   public void c(String var1) {
      this.b = var1;
   }

   public String d() {
      return this.a;
   }

   public void d(String var1) {
      this.a = var1;
   }

   public String e() {
      return this.e;
   }

   public void e(String var1) {
      this.e = var1;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         a var3 = (a)var1;
         if (this.a != var3.a || this.a != var3.a || this.b != var3.b || this.b != var3.b || !this.a.equals(var3.a) || !this.b.equals(var3.b) || !Arrays.equals(this.a, var3.a) || !CommonUtil.equals(this.c, var3.c) || !CommonUtil.equals(this.d, var3.d)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Arrays.hashCode(new Object[]{this.a, this.a, this.b, this.a, this.b, this.b, this.c, this.d}) * 31 + Arrays.hashCode(this.a);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("HostRecord{id=");
      var1.append(this.a);
      var1.append(", region='");
      var1.append(this.a);
      var1.append('\'');
      var1.append(", host='");
      var1.append(this.b);
      var1.append('\'');
      var1.append(", ips=");
      var1.append(Arrays.toString(this.a));
      var1.append(", type=");
      var1.append(this.a);
      var1.append(", ttl=");
      var1.append(this.b);
      var1.append(", queryTime=");
      var1.append(this.b);
      var1.append(", extra='");
      var1.append(this.c);
      var1.append('\'');
      var1.append(", cacheKey='");
      var1.append(this.d);
      var1.append('\'');
      var1.append(", fromDB=");
      var1.append(this.a);
      var1.append('}');
      return var1.toString();
   }
}
