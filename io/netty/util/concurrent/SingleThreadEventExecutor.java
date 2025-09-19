package io.netty.util.concurrent;

import androidx.concurrent.futures.AbstractResolvableFuture.SafeAtomicHelper..ExternalSyntheticBackportWithForwarding0;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public abstract class SingleThreadEventExecutor extends AbstractScheduledEventExecutor implements OrderedEventExecutor {
   static final boolean $assertionsDisabled = false;
   static final int DEFAULT_MAX_PENDING_EXECUTOR_TASKS;
   private static final Runnable NOOP_TASK;
   private static final AtomicReferenceFieldUpdater<SingleThreadEventExecutor, ThreadProperties> PROPERTIES_UPDATER;
   private static final long SCHEDULE_PURGE_INTERVAL;
   private static final AtomicIntegerFieldUpdater<SingleThreadEventExecutor> STATE_UPDATER;
   private static final int ST_NOT_STARTED = 1;
   private static final int ST_SHUTDOWN = 4;
   private static final int ST_SHUTTING_DOWN = 3;
   private static final int ST_STARTED = 2;
   private static final int ST_TERMINATED = 5;
   private static final Runnable WAKEUP_TASK;
   private static final InternalLogger logger;
   private final boolean addTaskWakesUp;
   private final Executor executor;
   private volatile long gracefulShutdownQuietPeriod;
   private long gracefulShutdownStartTime;
   private volatile long gracefulShutdownTimeout;
   private volatile boolean interrupted;
   private long lastExecutionTime;
   private final int maxPendingTasks;
   private final RejectedExecutionHandler rejectedExecutionHandler;
   private final Set<Runnable> shutdownHooks;
   private volatile int state;
   private final Queue<Runnable> taskQueue;
   private final Promise<?> terminationFuture;
   private volatile Thread thread;
   private final Semaphore threadLock;
   private volatile ThreadProperties threadProperties;

   static {
      Class var0 = SingleThreadEventExecutor.class;
      DEFAULT_MAX_PENDING_EXECUTOR_TASKS = Math.max(16, SystemPropertyUtil.getInt("io.netty.eventexecutor.maxPendingTasks", Integer.MAX_VALUE));
      logger = InternalLoggerFactory.getInstance(var0);
      WAKEUP_TASK = new Runnable() {
         public void run() {
         }
      };
      NOOP_TASK = new Runnable() {
         public void run() {
         }
      };
      STATE_UPDATER = AtomicIntegerFieldUpdater.newUpdater(var0, "state");
      PROPERTIES_UPDATER = AtomicReferenceFieldUpdater.newUpdater(var0, ThreadProperties.class, "threadProperties");
      SCHEDULE_PURGE_INTERVAL = TimeUnit.SECONDS.toNanos(1L);
   }

   protected SingleThreadEventExecutor(EventExecutorGroup var1, Executor var2, boolean var3) {
      this(var1, var2, var3, DEFAULT_MAX_PENDING_EXECUTOR_TASKS, RejectedExecutionHandlers.reject());
   }

   protected SingleThreadEventExecutor(EventExecutorGroup var1, Executor var2, boolean var3, int var4, RejectedExecutionHandler var5) {
      super(var1);
      this.threadLock = new Semaphore(0);
      this.shutdownHooks = new LinkedHashSet();
      this.state = 1;
      this.terminationFuture = new DefaultPromise(GlobalEventExecutor.INSTANCE);
      this.addTaskWakesUp = var3;
      var4 = Math.max(16, var4);
      this.maxPendingTasks = var4;
      this.executor = (Executor)ObjectUtil.checkNotNull(var2, "executor");
      this.taskQueue = this.newTaskQueue(var4);
      this.rejectedExecutionHandler = (RejectedExecutionHandler)ObjectUtil.checkNotNull(var5, "rejectedHandler");
   }

   protected SingleThreadEventExecutor(EventExecutorGroup var1, ThreadFactory var2, boolean var3) {
      this(var1, (Executor)(new ThreadPerTaskExecutor(var2)), var3);
   }

   protected SingleThreadEventExecutor(EventExecutorGroup var1, ThreadFactory var2, boolean var3, int var4, RejectedExecutionHandler var5) {
      this(var1, (Executor)(new ThreadPerTaskExecutor(var2)), var3, var4, var5);
   }

   private void doStartThread() {
      this.executor.execute(new Runnable(this) {
         final SingleThreadEventExecutor this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.thread = Thread.currentThread();
            if (this.this$0.interrupted) {
               this.this$0.thread.interrupt();
            }

            this.this$0.updateLastExecutionTime();

            label2212: {
               StringBuilder var148;
               InternalLogger var149;
               label2211: {
                  int var1;
                  boolean var2;
                  StringBuilder var4;
                  InternalLogger var5;
                  InternalLogger var150;
                  StringBuilder var151;
                  try {
                     this.this$0.run();
                  } catch (Throwable var147) {
                     Throwable var3 = var147;
                     boolean var125 = false;

                     try {
                        var125 = true;
                        SingleThreadEventExecutor.logger.warn("Unexpected exception from an event executor: ", var3);
                        var125 = false;
                     } finally {
                        if (var125) {
                           do {
                              var1 = this.this$0.state;
                           } while(var1 < 3 && !SingleThreadEventExecutor.STATE_UPDATER.compareAndSet(this.this$0, var1, 3));

                           do {
                              boolean var113 = false;

                              try {
                                 var113 = true;
                                 var2 = this.this$0.confirmShutdown();
                                 var113 = false;
                              } finally {
                                 if (var113) {
                                    boolean var101 = false;

                                    try {
                                       var101 = true;
                                       this.this$0.cleanup();
                                       var101 = false;
                                    } finally {
                                       if (var101) {
                                          SingleThreadEventExecutor.STATE_UPDATER.set(this.this$0, 5);
                                          this.this$0.threadLock.release();
                                          if (!this.this$0.taskQueue.isEmpty()) {
                                             var5 = SingleThreadEventExecutor.logger;
                                             var4 = new StringBuilder();
                                             var4.append("An event executor terminated with non-empty task queue (");
                                             var4.append(this.this$0.taskQueue.size());
                                             var4.append(')');
                                             var5.warn(var4.toString());
                                          }

                                          this.this$0.terminationFuture.setSuccess((Object)null);
                                       }
                                    }

                                    SingleThreadEventExecutor.STATE_UPDATER.set(this.this$0, 5);
                                    this.this$0.threadLock.release();
                                    if (!this.this$0.taskQueue.isEmpty()) {
                                       var5 = SingleThreadEventExecutor.logger;
                                       var148 = new StringBuilder();
                                       var148.append("An event executor terminated with non-empty task queue (");
                                       var148.append(this.this$0.taskQueue.size());
                                       var148.append(')');
                                       var5.warn(var148.toString());
                                    }

                                    this.this$0.terminationFuture.setSuccess((Object)null);
                                 }
                              }
                           } while(!var2);

                           boolean var89 = false;

                           try {
                              var89 = true;
                              this.this$0.cleanup();
                              var89 = false;
                           } finally {
                              if (var89) {
                                 SingleThreadEventExecutor.STATE_UPDATER.set(this.this$0, 5);
                                 this.this$0.threadLock.release();
                                 if (!this.this$0.taskQueue.isEmpty()) {
                                    var5 = SingleThreadEventExecutor.logger;
                                    var148 = new StringBuilder();
                                    var148.append("An event executor terminated with non-empty task queue (");
                                    var148.append(this.this$0.taskQueue.size());
                                    var148.append(')');
                                    var5.warn(var148.toString());
                                 }

                                 this.this$0.terminationFuture.setSuccess((Object)null);
                              }
                           }

                           SingleThreadEventExecutor.STATE_UPDATER.set(this.this$0, 5);
                           this.this$0.threadLock.release();
                           if (!this.this$0.taskQueue.isEmpty()) {
                              var149 = SingleThreadEventExecutor.logger;
                              var151 = new StringBuilder();
                              var151.append("An event executor terminated with non-empty task queue (");
                              var151.append(this.this$0.taskQueue.size());
                              var151.append(')');
                              var149.warn(var151.toString());
                           }

                           this.this$0.terminationFuture.setSuccess((Object)null);
                        }
                     }

                     do {
                        var1 = this.this$0.state;
                     } while(var1 < 3 && !SingleThreadEventExecutor.STATE_UPDATER.compareAndSet(this.this$0, var1, 3));

                     do {
                        boolean var77 = false;

                        try {
                           var77 = true;
                           var2 = this.this$0.confirmShutdown();
                           var77 = false;
                        } finally {
                           if (var77) {
                              boolean var65 = false;

                              try {
                                 var65 = true;
                                 this.this$0.cleanup();
                                 var65 = false;
                              } finally {
                                 if (var65) {
                                    SingleThreadEventExecutor.STATE_UPDATER.set(this.this$0, 5);
                                    this.this$0.threadLock.release();
                                    if (!this.this$0.taskQueue.isEmpty()) {
                                       var149 = SingleThreadEventExecutor.logger;
                                       var148 = new StringBuilder();
                                       var148.append("An event executor terminated with non-empty task queue (");
                                       var148.append(this.this$0.taskQueue.size());
                                       var148.append(')');
                                       var149.warn(var148.toString());
                                    }

                                    this.this$0.terminationFuture.setSuccess((Object)null);
                                 }
                              }

                              SingleThreadEventExecutor.STATE_UPDATER.set(this.this$0, 5);
                              this.this$0.threadLock.release();
                              if (!this.this$0.taskQueue.isEmpty()) {
                                 var150 = SingleThreadEventExecutor.logger;
                                 var4 = new StringBuilder();
                                 var4.append("An event executor terminated with non-empty task queue (");
                                 var4.append(this.this$0.taskQueue.size());
                                 var4.append(')');
                                 var150.warn(var4.toString());
                              }

                              this.this$0.terminationFuture.setSuccess((Object)null);
                           }
                        }
                     } while(!var2);

                     boolean var53 = false;

                     try {
                        var53 = true;
                        this.this$0.cleanup();
                        var53 = false;
                     } finally {
                        if (var53) {
                           SingleThreadEventExecutor.STATE_UPDATER.set(this.this$0, 5);
                           this.this$0.threadLock.release();
                           if (!this.this$0.taskQueue.isEmpty()) {
                              var5 = SingleThreadEventExecutor.logger;
                              var4 = new StringBuilder();
                              var4.append("An event executor terminated with non-empty task queue (");
                              var4.append(this.this$0.taskQueue.size());
                              var4.append(')');
                              var5.warn(var4.toString());
                           }

                           this.this$0.terminationFuture.setSuccess((Object)null);
                        }
                     }

                     SingleThreadEventExecutor.STATE_UPDATER.set(this.this$0, 5);
                     this.this$0.threadLock.release();
                     if (this.this$0.taskQueue.isEmpty()) {
                        break label2212;
                     }

                     var149 = SingleThreadEventExecutor.logger;
                     var148 = new StringBuilder();
                     break label2211;
                  }

                  while(true) {
                     var1 = this.this$0.state;
                     if (var1 >= 3 || SingleThreadEventExecutor.STATE_UPDATER.compareAndSet(this.this$0, var1, 3)) {
                        if (this.this$0.gracefulShutdownStartTime == 0L) {
                           var150 = SingleThreadEventExecutor.logger;
                           var4 = new StringBuilder();
                           var4.append("Buggy ");
                           var4.append("EventExecutor");
                           var4.append(" implementation; ");
                           var4.append("SingleThreadEventExecutor");
                           var4.append(".confirmShutdown() must be called before run() implementation terminates.");
                           var150.error(var4.toString());
                        }

                        do {
                           boolean var41 = false;

                           try {
                              var41 = true;
                              var2 = this.this$0.confirmShutdown();
                              var41 = false;
                           } finally {
                              if (var41) {
                                 boolean var29 = false;

                                 try {
                                    var29 = true;
                                    this.this$0.cleanup();
                                    var29 = false;
                                 } finally {
                                    if (var29) {
                                       SingleThreadEventExecutor.STATE_UPDATER.set(this.this$0, 5);
                                       this.this$0.threadLock.release();
                                       if (!this.this$0.taskQueue.isEmpty()) {
                                          var5 = SingleThreadEventExecutor.logger;
                                          var148 = new StringBuilder();
                                          var148.append("An event executor terminated with non-empty task queue (");
                                          var148.append(this.this$0.taskQueue.size());
                                          var148.append(')');
                                          var5.warn(var148.toString());
                                       }

                                       this.this$0.terminationFuture.setSuccess((Object)null);
                                    }
                                 }

                                 SingleThreadEventExecutor.STATE_UPDATER.set(this.this$0, 5);
                                 this.this$0.threadLock.release();
                                 if (!this.this$0.taskQueue.isEmpty()) {
                                    var150 = SingleThreadEventExecutor.logger;
                                    var151 = new StringBuilder();
                                    var151.append("An event executor terminated with non-empty task queue (");
                                    var151.append(this.this$0.taskQueue.size());
                                    var151.append(')');
                                    var150.warn(var151.toString());
                                 }

                                 this.this$0.terminationFuture.setSuccess((Object)null);
                              }
                           }
                        } while(!var2);

                        boolean var17 = false;

                        try {
                           var17 = true;
                           this.this$0.cleanup();
                           var17 = false;
                        } finally {
                           if (var17) {
                              SingleThreadEventExecutor.STATE_UPDATER.set(this.this$0, 5);
                              this.this$0.threadLock.release();
                              if (!this.this$0.taskQueue.isEmpty()) {
                                 var149 = SingleThreadEventExecutor.logger;
                                 var148 = new StringBuilder();
                                 var148.append("An event executor terminated with non-empty task queue (");
                                 var148.append(this.this$0.taskQueue.size());
                                 var148.append(')');
                                 var149.warn(var148.toString());
                              }

                              this.this$0.terminationFuture.setSuccess((Object)null);
                           }
                        }

                        SingleThreadEventExecutor.STATE_UPDATER.set(this.this$0, 5);
                        this.this$0.threadLock.release();
                        if (this.this$0.taskQueue.isEmpty()) {
                           break label2212;
                        }

                        var149 = SingleThreadEventExecutor.logger;
                        var148 = new StringBuilder();
                        break;
                     }
                  }
               }

               var148.append("An event executor terminated with non-empty task queue (");
               var148.append(this.this$0.taskQueue.size());
               var148.append(')');
               var149.warn(var148.toString());
            }

            this.this$0.terminationFuture.setSuccess((Object)null);
         }
      });
   }

   private boolean fetchFromScheduledTaskQueue() {
      long var1 = AbstractScheduledEventExecutor.nanoTime();

      for(Runnable var3 = this.pollScheduledTask(var1); var3 != null; var3 = this.pollScheduledTask(var1)) {
         if (!this.taskQueue.offer(var3)) {
            this.scheduledTaskQueue().add((ScheduledFutureTask)var3);
            return false;
         }
      }

      return true;
   }

   protected static Runnable pollTaskFrom(Queue<Runnable> var0) {
      Runnable var1;
      do {
         var1 = (Runnable)var0.poll();
      } while(var1 == WAKEUP_TASK);

      return var1;
   }

   protected static void reject() {
      throw new RejectedExecutionException("event executor terminated");
   }

   private boolean runShutdownHooks() {
      boolean var1 = false;

      while(!this.shutdownHooks.isEmpty()) {
         ArrayList var2 = new ArrayList(this.shutdownHooks);
         this.shutdownHooks.clear();

         for(Iterator var10 = var2.iterator(); var10.hasNext(); var1 = true) {
            Runnable var3 = (Runnable)var10.next();

            try {
               var3.run();
            } catch (Throwable var9) {
               Throwable var11 = var9;

               try {
                  logger.warn("Shutdown hook raised an exception.", var11);
                  continue;
               } finally {
                  ;
               }
            }
         }
      }

      if (var1) {
         this.lastExecutionTime = ScheduledFutureTask.nanoTime();
      }

      return var1;
   }

   private void startThread() {
      if (this.state == 1 && STATE_UPDATER.compareAndSet(this, 1, 2)) {
         try {
            this.doStartThread();
         } catch (Throwable var3) {
            STATE_UPDATER.set(this, 1);
            PlatformDependent.throwException(var3);
            return;
         }
      }

   }

   private void throwIfInEventLoop(String var1) {
      if (this.inEventLoop()) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Calling ");
         var2.append(var1);
         var2.append(" from within the EventLoop is not allowed");
         throw new RejectedExecutionException(var2.toString());
      }
   }

   public void addShutdownHook(Runnable var1) {
      if (this.inEventLoop()) {
         this.shutdownHooks.add(var1);
      } else {
         this.execute(new Runnable(this, var1) {
            final SingleThreadEventExecutor this$0;
            final Runnable val$task;

            {
               this.this$0 = var1;
               this.val$task = var2;
            }

            public void run() {
               this.this$0.shutdownHooks.add(this.val$task);
            }
         });
      }

   }

   protected void addTask(Runnable var1) {
      Objects.requireNonNull(var1, "task");
      if (!this.offerTask(var1)) {
         this.reject(var1);
      }

   }

   protected void afterRunningAllTasks() {
   }

   public boolean awaitTermination(long var1, TimeUnit var3) throws InterruptedException {
      Objects.requireNonNull(var3, "unit");
      if (!this.inEventLoop()) {
         if (this.threadLock.tryAcquire(var1, var3)) {
            this.threadLock.release();
         }

         return this.isTerminated();
      } else {
         throw new IllegalStateException("cannot await termination of the current thread");
      }
   }

   protected void cleanup() {
   }

   protected boolean confirmShutdown() {
      if (!this.isShuttingDown()) {
         return false;
      } else if (this.inEventLoop()) {
         this.cancelScheduledTasks();
         if (this.gracefulShutdownStartTime == 0L) {
            this.gracefulShutdownStartTime = ScheduledFutureTask.nanoTime();
         }

         if (!this.runAllTasks() && !this.runShutdownHooks()) {
            long var1 = ScheduledFutureTask.nanoTime();
            if (!this.isShutdown() && var1 - this.gracefulShutdownStartTime <= this.gracefulShutdownTimeout && var1 - this.lastExecutionTime <= this.gracefulShutdownQuietPeriod) {
               this.wakeup(true);

               try {
                  Thread.sleep(100L);
               } catch (InterruptedException var4) {
               }

               return false;
            } else {
               return true;
            }
         } else if (this.isShutdown()) {
            return true;
         } else if (this.gracefulShutdownQuietPeriod == 0L) {
            return true;
         } else {
            this.wakeup(true);
            return false;
         }
      } else {
         throw new IllegalStateException("must be invoked from an event loop");
      }
   }

   protected long delayNanos(long var1) {
      ScheduledFutureTask var3 = this.peekScheduledTask();
      return var3 == null ? SCHEDULE_PURGE_INTERVAL : var3.delayNanos(var1);
   }

   public void execute(Runnable var1) {
      Objects.requireNonNull(var1, "task");
      boolean var2 = this.inEventLoop();
      if (var2) {
         this.addTask(var1);
      } else {
         this.startThread();
         this.addTask(var1);
         if (this.isShutdown() && this.removeTask(var1)) {
            reject();
         }
      }

      if (!this.addTaskWakesUp && this.wakesUpForTask(var1)) {
         this.wakeup(var2);
      }

   }

   protected boolean hasTasks() {
      return this.taskQueue.isEmpty() ^ true;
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

   protected void interruptThread() {
      Thread var1 = this.thread;
      if (var1 == null) {
         this.interrupted = true;
      } else {
         var1.interrupt();
      }

   }

   public <T> List<java.util.concurrent.Future<T>> invokeAll(Collection<? extends Callable<T>> var1) throws InterruptedException {
      this.throwIfInEventLoop("invokeAll");
      return super.invokeAll(var1);
   }

   public <T> List<java.util.concurrent.Future<T>> invokeAll(Collection<? extends Callable<T>> var1, long var2, TimeUnit var4) throws InterruptedException {
      this.throwIfInEventLoop("invokeAll");
      return super.invokeAll(var1, var2, var4);
   }

   public <T> T invokeAny(Collection<? extends Callable<T>> var1) throws InterruptedException, ExecutionException {
      this.throwIfInEventLoop("invokeAny");
      return super.invokeAny(var1);
   }

   public <T> T invokeAny(Collection<? extends Callable<T>> var1, long var2, TimeUnit var4) throws InterruptedException, ExecutionException, TimeoutException {
      this.throwIfInEventLoop("invokeAny");
      return super.invokeAny(var1, var2, var4);
   }

   public boolean isShutdown() {
      boolean var1;
      if (this.state >= 4) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isShuttingDown() {
      boolean var1;
      if (this.state >= 3) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isTerminated() {
      boolean var1;
      if (this.state == 5) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Deprecated
   protected Queue<Runnable> newTaskQueue() {
      return this.newTaskQueue(this.maxPendingTasks);
   }

   protected Queue<Runnable> newTaskQueue(int var1) {
      return new LinkedBlockingQueue(var1);
   }

   final boolean offerTask(Runnable var1) {
      if (this.isShutdown()) {
         reject();
      }

      return this.taskQueue.offer(var1);
   }

   protected Runnable peekTask() {
      return (Runnable)this.taskQueue.peek();
   }

   public int pendingTasks() {
      return this.taskQueue.size();
   }

   protected Runnable pollTask() {
      return pollTaskFrom(this.taskQueue);
   }

   protected final void reject(Runnable var1) {
      this.rejectedExecutionHandler.rejected(var1, this);
   }

   public void removeShutdownHook(Runnable var1) {
      if (this.inEventLoop()) {
         this.shutdownHooks.remove(var1);
      } else {
         this.execute(new Runnable(this, var1) {
            final SingleThreadEventExecutor this$0;
            final Runnable val$task;

            {
               this.this$0 = var1;
               this.val$task = var2;
            }

            public void run() {
               this.this$0.shutdownHooks.remove(this.val$task);
            }
         });
      }

   }

   protected boolean removeTask(Runnable var1) {
      Objects.requireNonNull(var1, "task");
      return this.taskQueue.remove(var1);
   }

   protected abstract void run();

   protected boolean runAllTasks() {
      boolean var1 = false;

      boolean var2;
      boolean var3;
      do {
         var3 = this.fetchFromScheduledTaskQueue();
         var2 = var1;
         if (this.runAllTasksFrom(this.taskQueue)) {
            var2 = true;
         }

         var1 = var2;
      } while(!var3);

      if (var2) {
         this.lastExecutionTime = ScheduledFutureTask.nanoTime();
      }

      this.afterRunningAllTasks();
      return var2;
   }

   protected boolean runAllTasks(long var1) {
      this.fetchFromScheduledTaskQueue();
      Runnable var9 = this.pollTask();
      if (var9 == null) {
         this.afterRunningAllTasks();
         return false;
      } else {
         long var7 = ScheduledFutureTask.nanoTime();
         long var3 = 0L;

         while(true) {
            safeExecute(var9);
            long var5 = var3 + 1L;
            if ((63L & var5) == 0L) {
               var3 = ScheduledFutureTask.nanoTime();
               if (var3 >= var7 + var1) {
                  var1 = var3;
                  break;
               }
            }

            Runnable var10 = this.pollTask();
            var9 = var10;
            var3 = var5;
            if (var10 == null) {
               var1 = ScheduledFutureTask.nanoTime();
               break;
            }
         }

         this.afterRunningAllTasks();
         this.lastExecutionTime = var1;
         return true;
      }
   }

   protected final boolean runAllTasksFrom(Queue<Runnable> var1) {
      Runnable var3 = pollTaskFrom(var1);
      Runnable var2 = var3;
      if (var3 == null) {
         return false;
      } else {
         do {
            safeExecute(var2);
            var3 = pollTaskFrom(var1);
            var2 = var3;
         } while(var3 != null);

         return true;
      }
   }

   @Deprecated
   public void shutdown() {
      if (!this.isShutdown()) {
         boolean var4 = this.inEventLoop();

         int var1;
         boolean var2;
         int var3;
         do {
            if (this.isShuttingDown()) {
               return;
            }

            var3 = this.state;
            var1 = 4;
            if (!var4 && var3 != 1 && var3 != 2 && var3 != 3) {
               var1 = var3;
               var2 = false;
            } else {
               var2 = true;
            }
         } while(!STATE_UPDATER.compareAndSet(this, var3, var1));

         if (var3 == 1) {
            try {
               this.doStartThread();
            } catch (Throwable var7) {
               STATE_UPDATER.set(this, 5);
               this.terminationFuture.tryFailure(var7);
               if (!(var7 instanceof Exception)) {
                  PlatformDependent.throwException(var7);
               }

               return;
            }
         }

         if (var2) {
            this.wakeup(var4);
         }

      }
   }

   public Future<?> shutdownGracefully(long var1, long var3, TimeUnit var5) {
      StringBuilder var12;
      if (var1 < 0L) {
         var12 = new StringBuilder();
         var12.append("quietPeriod: ");
         var12.append(var1);
         var12.append(" (expected >= 0)");
         throw new IllegalArgumentException(var12.toString());
      } else if (var3 < var1) {
         var12 = new StringBuilder();
         var12.append("timeout: ");
         var12.append(var3);
         var12.append(" (expected >= quietPeriod (");
         var12.append(var1);
         var12.append("))");
         throw new IllegalArgumentException(var12.toString());
      } else {
         Objects.requireNonNull(var5, "unit");
         if (this.isShuttingDown()) {
            return this.terminationFuture();
         } else {
            boolean var9 = this.inEventLoop();

            int var6;
            boolean var7;
            int var8;
            do {
               if (this.isShuttingDown()) {
                  return this.terminationFuture();
               }

               var8 = this.state;
               var6 = 3;
               if (!var9 && var8 != 1 && var8 != 2) {
                  var6 = var8;
                  var7 = false;
               } else {
                  var7 = true;
               }
            } while(!STATE_UPDATER.compareAndSet(this, var8, var6));

            this.gracefulShutdownQuietPeriod = var5.toNanos(var1);
            this.gracefulShutdownTimeout = var5.toNanos(var3);
            if (var8 == 1) {
               try {
                  this.doStartThread();
               } catch (Throwable var11) {
                  STATE_UPDATER.set(this, 5);
                  this.terminationFuture.tryFailure(var11);
                  if (!(var11 instanceof Exception)) {
                     PlatformDependent.throwException(var11);
                  }

                  return this.terminationFuture;
               }
            }

            if (var7) {
               this.wakeup(var9);
            }

            return this.terminationFuture();
         }
      }
   }

   protected Runnable takeTask() {
      Queue var3 = this.taskQueue;
      if (!(var3 instanceof BlockingQueue)) {
         throw new UnsupportedOperationException();
      } else {
         BlockingQueue var5 = (BlockingQueue)var3;

         Runnable var4;
         do {
            ScheduledFutureTask var6 = this.peekScheduledTask();
            var4 = null;
            Runnable var10 = null;
            if (var6 == null) {
               try {
                  var4 = (Runnable)var5.take();
               } catch (InterruptedException var9) {
                  return var10;
               }

               label40: {
                  Runnable var11;
                  try {
                     var11 = WAKEUP_TASK;
                  } catch (InterruptedException var8) {
                     break label40;
                  }

                  if (var4 == var11) {
                     return var10;
                  }
               }

               var10 = var4;
               return var10;
            }

            long var1 = var6.delayNanos();
            var10 = var4;
            if (var1 > 0L) {
               try {
                  var10 = (Runnable)var5.poll(var1, TimeUnit.NANOSECONDS);
               } catch (InterruptedException var7) {
                  return null;
               }
            }

            var4 = var10;
            if (var10 == null) {
               this.fetchFromScheduledTaskQueue();
               var4 = (Runnable)var5.poll();
            }
         } while(var4 == null);

         return var4;
      }
   }

   public Future<?> terminationFuture() {
      return this.terminationFuture;
   }

   public final ThreadProperties threadProperties() {
      ThreadProperties var2 = this.threadProperties;
      Object var1 = var2;
      if (var2 == null) {
         Thread var4 = this.thread;
         Thread var3 = var4;
         if (var4 == null) {
            this.submit(NOOP_TASK).syncUninterruptibly();
            var3 = this.thread;
         }

         var1 = new DefaultThreadProperties(var3);
         if (!ExternalSyntheticBackportWithForwarding0.m(PROPERTIES_UPDATER, this, (Object)null, var1)) {
            var1 = this.threadProperties;
         }
      }

      return (ThreadProperties)var1;
   }

   protected void updateLastExecutionTime() {
      this.lastExecutionTime = ScheduledFutureTask.nanoTime();
   }

   protected boolean wakesUpForTask(Runnable var1) {
      return true;
   }

   protected void wakeup(boolean var1) {
      if (!var1 || this.state == 3) {
         this.taskQueue.offer(WAKEUP_TASK);
      }

   }

   private static final class DefaultThreadProperties implements ThreadProperties {
      private final Thread t;

      DefaultThreadProperties(Thread var1) {
         this.t = var1;
      }

      public long id() {
         return this.t.getId();
      }

      public boolean isAlive() {
         return this.t.isAlive();
      }

      public boolean isDaemon() {
         return this.t.isDaemon();
      }

      public boolean isInterrupted() {
         return this.t.isInterrupted();
      }

      public String name() {
         return this.t.getName();
      }

      public int priority() {
         return this.t.getPriority();
      }

      public StackTraceElement[] stackTrace() {
         return this.t.getStackTrace();
      }

      public Thread.State state() {
         return this.t.getState();
      }
   }
}
