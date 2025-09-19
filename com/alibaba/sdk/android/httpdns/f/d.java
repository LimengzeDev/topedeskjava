package com.alibaba.sdk.android.httpdns.f;

import android.content.Context;
import com.alibaba.sdk.android.httpdns.HttpDnsService;
import com.alibaba.sdk.android.httpdns.impl.ErrorImpl;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.util.HashMap;

public class d {
   private final c a;
   private final ErrorImpl a = new ErrorImpl();
   private final HashMap<String, HttpDnsService> a;

   public d(c var1) {
      this.a = var1;
      this.a = new HashMap();
   }

   public HttpDnsService a(Context var1, String var2, String var3) {
      String var5;
      if (var1 == null) {
         var5 = "init httpdns with null context!!";
      } else {
         if (var2 != null && !var2.equals("")) {
            HttpDnsService var4 = (HttpDnsService)this.a.get(var2);
            HttpDnsService var6;
            if (var4 == null) {
               var6 = this.a.a(var1, var2, var3);
               this.a.put(var2, var6);
            } else {
               var6 = var4;
               if (var4 instanceof e) {
                  ((e)var4).b(var3);
                  var6 = var4;
               }
            }

            return var6;
         }

         var5 = "init httpdns with emtpy account!!";
      }

      HttpDnsLog.b(var5);
      return this.a;
   }
}
