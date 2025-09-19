package io.netty.util.concurrent;

import io.netty.util.internal.DefaultPriorityQueue;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PriorityQueue;
import java.util.Comparator;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public abstract class AbstractScheduledEventExecutor extends AbstractEventExecutor {
   static final boolean $assertionsDisabled = false;
   private static final Comparator<ScheduledFutureTask<?>> SCHEDULED_FUTURE_TASK_COMPARATOR = new Comparator<ScheduledFutureTask<?>>() {
      public int compare(ScheduledFutureTask<?> var1, ScheduledFutureTask<?> var2) {
         return var1.compareTo((Delayed)var2);
      }
   };
   PriorityQueue<ScheduledFutureTask<?>> scheduledTaskQueue;

   protected AbstractScheduledEventExecutor() {
   }

   protected AbstractScheduledEventExecutor(EventExecutorGroup var1) {
      super(var1);
   }

   private static boolean isNullOrEmpty(Queue<ScheduledFutureTask<?>> var0) {
      boolean var1;
      if (var0 != null && !var0.isEmpty()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   protected static long nanoTime() {
      return ScheduledFutureTask.nanoTime();
   }

   protected void cancelScheduledTasks() {
      PriorityQueue var3 = this.scheduledTaskQueue;
      if (!isNullOrEmpty(var3)) {
         ScheduledFutureTask[] var4 = (ScheduledFutureTask[])var3.toArray(new ScheduledFutureTask[var3.size()]);
         int var2 = var4.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var4[var1].cancelWithoutRemove(false);
         }

         var3.clearIgnoringIndexes();
      }
   }

   protected final boolean hasScheduledTasks() {
      PriorityQueue var2 = this.scheduledTaskQueue;
      ScheduledFutureTask var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = (ScheduledFutureTask)var2.peek();
      }

      boolean var1;
      if (var3 != null && var3.deadlineNanos() <= nanoTime()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected final long nextScheduledTaskNano() {
      PriorityQueue var1 = this.scheduledTaskQueue;
      ScheduledFutureTask var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = (ScheduledFutureTask)var1.peek();
      }

      return var2 == null ? -1L : Math.max(0L, var2.deadlineNanos() - nanoTime());
   }

   final ScheduledFutureTask<?> peekScheduledTask() {
      PriorityQueue var1 = this.scheduledTaskQueue;
      return var1 == null ? null : (ScheduledFutureTask)var1.peek();
   }

   protected final Runnable pollScheduledTask() {
      return this.pollScheduledTask(nanoTime());
   }

   protected final Runnable pollScheduledTask(long var1) {
      PriorityQueue var4 = this.scheduledTaskQueue;
      ScheduledFutureTask var3;
      if (var4 == null) {
         var3 = null;
      } else {
         var3 = (ScheduledFutureTask)var4.peek();
      }

      if (var3 == null) {
         return null;
      } else if (var3.deadlineNanos() <= var1) {
         var4.remove();
         return var3;
      } else {
         return null;
      }
   }

   final void removeScheduled(ScheduledFutureTask<?> var1) {
      if (this.inEventLoop()) {
         this.scheduledTaskQueue().removeTyped(var1);
      } else {
         this.execute(new Runnable(this, var1) {
            final AbstractScheduledEventExecutor this$0;
            final ScheduledFutureTask val$task;

            {
               this.this$0 = var1;
               this.val$task = var2;
            }

            public void run() {
               this.this$0.removeScheduled(this.val$task);
            }
         });
      }

   }

   <V> ScheduledFuture<V> schedule(ScheduledFutureTask<V> var1) {
      if (this.inEventLoop()) {
         this.scheduledTaskQueue().add(var1);
      } else {
         this.execute(new Runnable(this, var1) {
            final AbstractScheduledEventExecutor this$0;
            final ScheduledFutureTask val$task;

            {
               this.this$0 = var1;
               this.val$task = var2;
            }

            public void run() {
               this.this$0.scheduledTaskQueue().add(this.val$task);
            }
         });
      }

      return var1;
   }

   public ScheduledFuture<?> schedule(Runnable var1, long var2, TimeUnit var4) {
      ObjectUtil.checkNotNull(var1, "command");
      ObjectUtil.checkNotNull(var4, "unit");
      long var5 = var2;
      if (var2 < 0L) {
         var5 = 0L;
      }

      return this.schedule(new ScheduledFutureTask(this, var1, (Object)null, ScheduledFutureTask.deadlineNanos(var4.toNanos(var5))));
   }

   public <V> ScheduledFuture<V> schedule(Callable<V> var1, long var2, TimeUnit var4) {
      ObjectUtil.checkNotNull(var1, "callable");
      ObjectUtil.checkNotNull(var4, "unit");
      long var5 = var2;
      if (var2 < 0L) {
         var5 = 0L;
      }

      return this.schedule(new ScheduledFutureTask(this, var1, ScheduledFutureTask.deadlineNanos(var4.toNanos(var5))));
   }

   public ScheduledFuture<?> scheduleAtFixedRate(Runnable var1, long var2, long var4, TimeUnit var6) {
      ObjectUtil.checkNotNull(var1, "command");
      ObjectUtil.checkNotNull(var6, "unit");
      if (var2 >= 0L) {
         if (var4 > 0L) {
            return this.schedule(new ScheduledFutureTask(this, Executors.callable(var1, (Object)null), ScheduledFutureTask.deadlineNanos(var6.toNanos(var2)), var6.toNanos(var4)));
         } else {
            throw new IllegalArgumentException(String.format("period: %d (expected: > 0)", var4));
         }
      } else {
         throw new IllegalArgumentException(String.format("initialDelay: %d (expected: >= 0)", var2));
      }
   }

   public ScheduledFuture<?> scheduleWithFixedDelay(Runnable var1, long var2, long var4, TimeUnit var6) {
      ObjectUtil.checkNotNull(var1, "command");
      ObjectUtil.checkNotNull(var6, "unit");
      if (var2 >= 0L) {
         if (var4 > 0L) {
            return this.schedule(new ScheduledFutureTask(this, Executors.callable(var1, (Object)null), ScheduledFutureTask.deadlineNanos(var6.toNanos(var2)), -var6.toNanos(var4)));
         } else {
            throw new IllegalArgumentException(String.format("delay: %d (expected: > 0)", var4));
         }
      } else {
         throw new IllegalArgumentException(String.format("initialDelay: %d (expected: >= 0)", var2));
      }
   }

   PriorityQueue<ScheduledFutureTask<?>> scheduledTaskQueue() {
      if (this.scheduledTaskQueue == null) {
         this.scheduledTaskQueue = new DefaultPriorityQueue(SCHEDULED_FUTURE_TASK_COMPARATOR, 11);
      }

      return this.scheduledTaskQueue;
   }
}
