package io.netty.util;

import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLong;

public class HashedWheelTimer implements Timer {
   static final boolean $assertionsDisabled = false;
   private static final AtomicInteger INSTANCE_COUNTER;
   private static final int INSTANCE_COUNT_LIMIT = 64;
   private static final AtomicBoolean WARNED_TOO_MANY_INSTANCES;
   public static final int WORKER_STATE_INIT = 0;
   public static final int WORKER_STATE_SHUTDOWN = 2;
   public static final int WORKER_STATE_STARTED = 1;
   private static final AtomicIntegerFieldUpdater<HashedWheelTimer> WORKER_STATE_UPDATER;
   private static final ResourceLeakDetector<HashedWheelTimer> leakDetector;
   static final InternalLogger logger;
   private final Queue<HashedWheelTimeout> cancelledTimeouts;
   private final ResourceLeakTracker<HashedWheelTimer> leak;
   private final int mask;
   private final long maxPendingTimeouts;
   private final AtomicLong pendingTimeouts;
   private volatile long startTime;
   private final CountDownLatch startTimeInitialized;
   private final long tickDuration;
   private final Queue<HashedWheelTimeout> timeouts;
   private final HashedWheelBucket[] wheel;
   private final Worker worker;
   private volatile int workerState;
   private final Thread workerThread;

   static {
      Class var0 = HashedWheelTimer.class;
      logger = InternalLoggerFactory.getInstance(var0);
      INSTANCE_COUNTER = new AtomicInteger();
      WARNED_TOO_MANY_INSTANCES = new AtomicBoolean();
      leakDetector = ResourceLeakDetectorFactory.instance().newResourceLeakDetector(var0, 1);
      WORKER_STATE_UPDATER = AtomicIntegerFieldUpdater.newUpdater(var0, "workerState");
   }

   public HashedWheelTimer() {
      this(Executors.defaultThreadFactory());
   }

   public HashedWheelTimer(long var1, TimeUnit var3) {
      this(Executors.defaultThreadFactory(), var1, var3);
   }

   public HashedWheelTimer(long var1, TimeUnit var3, int var4) {
      this(Executors.defaultThreadFactory(), var1, var3, var4);
   }

   public HashedWheelTimer(ThreadFactory var1) {
      this(var1, 100L, TimeUnit.MILLISECONDS);
   }

   public HashedWheelTimer(ThreadFactory var1, long var2, TimeUnit var4) {
      this(var1, var2, var4, 512);
   }

   public HashedWheelTimer(ThreadFactory var1, long var2, TimeUnit var4, int var5) {
      this(var1, var2, var4, var5, true);
   }

   public HashedWheelTimer(ThreadFactory var1, long var2, TimeUnit var4, int var5, boolean var6) {
      this(var1, var2, var4, var5, var6, -1L);
   }

   public HashedWheelTimer(ThreadFactory var1, long var2, TimeUnit var4, int var5, boolean var6, long var7) {
      Object var11 = null;
      Worker var12 = new Worker(this);
      this.worker = var12;
      this.startTimeInitialized = new CountDownLatch(1);
      this.timeouts = PlatformDependent.newMpscQueue();
      this.cancelledTimeouts = PlatformDependent.newMpscQueue();
      this.pendingTimeouts = new AtomicLong(0L);
      Objects.requireNonNull(var1, "threadFactory");
      Objects.requireNonNull(var4, "unit");
      StringBuilder var14;
      if (var2 <= 0L) {
         var14 = new StringBuilder();
         var14.append("tickDuration must be greater than 0: ");
         var14.append(var2);
         throw new IllegalArgumentException(var14.toString());
      } else if (var5 > 0) {
         HashedWheelBucket[] var13 = createWheel(var5);
         this.wheel = var13;
         this.mask = var13.length - 1;
         long var9 = var4.toNanos(var2);
         this.tickDuration = var9;
         if (var9 >= Long.MAX_VALUE / (long)var13.length) {
            throw new IllegalArgumentException(String.format("tickDuration: %d (expected: 0 < tickDuration in nanos < %d", var2, Long.MAX_VALUE / (long)var13.length));
         } else {
            ResourceLeakTracker var15;
            label25: {
               Thread var16 = var1.newThread(var12);
               this.workerThread = var16;
               if (!var6) {
                  var15 = (ResourceLeakTracker)var11;
                  if (var16.isDaemon()) {
                     break label25;
                  }
               }

               var15 = leakDetector.track(this);
            }

            this.leak = var15;
            this.maxPendingTimeouts = var7;
            if (INSTANCE_COUNTER.incrementAndGet() > 64 && WARNED_TOO_MANY_INSTANCES.compareAndSet(false, true)) {
               reportTooManyInstances();
            }

         }
      } else {
         var14 = new StringBuilder();
         var14.append("ticksPerWheel must be greater than 0: ");
         var14.append(var5);
         throw new IllegalArgumentException(var14.toString());
      }
   }

