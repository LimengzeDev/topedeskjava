package com.alibaba.sdk.android.httpdns.d;

import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;

public class f {
   public static com.alibaba.sdk.android.httpdns.c.b a(String var0) {
      var0.hashCode();
      var0.hashCode();
      int var2 = var0.hashCode();
      byte var1 = -1;
      switch (var2) {
         case 3201:
            if (var0.equals("de")) {
               var1 = 0;
            }
            break;
         case 3331:
            if (var0.equals("hk")) {
               var1 = 1;
            }
            break;
         case 3668:
            if (var0.equals("sg")) {
               var1 = 2;
            }
            break;
         case 3742:
            if (var0.equals("us")) {
               var1 = 3;
            }
            break;
         case 111267:
            if (var0.equals("pre")) {
               var1 = 4;
            }
      }

      boolean var3 = HttpDnsLog.a();
      com.alibaba.sdk.android.httpdns.c.b var4;
      switch (var1) {
         case 0:
            if (var3) {
               HttpDnsLog.a("use de region");
            }

            var4 = c.a();
            break;
         case 1:
            if (var3) {
               HttpDnsLog.a("use hk region");
            }

            var4 = d.a();
            break;
         case 2:
            if (var3) {
               HttpDnsLog.a("use sg region");
            }

            var4 = g.a();
            break;
         case 3:
            if (var3) {
               HttpDnsLog.a("use us region");
            }

            var4 = a.a();
            break;
         case 4:
            if (var3) {
               HttpDnsLog.a("use pre region");
            }

            var4 = e.a();
            break;
         default:
            if (var3) {
               HttpDnsLog.a("use default region");
            }

            var4 = b.a();
      }

      return var4;
   }

   public static com.alibaba.sdk.android.httpdns.c.b b(String var0) {
      var0.hashCode();
      var0.hashCode();
      int var2 = var0.hashCode();
      byte var1 = -1;
      switch (var2) {
         case 3201:
            if (var0.equals("de")) {
               var1 = 0;
            }
            break;
         case 3331:
            if (var0.equals("hk")) {
               var1 = 1;
            }
            break;
         case 3668:
            if (var0.equals("sg")) {
               var1 = 2;
            }
            break;
         case 3742:
            if (var0.equals("us")) {
               var1 = 3;
            }
            break;
         case 111267:
            if (var0.equals("pre")) {
               var1 = 4;
            }
      }

      com.alibaba.sdk.android.httpdns.c.b var3;
      switch (var1) {
         case 0:
            var3 = c.b();
            break;
         case 1:
            var3 = d.b();
            break;
         case 2:
            var3 = g.b();
            break;
         case 3:
            var3 = a.b();
            break;
         case 4:
            var3 = e.b();
            break;
         default:
            var3 = b.b();
      }

      return var3;
   }
}
