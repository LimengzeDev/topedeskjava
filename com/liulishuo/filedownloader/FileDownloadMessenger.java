package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.message.BlockCompleteMessage;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

class FileDownloadMessenger implements IFileDownloadMessenger {
   private boolean mIsDiscard = false;
   private BaseDownloadTask.LifeCycleCallback mLifeCycleCallback;
   private BaseDownloadTask.IRunningTask mTask;
   private Queue<MessageSnapshot> parcelQueue;

   FileDownloadMessenger(BaseDownloadTask.IRunningTask var1, BaseDownloadTask.LifeCycleCallback var2) {
      this.init(var1, var2);
   }

   private void init(BaseDownloadTask.IRunningTask var1, BaseDownloadTask.LifeCycleCallback var2) {
      this.mTask = var1;
      this.mLifeCycleCallback = var2;
      this.parcelQueue = new LinkedBlockingQueue();
   }

   private void inspectAndHandleOverStatus(int var1) {
      if (FileDownloadStatus.isOver(var1)) {
         if (!this.parcelQueue.isEmpty()) {
            MessageSnapshot var2 = (MessageSnapshot)this.parcelQueue.peek();
            FileDownloadLog.w(this, "the messenger[%s](with id[%d]) has already accomplished all his job, but there still are some messages in parcel queue[%d] queue-top-status[%d]", this, var2.getId(), this.parcelQueue.size(), var2.getStatus());
         }

         this.mTask = null;
      }

   }

