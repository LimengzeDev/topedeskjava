package com.liulishuo.filedownloader.download;

public interface ProcessCallback {
   boolean isRetry(Exception var1);

   void onCompleted(DownloadRunnable var1, long var2, long var4);

   void onError(Exception var1);

   void onProgress(long var1);

   void onRetry(Exception var1);

   void syncProgressFromCache();
}
