package io.netty.util.concurrent;

import io.netty.util.internal.PriorityQueue;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public final class GlobalEventExecutor extends AbstractScheduledEventExecutor {
   public static final GlobalEventExecutor INSTANCE;
   private static final long SCHEDULE_QUIET_PERIOD_INTERVAL;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(GlobalEventExecutor.class);
   final ScheduledFutureTask<Void> quietPeriodTask;
   private final AtomicBoolean started;
   final BlockingQueue<Runnable> taskQueue = new LinkedBlockingQueue();
   private final TaskRunner taskRunner;
   private final Future<?> terminationFuture;
   volatile Thread thread;
   final ThreadFactory threadFactory;

   static {
      SCHEDULE_QUIET_PERIOD_INTERVAL = TimeUnit.SECONDS.toNanos(1L);
      INSTANCE = new GlobalEventExecutor();
   }

   private GlobalEventExecutor() {
      Callable var3 = Executors.callable(new Runnable(this) {
         final GlobalEventExecutor this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
         }
      }, (Object)null);
      long var1 = SCHEDULE_QUIET_PERIOD_INTERVAL;
      ScheduledFutureTask var4 = new ScheduledFutureTask(this, var3, ScheduledFutureTask.deadlineNanos(var1), -var1);
      this.quietPeriodTask = var4;
      this.threadFactory = new DefaultThreadFactory(DefaultThreadFactory.toPoolName(this.getClass()), false, 5, (ThreadGroup)null);
      this.taskRunner = new TaskRunner(this);
      this.started = new AtomicBoolean();
      this.terminationFuture = new FailedFuture(this, new UnsupportedOperationException());
      this.scheduledTaskQueue().add(var4);
   }

   private void addTask(Runnable var1) {
      Objects.requireNonNull(var1, "task");
      this.taskQueue.add(var1);
   }

   private void fetchFromScheduledTaskQueue() {
      long var1 = AbstractScheduledEventExecutor.nanoTime();

      for(Runnable var3 = this.pollScheduledTask(var1); var3 != null; var3 = this.pollScheduledTask(var1)) {
         this.taskQueue.add(var3);
      }

   }

   private void startThread() {
      if (this.started.compareAndSet(false, true)) {
         Thread var1 = this.threadFactory.newThread(this.taskRunner);
         AccessController.doPrivileged(new PrivilegedAction<Void>(this, var1) {
            final GlobalEventExecutor this$0;
            final Thread val$t;

            {
               this.this$0 = var1;
               this.val$t = var2;
            }

            public Void run() {
               this.val$t.setContextClassLoader((ClassLoader)null);
               return null;
            }
         });
         this.thread = var1;
         var1.start();
      }

   }

   public boolean awaitInactivity(long var1, TimeUnit var3) throws InterruptedException {
      Objects.requireNonNull(var3, "unit");
      Thread var4 = this.thread;
      if (var4 != null) {
         var4.join(var3.toMillis(var1));
         return var4.isAlive() ^ true;
      } else {
         throw new IllegalStateException("thread was not started");
      }
   }

   public boolean awaitTermination(long var1, TimeUnit var3) {
      return false;
   }

   public void execute(Runnable var1) {
      Objects.requireNonNull(var1, "task");
      this.addTask(var1);
      if (!this.inEventLoop()) {
         this.startThread();
      }

   }

   public boolean inEventLoop(Thread var1) {
      boolean var2;
      if (var1 == this.thread) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isShutdown() {
      return false;
   }

   public boolean isShuttingDown() {
      return false;
   }

   public boolean isTerminated() {
      return false;
   }

   public int pendingTasks() {
      return this.taskQueue.size();
   }

   @Deprecated
   public void shutdown() {
      throw new UnsupportedOperationException();
   }

   public Future<?> shutdownGracefully(long var1, long var3, TimeUnit var5) {
      return this.terminationFuture();
   }

   Runnable takeTask() {
      BlockingQueue var5 = this.taskQueue;

      Runnable var8;
      do {
         ScheduledFutureTask var4 = this.peekScheduledTask();
         Runnable var3 = null;
         if (var4 == null) {
            try {
               var8 = (Runnable)var5.take();
            } catch (InterruptedException var7) {
               return var3;
            }

            var3 = var8;
            return var3;
         }

         long var1 = var4.delayNanos();
         if (var1 > 0L) {
            try {
               var3 = (Runnable)var5.poll(var1, TimeUnit.NANOSECONDS);
            } catch (InterruptedException var6) {
               return null;
            }
         } else {
            var3 = (Runnable)var5.poll();
         }

         var8 = var3;
         if (var3 == null) {
            this.fetchFromScheduledTaskQueue();
            var8 = (Runnable)var5.poll();
         }
      } while(var8 == null);

      return var8;
   }

   public Future<?> terminationFuture() {
      return this.terminationFuture;
   }

   final class TaskRunner implements Runnable {
      static final boolean $assertionsDisabled = false;
      final GlobalEventExecutor this$0;

      TaskRunner(GlobalEventExecutor var1) {
         this.this$0 = var1;
      }

      public void run() {
         while(true) {
            Runnable var2 = this.this$0.takeTask();
            if (var2 != null) {
               label72:
               try {
                  var2.run();
               } catch (Throwable var4) {
                  GlobalEventExecutor.logger.warn("Unexpected exception from the global event executor: ", var4);
                  break label72;
               }

               if (var2 != this.this$0.quietPeriodTask) {
                  continue;
               }
            }

            PriorityQueue var1 = this.this$0.scheduledTaskQueue;
            if (this.this$0.taskQueue.isEmpty() && (var1 == null || var1.size() == 1)) {
               this.this$0.started.compareAndSet(true, false);
               if (this.this$0.taskQueue.isEmpty() && (var1 == null || var1.size() == 1) || !this.this$0.started.compareAndSet(false, true)) {
                  return;
               }
            }
         }
      }
   }
}
