package io.reactivex.internal.schedulers;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.schedulers.SchedulerRunnableIntrospection;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

abstract class AbstractDirectTask extends AtomicReference<Future<?>> implements Disposable, SchedulerRunnableIntrospection {
   protected static final FutureTask<Void> DISPOSED;
   protected static final FutureTask<Void> FINISHED;
   private static final long serialVersionUID = 1811839108042568751L;
   protected final Runnable runnable;
   protected Thread runner;

   static {
      FINISHED = new FutureTask(Functions.EMPTY_RUNNABLE, (Object)null);
      DISPOSED = new FutureTask(Functions.EMPTY_RUNNABLE, (Object)null);
   }

   AbstractDirectTask(Runnable var1) {
      this.runnable = var1;
   }

   public final void dispose() {
      Future var3 = (Future)this.get();
      if (var3 != FINISHED) {
         FutureTask var2 = DISPOSED;
         if (var3 != var2 && this.compareAndSet(var3, var2) && var3 != null) {
            boolean var1;
            if (this.runner != Thread.currentThread()) {
               var1 = true;
            } else {
               var1 = false;
            }

            var3.cancel(var1);
         }
      }

   }

   public Runnable getWrappedRunnable() {
      return this.runnable;
   }

   public final boolean isDisposed() {
      Future var2 = (Future)this.get();
      boolean var1;
      if (var2 != FINISHED && var2 != DISPOSED) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public final void setFuture(Future<?> var1) {
      while(true) {
         Future var3 = (Future)this.get();
         if (var3 != FINISHED) {
            if (var3 == DISPOSED) {
               boolean var2;
               if (this.runner != Thread.currentThread()) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               var1.cancel(var2);
            } else if (!this.compareAndSet(var3, var1)) {
               continue;
            }
         }

         return;
      }
   }
}
