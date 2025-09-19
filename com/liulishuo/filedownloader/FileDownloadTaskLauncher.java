package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.util.FileDownloadExecutors;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;

class FileDownloadTaskLauncher {
   private final LaunchTaskPool mLaunchTaskPool = new LaunchTaskPool();

   public static FileDownloadTaskLauncher getImpl() {
      return FileDownloadTaskLauncher.HolderClass.INSTANCE;
   }

   void expire(FileDownloadListener var1) {
      synchronized(this){}

      try {
         this.mLaunchTaskPool.expire(var1);
      } finally {
         ;
      }

   }

   void expire(ITaskHunter.IStarter var1) {
      synchronized(this){}

      try {
         this.mLaunchTaskPool.expire(var1);
      } finally {
         ;
      }

   }

   void expireAll() {
      synchronized(this){}

      try {
         this.mLaunchTaskPool.expireAll();
      } finally {
         ;
      }

   }

   void launch(ITaskHunter.IStarter var1) {
      synchronized(this){}

      try {
         this.mLaunchTaskPool.asyncExecute(var1);
      } finally {
         ;
      }

   }

   private static class HolderClass {
      private static final FileDownloadTaskLauncher INSTANCE = new FileDownloadTaskLauncher();

      static {
         MessageSnapshotFlow.getImpl().setReceiver(new MessageSnapshotGate());
      }
   }

   private static class LaunchTaskPool {
      private ThreadPoolExecutor mPool;
      private LinkedBlockingQueue<Runnable> mWorkQueue;

      LaunchTaskPool() {
         this.init();
      }

      private void init() {
         LinkedBlockingQueue var1 = new LinkedBlockingQueue();
         this.mWorkQueue = var1;
         this.mPool = FileDownloadExecutors.newDefaultThreadPool(3, var1, "LauncherTask");
      }

      public void asyncExecute(ITaskHunter.IStarter var1) {
         this.mPool.execute(new LaunchTaskRunnable(var1));
      }

      public void expire(FileDownloadListener var1) {
         if (var1 == null) {
            FileDownloadLog.w(this, "want to expire by listener, but the listener provided is null");
         } else {
            ArrayList var2 = new ArrayList();
            Iterator var5 = this.mWorkQueue.iterator();

            while(var5.hasNext()) {
               Runnable var4 = (Runnable)var5.next();
               LaunchTaskRunnable var3 = (LaunchTaskRunnable)var4;
               if (var3.isSameListener(var1)) {
                  var3.expire();
                  var2.add(var4);
               }
            }

            if (!var2.isEmpty()) {
               if (FileDownloadLog.NEED_LOG) {
                  FileDownloadLog.d(this, "expire %d tasks with listener[%s]", var2.size(), var1);
               }

               Iterator var7 = var2.iterator();

               while(var7.hasNext()) {
                  Runnable var6 = (Runnable)var7.next();
                  this.mPool.remove(var6);
               }

            }
         }
      }

      public void expire(ITaskHunter.IStarter var1) {
         this.mWorkQueue.remove(var1);
      }

      public void expireAll() {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "expire %d tasks", this.mWorkQueue.size());
         }

         this.mPool.shutdownNow();
         this.init();
      }
   }

   private static class LaunchTaskRunnable implements Runnable {
      private boolean mExpired;
      private final ITaskHunter.IStarter mTaskStarter;

      LaunchTaskRunnable(ITaskHunter.IStarter var1) {
         this.mTaskStarter = var1;
         this.mExpired = false;
      }

      public boolean equals(Object var1) {
         boolean var2;
         if (!super.equals(var1) && var1 != this.mTaskStarter) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      public void expire() {
         this.mExpired = true;
      }

      public boolean isSameListener(FileDownloadListener var1) {
         ITaskHunter.IStarter var3 = this.mTaskStarter;
         boolean var2;
         if (var3 != null && var3.equalListener(var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public void run() {
         if (!this.mExpired) {
            this.mTaskStarter.start();
         }
      }
   }
}
