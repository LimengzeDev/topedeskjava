package com.liulishuo.filedownloader;

public class FileDownloadMonitor {
   private static IMonitor monitor;

   public static IMonitor getMonitor() {
      return monitor;
   }

   public static boolean isValid() {
      boolean var0;
      if (getMonitor() != null) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static void releaseGlobalMonitor() {
      monitor = null;
   }

   public static void setGlobalMonitor(IMonitor var0) {
      monitor = var0;
   }

   public interface IMonitor {
      void onRequestStart(int var1, boolean var2, FileDownloadListener var3);

      void onRequestStart(BaseDownloadTask var1);

      void onTaskBegin(BaseDownloadTask var1);

      void onTaskOver(BaseDownloadTask var1);

      void onTaskStarted(BaseDownloadTask var1);
   }
}
