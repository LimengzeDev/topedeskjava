package com.liulishuo.filedownloader.event;

interface IDownloadEventPool {
   boolean addListener(String var1, IDownloadListener var2);

   void asyncPublishInNewThread(IDownloadEvent var1);

   boolean publish(IDownloadEvent var1);

   boolean removeListener(String var1, IDownloadListener var2);
}
