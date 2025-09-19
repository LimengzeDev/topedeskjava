package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ObservableTakeLastTimed<T> extends AbstractObservableWithUpstream<T, T> {
   final int bufferSize;
   final long count;
   final boolean delayError;
   final Scheduler scheduler;
   final long time;
   final TimeUnit unit;

   public ObservableTakeLastTimed(ObservableSource<T> var1, long var2, long var4, TimeUnit var6, Scheduler var7, int var8, boolean var9) {
      super(var1);
      this.count = var2;
      this.time = var4;
      this.unit = var6;
      this.scheduler = var7;
      this.bufferSize = var8;
      this.delayError = var9;
   }

   public void subscribeActual(Observer<? super T> var1) {
      this.source.subscribe(new TakeLastTimedObserver(var1, this.count, this.time, this.unit, this.scheduler, this.bufferSize, this.delayError));
   }

   static final class TakeLastTimedObserver<T> extends AtomicBoolean implements Observer<T>, Disposable {
      private static final long serialVersionUID = -5677354903406201275L;
      volatile boolean cancelled;
      final long count;
      final boolean delayError;
      final Observer<? super T> downstream;
      Throwable error;
      final SpscLinkedArrayQueue<Object> queue;
      final Scheduler scheduler;
      final long time;
      final TimeUnit unit;
      Disposable upstream;

      TakeLastTimedObserver(Observer<? super T> var1, long var2, long var4, TimeUnit var6, Scheduler var7, int var8, boolean var9) {
         this.downstream = var1;
         this.count = var2;
         this.time = var4;
         this.unit = var6;
         this.scheduler = var7;
         this.queue = new SpscLinkedArrayQueue(var8);
         this.delayError = var9;
      }

      public void dispose() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.dispose();
            if (this.compareAndSet(false, true)) {
               this.queue.clear();
            }
         }

      }

      void drain() {
         if (this.compareAndSet(false, true)) {
            Observer var3 = this.downstream;
            SpscLinkedArrayQueue var4 = this.queue;
            boolean var2 = this.delayError;

            while(!this.cancelled) {
               if (!var2) {
                  Throwable var5 = this.error;
                  if (var5 != null) {
                     var4.clear();
                     var3.onError(var5);
                     return;
                  }
               }

               Object var8 = var4.poll();
               boolean var1;
               if (var8 == null) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               if (var1) {
                  Throwable var7 = this.error;
                  if (var7 != null) {
                     var3.onError(var7);
                  } else {
                     var3.onComplete();
                  }

                  return;
               }

               Object var6 = var4.poll();
               if ((Long)var8 >= this.scheduler.now(this.unit) - this.time) {
                  var3.onNext(var6);
               }
            }

            var4.clear();
         }
      }

      public boolean isDisposed() {
         return this.cancelled;
      }

      public void onComplete() {
         this.drain();
      }

      public void onError(Throwable var1) {
         this.error = var1;
         this.drain();
      }

      public void onNext(T var1) {
         SpscLinkedArrayQueue var9 = this.queue;
         long var7 = this.scheduler.now(this.unit);
         long var3 = this.time;
         long var5 = this.count;
         boolean var2;
         if (var5 == Long.MAX_VALUE) {
            var2 = true;
         } else {
            var2 = false;
         }

         var9.offer(var7, var1);

         while(!var9.isEmpty() && ((Long)var9.peek() <= var7 - var3 || !var2 && (long)(var9.size() >> 1) > var5)) {
            var9.poll();
            var9.poll();
         }

      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }
   }
}
