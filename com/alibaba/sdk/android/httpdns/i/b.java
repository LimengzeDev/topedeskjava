package com.alibaba.sdk.android.httpdns.i;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.RequestIpType;

public class b extends f implements d, e {
   public b(long var1) {
      super.a = var1;
      super.a = 5;
      super.e = 1;
   }

   private void a() {
      ++super.e;
   }

   public int a() {
      return super.b;
   }

   public void a(long var1) {
      super.a = var1;
   }

   public void a(RequestIpType var1) {
      int var2;
      if (var1 == RequestIpType.v4) {
         var2 = super.b | 1;
      } else if (var1 == RequestIpType.v6) {
         var2 = super.b | 2;
      } else {
         if (var1 != RequestIpType.both) {
            return;
         }

         var2 = super.b | 3;
      }

      super.b = var2;
   }

   public void a(f var1) {
      this.a(var1.a());
      super.b = var1.d();
      int var3 = this.b();
      int var2 = this.c();
      this.a();
      this.a((var3 * var2 + var1.b()) / this.c());
      if (!TextUtils.isEmpty(var1.b())) {
         super.f = var1.b();
      }

      if (!TextUtils.isEmpty(var1.c())) {
         super.g = var1.c();
      }

   }

   // $FF: synthetic method
   public void a(String var1) {
      e$-CC.$default$a(this, var1);
   }

   public boolean a(f var1) {
      boolean var3 = false;
      if (var1 == null) {
         return false;
      } else {
         boolean var2 = var3;
         if (TextUtils.equals(this.a(), var1.a())) {
            var2 = var3;
            if (this.e() == var1.e()) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public void d(int var1) {
      super.b |= var1;
   }

   public void e(int var1) {
      super.b |= var1;
   }

   public void f(int var1) {
      super.b |= var1;
   }
}
