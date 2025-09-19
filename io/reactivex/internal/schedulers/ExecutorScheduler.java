package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableContainer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.SchedulerRunnableIntrospection;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ExecutorScheduler extends Scheduler {
   static final Scheduler HELPER = Schedulers.single();
   final Executor executor;
   final boolean interruptibleWorker;

   public ExecutorScheduler(Executor var1, boolean var2) {
      this.executor = var1;
      this.interruptibleWorker = var2;
   }

   public Scheduler.Worker createWorker() {
      return new ExecutorWorker(this.executor, this.interruptibleWorker);
   }

   public Disposable scheduleDirect(Runnable var1) {
      var1 = RxJavaPlugins.onSchedule(var1);

      try {
         if (this.executor instanceof ExecutorService) {
            ScheduledDirectTask var5 = new ScheduledDirectTask(var1);
            var5.setFuture(((ExecutorService)this.executor).submit(var5));
            return var5;
         } else if (this.interruptibleWorker) {
            ExecutorWorker.InterruptibleRunnable var4 = new ExecutorWorker.InterruptibleRunnable(var1, (DisposableContainer)null);
            this.executor.execute(var4);
            return var4;
         } else {
            ExecutorWorker.BooleanRunnable var2 = new ExecutorWorker.BooleanRunnable(var1);
            this.executor.execute(var2);
            return var2;
         }
      } catch (RejectedExecutionException var3) {
         RxJavaPlugins.onError(var3);
         return EmptyDisposable.INSTANCE;
      }
   }

   public Disposable scheduleDirect(Runnable var1, long var2, TimeUnit var4) {
      var1 = RxJavaPlugins.onSchedule(var1);
      if (this.executor instanceof ScheduledExecutorService) {
         try {
            ScheduledDirectTask var5 = new ScheduledDirectTask(var1);
            var5.setFuture(((ScheduledExecutorService)this.executor).schedule(var5, var2, var4));
            return var5;
         } catch (RejectedExecutionException var6) {
            RxJavaPlugins.onError(var6);
            return EmptyDisposable.INSTANCE;
         }
      } else {
         DelayedRunnable var7 = new DelayedRunnable(var1);
         Disposable var8 = HELPER.scheduleDirect(new DelayedDispose(this, var7), var2, var4);
         var7.timed.replace(var8);
         return var7;
      }
   }

   public Disposable schedulePeriodicallyDirect(Runnable var1, long var2, long var4, TimeUnit var6) {
      if (this.executor instanceof ScheduledExecutorService) {
         var1 = RxJavaPlugins.onSchedule(var1);

         try {
            ScheduledDirectPeriodicTask var7 = new ScheduledDirectPeriodicTask(var1);
            var7.setFuture(((ScheduledExecutorService)this.executor).scheduleAtFixedRate(var7, var2, var4, var6));
            return var7;
         } catch (RejectedExecutionException var8) {
            RxJavaPlugins.onError(var8);
            return EmptyDisposable.INSTANCE;
         }
      } else {
         return super.schedulePeriodicallyDirect(var1, var2, var4, var6);
      }
   }

   final class DelayedDispose implements Runnable {
      private final DelayedRunnable dr;
      final ExecutorScheduler this$0;

      DelayedDispose(ExecutorScheduler var1, DelayedRunnable var2) {
         this.this$0 = var1;
         this.dr = var2;
      }

      public void run() {
         this.dr.direct.replace(this.this$0.scheduleDirect(this.dr));
      }
   }

   static final class DelayedRunnable extends AtomicReference<Runnable> implements Runnable, Disposable, SchedulerRunnableIntrospection {
      private static final long serialVersionUID = -4101336210206799084L;
      final SequentialDisposable direct = new SequentialDisposable();
      final SequentialDisposable timed = new SequentialDisposable();

      DelayedRunnable(Runnable var1) {
         super(var1);
      }

      public void dispose() {
         if (this.getAndSet((Object)null) != null) {
            this.timed.dispose();
            this.direct.dispose();
         }

      }

      public Runnable getWrappedRunnable() {
         Runnable var1 = (Runnable)this.get();
         if (var1 == null) {
            var1 = Functions.EMPTY_RUNNABLE;
         }

         return var1;
      }

      public boolean isDisposed() {
         boolean var1;
         if (this.get() == null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void run() {
         Runnable var1 = (Runnable)this.get();
         if (var1 != null) {
            try {
               var1.run();
            } finally {
               this.lazySet((Object)null);
               this.timed.lazySet(DisposableHelper.DISPOSED);
               this.direct.lazySet(DisposableHelper.DISPOSED);
            }
         }

      }
   }

   public static final class ExecutorWorker extends Scheduler.Worker implements Runnable {
      volatile boolean disposed;
      final Executor executor;
      final boolean interruptibleWorker;
      final MpscLinkedQueue<Runnable> queue;
      final CompositeDisposable tasks = new CompositeDisposable();
      final AtomicInteger wip = new AtomicInteger();

      public ExecutorWorker(Executor var1, boolean var2) {
         this.executor = var1;
         this.queue = new MpscLinkedQueue();
         this.interruptibleWorker = var2;
      }

      public void dispose() {
         if (!this.disposed) {
            this.disposed = true;
            this.tasks.dispose();
            if (this.wip.getAndIncrement() == 0) {
               this.queue.clear();
            }
         }

      }

      public boolean isDisposed() {
         return this.disposed;
      }

      public void run() {
         MpscLinkedQueue var3 = this.queue;
         int var1 = 1;

         int var2;
         label25:
         do {
            if (this.disposed) {
               var3.clear();
               return;
            }

            do {
               Runnable var4 = (Runnable)var3.poll();
               if (var4 == null) {
                  if (this.disposed) {
                     var3.clear();
                     return;
                  }

                  var2 = this.wip.addAndGet(-var1);
                  var1 = var2;
                  continue label25;
               }

               var4.run();
            } while(!this.disposed);

            var3.clear();
            return;
         } while(var2 != 0);

      }

      public Disposable schedule(Runnable var1) {
         if (this.disposed) {
            return EmptyDisposable.INSTANCE;
         } else {
            var1 = RxJavaPlugins.onSchedule(var1);
            Object var3;
            if (this.interruptibleWorker) {
               var3 = new InterruptibleRunnable(var1, this.tasks);
               this.tasks.add((Disposable)var3);
            } else {
               var3 = new BooleanRunnable(var1);
            }

            this.queue.offer(var3);
            if (this.wip.getAndIncrement() == 0) {
               try {
                  this.executor.execute(this);
               } catch (RejectedExecutionException var2) {
                  this.disposed = true;
                  this.queue.clear();
                  RxJavaPlugins.onError(var2);
                  return EmptyDisposable.INSTANCE;
               }
            }

            return (Disposable)var3;
         }
      }

      public Disposable schedule(Runnable var1, long var2, TimeUnit var4) {
         if (var2 <= 0L) {
            return this.schedule(var1);
         } else if (this.disposed) {
            return EmptyDisposable.INSTANCE;
         } else {
            SequentialDisposable var5 = new SequentialDisposable();
            SequentialDisposable var6 = new SequentialDisposable(var5);
            ScheduledRunnable var9 = new ScheduledRunnable(new SequentialDispose(this, var6, RxJavaPlugins.onSchedule(var1)), this.tasks);
            this.tasks.add(var9);
            Executor var7 = this.executor;
            if (var7 instanceof ScheduledExecutorService) {
               try {
                  var9.setFuture(((ScheduledExecutorService)var7).schedule(var9, var2, var4));
               } catch (RejectedExecutionException var8) {
                  this.disposed = true;
                  RxJavaPlugins.onError(var8);
                  return EmptyDisposable.INSTANCE;
               }
            } else {
               var9.setFuture(new DisposeOnCancel(ExecutorScheduler.HELPER.scheduleDirect(var9, var2, var4)));
            }

            var5.replace(var9);
            return var6;
         }
      }

      static final class BooleanRunnable extends AtomicBoolean implements Runnable, Disposable {
         private static final long serialVersionUID = -2421395018820541164L;
         final Runnable actual;

         BooleanRunnable(Runnable var1) {
            this.actual = var1;
         }

         public void dispose() {
            this.lazySet(true);
         }

         public boolean isDisposed() {
            return this.get();
         }

         public void run() {
            if (!this.get()) {
               try {
                  this.actual.run();
               } finally {
                  this.lazySet(true);
               }

            }
         }
      }

      static final class InterruptibleRunnable extends AtomicInteger implements Runnable, Disposable {
         static final int FINISHED = 2;
         static final int INTERRUPTED = 4;
         static final int INTERRUPTING = 3;
         static final int READY = 0;
         static final int RUNNING = 1;
         private static final long serialVersionUID = -3603436687413320876L;
         final Runnable run;
         final DisposableContainer tasks;
         volatile Thread thread;

         InterruptibleRunnable(Runnable var1, DisposableContainer var2) {
            this.run = var1;
            this.tasks = var2;
         }

         void cleanup() {
            DisposableContainer var1 = this.tasks;
            if (var1 != null) {
               var1.delete(this);
            }

         }

         public void dispose() {
            while(true) {
               int var1 = this.get();
               if (var1 < 2) {
                  if (var1 == 0) {
                     if (!this.compareAndSet(0, 4)) {
                        continue;
                     }

                     this.cleanup();
                  } else {
                     if (!this.compareAndSet(1, 3)) {
                        continue;
                     }

                     Thread var2 = this.thread;
                     if (var2 != null) {
                        var2.interrupt();
                        this.thread = null;
                     }

                     this.set(4);
                     this.cleanup();
                  }
               }

               return;
            }
         }

         public boolean isDisposed() {
            boolean var1;
            if (this.get() >= 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public void run() {
            if (this.get() == 0) {
               this.thread = Thread.currentThread();
               if (this.compareAndSet(0, 1)) {
                  boolean var3 = false;

                  try {
                     var3 = true;
                     this.run.run();
                     var3 = false;
                  } finally {
                     if (var3) {
                        this.thread = null;
                        if (this.compareAndSet(1, 2)) {
                           this.cleanup();
                        } else {
                           while(this.get() == 3) {
                              Thread.yield();
                           }

                           Thread.interrupted();
                        }

                     }
                  }

                  this.thread = null;
                  if (this.compareAndSet(1, 2)) {
                     this.cleanup();
                  } else {
                     while(this.get() == 3) {
                        Thread.yield();
                     }

                     Thread.interrupted();
                  }
               } else {
                  this.thread = null;
               }
            }

         }
      }

      final class SequentialDispose implements Runnable {
         private final Runnable decoratedRun;
         private final SequentialDisposable mar;
         final ExecutorWorker this$0;

         SequentialDispose(ExecutorWorker var1, SequentialDisposable var2, Runnable var3) {
            this.this$0 = var1;
            this.mar = var2;
            this.decoratedRun = var3;
         }

         public void run() {
            this.mar.replace(this.this$0.schedule(this.decoratedRun));
         }
      }
   }
}
