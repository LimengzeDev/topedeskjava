package com.alibaba.sdk.android.httpdns.c;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

public class a {
   private final AtomicBoolean a = new AtomicBoolean(false);

   public void a(Context var1, com.alibaba.sdk.android.httpdns.f.b var2) {
      StringBuilder var5 = new StringBuilder();
      var5.append("httpdns_config_");
      var5.append(var2.b());
      String var6 = var5.toString();
      int var3 = 0;
      SharedPreferences var7 = var1.getSharedPreferences(var6, 0);
      d[] var8 = var2.a();

      for(int var4 = var8.length; var3 < var4; ++var3) {
         var8[var3].a(var7);
      }

   }

   public void b(Context var1, com.alibaba.sdk.android.httpdns.f.b var2) {
      if (this.a.compareAndSet(false, true)) {
         try {
            ExecutorService var3 = var2.c();
            com.alibaba.sdk.android.httpdns.c.a.a var4 = new com.alibaba.sdk.android.httpdns.c.a.a(var1, var2, this);
            var3.execute(var4);
         } catch (Exception var5) {
            this.a.set(false);
         }
      }

   }

   static class a implements Runnable {
      private final Context a;
      private final com.alibaba.sdk.android.httpdns.c.a a;
      private final com.alibaba.sdk.android.httpdns.f.b a;

      public a(Context var1, com.alibaba.sdk.android.httpdns.f.b var2, com.alibaba.sdk.android.httpdns.c.a var3) {
         this.a = var1;
         this.a = var2;
         this.a = var3;
      }

      public void run() {
         AtomicBoolean var3 = this.a.a;
         int var1 = 0;
         var3.set(false);
         Context var4 = this.a;
         StringBuilder var5 = new StringBuilder();
         var5.append("httpdns_config_");
         var5.append(this.a.b());
         SharedPreferences.Editor var6 = var4.getSharedPreferences(var5.toString(), 0).edit();
         d[] var7 = this.a.a();

         for(int var2 = var7.length; var1 < var2; ++var1) {
            var7[var1].a(var6);
         }

         var6.commit();
      }
   }
}
