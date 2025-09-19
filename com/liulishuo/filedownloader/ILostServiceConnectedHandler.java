package com.liulishuo.filedownloader;

public interface ILostServiceConnectedHandler {
   boolean dispatchTaskStart(BaseDownloadTask.IRunningTask var1);

   boolean isInWaitingList(BaseDownloadTask.IRunningTask var1);

   void taskWorkFine(BaseDownloadTask.IRunningTask var1);
}
