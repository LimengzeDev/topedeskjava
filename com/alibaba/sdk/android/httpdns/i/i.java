package com.alibaba.sdk.android.httpdns.i;

public class i extends f {
   public i() {
      super.a = 7;
      super.e = 1;
   }

   public void b(int var1) {
   }

   public void b(String var1) {
   }

   public void d(int var1) {
      byte var2 = 3;
      byte var3;
      if (var1 == 3) {
         var3 = var2;
      } else {
         var2 = 2;
         if (var1 == 2) {
            var3 = var2;
         } else {
            var2 = 1;
            if (var1 != 1) {
               return;
            }

            var3 = var2;
         }
      }

      super.b = var3;
   }

   public void d(String var1) {
   }
}
