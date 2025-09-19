package com.alibaba.sdk.android.httpdns.k;

public class k<T> extends h<T> {
   private int a;

   public k(d<T> var1, int var2) {
      super(var1);
      this.a = var2;
   }

   private boolean a(Throwable var1) {
      return var1 instanceof c ? ((c)var1).b() : true;
   }

   public T a() {
      while(true) {
         try {
            Object var1 = super.a();
            return var1;
         } catch (Throwable var3) {
            if (this.a(var3)) {
               if (this.a > 0) {
                  this.a().a();
                  --this.a;
                  continue;
               }

               throw var3;
            }

            throw var3;
         }
      }
   }
}
