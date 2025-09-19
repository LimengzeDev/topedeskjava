package com.alibaba.sdk.android.httpdns.l;

public class d implements s {
   private b a;
   private final f a;
   private final r a;

   public d(com.alibaba.sdk.android.httpdns.f.b var1, com.alibaba.sdk.android.httpdns.m.d var2) {
      this.a = d.b.a;
      this.a = new f(var1, var2, this);
      this.a = new r(var1, var2, this);
   }

   public i a() {
      return (i)(this.a == d.b.c ? this.a : this.a);
   }

   public void a() {
      int var1 = null.a[this.a.ordinal()];
      b var2;
      if (var1 != 1) {
         if (var1 != 2) {
            return;
         }

         var2 = d.b.c;
      } else {
         var2 = d.b.b;
      }

      this.a = var2;
   }

   public void b() {
      this.a = d.b.a;
   }

   public void c() {
      this.a = d.b.a;
      this.a.a();
   }

   static enum b {
      a;

      private static final b[] a;
      b,
      c;

      static {
         b var1 = new b("NORMAL", 0);
         a = var1;
         b var0 = new b("PRE_DISABLE", 1);
         b = var0;
         b var2 = new b("DISABLE", 2);
         c = var2;
         a = new b[]{var1, var0, var2};
      }
   }
}
