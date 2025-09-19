package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.message.MessageSnapshot;

public interface ITaskHunter extends IDownloadSpeed.Lookup {
   void free();

   Throwable getErrorCause();

   String getEtag();

   int getRetryingTimes();

   long getSofarBytes();

   byte getStatus();

   long getTotalBytes();

   void intoLaunchPool();

   boolean isLargeFile();

   boolean isResuming();

   boolean isReusedOldFile();

   boolean pause();

   void reset();

   public interface IMessageHandler {
      IFileDownloadMessenger getMessenger();

      MessageSnapshot prepareErrorMessage(Throwable var1);

      boolean updateKeepAhead(MessageSnapshot var1);

      boolean updateKeepFlow(MessageSnapshot var1);

      boolean updateMoreLikelyCompleted(MessageSnapshot var1);

      boolean updateSameFilePathTaskRunning(MessageSnapshot var1);
   }

   public interface IStarter {
      boolean equalListener(FileDownloadListener var1);

      void start();
   }
}
