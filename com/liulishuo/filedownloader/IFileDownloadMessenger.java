package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.message.MessageSnapshot;

interface IFileDownloadMessenger {
   void discard();

   boolean handoverDirectly();

   void handoverMessage();

   boolean isBlockingCompleted();

   boolean notifyBegin();

   void notifyBlockComplete(MessageSnapshot var1);

   void notifyCompleted(MessageSnapshot var1);

   void notifyConnected(MessageSnapshot var1);

   void notifyError(MessageSnapshot var1);

   void notifyPaused(MessageSnapshot var1);

   void notifyPending(MessageSnapshot var1);

   void notifyProgress(MessageSnapshot var1);

   void notifyRetry(MessageSnapshot var1);

   void notifyStarted(MessageSnapshot var1);

   void notifyWarn(MessageSnapshot var1);

   void reAppointment(BaseDownloadTask.IRunningTask var1, BaseDownloadTask.LifeCycleCallback var2);
}
