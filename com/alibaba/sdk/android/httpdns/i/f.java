package com.alibaba.sdk.android.httpdns.i;

import android.text.TextUtils;

public abstract class f {
   protected int a;
   protected long a = System.currentTimeMillis();
   protected String a;
   protected int b;
   protected String b;
   protected int c;
   private String c;
   protected int d;
   protected String d;
   protected int e;
   private String e;
   protected String f;
   protected String g;

   protected f() {
      this.e = String.valueOf(com.alibaba.sdk.android.httpdns.p.b.a(com.alibaba.sdk.android.httpdns.f.e.a));
   }

   public long a() {
      return this.a;
   }

   public String a() {
      return this.a;
   }

   public void a(int var1) {
      this.c = var1;
   }

   public void a(String[] var1, String[] var2) {
      byte var5 = 0;
      int var3;
      if (var1 != null && var1.length > 0) {
         var3 = 1;
      } else {
         var3 = 0;
      }

      int var4 = var3;
      if (var2 != null) {
         var4 = var3;
         if (var2.length > 0) {
            var4 = var3 | 2;
         }
      }

      this.b(var4);
      StringBuilder var6 = new StringBuilder();
      if (var1 != null) {
         for(var3 = 0; var3 != var1.length; ++var3) {
            var6.append(var1[var3]);
            if (var3 != var1.length - 1) {
               var6.append(",");
            }
         }
      }

      if (var2 != null) {
         var3 = var5;
         if (var2.length != 0) {
            var3 = var5;
            if (var6.length() > 0) {
               var6.append(";");
               var3 = var5;
            }
         }

         for(; var3 != var2.length; ++var3) {
            var6.append(var2[var3]);
            if (var3 != var2.length - 1) {
               var6.append(",");
            }
         }
      }

      this.f = var6.toString();
   }

   public int b() {
      return this.c;
   }

   public String b() {
      return this.f;
   }

   public void b(int var1) {
      this.c = String.valueOf(var1);
   }

   public void b(String var1) {
      if (!TextUtils.isEmpty(var1)) {
         String var2 = var1;
         if (var1.length() > 128) {
            var2 = var1.substring(0, 128);
         }

         this.d = var2;
      }
   }

   public int c() {
      return this.e;
   }

   public String c() {
      return this.g;
   }

   public void c(int var1) {
      this.d = var1;
   }

   public void c(String var1) {
      this.a = var1;
   }

   public int d() {
      return this.a;
   }

   public String d() {
      return this.b;
   }

   public void d(String var1) {
      this.g = var1;
   }

   public int e() {
      return this.b;
   }

   public void e(String var1) {
      this.b = var1;
   }

   public String toString() {
      StringBuilder var4 = new StringBuilder();
      var4.append(this.a);
      var4.append("|");
      var4.append(this.b);
      var4.append("|");
      boolean var1 = TextUtils.isEmpty(this.a);
      String var3 = "";
      String var2;
      if (var1) {
         var2 = "";
      } else {
         var2 = this.a;
      }

      var4.append(var2);
      var4.append("|");
      var4.append(this.a);
      var4.append("|");
      if (TextUtils.isEmpty(this.b)) {
         var2 = "";
      } else {
         var2 = this.b;
      }

      var4.append(var2);
      var4.append("|");
      var4.append(this.c);
      var4.append("|");
      if (TextUtils.isEmpty(this.e)) {
         var2 = "";
      } else {
         var2 = this.e;
      }

      var4.append(var2);
      var4.append("|");
      if (TextUtils.isEmpty(this.c)) {
         var2 = "";
      } else {
         var2 = this.c;
      }

      var4.append(var2);
      var4.append("|");
      var4.append(this.d);
      var4.append("|");
      if (TextUtils.isEmpty(this.d)) {
         var2 = "";
      } else {
         var2 = this.d;
      }

      var4.append(var2);
      var4.append("|");
      var4.append(this.e);
      var4.append("|");
      if (TextUtils.isEmpty(this.f)) {
         var2 = "";
      } else {
         var2 = this.f;
      }

      var4.append(var2);
      var4.append("|");
      if (TextUtils.isEmpty(this.g)) {
         var2 = var3;
      } else {
         var2 = this.g;
      }

      var4.append(var2);
      return var4.toString();
   }
}