   private static HashedWheelBucket[] createWheel(int var0) {
      StringBuilder var3;
      if (var0 <= 0) {
         var3 = new StringBuilder();
         var3.append("ticksPerWheel must be greater than 0: ");
         var3.append(var0);
         throw new IllegalArgumentException(var3.toString());
      } else if (var0 > 1073741824) {
         var3 = new StringBuilder();
         var3.append("ticksPerWheel may not be greater than 2^30: ");
         var3.append(var0);
         throw new IllegalArgumentException(var3.toString());
      } else {
         int var1 = normalizeTicksPerWheel(var0);
         HashedWheelBucket[] var2 = new HashedWheelBucket[var1];

         for(var0 = 0; var0 < var1; ++var0) {
            var2[var0] = new HashedWheelBucket();
         }

         return var2;
      }
   }

   private static int normalizeTicksPerWheel(int var0) {
      int var1;
      for(var1 = 1; var1 < var0; var1 <<= 1) {
      }

      return var1;
   }

   private static void reportTooManyInstances() {
      String var1 = StringUtil.simpleClassName(HashedWheelTimer.class);
      InternalLogger var2 = logger;
      StringBuilder var0 = new StringBuilder();
      var0.append("You are creating too many ");
      var0.append(var1);
      var0.append(" instances. ");
      var0.append(var1);
      var0.append(" is a shared resource that must be reused across the JVM,so that only a few instances are created.");
      var2.error(var0.toString());
   }

   protected void finalize() throws Throwable {
      try {
         super.finalize();
      } finally {
         if (WORKER_STATE_UPDATER.getAndSet(this, 2) != 2) {
            INSTANCE_COUNTER.decrementAndGet();
         }

      }

   }

   public Timeout newTimeout(TimerTask var1, long var2, TimeUnit var4) {
      Objects.requireNonNull(var1, "task");
      Objects.requireNonNull(var4, "unit");
      long var5 = this.pendingTimeouts.incrementAndGet();
      long var7 = this.maxPendingTimeouts;
      if (var7 > 0L && var5 > var7) {
         this.pendingTimeouts.decrementAndGet();
         StringBuilder var10 = new StringBuilder();
         var10.append("Number of pending timeouts (");
         var10.append(var5);
         var10.append(") is greater than or equal to maximum allowed pending timeouts (");
         var10.append(this.maxPendingTimeouts);
         var10.append(")");
         throw new RejectedExecutionException(var10.toString());
      } else {
         this.start();
         var7 = System.nanoTime() + var4.toNanos(var2) - this.startTime;
         var5 = var7;
         if (var2 > 0L) {
            var5 = var7;
            if (var7 < 0L) {
               var5 = Long.MAX_VALUE;
            }
         }

         HashedWheelTimeout var9 = new HashedWheelTimeout(this, var1, var5);
         this.timeouts.add(var9);
         return var9;
      }
   }

   public long pendingTimeouts() {
      return this.pendingTimeouts.get();
   }

   public void start() {
      AtomicIntegerFieldUpdater var2 = WORKER_STATE_UPDATER;
      int var1 = var2.get(this);
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 != 2) {
               throw new Error("Invalid WorkerState");
            }

