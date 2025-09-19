package com.alibaba.android.arouter.utils;

import android.util.Log;
import com.alibaba.android.arouter.facade.template.ILogger;

public class DefaultLogger implements ILogger {
   private static boolean isMonitorMode;
   private static boolean isShowLog;
   private static boolean isShowStackTrace;
   private String defaultTag = "ARouter";

   public DefaultLogger() {
   }

   public DefaultLogger(String var1) {
      this.defaultTag = var1;
   }

   public static String getExtInfo(StackTraceElement var0) {
      StringBuilder var5 = new StringBuilder("[");
      if (isShowStackTrace) {
         String var6 = Thread.currentThread().getName();
         String var7 = var0.getFileName();
         String var4 = var0.getClassName();
         String var8 = var0.getMethodName();
         long var2 = Thread.currentThread().getId();
         int var1 = var0.getLineNumber();
         var5.append("ThreadId=");
         var5.append(var2);
         var5.append(" & ");
         var5.append("ThreadName=");
         var5.append(var6);
         var5.append(" & ");
         var5.append("FileName=");
         var5.append(var7);
         var5.append(" & ");
         var5.append("ClassName=");
         var5.append(var4);
         var5.append(" & ");
         var5.append("MethodName=");
         var5.append(var8);
         var5.append(" & ");
         var5.append("LineNumber=");
         var5.append(var1);
      }

      var5.append(" ] ");
      return var5.toString();
   }

   public void debug(String var1, String var2) {
      if (isShowLog) {
         StackTraceElement var4 = Thread.currentThread().getStackTrace()[3];
         String var3 = var1;
         if (android.text.TextUtils.isEmpty(var1)) {
            var3 = this.getDefaultTag();
         }

         StringBuilder var5 = new StringBuilder();
         var5.append(var2);
         var5.append(getExtInfo(var4));
         Log.d(var3, var5.toString());
      }

   }

   public void error(String var1, String var2) {
      if (isShowLog) {
         StackTraceElement var4 = Thread.currentThread().getStackTrace()[3];
         String var3 = var1;
         if (android.text.TextUtils.isEmpty(var1)) {
            var3 = this.getDefaultTag();
         }

         StringBuilder var5 = new StringBuilder();
         var5.append(var2);
         var5.append(getExtInfo(var4));
         Log.e(var3, var5.toString());
      }

   }

   public String getDefaultTag() {
      return this.defaultTag;
   }

   public void info(String var1, String var2) {
      if (isShowLog) {
         StackTraceElement var4 = Thread.currentThread().getStackTrace()[3];
         String var3 = var1;
         if (android.text.TextUtils.isEmpty(var1)) {
            var3 = this.getDefaultTag();
         }

         StringBuilder var5 = new StringBuilder();
         var5.append(var2);
         var5.append(getExtInfo(var4));
         Log.i(var3, var5.toString());
      }

   }

   public boolean isMonitorMode() {
      return isMonitorMode;
   }

   public void monitor(String var1) {
      if (isShowLog && this.isMonitorMode()) {
         StackTraceElement var2 = Thread.currentThread().getStackTrace()[3];
         StringBuilder var3 = new StringBuilder();
         var3.append(this.defaultTag);
         var3.append("::monitor");
         String var5 = var3.toString();
         StringBuilder var4 = new StringBuilder();
         var4.append(var1);
         var4.append(getExtInfo(var2));
         Log.d(var5, var4.toString());
      }

   }

   public void showLog(boolean var1) {
      isShowLog = var1;
   }

   public void showMonitor(boolean var1) {
      isMonitorMode = var1;
   }

   public void showStackTrace(boolean var1) {
      isShowStackTrace = var1;
   }

   public void warning(String var1, String var2) {
      if (isShowLog) {
         StackTraceElement var4 = Thread.currentThread().getStackTrace()[3];
         String var3 = var1;
         if (android.text.TextUtils.isEmpty(var1)) {
            var3 = this.getDefaultTag();
         }

         StringBuilder var5 = new StringBuilder();
         var5.append(var2);
         var5.append(getExtInfo(var4));
         Log.w(var3, var5.toString());
      }

   }
}
