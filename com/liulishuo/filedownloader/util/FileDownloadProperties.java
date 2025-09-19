package com.liulishuo.filedownloader.util;

public class FileDownloadProperties {
   private static final String FALSE_STRING = "false";
   private static final String KEY_BROADCAST_COMPLETED = "broadcast.completed";
   private static final String KEY_DOWNLOAD_MAX_NETWORK_THREAD_COUNT = "download.max-network-thread-count";
   private static final String KEY_DOWNLOAD_MIN_PROGRESS_STEP = "download.min-progress-step";
   private static final String KEY_DOWNLOAD_MIN_PROGRESS_TIME = "download.min-progress-time";
   private static final String KEY_FILE_NON_PRE_ALLOCATION = "file.non-pre-allocation";
   private static final String KEY_HTTP_LENIENT = "http.lenient";
   private static final String KEY_PROCESS_NON_SEPARATE = "process.non-separate";
   private static final String KEY_TRIAL_CONNECTION_HEAD_METHOD = "download.trial-connection-head-method";
   private static final String TRUE_STRING = "true";
   public final boolean broadcastCompleted;
   public final int downloadMaxNetworkThreadCount;
   public final int downloadMinProgressStep;
   public final long downloadMinProgressTime;
   public final boolean fileNonPreAllocation;
   public final boolean httpLenient;
   public final boolean processNonSeparate;
   public final boolean trialConnectionHeadMethod;

   private FileDownloadProperties() {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   FileDownloadProperties(Object var1) {
      this();
   }

   public static FileDownloadProperties getImpl() {
      return FileDownloadProperties.HolderClass.INSTANCE;
   }

   public static int getValidNetworkThreadCount(int var0) {
      Class var3 = FileDownloadProperties.class;
      Integer var2 = 1;
      Integer var1 = 12;
      if (var0 > 12) {
         FileDownloadLog.w(var3, "require the count of network thread  is %d, what is more than the max valid count(%d), so adjust to %d auto", var0, var1, var1);
         return 12;
      } else if (var0 < 1) {
         FileDownloadLog.w(var3, "require the count of network thread  is %d, what is less than the min valid count(%d), so adjust to %d auto", var0, var2, var2);
         return 1;
      } else {
         return var0;
      }
   }

   public static class HolderClass {
      private static final FileDownloadProperties INSTANCE = new FileDownloadProperties();
   }
}
