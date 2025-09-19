package com.alibaba.sdk.android.httpdns.l;

import com.alibaba.sdk.android.httpdns.DegradationFilter;
import com.alibaba.sdk.android.httpdns.NotUseHttpDnsFilter;

public class e {
   DegradationFilter a;
   NotUseHttpDnsFilter a;

   @Deprecated
   public void a(DegradationFilter var1) {
      this.a = var1;
   }

   public void a(NotUseHttpDnsFilter var1) {
      this.a = var1;
   }

   public boolean a(String var1) {
      NotUseHttpDnsFilter var3 = this.a;
      boolean var2;
      if (var3 == null || !var3.notUseHttpDns(var1)) {
         DegradationFilter var4 = this.a;
         if (var4 == null || !var4.shouldDegradeHttpDNS(var1)) {
            var2 = false;
            return var2;
         }
      }

      var2 = true;
      return var2;
   }
}
