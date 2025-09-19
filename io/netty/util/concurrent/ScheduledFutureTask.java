package io.netty.util.concurrent;

import io.netty.util.internal.DefaultPriorityQueue;
import io.netty.util.internal.PriorityQueueNode;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

final class ScheduledFutureTask<V> extends PromiseTask<V> implements ScheduledFuture<V>, PriorityQueueNode {
   static final boolean $assertionsDisabled = false;
   private static final long START_TIME = System.nanoTime();
   private static final AtomicLong nextTaskId = new AtomicLong();
   private long deadlineNanos;
   private final long id;
   private final long periodNanos;
   private int queueIndex;

   ScheduledFutureTask(AbstractScheduledEventExecutor var1, Runnable var2, V var3, long var4) {
      this(var1, toCallable(var2, var3), var4);
   }

   ScheduledFutureTask(AbstractScheduledEventExecutor var1, Callable<V> var2, long var3) {
      super(var1, var2);
      this.id = nextTaskId.getAndIncrement();
      this.queueIndex = -1;
      this.deadlineNanos = var3;
      this.periodNanos = 0L;
   }

   ScheduledFutureTask(AbstractScheduledEventExecutor var1, Callable<V> var2, long var3, long var5) {
      super(var1, var2);
      this.id = nextTaskId.getAndIncrement();
      this.queueIndex = -1;
      if (var5 != 0L) {
         this.deadlineNanos = var3;
         this.periodNanos = var5;
      } else {
         throw new IllegalArgumentException("period: 0 (expected: != 0)");
      }
   }

   static long deadlineNanos(long var0) {
      return nanoTime() + var0;
   }

   static long nanoTime() {
      return System.nanoTime() - START_TIME;
   }

   public boolean cancel(boolean var1) {
      var1 = super.cancel(var1);
      if (var1) {
         ((AbstractScheduledEventExecutor)this.executor()).removeScheduled(this);
      }

      return var1;
   }

   boolean cancelWithoutRemove(boolean var1) {
      return super.cancel(var1);
   }

   public int compareTo(Delayed var1) {
      if (this == var1) {
         return 0;
      } else {
         ScheduledFutureTask var7 = (ScheduledFutureTask)var1;
         long var8;
         int var2 = (var8 = this.deadlineNanos() - var7.deadlineNanos() - 0L) == 0L ? 0 : (var8 < 0L ? -1 : 1);
         if (var2 < 0) {
            return -1;
         } else if (var2 > 0) {
            return 1;
         } else {
            long var5 = this.id;
            long var3 = var7.id;
            if (var5 < var3) {
               return -1;
            } else if (var5 != var3) {
               return 1;
            } else {
               throw new Error();
            }
         }
      }
   }

   public long deadlineNanos() {
      return this.deadlineNanos;
   }

   public long delayNanos() {
      return Math.max(0L, this.deadlineNanos() - nanoTime());
   }

   public long delayNanos(long var1) {
      return Math.max(0L, this.deadlineNanos() - (var1 - START_TIME));
   }

   protected EventExecutor executor() {
      return super.executor();
   }

   public long getDelay(TimeUnit var1) {
      return var1.convert(this.delayNanos(), TimeUnit.NANOSECONDS);
   }

   public int priorityQueueIndex(DefaultPriorityQueue<?> var1) {
      return this.queueIndex;
   }

   public void priorityQueueIndex(DefaultPriorityQueue<?> var1, int var2) {
      this.queueIndex = var2;
   }

   public void run() {
      Throwable var10000;
      label307: {
         boolean var10001;
         try {
            if (this.periodNanos == 0L) {
               if (this.setUncancellableInternal()) {
                  this.setSuccessInternal(this.task.call());
               }

               return;
            }
         } catch (Throwable var33) {
            var10000 = var33;
            var10001 = false;
            break label307;
         }

         long var1;
         try {
            if (this.isCancelled()) {
               return;
            }

            this.task.call();
            if (this.executor().isShutdown()) {
               return;
            }

            var1 = this.periodNanos;
         } catch (Throwable var32) {
            var10000 = var32;
            var10001 = false;
            break label307;
         }

         if (var1 > 0L) {
            try {
               this.deadlineNanos += var1;
            } catch (Throwable var31) {
               var10000 = var31;
               var10001 = false;
               break label307;
            }
         } else {
            try {
               this.deadlineNanos = nanoTime() - var1;
            } catch (Throwable var30) {
               var10000 = var30;
               var10001 = false;
               break label307;
            }
         }

         label289:
         try {
            if (!this.isCancelled()) {
               ((AbstractScheduledEventExecutor)this.executor()).scheduledTaskQueue.add(this);
            }

            return;
         } catch (Throwable var29) {
            var10000 = var29;
            var10001 = false;
            break label289;
         }
      }

      Throwable var3 = var10000;
      this.setFailureInternal(var3);
   }

   protected StringBuilder toStringBuilder() {
      StringBuilder var1 = super.toStringBuilder();
      var1.setCharAt(var1.length() - 1, ',');
      var1.append(" id: ");
      var1.append(this.id);
      var1.append(", deadline: ");
      var1.append(this.deadlineNanos);
      var1.append(", period: ");
      var1.append(this.periodNanos);
      var1.append(')');
      return var1;
   }
}
