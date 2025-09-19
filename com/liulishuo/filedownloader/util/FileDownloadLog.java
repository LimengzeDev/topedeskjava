package com.liulishuo.filedownloader.util;

import android.util.Log;

public class FileDownloadLog {
   public static boolean NEED_LOG;
   private static final String TAG = "FileDownloader.";

   public static void d(Object var0, String var1, Object... var2) {
      log(3, var0, var1, var2);
   }

   public static void e(Object var0, String var1, Object... var2) {
      log(6, var0, var1, var2);
   }

   public static void e(Object var0, Throwable var1, String var2, Object... var3) {
      log(6, var0, var1, var2, var3);
   }

   private static String getTag(Object var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("FileDownloader.");
      Class var2;
      if (var0 instanceof Class) {
         var2 = (Class)var0;
      } else {
         var2 = var0.getClass();
      }

      var1.append(var2.getSimpleName());
      return var1.toString();
   }

   public static void i(Object var0, String var1, Object... var2) {
      log(4, var0, var1, var2);
   }

   private static void log(int var0, Object var1, String var2, Object... var3) {
      log(var0, var1, (Throwable)null, var2, var3);
   }

   private static void log(int var0, Object var1, Throwable var2, String var3, Object... var4) {
      boolean var5;
      if (var0 >= 5) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var5 || NEED_LOG) {
         Log.println(var0, getTag(var1), FileDownloadUtils.formatString(var3, var4));
         if (var2 != null) {
            var2.printStackTrace();
         }

      }
   }

   public static void v(Object var0, String var1, Object... var2) {
      log(2, var0, var1, var2);
   }

   public static void w(Object var0, String var1, Object... var2) {
      log(5, var0, var1, var2);
   }
}
