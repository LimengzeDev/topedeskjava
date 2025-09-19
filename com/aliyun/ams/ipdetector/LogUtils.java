package com.aliyun.ams.ipdetector;

import android.util.Log;

public class LogUtils {
   private static final String TAG = "IP_";
   private static boolean sLogEnabled;

   public static void d(String var0, String var1) {
      if (sLogEnabled) {
         StringBuilder var2 = new StringBuilder();
         var2.append("IP_");
         var2.append(var0);
         Log.d(var2.toString(), var1);
      }

   }

   public static void d(String var0, String var1, Throwable var2) {
      if (sLogEnabled) {
         StringBuilder var3 = new StringBuilder();
         var3.append("IP_");
         var3.append(var0);
         Log.d(var3.toString(), var1, var2);
      }

   }

   public static void e(String var0, String var1) {
      if (sLogEnabled) {
         StringBuilder var2 = new StringBuilder();
         var2.append("IP_");
         var2.append(var0);
         Log.e(var2.toString(), var1);
      }

   }

   public static void e(String var0, String var1, Throwable var2) {
      if (sLogEnabled) {
         StringBuilder var3 = new StringBuilder();
         var3.append("IP_");
         var3.append(var0);
         Log.e(var3.toString(), var1, var2);
      }

   }

   public static void i(String var0, String var1) {
      if (sLogEnabled) {
         StringBuilder var2 = new StringBuilder();
         var2.append("IP_");
         var2.append(var0);
         Log.i(var2.toString(), var1);
      }

   }

   public static void i(String var0, String var1, Throwable var2) {
      if (sLogEnabled) {
         StringBuilder var3 = new StringBuilder();
         var3.append("IP_");
         var3.append(var0);
         Log.i(var3.toString(), var1, var2);
      }

   }

   public static void setLogEnabled(boolean var0) {
      sLogEnabled = var0;
   }
}
