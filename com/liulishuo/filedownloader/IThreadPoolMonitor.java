package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.model.FileDownloadModel;

public interface IThreadPoolMonitor {
   int findRunningTaskIdBySameTempPath(String var1, int var2);

   boolean isDownloading(FileDownloadModel var1);
}
