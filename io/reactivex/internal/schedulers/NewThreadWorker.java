package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableContainer;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

public class NewThreadWorker extends Scheduler.Worker implements Disposable {
   volatile boolean disposed;
   private final ScheduledExecutorService executor;

   public NewThreadWorker(ThreadFactory var1) {
      this.executor = SchedulerPoolFactory.create(var1);
   }

   public void dispose() {
      if (!this.disposed) {
         this.disposed = true;
         this.executor.shutdownNow();
      }

   }

   public boolean isDisposed() {
      return this.disposed;
   }

   public Disposable schedule(Runnable var1) {
      return this.schedule(var1, 0L, (TimeUnit)null);
   }

   public Disposable schedule(Runnable var1, long var2, TimeUnit var4) {
      return (Disposable)(this.disposed ? EmptyDisposable.INSTANCE : this.scheduleActual(var1, var2, var4, (DisposableContainer)null));
   }

   public ScheduledRunnable scheduleActual(Runnable var1, long var2, TimeUnit var4, DisposableContainer var5) {
      ScheduledRunnable var6 = new ScheduledRunnable(RxJavaPlugins.onSchedule(var1), var5);
      if (var5 != null && !var5.add(var6)) {
         return var6;
      } else {
         RejectedExecutionException var10000;
         label36: {
            Object var10;
            boolean var10001;
            if (var2 <= 0L) {
               try {
                  var10 = this.executor.submit(var6);
               } catch (RejectedExecutionException var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label36;
               }
            } else {
               try {
                  var10 = this.executor.schedule(var6, var2, var4);
               } catch (RejectedExecutionException var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label36;
               }
            }

            try {
               var6.setFuture((Future)var10);
               return var6;
            } catch (RejectedExecutionException var7) {
               var10000 = var7;
               var10001 = false;
            }
         }

         RejectedExecutionException var11 = var10000;
         if (var5 != null) {
            var5.remove(var6);
         }

         RxJavaPlugins.onError(var11);
         return var6;
      }
   }

   public Disposable scheduleDirect(Runnable var1, long var2, TimeUnit var4) {
      RejectedExecutionException var10000;
      label25: {
         ScheduledDirectTask var5 = new ScheduledDirectTask(RxJavaPlugins.onSchedule(var1));
         boolean var10001;
         Object var9;
         if (var2 <= 0L) {
            try {
               var9 = this.executor.submit(var5);
            } catch (RejectedExecutionException var8) {
               var10000 = var8;
               var10001 = false;
               break label25;
            }
         } else {
            try {
               var9 = this.executor.schedule(var5, var2, var4);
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
      var1 = RxJavaPlugins.onSchedule(var1);
      if (var4 > 0L) {
         ScheduledDirectPeriodicTask var14 = new ScheduledDirectPeriodicTask(var1);

         try {
            var14.setFuture(this.executor.scheduleAtFixedRate(var14, var2, var4, var6));
            return var14;
         } catch (RejectedExecutionException var8) {
            RxJavaPlugins.onError(var8);
            return EmptyDisposable.INSTANCE;
         }
      } else {
         RejectedExecutionException var10000;
         label35: {
            InstantPeriodicTask var7 = new InstantPeriodicTask(var1, this.executor);
            Object var12;
            boolean var10001;
            if (var2 <= 0L) {
               try {
                  var12 = this.executor.submit(var7);
               } catch (RejectedExecutionException var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label35;
               }
            } else {
               try {
                  var12 = this.executor.schedule(var7, var2, var6);
               } catch (RejectedExecutionException var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label35;
               }
            }

            try {
               var7.setFirst((Future)var12);
               return var7;
            } catch (RejectedExecutionException var9) {
               var10000 = var9;
               var10001 = false;
            }
         }

         RejectedExecutionException var13 = var10000;
         RxJavaPlugins.onError(var13);
         return EmptyDisposable.INSTANCE;
      }
   }

   public void shutdown() {
      if (!this.disposed) {
         this.disposed = true;
         this.executor.shutdown();
      }

   }
}
