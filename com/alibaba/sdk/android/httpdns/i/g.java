package com.alibaba.sdk.android.httpdns.i;

import com.alibaba.sdk.android.httpdns.RequestIpType;

public class g extends f implements e {
   public g() {
      super.a = 3;
      super.e = 1;
   }

   public int a() {
      return super.b;
   }

   // $FF: synthetic method
   public void a(String var1) {
      e$-CC.$default$a(this, var1);
   }

   public void a(boolean var1, RequestIpType var2, boolean var3, boolean var4) {
      int var5;
      if (var1) {
         var5 = 16;
      } else {
         var5 = 0;
      }

      label29: {
         super.b = var5;
         if (var2 == RequestIpType.v4) {
            var5 |= 1;
         } else if (var2 == RequestIpType.v6) {
            var5 |= 2;
         } else {
            if (var2 != RequestIpType.both) {
               break label29;
            }

            var5 |= 3;
         }

         super.b = var5;
      }

      if (!var3) {
         super.b |= 4;
      }

      if (var4) {
         super.b |= 8;
      }

   }
}
