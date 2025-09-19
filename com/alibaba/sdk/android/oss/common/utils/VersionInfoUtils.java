package com.alibaba.sdk.android.oss.common.utils;

import android.os.Build;
import android.os.Build.VERSION;
import com.alibaba.sdk.android.oss.common.OSSLog;

public class VersionInfoUtils {
   private static String userAgent;

   private static String getSystemInfo() {
      StringBuilder var0 = new StringBuilder();
      var0.append("(");
      var0.append(System.getProperty("os.name"));
      StringBuilder var1 = new StringBuilder();
      var1.append("/Android ");
      var1.append(VERSION.RELEASE);
      var0.append(var1.toString());
      var0.append("/");
      var1 = new StringBuilder();
      var1.append(HttpUtil.urlEncode(Build.MODEL, "utf-8"));
      var1.append(";");
      var1.append(HttpUtil.urlEncode(Build.ID, "utf-8"));
      var0.append(var1.toString());
      var0.append(")");
      String var3 = var0.toString();
      var0 = new StringBuilder();
      var0.append("user agent : ");
      var0.append(var3);
      OSSLog.logDebug(var0.toString());
      String var2 = var3;
      if (OSSUtils.isEmptyString(var3)) {
         var2 = System.getProperty("http.agent").replaceAll("[^\\p{ASCII}]", "?");
      }

      return var2;
   }

   public static String getUserAgent(String var0) {
      StringBuilder var1;
      if (OSSUtils.isEmptyString(userAgent)) {
         var1 = new StringBuilder();
         var1.append("aliyun-sdk-android/");
         var1.append(getVersion());
         var1.append(getSystemInfo());
         userAgent = var1.toString();
      }

      if (OSSUtils.isEmptyString(var0)) {
         return userAgent;
      } else {
         var1 = new StringBuilder();
         var1.append(userAgent);
         var1.append("/");
         var1.append(var0);
         return var1.toString();
      }
   }

   public static String getVersion() {
      return "2.9.3";
   }
}
