package com.alibaba.sdk.android.oss.common;

import android.util.Log;

public class OSSLog {
   private static final String TAG = "OSS-Android-SDK";
   private static boolean enableLog;

   public static void disableLog() {
      enableLog = false;
   }

   public static void enableLog() {
      enableLog = true;
   }

   public static boolean isEnableLog() {
      return enableLog;
   }

   private static void log2Local(String var0, boolean var1) {
      if (var1) {
         OSSLogToFileUtils.getInstance().write(var0);
      }

   }

   public static void logDebug(String var0) {
      logDebug("OSS-Android-SDK", var0);
   }

   public static void logDebug(String var0, String var1) {
      logDebug(var0, var1, true);
   }

   public static void logDebug(String var0, String var1, boolean var2) {
      if (enableLog) {
         Log.d(var0, "[Debug]: ".concat(var1));
         log2Local(var1, var2);
      }

   }

   public static void logDebug(String var0, boolean var1) {
      logDebug("OSS-Android-SDK", var0, var1);
   }

   public static void logError(String var0) {
      logError("OSS-Android-SDK", var0);
   }

   public static void logError(String var0, String var1) {
      logDebug(var0, var1, true);
   }

   public static void logError(String var0, String var1, boolean var2) {
      if (enableLog) {
         Log.d(var0, "[Error]: ".concat(var1));
         log2Local(var1, var2);
      }

   }

   public static void logError(String var0, boolean var1) {
      logError("OSS-Android-SDK", var0, var1);
   }

   public static void logInfo(String var0) {
      logInfo(var0, true);
   }

   public static void logInfo(String var0, boolean var1) {
      if (enableLog) {
         Log.i("OSS-Android-SDK", "[INFO]: ".concat(var0));
         log2Local(var0, var1);
      }

   }

   public static void logThrowable2Local(Throwable var0) {
      if (enableLog) {
         OSSLogToFileUtils.getInstance().write(var0);
      }

   }

   public static void logVerbose(String var0) {
      logVerbose(var0, true);
   }

   public static void logVerbose(String var0, boolean var1) {
      if (enableLog) {
         Log.v("OSS-Android-SDK", "[Verbose]: ".concat(var0));
         log2Local(var0, var1);
      }

   }

   public static void logWarn(String var0) {
      logWarn(var0, true);
   }

   public static void logWarn(String var0, boolean var1) {
      if (enableLog) {
         Log.w("OSS-Android-SDK", "[Warn]: ".concat(var0));
         log2Local(var0, var1);
      }

   }
}
