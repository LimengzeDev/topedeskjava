package com.liulishuo.filedownloader;

import java.util.List;

public interface IQueuesHandler {
   boolean contain(int var1);

   void freezeAllSerialQueues();

   int serialQueueSize();

   boolean startQueueParallel(FileDownloadListener var1);

   boolean startQueueSerial(FileDownloadListener var1);

   void unFreezeSerialQueues(List<Integer> var1);
}
