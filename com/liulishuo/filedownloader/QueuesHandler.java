package com.liulishuo.filedownloader;

import android.os.Handler;
import android.os.Message;
import android.util.SparseArray;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

class QueuesHandler implements IQueuesHandler {
   static final int WHAT_FREEZE = 2;
   static final int WHAT_SERIAL_NEXT = 1;
   static final int WHAT_UNFREEZE = 3;
   private final SparseArray<Handler> mRunningSerialMap = new SparseArray();

   // $FF: synthetic method
   static SparseArray access$200(QueuesHandler var0) {
      return var0.mRunningSerialMap;
   }

   private void freezeSerialHandler(Handler var1) {
      var1.sendEmptyMessage(2);
   }

   private boolean onAssembledTasksToStart(int var1, List<BaseDownloadTask.IRunningTask> var2, FileDownloadListener var3, boolean var4) {
      if (FileDownloadMonitor.isValid()) {
         FileDownloadMonitor.getMonitor().onRequestStart(var2.size(), true, var3);
      }

      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.v(FileDownloader.class, "start list attachKey[%d] size[%d] listener[%s] isSerial[%B]", var1, var2.size(), var3, var4);
      }

      if (var2 != null && !var2.isEmpty()) {
         return false;
      } else {
         FileDownloadLog.w(FileDownloader.class, "Tasks with the listener can't start, because can't find any task with the provided listener, maybe tasks instance has been started in the past, so they are all are inUsing, if in this case, you can use [BaseDownloadTask#reuse] to reuse theme first then start again: [%s, %B]", var3, var4);
         return true;
      }
   }

   private void unFreezeSerialHandler(Handler var1) {
      var1.sendEmptyMessage(3);
   }

   public boolean contain(int var1) {
      boolean var2;
      if (this.mRunningSerialMap.get(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void freezeAllSerialQueues() {
      for(int var1 = 0; var1 < this.mRunningSerialMap.size(); ++var1) {
         int var2 = this.mRunningSerialMap.keyAt(var1);
         this.freezeSerialHandler((Handler)this.mRunningSerialMap.get(var2));
      }

   }

   public int serialQueueSize() {
      return this.mRunningSerialMap.size();
   }

   public boolean startQueueParallel(FileDownloadListener var1) {
      int var2 = var1.hashCode();
      List var3 = FileDownloadList.getImpl().assembleTasksToStart(var2, var1);
      if (this.onAssembledTasksToStart(var2, var3, var1, false)) {
         return false;
      } else {
         Iterator var4 = var3.iterator();

         while(var4.hasNext()) {
            ((BaseDownloadTask.IRunningTask)var4.next()).startTaskByQueue();
         }

         return true;
      }
   }

   public boolean startQueueSerial(FileDownloadListener param1) {
      // $FF: Couldn't be decompiled
   }

   public void unFreezeSerialQueues(List<Integer> var1) {
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         Integer var2 = (Integer)var3.next();
         this.unFreezeSerialHandler((Handler)this.mRunningSerialMap.get(var2));
      }

   }

   private static class SerialFinishListener implements BaseDownloadTask.FinishListener {
      private int nextIndex;
      private final WeakReference<SerialHandlerCallback> wSerialHandlerCallback;

      private SerialFinishListener(WeakReference<SerialHandlerCallback> var1) {
         this.wSerialHandlerCallback = var1;
      }

      // $FF: synthetic method
      SerialFinishListener(WeakReference var1, Object var2) {
         this(var1);
      }

      public void over(BaseDownloadTask var1) {
         WeakReference var2 = this.wSerialHandlerCallback;
         if (var2 != null && var2.get() != null) {
            ((SerialHandlerCallback)this.wSerialHandlerCallback.get()).goNext(this.nextIndex);
         }

      }

      public BaseDownloadTask.FinishListener setNextIndex(int var1) {
         this.nextIndex = var1;
         return this;
      }
   }

   private class SerialHandlerCallback implements Handler.Callback {
      private Handler mHandler;
      private List<BaseDownloadTask.IRunningTask> mList;
      private int mRunningIndex;
      private SerialFinishListener mSerialFinishListener;
      final QueuesHandler this$0;

      SerialHandlerCallback(QueuesHandler var1) {
         this.this$0 = var1;
         this.mRunningIndex = 0;
         this.mSerialFinishListener = new SerialFinishListener(new WeakReference(this));
      }

      private void goNext(int var1) {
         Handler var2 = this.mHandler;
         if (var2 != null && this.mList != null) {
            Message var3 = var2.obtainMessage();
            var3.what = 1;
            var3.arg1 = var1;
            if (FileDownloadLog.NEED_LOG) {
               List var4 = this.mList;
               FileDownloadListener var5 = null;
               if (var4 != null && var4.get(0) != null) {
                  var5 = ((BaseDownloadTask.IRunningTask)this.mList.get(0)).getOrigin().getListener();
               }

               FileDownloadLog.d(SerialHandlerCallback.class, "start next %s %s", var5, var3.arg1);
            }

            this.mHandler.sendMessage(var3);
         } else {
            FileDownloadLog.w(this, "need go next %d, but params is not ready %s %s", var1, this.mHandler, this.mList);
         }
      }

      public void freeze() {
         ((BaseDownloadTask.IRunningTask)this.mList.get(this.mRunningIndex)).getOrigin().removeFinishListener(this.mSerialFinishListener);
         this.mHandler.removeCallbacksAndMessages((Object)null);
      }

      public boolean handleMessage(Message param1) {
         // $FF: Couldn't be decompiled
      }

      public void setHandler(Handler var1) {
         this.mHandler = var1;
      }

      public void setList(List<BaseDownloadTask.IRunningTask> var1) {
         this.mList = var1;
      }

      public void unfreeze() {
         this.goNext(this.mRunningIndex);
      }
   }
}
