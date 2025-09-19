package com.alibaba.sdk.android.httpdns.m;

public class e implements com.alibaba.sdk.android.httpdns.k.g.a {
   private int a = 0;
   private final a[] a;

   public e(a[] var1) {
      this.a = var1;
   }

   public void a(com.alibaba.sdk.android.httpdns.k.e var1) {
   }

   public void a(com.alibaba.sdk.android.httpdns.k.e var1, Object var2) {
   }

   public void a(com.alibaba.sdk.android.httpdns.k.e var1, Throwable var2) {
      int var3 = this.a + 1;
      this.a = var3;
      a[] var4 = this.a;
      if (var3 < var4.length) {
         var1.a(var4[var3].a());
         var1.a(this.a[this.a].a(var1.c()));
      }

   }
}
