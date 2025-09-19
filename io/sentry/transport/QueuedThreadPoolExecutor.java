package io.sentry.transport;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

final class QueuedThreadPoolExecutor extends ThreadPoolExecutor {
   private final ILogger logger;
   private final int maxQueueSize;
   private final ReusableCountLatch unfinishedTasksCount = new ReusableCountLatch();

   public QueuedThreadPoolExecutor(int var1, int var2, ThreadFactory var3, RejectedExecutionHandler var4, ILogger var5) {
      super(var1, var1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), var3, var4);
      this.maxQueueSize = var2;
      this.logger = var5;
   }

   private boolean isSchedulingAllowed() {
      boolean var1;
      if (this.unfinishedTasksCount.getCount() < this.maxQueueSize) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected void afterExecute(Runnable var1, Throwable var2) {
      try {
         super.afterExecute(var1, var2);
      } finally {
         this.unfinishedTasksCount.decrement();
      }

   }

   public Future<?> submit(Runnable var1) {
      if (this.isSchedulingAllowed()) {
         this.unfinishedTasksCount.increment();
         return super.submit(var1);
      } else {
         this.logger.log(SentryLevel.WARNING, "Submit cancelled");
         return new CancelledFuture();
      }
   }

   void waitTillIdle(long var1) {
      try {
         this.unfinishedTasksCount.waitTillZero(var1, TimeUnit.MILLISECONDS);
      } catch (InterruptedException var4) {
         this.logger.log(SentryLevel.ERROR, "Failed to wait till idle", (Throwable)var4);
         Thread.currentThread().interrupt();
      }

   }

   static final class CancelledFuture<T> implements Future<T> {
      public boolean cancel(boolean var1) {
         return true;
      }

      public T get() {
         throw new CancellationException();
      }

      public T get(long var1, TimeUnit var3) {
         throw new CancellationException();
      }

      public boolean isCancelled() {
         return true;
      }

      public boolean isDone() {
         return true;
      }
   }
}