            throw new IllegalStateException("cannot be started once stopped");
         }
      } else if (var2.compareAndSet(this, 0, 1)) {
         this.workerThread.start();
      }

      while(this.startTime == 0L) {
         try {
            this.startTimeInitialized.await();
         } catch (InterruptedException var3) {
         }
      }

   }

   public Set<Timeout> stop() {
      // $FF: Couldn't be decompiled
   }

   private static final class HashedWheelBucket {
      static final boolean $assertionsDisabled = false;
      private HashedWheelTimeout head;
      private HashedWheelTimeout tail;

      private HashedWheelBucket() {
      }

      // $FF: synthetic method
      HashedWheelBucket(Object var1) {
         this();
      }

      private HashedWheelTimeout pollTimeout() {
         HashedWheelTimeout var2 = this.head;
         if (var2 == null) {
            return null;
         } else {
            HashedWheelTimeout var1 = var2.next;
            if (var1 == null) {
               this.head = null;
               this.tail = null;
            } else {
               this.head = var1;
               var1.prev = null;
            }

            var2.next = null;
            var2.prev = null;
            var2.bucket = null;
            return var2;
         }
      }

      public void addTimeout(HashedWheelTimeout var1) {
         var1.bucket = this;
         if (this.head == null) {
            this.tail = var1;
            this.head = var1;
         } else {
            this.tail.next = var1;
            var1.prev = this.tail;
            this.tail = var1;
         }

      }

      public void clearTimeouts(Set<Timeout> var1) {
         while(true) {
            HashedWheelTimeout var2 = this.pollTimeout();
            if (var2 == null) {
               return;
            }

            if (!var2.isExpired() && !var2.isCancelled()) {
               var1.add(var2);
            }
         }
      }

      public void expireTimeouts(long var1) {
         HashedWheelTimeout var3 = this.head;

         while(var3 != null) {
            HashedWheelTimeout var4 = var3.next;
            if (var3.remainingRounds <= 0L) {
               var4 = this.remove(var3);
               if (var3.deadline > var1) {
                  throw new IllegalStateException(String.format("timeout.deadline (%d) > deadline (%d)", var3.deadline, var1));
               }

               var3.expire();
               var3 = var4;
            } else if (var3.isCancelled()) {
               var3 = this.remove(var3);
            } else {
               --var3.remainingRounds;
               var3 = var4;
            }
         }

      }

      public HashedWheelTimeout remove(HashedWheelTimeout var1) {
         HashedWheelTimeout var2 = var1.next;
         if (var1.prev != null) {
            var1.prev.next = var2;
         }

         if (var1.next != null) {
            var1.next.prev = var1.prev;
         }

         if (var1 == this.head) {
            if (var1 == this.tail) {
               this.tail = null;
               this.head = null;
            } else {
               this.head = var2;
            }
         } else if (var1 == this.tail) {
            this.tail = var1.prev;
         }

         var1.prev = null;
         var1.next = null;
         var1.bucket = null;
         var1.timer.pendingTimeouts.decrementAndGet();
         return var2;
      }
   }

   private static final class HashedWheelTimeout implements Timeout {
      private static final AtomicIntegerFieldUpdater<HashedWheelTimeout> STATE_UPDATER = AtomicIntegerFieldUpdater.newUpdater(HashedWheelTimeout.class, "state");
      private static final int ST_CANCELLED = 1;
      private static final int ST_EXPIRED = 2;
      private static final int ST_INIT = 0;
      HashedWheelBucket bucket;
      private final long deadline;
      HashedWheelTimeout next;
      HashedWheelTimeout prev;
      long remainingRounds;
      private volatile int state = 0;
      private final TimerTask task;
      private final HashedWheelTimer timer;

      HashedWheelTimeout(HashedWheelTimer var1, TimerTask var2, long var3) {
         this.timer = var1;
         this.task = var2;
         this.deadline = var3;
      }

      public boolean cancel() {
         if (!this.compareAndSetState(0, 1)) {
            return false;
         } else {
            this.timer.cancelledTimeouts.add(this);
            return true;
         }
      }

      public boolean compareAndSetState(int var1, int var2) {
         return STATE_UPDATER.compareAndSet(this, var1, var2);
      }

      public void expire() {
         if (this.compareAndSetState(0, 2)) {
            label35:
            try {
               this.task.run(this);
            } catch (Throwable var5) {
               if (HashedWheelTimer.logger.isWarnEnabled()) {
                  InternalLogger var3 = HashedWheelTimer.logger;
                  StringBuilder var1 = new StringBuilder();
                  var1.append("An exception was thrown by ");
                  var1.append("TimerTask");
                  var1.append('.');
                  var3.warn(var1.toString(), var5);
               }
               break label35;
            }

         }
      }

      public boolean isCancelled() {
         int var1 = this.state();
         boolean var2 = true;
         if (var1 != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean isExpired() {
         boolean var1;
         if (this.state() == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      void remove() {
         HashedWheelBucket var1 = this.bucket;
         if (var1 != null) {
            var1.remove(this);
         } else {
            this.timer.pendingTimeouts.decrementAndGet();
         }

      }

      public int state() {
         return this.state;
      }

      public TimerTask task() {
         return this.task;
      }

      public Timer timer() {
         return this.timer;
      }

      public String toString() {
         long var2 = System.nanoTime();
         var2 = this.deadline - var2 + this.timer.startTime;
         StringBuilder var4 = new StringBuilder(192);
         var4.append(StringUtil.simpleClassName((Object)this));
         var4.append('(');
         var4.append("deadline: ");
         long var5;
         int var1 = (var5 = var2 - 0L) == 0L ? 0 : (var5 < 0L ? -1 : 1);
         if (var1 > 0) {
            var4.append(var2);
            var4.append(" ns later");
         } else if (var1 < 0) {
            var4.append(-var2);
            var4.append(" ns ago");
         } else {
            var4.append("now");
         }

         if (this.isCancelled()) {
            var4.append(", cancelled");
         }

         var4.append(", task: ");
         var4.append(this.task());
         var4.append(')');
         return var4.toString();
      }
   }

   private final class Worker implements Runnable {
      final HashedWheelTimer this$0;
      private long tick;
      private final Set<Timeout> unprocessedTimeouts;

      private Worker(HashedWheelTimer var1) {
         this.this$0 = var1;
         this.unprocessedTimeouts = new HashSet();
      }

      // $FF: synthetic method
      Worker(HashedWheelTimer var1, Object var2) {
         this(var1);
      }

      private void processCancelledTasks() {
         while(true) {
            HashedWheelTimeout var1 = (HashedWheelTimeout)this.this$0.cancelledTimeouts.poll();
            if (var1 == null) {
               return;
            }

            try {
               var1.remove();
            } catch (Throwable var3) {
               if (HashedWheelTimer.logger.isWarnEnabled()) {
                  HashedWheelTimer.logger.warn("An exception was thrown while process a cancellation task", var3);
               }
               continue;
            }
         }
      }

      private void transferTimeoutsToBuckets() {
         for(int var1 = 0; var1 < 100000; ++var1) {
            HashedWheelTimeout var5 = (HashedWheelTimeout)this.this$0.timeouts.poll();
            if (var5 == null) {
               break;
            }

            if (var5.state() != 1) {
               long var3 = var5.deadline / this.this$0.tickDuration;
               var5.remainingRounds = (var3 - this.tick) / (long)this.this$0.wheel.length;
               int var2 = (int)(Math.max(var3, this.tick) & (long)this.this$0.mask);
               this.this$0.wheel[var2].addTimeout(var5);
            }
         }

      }

      private long waitForNextTick() {
         long var7 = this.this$0.tickDuration;
         long var5 = this.tick;

         while(true) {
            long var1 = System.nanoTime() - this.this$0.startTime;
            long var3 = (var7 * (var5 + 1L) - var1 + 999999L) / 1000000L;
            if (var3 <= 0L) {
               if (var1 == Long.MIN_VALUE) {
                  return -9223372036854775807L;
               }

               return var1;
            }

            var1 = var3;
            if (PlatformDependent.isWindows()) {
               var1 = var3 / 10L * 10L;
            }

            try {
               Thread.sleep(var1);
            } catch (InterruptedException var10) {
               if (HashedWheelTimer.WORKER_STATE_UPDATER.get(this.this$0) == 2) {
                  return Long.MIN_VALUE;
               }
            }
         }
      }

      public void run() {
         this.this$0.startTime = System.nanoTime();
         if (this.this$0.startTime == 0L) {
            this.this$0.startTime = 1L;
         }

         this.this$0.startTimeInitialized.countDown();

         int var1;
         do {
            long var3 = this.waitForNextTick();
            if (var3 > 0L) {
               var1 = (int)(this.tick & (long)this.this$0.mask);
               this.processCancelledTasks();
               HashedWheelBucket var5 = this.this$0.wheel[var1];
               this.transferTimeoutsToBuckets();
               var5.expireTimeouts(var3);
               ++this.tick;
            }
         } while(HashedWheelTimer.WORKER_STATE_UPDATER.get(this.this$0) == 1);

         HashedWheelBucket[] var6 = this.this$0.wheel;
         int var2 = var6.length;

         for(var1 = 0; var1 < var2; ++var1) {
            var6[var1].clearTimeouts(this.unprocessedTimeouts);
         }

         while(true) {
            HashedWheelTimeout var7 = (HashedWheelTimeout)this.this$0.timeouts.poll();
            if (var7 == null) {
               this.processCancelledTasks();
               return;
            }

            if (!var7.isCancelled()) {
               this.unprocessedTimeouts.add(var7);
            }
         }
      }

      public Set<Timeout> unprocessedTimeouts() {
         return Collections.unmodifiableSet(this.unprocessedTimeouts);
      }
   }
}
