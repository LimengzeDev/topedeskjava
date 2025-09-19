package com.alibaba.sdk.android.oss.common;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class LogThreadPoolManager {
   private static final int PERIOD_TASK_QOS = 1000;
   private static final int SIZE_CACHE_QUEUE = 200;
   private static final int SIZE_CORE_POOL = 1;
   private static final int SIZE_MAX_POOL = 1;
   private static final int SIZE_WORK_QUEUE = 500;
   private static final int TIME_KEEP_ALIVE = 5000;
   private static LogThreadPoolManager sThreadPoolManager = new LogThreadPoolManager();
   private final Runnable mAccessBufferThread;
   private final RejectedExecutionHandler mHandler;
   protected final ScheduledFuture<?> mTaskHandler;
   private final Queue<Runnable> mTaskQueue = new LinkedList();
   private final ThreadPoolExecutor mThreadPool;
   private final ScheduledExecutorService scheduler;

   private LogThreadPoolManager() {
      RejectedExecutionHandler var2 = new RejectedExecutionHandler(this) {
         final LogThreadPoolManager this$0;

         {
            this.this$0 = var1;
         }

         public void rejectedExecution(Runnable var1, ThreadPoolExecutor var2) {
            if (this.this$0.mTaskQueue.size() >= 200) {
               this.this$0.mTaskQueue.poll();
            }

            this.this$0.mTaskQueue.offer(var1);
         }
      };
      this.mHandler = var2;
      ScheduledExecutorService var1 = Executors.newScheduledThreadPool(1);
      this.scheduler = var1;
      this.mThreadPool = new ThreadPoolExecutor(1, 1, 5000L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue(500), new ThreadFactory(this) {
         final LogThreadPoolManager this$0;

         {
            this.this$0 = var1;
         }

         public Thread newThread(Runnable var1) {
            return new Thread(var1, "oss-android-log-thread");
         }
      }, var2);
      Runnable var3 = new Runnable(this) {
         final LogThreadPoolManager this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            if (this.this$0.hasMoreAcquire()) {
               this.this$0.mThreadPool.execute((Runnable)this.this$0.mTaskQueue.poll());
            }

         }
      };
      this.mAccessBufferThread = var3;
      this.mTaskHandler = var1.scheduleAtFixedRate(var3, 0L, 1000L, TimeUnit.MILLISECONDS);
   }

   private boolean hasMoreAcquire() {
      return this.mTaskQueue.isEmpty() ^ true;
   }

   public static LogThreadPoolManager newInstance() {
      if (sThreadPoolManager == null) {
         sThreadPoolManager = new LogThreadPoolManager();
      }

      return sThreadPoolManager;
   }

   public void addExecuteTask(Runnable var1) {
      if (var1 != null) {
         this.mThreadPool.execute(var1);
      }

   }
}
