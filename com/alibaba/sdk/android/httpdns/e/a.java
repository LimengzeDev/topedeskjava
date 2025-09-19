package com.alibaba.sdk.android.httpdns.e;

import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;

public class a implements Thread.UncaughtExceptionHandler {
   private void a(Throwable var1) {
   }

   public void uncaughtException(Thread var1, Throwable var2) {
      try {
         StringBuilder var3 = new StringBuilder();
         var3.append("Catch an uncaught exception, ");
         var3.append(var1.getName());
         var3.append(", error message: ");
         var3.append(var2.getMessage());
         HttpDnsLog.a(var3.toString(), var2);
         this.a(var2);
         var2.printStackTrace();
      } catch (Exception var4) {
         var4.printStackTrace();
      }

   }
}
