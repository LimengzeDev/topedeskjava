package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableThrottleLatest<T> extends AbstractObservableWithUpstream<T, T> {
   final boolean emitLast;
   final Scheduler scheduler;
   final long timeout;
   final TimeUnit unit;

   public ObservableThrottleLatest(Observable<T> var1, long var2, TimeUnit var4, Scheduler var5, boolean var6) {
      super(var1);
      this.timeout = var2;
      this.unit = var4;
      this.scheduler = var5;
      this.emitLast = var6;
   }

   protected void subscribeActual(Observer<? super T> var1) {
      this.source.subscribe(new ThrottleLatestObserver(var1, this.timeout, this.unit, this.scheduler.createWorker(), this.emitLast));
   }

   static final class ThrottleLatestObserver<T> extends AtomicInteger implements Observer<T>, Disposable, Runnable {
      private static final long serialVersionUID = -8296689127439125014L;
      volatile boolean cancelled;
      volatile boolean done;
      final Observer<? super T> downstream;
      final boolean emitLast;
      Throwable error;
      final AtomicReference<T> latest;
      final long timeout;
      volatile boolean timerFired;
      boolean timerRunning;
      final TimeUnit unit;
      Disposable upstream;
      final Scheduler.Worker worker;

      ThrottleLatestObserver(Observer<? super T> var1, long var2, TimeUnit var4, Scheduler.Worker var5, boolean var6) {
         this.downstream = var1;
         this.timeout = var2;
         this.unit = var4;
         this.worker = var5;
         this.emitLast = var6;
         this.latest = new AtomicReference();
      }

      public void dispose() {
         this.cancelled = true;
         this.upstream.dispose();
         this.worker.dispose();
         if (this.getAndIncrement() == 0) {
            this.latest.lazySet((Object)null);
         }

      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            AtomicReference var5 = this.latest;
            Observer var4 = this.downstream;
            int var1 = 1;

            int var6;
            do {
               while(true) {
                  if (this.cancelled) {
                     var5.lazySet((Object)null);
                     return;
                  }

                  boolean var3 = this.done;
                  if (var3 && this.error != null) {
                     var5.lazySet((Object)null);
                     var4.onError(this.error);
                     this.worker.dispose();
                     return;
                  }

                  boolean var2;
                  if (var5.get() == null) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  if (var3) {
                     Object var7 = var5.getAndSet((Object)null);
                     if (!var2 && this.emitLast) {
                        var4.onNext(var7);
                     }

                     var4.onComplete();
                     this.worker.dispose();
                     return;
                  }

                  if (var2) {
                     if (this.timerFired) {
                        this.timerRunning = false;
                        this.timerFired = false;
                     }
                     break;
                  }

                  if (this.timerRunning && !this.timerFired) {
                     break;
                  }

                  var4.onNext(var5.getAndSet((Object)null));
                  this.timerFired = false;
                  this.timerRunning = true;
                  this.worker.schedule(this, this.timeout, this.unit);
               }

               var6 = this.addAndGet(-var1);
               var1 = var6;
            } while(var6 != 0);

         }
      }

      public boolean isDisposed() {
         return this.cancelled;
      }

      public void onComplete() {
         this.done = true;
         this.drain();
      }

      public void onError(Throwable var1) {
         this.error = var1;
         this.done = true;
         this.drain();
      }

      public void onNext(T var1) {
         this.latest.set(var1);
         this.drain();
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }

      public void run() {
         this.timerFired = true;
         this.drain();
      }
   }
}
