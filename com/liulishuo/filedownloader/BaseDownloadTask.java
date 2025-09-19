package com.liulishuo.filedownloader;

public interface BaseDownloadTask {
   int DEFAULT_CALLBACK_PROGRESS_MIN_INTERVAL_MILLIS = 10;

   BaseDownloadTask addFinishListener(FinishListener var1);

   BaseDownloadTask addHeader(String var1);

   BaseDownloadTask addHeader(String var1, String var2);

   InQueueTask asInQueueTask();

   boolean cancel();

   int getAutoRetryTimes();

   int getCallbackProgressMinInterval();

   int getCallbackProgressTimes();

   int getDownloadId();

   Throwable getErrorCause();

   String getEtag();

   Throwable getEx();

   String getFilename();

   int getId();

   long getLargeFileSoFarBytes();

   long getLargeFileTotalBytes();

   FileDownloadListener getListener();

   String getPath();

   int getRetryingTimes();

   int getSmallFileSoFarBytes();

   int getSmallFileTotalBytes();

   int getSoFarBytes();

   int getSpeed();

   byte getStatus();

   Object getTag();

   Object getTag(int var1);

   String getTargetFilePath();

   int getTotalBytes();

   String getUrl();

   boolean isAttached();

   boolean isContinue();

   boolean isForceReDownload();

   boolean isLargeFile();

   boolean isPathAsDirectory();

   boolean isResuming();

   boolean isReusedOldFile();

   boolean isRunning();

   boolean isSyncCallback();

   boolean isUsing();

   boolean isWifiRequired();

   boolean pause();

   int ready();

   BaseDownloadTask removeAllHeaders(String var1);

   boolean removeFinishListener(FinishListener var1);

   boolean reuse();

   BaseDownloadTask setAutoRetryTimes(int var1);

   BaseDownloadTask setCallbackProgressIgnored();

   BaseDownloadTask setCallbackProgressMinInterval(int var1);

   BaseDownloadTask setCallbackProgressTimes(int var1);

   BaseDownloadTask setFinishListener(FinishListener var1);

   BaseDownloadTask setForceReDownload(boolean var1);

   BaseDownloadTask setListener(FileDownloadListener var1);

   BaseDownloadTask setMinIntervalUpdateSpeed(int var1);

   BaseDownloadTask setPath(String var1);

   BaseDownloadTask setPath(String var1, boolean var2);

   BaseDownloadTask setSyncCallback(boolean var1);

   BaseDownloadTask setTag(int var1, Object var2);

   BaseDownloadTask setTag(Object var1);

   BaseDownloadTask setWifiRequired(boolean var1);

   int start();

   public interface FinishListener {
      void over(BaseDownloadTask var1);
   }

   public interface IRunningTask {
      void free();

      int getAttachKey();

      ITaskHunter.IMessageHandler getMessageHandler();

      BaseDownloadTask getOrigin();

      Object getPauseLock();

      boolean is(int var1);

      boolean is(FileDownloadListener var1);

      boolean isContainFinishListener();

      boolean isMarkedAdded2List();

      boolean isOver();

      void markAdded2List();

      void setAttachKeyByQueue(int var1);

      void setAttachKeyDefault();

      void startTaskByQueue();

      void startTaskByRescue();
   }

   public interface InQueueTask {
      int enqueue();
   }

   public interface LifeCycleCallback {
      void onBegin();

      void onIng();

      void onOver();
   }
}
