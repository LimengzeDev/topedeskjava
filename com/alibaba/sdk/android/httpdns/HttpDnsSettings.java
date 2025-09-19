package com.alibaba.sdk.android.httpdns;

import android.content.Context;

public class HttpDnsSettings {
   private static NetworkChecker a = new NetworkChecker() {
      public boolean isIpv6Only() {
         return false;
      }
   };
   private static boolean a;

   public static void setDailyReport(boolean var0) {
      a = var0;
   }

   @Deprecated
   public static void setNetworkChecker(NetworkChecker var0) {
      a = var0;
   }

   public interface NetworkChecker {
      boolean isIpv6Only();
   }

   public interface NetworkDetector {
      NetType getNetType(Context var1);
   }
}
