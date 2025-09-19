package com.liulishuo.filedownloader.util;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.liulishuo.filedownloader.BaseDownloadTask;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class FileDownloadSerialQueue {
   public static final int ID_INVALID = 0;
   private static final int WHAT_NEXT = 1;
   final SerialFinishCallback finishCallback;
   private final Handler mHandler;
   private final HandlerThread mHandlerThread;
   private final BlockingQueue<BaseDownloadTask> mTasks = new LinkedBlockingQueue();
   private final Object operationLock = new Object();
   volatile boolean paused = false;
   private final List<BaseDownloadTask> pausedList = new ArrayList();
   volatile BaseDownloadTask workingTask;

   public FileDownloadSerialQueue() {
      HandlerThread var1 = new HandlerThread(FileDownloadUtils.getThreadPoolName("SerialDownloadManager"));
      this.mHandlerThread = var1;
      var1.start();
      this.mHandler = new Handler(var1.getLooper(), new SerialLoop(this));
      this.finishCallback = new SerialFinishCallback(new WeakReference(this));
      this.sendNext();
   }

   private void sendNext() {
      this.mHandler.sendEmptyMessage(1);
   }

   public void enqueue(BaseDownloadTask param1) {
      // $FF: Couldn't be decompiled
   }

   public int getWaitingTaskCount() {
      return this.mTasks.size() + this.pausedList.size();
   }

   public int getWorkingTaskId() {
      int var1;
      if (this.workingTask != null) {
         var1 = this.workingTask.getId();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public void pause() {
      SerialFinishCallback var1 = this.finishCallback;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label197: {
         try {
            if (this.paused) {
               FileDownloadLog.w(this, "require pause this queue(remain %d), but it has already been paused", this.mTasks.size());
               return;
            }
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label197;
         }

         try {
            this.paused = true;
            this.mTasks.drainTo(this.pausedList);
            if (this.workingTask != null) {
               this.workingTask.removeFinishListener(this.finishCallback);
               this.workingTask.pause();
            }
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label197;
         }

         label187:
         try {
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label187;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            continue;
         }
      }
   }

   public void resume() {
      SerialFinishCallback var2 = this.finishCallback;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label282: {
         try {
            if (!this.paused) {
               FileDownloadLog.w(this, "require resume this queue(remain %d), but it is still running", this.mTasks.size());
               return;
            }
         } catch (Throwable var32) {
            var10000 = var32;
            var10001 = false;
            break label282;
         }

         label272: {
            try {
               this.paused = false;
               this.mTasks.addAll(this.pausedList);
               this.pausedList.clear();
               if (this.workingTask == null) {
                  this.sendNext();
                  break label272;
               }
            } catch (Throwable var31) {
               var10000 = var31;
               var10001 = false;
               break label282;
            }

            try {
               this.workingTask.addFinishListener(this.finishCallback);
               this.workingTask.start();
            } catch (Throwable var30) {
               var10000 = var30;
               var10001 = false;
               break label282;
            }
         }

         label263:
         try {
            return;
         } catch (Throwable var29) {
            var10000 = var29;
            var10001 = false;
            break label263;
         }
      }

      while(true) {
         Throwable var1 = var10000;

         try {
            throw var1;
         } catch (Throwable var28) {
            var10000 = var28;
            var10001 = false;
            continue;
         }
      }
   }

   public List<BaseDownloadTask> shutdown() {
      SerialFinishCallback var1 = this.finishCallback;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (this.workingTask != null) {
               this.pause();
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            ArrayList var15 = new ArrayList(this.pausedList);
            this.pausedList.clear();
            this.mHandler.removeMessages(1);
            this.mHandlerThread.interrupt();
            this.mHandlerThread.quit();
            return var15;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   private static class SerialFinishCallback implements BaseDownloadTask.FinishListener {
      private final WeakReference<FileDownloadSerialQueue> mQueueWeakReference;

      SerialFinishCallback(WeakReference<FileDownloadSerialQueue> var1) {
         this.mQueueWeakReference = var1;
      }

      public void over(BaseDownloadTask var1) {
         synchronized(this){}

         Throwable var10000;
         label220: {
            boolean var10001;
            WeakReference var23;
            try {
               var1.removeFinishListener(this);
               var23 = this.mQueueWeakReference;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label220;
            }

            if (var23 == null) {
               return;
            }

            FileDownloadSerialQueue var24;
            try {
               var24 = (FileDownloadSerialQueue)var23.get();
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label220;
            }

            if (var24 == null) {
               return;
            }

            boolean var2;
            try {
               var24.workingTask = null;
               var2 = var24.paused;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label220;
            }

            if (var2) {
               return;
            }

            try {
               var24.sendNext();
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               break label220;
            }

            return;
         }

         Throwable var25 = var10000;
         throw var25;
      }
   }

   private class SerialLoop implements Handler.Callback {
      final FileDownloadSerialQueue this$0;

      private SerialLoop(FileDownloadSerialQueue var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      SerialLoop(FileDownloadSerialQueue var1, Object var2) {
         this(var1);
      }

      public boolean handleMessage(Message var1) {
         if (var1.what == 1) {
            try {
               if (!this.this$0.paused) {
                  FileDownloadSerialQueue var3 = this.this$0;
                  var3.workingTask = (BaseDownloadTask)var3.mTasks.take();
                  this.this$0.workingTask.addFinishListener(this.this$0.finishCallback).start();
               }
            } catch (InterruptedException var2) {
            }
         }

         return false;
      }
   }
}
