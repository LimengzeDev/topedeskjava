package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleScheduler extends Scheduler {
   private static final String KEY_SINGLE_PRIORITY = "rx2.single-priority";
   static final ScheduledExecutorService SHUTDOWN;
   static final RxThreadFactory SINGLE_THREAD_FACTORY;
   private static final String THREAD_NAME_PREFIX = "RxSingleScheduler";
   final AtomicReference<ScheduledExecutorService> executor;
   final ThreadFactory threadFactory;

   static {
      ScheduledExecutorService var0 = Executors.newScheduledThreadPool(0);
      SHUTDOWN = var0;
      var0.shutdown();
      SINGLE_THREAD_FACTORY = new RxThreadFactory("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5))), true);
   }

   public SingleScheduler() {
      this(SINGLE_THREAD_FACTORY);
   }

   public SingleScheduler(ThreadFactory var1) {
      AtomicReference var2 = new AtomicReference();
      this.executor = var2;
      this.threadFactory = var1;
      var2.lazySet(createExecutor(var1));
   }

   static ScheduledExecutorService createExecutor(ThreadFactory var0) {
      return SchedulerPoolFactory.create(var0);
   }

   public Scheduler.Worker createWorker() {
      return new ScheduledWorker((ScheduledExecutorService)this.executor.get());
   }

   public Disposable scheduleDirect(Runnable var1, long var2, TimeUnit var4) {
      RejectedExecutionException var10000;
      label25: {
         ScheduledDirectTask var5 = new ScheduledDirectTask(RxJavaPlugins.onSchedule(var1));
         boolean var10001;
         Object var9;
         if (var2 <= 0L) {
            try {
               var9 = ((ScheduledExecutorService)this.executor.get()).submit(var5);
            } catch (RejectedExecutionException var8) {
               var10000 = var8;
               var10001 = false;
               break label25;
            }
         } else {
            try {
               var9 = ((ScheduledExecutorService)this.executor.get()).schedule(var5, var2, var4);
            } catch (RejectedExecutionException var7) {
               var10000 = var7;
               var10001 = false;
               break label25;
            }
         }

         try {
            var5.setFuture((Future)var9);
            return var5;
         } catch (RejectedExecutionException var6) {
            var10000 = var6;
            var10001 = false;
         }
      }

      RejectedExecutionException var10 = var10000;
      RxJavaPlugins.onError(var10);
      return EmptyDisposable.INSTANCE;
   }

   public Disposable schedulePeriodicallyDirect(Runnable var1, long var2, long var4, TimeUnit var6) {
      Runnable var7 = RxJavaPlugins.onSchedule(var1);
      if (var4 > 0L) {
         ScheduledDirectPeriodicTask var15 = new ScheduledDirectPeriodicTask(var7);

         try {
            var15.setFuture(((ScheduledExecutorService)this.executor.get()).scheduleAtFixedRate(var15, var2, var4, var6));
            return var15;
         } catch (RejectedExecutionException var8) {
            RxJavaPlugins.onError(var8);
            return EmptyDisposable.INSTANCE;
         }
      } else {
         RejectedExecutionException var10000;
         label35: {
            ScheduledExecutorService var12 = (ScheduledExecutorService)this.executor.get();
            InstantPeriodicTask var16 = new InstantPeriodicTask(var7, var12);
            Object var13;
            boolean var10001;
            if (var2 <= 0L) {
               try {
                  var13 = var12.submit(var16);
               } catch (RejectedExecutionException var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label35;
               }
            } else {
               try {
                  var13 = var12.schedule(var16, var2, var6);
               } catch (RejectedExecutionException var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label35;
               }
            }

            try {
               var16.setFirst((Future)var13);
               return var16;
            } catch (RejectedExecutionException var9) {
               var10000 = var9;
               var10001 = false;
            }
         }

         RejectedExecutionException var14 = var10000;
         RxJavaPlugins.onError(var14);
         return EmptyDisposable.INSTANCE;
      }
   }

   public void shutdown() {
      ScheduledExecutorService var2 = (ScheduledExecutorService)this.executor.get();
      ScheduledExecutorService var1 = SHUTDOWN;
      if (var2 != var1) {
         var2 = (ScheduledExecutorService)this.executor.getAndSet(var1);
         if (var2 != var1) {
            var2.shutdownNow();
         }
      }

   }

   public void start() {
      ScheduledExecutorService var1 = null;

      ScheduledExecutorService var2;
      ScheduledExecutorService var3;
      do {
         var3 = (ScheduledExecutorService)this.executor.get();
         if (var3 != SHUTDOWN) {
            if (var1 != null) {
               var1.shutdown();
            }

            return;
         }

         var2 = var1;
         if (var1 == null) {
            var2 = createExecutor(this.threadFactory);
         }

         var1 = var2;
      } while(!this.executor.compareAndSet(var3, var2));

   }

   static final class ScheduledWorker extends Scheduler.Worker {
      volatile boolean disposed;
      final ScheduledExecutorService executor;
      final CompositeDisposable tasks;

      ScheduledWorker(ScheduledExecutorService var1) {
         this.executor = var1;
         this.tasks = new CompositeDisposable();
      }

      public void dispose() {
         if (!this.disposed) {
            this.disposed = true;
            this.tasks.dispose();
         }

      }

      public boolean isDisposed() {
         return this.disposed;
      }

      public Disposable schedule(Runnable var1, long var2, TimeUnit var4) {
         if (this.disposed) {
            return EmptyDisposable.INSTANCE;
         } else {
            RejectedExecutionException var10000;
            label29: {
               ScheduledRunnable var5 = new ScheduledRunnable(RxJavaPlugins.onSchedule(var1), this.tasks);
               this.tasks.add(var5);
               boolean var10001;
               Object var9;
               if (var2 <= 0L) {
                  try {
                     var9 = this.executor.submit(var5);
                  } catch (RejectedExecutionException var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label29;
                  }
               } else {
                  try {
                     var9 = this.executor.schedule(var5, var2, var4);
                  } catch (RejectedExecutionException var7) {
                     var10000 = var7;
                     var10001 = false;
                     break label29;
                  }
               }

               try {
                  var5.setFuture((Future)var9);
                  return var5;
               } catch (RejectedExecutionException var6) {
                  var10000 = var6;
                  var10001 = false;
               }
            }

            RejectedExecutionException var10 = var10000;
            this.dispose();
            RxJavaPlugins.onError(var10);
            return EmptyDisposable.INSTANCE;
         }
      }
   }
}
