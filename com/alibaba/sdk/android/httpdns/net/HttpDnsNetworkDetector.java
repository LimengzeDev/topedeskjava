package com.alibaba.sdk.android.httpdns.net;

import android.content.Context;
import com.alibaba.sdk.android.httpdns.HttpDnsSettings;
import com.alibaba.sdk.android.httpdns.NetType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p.c;
import com.aliyun.ams.ipdetector.Inet64Util;
import java.util.concurrent.ExecutorService;

public class HttpDnsNetworkDetector implements HttpDnsSettings.NetworkDetector {
   private Context a;
   private NetType a;
   private String a;
   private final ExecutorService a;
   private boolean a;
   private boolean b;

   private HttpDnsNetworkDetector() {
      this.a = c.a("NetType");
      this.a = true;
      this.a = "www.taobao.com";
      this.a = NetType.none;
      this.b = false;
   }

   // $FF: synthetic method
   HttpDnsNetworkDetector(Object var1) {
      this();
   }

   private NetType a(Context var1) {
      this.a = var1.getApplicationContext();

      label488: {
         boolean var10001;
         int var2;
         label481: {
            try {
               if (this.a) {
                  var2 = Inet64Util.getIpStack(var1);
                  break label481;
               }
            } catch (Throwable var58) {
               var10001 = false;
               break label488;
            }

            try {
               var2 = Inet64Util.getIpStackCheckLocal(var1);
            } catch (Throwable var57) {
               var10001 = false;
               break label488;
            }
         }

         try {
            if (HttpDnsLog.a()) {
               StringBuilder var59 = new StringBuilder();
               var59.append("ip detector type is ");
               var59.append(var2);
               HttpDnsLog.a(var59.toString());
            }
         } catch (Throwable var56) {
            var10001 = false;
            break label488;
         }

         if (var2 == 3) {
            label460:
            try {
               return NetType.both;
            } catch (Throwable var52) {
               var10001 = false;
               break label460;
            }
         } else if (var2 == 1) {
            label462:
            try {
               return NetType.v4;
            } catch (Throwable var53) {
               var10001 = false;
               break label462;
            }
         } else if (var2 == 2) {
            label464:
            try {
               return NetType.v6;
            } catch (Throwable var54) {
               var10001 = false;
               break label464;
            }
         } else {
            label466:
            try {
               NetType var60 = NetType.none;
               return var60;
            } catch (Throwable var55) {
               var10001 = false;
               break label466;
            }
         }
      }

      if (HttpDnsLog.a()) {
         HttpDnsLog.c("ip detector not exist.");
      }

      return NetType.none;
   }

   public static HttpDnsNetworkDetector getInstance() {
      return HttpDnsNetworkDetector.b.a;
   }

   public void cleanCache(boolean var1) {
      if (!this.b) {
         this.a = NetType.none;
         if (var1 && this.a != null) {
            this.a.execute(new Runnable(this) {
               final HttpDnsNetworkDetector a;

               {
                  this.a = var1;
               }

               public void run() {
                  if (this.a.a != null) {
                     HttpDnsNetworkDetector var1 = this.a;
                     var1.a = var1.a(var1.a);
                  }

               }
            });
         }

      }
   }

   public void disableCache(boolean var1) {
      this.b = var1;
   }

   public NetType getNetType(Context var1) {
      if (this.b) {
         NetType var4 = this.a(var1);
         if (HttpDnsLog.a()) {
            StringBuilder var5 = new StringBuilder();
            var5.append("ipdetector type is ");
            var5.append(var4.name());
            HttpDnsLog.a(var5.toString());
         }

         return var4;
      } else {
         NetType var2 = this.a;
         if (var2 != NetType.none) {
            return var2;
         } else {
            this.a = this.a(var1);
            if (HttpDnsLog.a()) {
               StringBuilder var3 = new StringBuilder();
               var3.append("ipdetector type is ");
               var3.append(this.a.name());
               HttpDnsLog.a(var3.toString());
            }

            return this.a;
         }
      }
   }

   public void setCheckInterface(boolean var1) {
      this.a = var1;
   }

   public void setHostToCheckNetType(String var1) {
      this.a = var1;
   }

   private static class b {
      private static final HttpDnsNetworkDetector a = new HttpDnsNetworkDetector();
   }
}
