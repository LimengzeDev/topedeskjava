package com.liulishuo.filedownloader.util;

import android.app.Notification;

public class DownloadServiceNotConnectedHelper {
   private static final String CAUSE = ", but the download service isn't connected yet.";
   private static final String TIPS = "\nYou can use FileDownloader#isServiceConnected() to check whether the service has been connected, \nbesides you can use following functions easier to control your code invoke after the service has been connected: \n1. FileDownloader#bindService(Runnable)\n2. FileDownloader#insureServiceBind()\n3. FileDownloader#insureServiceBindAsync()";

   public static boolean clearAllTaskData() {
      log("request clear all tasks data in the database");
      return false;
   }

   public static boolean clearTaskData(int var0) {
      log("request clear the task[%d] data in the database", var0);
      return false;
   }

   public static long getSofar(int var0) {
      log("request get the downloaded so far byte for the task[%d] in the download service", var0);
      return 0L;
   }

   public static byte getStatus(int var0) {
      log("request get the status for the task[%d] in the download service", var0);
      return 0;
   }

   public static long getTotal(int var0) {
      log("request get the total byte for the task[%d] in the download service", var0);
      return 0L;
   }

   public static boolean isDownloading(String var0, String var1) {
      log("request check the task([%s], [%s]) is downloading in the download service", var0, var1);
      return false;
   }

   public static boolean isIdle() {
      log("request check the download service is idle");
      return true;
   }

   private static void log(String var0, Object... var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var0);
      var2.append(", but the download service isn't connected yet.");
      var2.append("\nYou can use FileDownloader#isServiceConnected() to check whether the service has been connected, \nbesides you can use following functions easier to control your code invoke after the service has been connected: \n1. FileDownloader#bindService(Runnable)\n2. FileDownloader#insureServiceBind()\n3. FileDownloader#insureServiceBindAsync()");
      FileDownloadLog.w(DownloadServiceNotConnectedHelper.class, var2.toString(), var1);
   }

   public static boolean pause(int var0) {
      log("request pause the task[%d] in the download service", var0);
      return false;
   }

   public static void pauseAllTasks() {
      log("request pause all tasks in the download service");
   }

   public static boolean setMaxNetworkThreadCount(int var0) {
      log("request set the max network thread count[%d] in the download service", var0);
      return false;
   }

   public static boolean start(String var0, String var1, boolean var2) {
      log("request start the task([%s], [%s], [%B]) in the download service", var0, var1, var2);
      return false;
   }

   public static void startForeground(int var0, Notification var1) {
      log("request set the download service as the foreground service([%d],[%s]),", var0, var1);
   }

   public static void stopForeground(boolean var0) {
      log("request cancel the foreground status[%B] for the download service", var0);
   }
}
