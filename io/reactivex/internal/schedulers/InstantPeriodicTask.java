package io.reactivex.internal.schedulers;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

final class InstantPeriodicTask implements Callable<Void>, Disposable {
   static final FutureTask<Void> CANCELLED;
   final ExecutorService executor;
   final AtomicReference<Future<?>> first;
   final AtomicReference<Future<?>> rest;
   Thread runner;
   final Runnable task;

   static {
      CANCELLED = new FutureTask(Functions.EMPTY_RUNNABLE, (Object)null);
   }

   InstantPeriodicTask(Runnable var1, ExecutorService var2) {
      this.task = var1;
      this.first = new AtomicReference();
      this.rest = new AtomicReference();
      this.executor = var2;
   }

   public Void call() throws Exception {
      this.runner = Thread.currentThread();

      try {
         this.task.run();
         this.setRest(this.executor.submit(this));
         this.runner = null;
      } catch (Throwable var3) {
         this.runner = null;
         RxJavaPlugins.onError(var3);
         return null;
      }

      return null;
   }

   public void dispose() {
      AtomicReference var4 = this.first;
      FutureTask var3 = CANCELLED;
      Future var5 = (Future)var4.getAndSet(var3);
      boolean var2 = true;
      boolean var1;
      if (var5 != null && var5 != var3) {
         if (this.runner != Thread.currentThread()) {
            var1 = true;
         } else {
            var1 = false;
         }

         var5.cancel(var1);
      }

      var5 = (Future)this.rest.getAndSet(var3);
      if (var5 != null && var5 != var3) {
         if (this.runner != Thread.currentThread()) {
            var1 = var2;
         } else {
            var1 = false;
         }

         var5.cancel(var1);
      }

   }

   public boolean isDisposed() {
      boolean var1;
      if (this.first.get() == CANCELLED) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   void setFirst(Future<?> var1) {
      Future var3;
      do {
         var3 = (Future)this.first.get();
         if (var3 == CANCELLED) {
            boolean var2;
            if (this.runner != Thread.currentThread()) {
               var2 = true;
            } else {
               var2 = false;
            }

            var1.cancel(var2);
            return;
         }
      } while(!this.first.compareAndSet(var3, var1));

   }

   void setRest(Future<?> var1) {
      Future var3;
      do {
         var3 = (Future)this.rest.get();
         if (var3 == CANCELLED) {
            boolean var2;
            if (this.runner != Thread.currentThread()) {
               var2 = true;
            } else {
               var2 = false;
            }

            var1.cancel(var2);
            return;
         }
      } while(!this.rest.compareAndSet(var3, var1));

   }
}