   private void process(MessageSnapshot var1) {
      BaseDownloadTask.IRunningTask var2 = this.mTask;
      if (var2 == null) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "occur this case, it would be the host task of this messenger has been over(paused/warn/completed/error) on the other thread before receiving the snapshot(id[%d], status[%d])", var1.getId(), var1.getStatus());
         }

      } else {
         if (!this.mIsDiscard && var2.getOrigin().getListener() != null) {
            this.parcelQueue.offer(var1);
            FileDownloadMessageStation.getImpl().requestEnqueue(this);
         } else {
            if ((FileDownloadMonitor.isValid() || this.mTask.isContainFinishListener()) && var1.getStatus() == 4) {
               this.mLifeCycleCallback.onOver();
            }

            this.inspectAndHandleOverStatus(var1.getStatus());
         }

      }
   }

   public void discard() {
      this.mIsDiscard = true;
   }

   public boolean handoverDirectly() {
      return this.mTask.getOrigin().isSyncCallback();
   }

   public void handoverMessage() {
      if (!this.mIsDiscard) {
         MessageSnapshot var4 = (MessageSnapshot)this.parcelQueue.poll();
         byte var1 = var4.getStatus();
         BaseDownloadTask.IRunningTask var2 = this.mTask;
         if (var2 == null) {
            throw new IllegalArgumentException(FileDownloadUtils.formatString("can't handover the message, no master to receive this message(status[%d]) size[%d]", Integer.valueOf(var1), this.parcelQueue.size()));
         } else {
            BaseDownloadTask var3 = var2.getOrigin();
            FileDownloadListener var5 = var3.getListener();
            ITaskHunter.IMessageHandler var8 = var2.getMessageHandler();
            this.inspectAndHandleOverStatus(var1);
            if (var5 != null && !var5.isInvalid()) {
               if (var1 == 4) {
                  try {
                     var5.blockComplete(var3);
                     this.notifyCompleted(((BlockCompleteMessage)var4).transmitToCompleted());
                  } catch (Throwable var7) {
                     this.notifyError(var8.prepareErrorMessage(var7));
                     return;
                  }
               } else {
                  FileDownloadLargeFileListener var9 = null;
                  if (var5 instanceof FileDownloadLargeFileListener) {
                     var9 = (FileDownloadLargeFileListener)var5;
                  }

                  if (var1 != -4) {
                     if (var1 != -3) {
                        if (var1 != -2) {
                           if (var1 != -1) {
                              if (var1 != 1) {
                                 if (var1 != 2) {
                                    if (var1 != 3) {
                                       if (var1 != 5) {
                                          if (var1 == 6) {
                                             var5.started(var3);
                                          }
                                       } else if (var9 != null) {
                                          var9.retry(var3, var4.getThrowable(), var4.getRetryingTimes(), var4.getLargeSofarBytes());
                                       } else {
                                          var5.retry(var3, var4.getThrowable(), var4.getRetryingTimes(), var4.getSmallSofarBytes());
                                       }
                                    } else if (var9 != null) {
                                       var9.progress(var3, var4.getLargeSofarBytes(), var3.getLargeFileTotalBytes());
                                    } else {
                                       var5.progress(var3, var4.getSmallSofarBytes(), var3.getSmallFileTotalBytes());
                                    }
                                 } else if (var9 != null) {
                                    var9.connected(var3, var4.getEtag(), var4.isResuming(), var3.getLargeFileSoFarBytes(), var4.getLargeTotalBytes());
                                 } else {
                                    var5.connected(var3, var4.getEtag(), var4.isResuming(), var3.getSmallFileSoFarBytes(), var4.getSmallTotalBytes());
                                 }
                              } else if (var9 != null) {
                                 var9.pending(var3, var4.getLargeSofarBytes(), var4.getLargeTotalBytes());
                              } else {
                                 var5.pending(var3, var4.getSmallSofarBytes(), var4.getSmallTotalBytes());
                              }
                           } else {
                              var5.error(var3, var4.getThrowable());
                           }
                        } else if (var9 != null) {
                           var9.paused(var3, var4.getLargeSofarBytes(), var4.getLargeTotalBytes());
                        } else {
                           var5.paused(var3, var4.getSmallSofarBytes(), var4.getSmallTotalBytes());
                        }
                     } else {
                        var5.completed(var3);
                     }
                  } else {
                     var5.warn(var3);
                  }
               }
            }

         }
      }
   }

   public boolean isBlockingCompleted() {
      boolean var1;
      if (((MessageSnapshot)this.parcelQueue.peek()).getStatus() == 4) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean notifyBegin() {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "notify begin %s", this.mTask);
      }

      if (this.mTask == null) {
         FileDownloadLog.w(this, "can't begin the task, the holder fo the messenger is nil, %d", this.parcelQueue.size());
         return false;
      } else {
         this.mLifeCycleCallback.onBegin();
         return true;
      }
   }

   public void notifyBlockComplete(MessageSnapshot var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "notify block completed %s %s", this.mTask, Thread.currentThread().getName());
      }

      this.mLifeCycleCallback.onIng();
      this.process(var1);
   }

   public void notifyCompleted(MessageSnapshot var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "notify completed %s", this.mTask);
      }

      this.mLifeCycleCallback.onOver();
      this.process(var1);
   }

   public void notifyConnected(MessageSnapshot var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "notify connected %s", this.mTask);
      }

      this.mLifeCycleCallback.onIng();
      this.process(var1);
   }

   public void notifyError(MessageSnapshot var1) {
      if (FileDownloadLog.NEED_LOG) {
         BaseDownloadTask.IRunningTask var2 = this.mTask;
         FileDownloadLog.d(this, "notify error %s %s", var2, var2.getOrigin().getErrorCause());
      }

      this.mLifeCycleCallback.onOver();
      this.process(var1);
   }

   public void notifyPaused(MessageSnapshot var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "notify paused %s", this.mTask);
      }

      this.mLifeCycleCallback.onOver();
      this.process(var1);
   }

   public void notifyPending(MessageSnapshot var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "notify pending %s", this.mTask);
      }

      this.mLifeCycleCallback.onIng();
      this.process(var1);
   }

   public void notifyProgress(MessageSnapshot var1) {
      BaseDownloadTask var2 = this.mTask.getOrigin();
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "notify progress %s %d %d", var2, var2.getLargeFileSoFarBytes(), var2.getLargeFileTotalBytes());
      }

      if (var2.getCallbackProgressTimes() <= 0) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "notify progress but client not request notify %s", this.mTask);
         }

      } else {
         this.mLifeCycleCallback.onIng();
         this.process(var1);
      }
   }

   public void notifyRetry(MessageSnapshot var1) {
      if (FileDownloadLog.NEED_LOG) {
         BaseDownloadTask var2 = this.mTask.getOrigin();
         FileDownloadLog.d(this, "notify retry %s %d %d %s", this.mTask, var2.getAutoRetryTimes(), var2.getRetryingTimes(), var2.getErrorCause());
      }

      this.mLifeCycleCallback.onIng();
      this.process(var1);
   }

   public void notifyStarted(MessageSnapshot var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "notify started %s", this.mTask);
      }

      this.mLifeCycleCallback.onIng();
      this.process(var1);
   }

   public void notifyWarn(MessageSnapshot var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "notify warn %s", this.mTask);
      }

      this.mLifeCycleCallback.onOver();
      this.process(var1);
   }

   public void reAppointment(BaseDownloadTask.IRunningTask var1, BaseDownloadTask.LifeCycleCallback var2) {
      if (this.mTask == null) {
         this.init(var1, var2);
      } else {
         throw new IllegalStateException(FileDownloadUtils.formatString("the messenger is working, can't re-appointment for %s", var1));
      }
   }

   public String toString() {
      BaseDownloadTask.IRunningTask var2 = this.mTask;
      int var1;
      if (var2 == null) {
         var1 = -1;
      } else {
         var1 = var2.getOrigin().getId();
      }

      return FileDownloadUtils.formatString("%d:%s", var1, super.toString());
   }
}
