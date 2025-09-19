package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableThrottleLatest<T> extends AbstractFlowableWithUpstream<T, T> {
   final boolean emitLast;
   final Scheduler scheduler;
   final long timeout;
   final TimeUnit unit;

   public FlowableThrottleLatest(Flowable<T> var1, long var2, TimeUnit var4, Scheduler var5, boolean var6) {
      super(var1);
      this.timeout = var2;
      this.unit = var4;
      this.scheduler = var5;
      this.emitLast = var6;
   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      this.source.subscribe((FlowableSubscriber)(new ThrottleLatestSubscriber(var1, this.timeout, this.unit, this.scheduler.createWorker(), this.emitLast)));
   }

   static final class ThrottleLatestSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {
      private static final long serialVersionUID = -8296689127439125014L;
      volatile boolean cancelled;
      volatile boolean done;
      final Subscriber<? super T> downstream;
      final boolean emitLast;
      long emitted;
      Throwable error;
      final AtomicReference<T> latest;
      final AtomicLong requested;
      final long timeout;
      volatile boolean timerFired;
      boolean timerRunning;
      final TimeUnit unit;
      Subscription upstream;
      final Scheduler.Worker worker;

      ThrottleLatestSubscriber(Subscriber<? super T> var1, long var2, TimeUnit var4, Scheduler.Worker var5, boolean var6) {
         this.downstream = var1;
         this.timeout = var2;
         this.unit = var4;
         this.worker = var5;
         this.emitLast = var6;
         this.latest = new AtomicReference();
         this.requested = new AtomicLong();
      }

      public void cancel() {
         this.cancelled = true;
         this.upstream.cancel();
         this.worker.dispose();
         if (this.getAndIncrement() == 0) {
            this.latest.lazySet((Object)null);
         }

      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            AtomicReference var9 = this.latest;
            AtomicLong var7 = this.requested;
            Subscriber var6 = this.downstream;
            int var1 = 1;

            int var10;
            do {
               while(true) {
                  if (this.cancelled) {
                     var9.lazySet((Object)null);
                     return;
                  }

                  boolean var3 = this.done;
                  if (var3 && this.error != null) {
                     var9.lazySet((Object)null);
                     var6.onError(this.error);
                     this.worker.dispose();
                     return;
                  }

                  boolean var2;
                  if (var9.get() == null) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  long var4;
                  Object var8;
                  if (var3) {
                     if (!var2 && this.emitLast) {
                        var8 = var9.getAndSet((Object)null);
                        var4 = this.emitted;
                        if (var4 != var7.get()) {
                           this.emitted = var4 + 1L;
                           var6.onNext(var8);
                           var6.onComplete();
                        } else {
                           var6.onError(new MissingBackpressureException("Could not emit final value due to lack of requests"));
                        }
                     } else {
                        var9.lazySet((Object)null);
                        var6.onComplete();
                     }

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

                  var8 = var9.getAndSet((Object)null);
                  var4 = this.emitted;
                  if (var4 == var7.get()) {
                     this.upstream.cancel();
                     var6.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
                     this.worker.dispose();
                     return;
                  }

                  var6.onNext(var8);
                  this.emitted = var4 + 1L;
                  this.timerFired = false;
                  this.timerRunning = true;
                  this.worker.schedule(this, this.timeout, this.unit);
               }

               var10 = this.addAndGet(-var1);
               var1 = var10;
            } while(var10 != 0);

         }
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

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
            var1.request(Long.MAX_VALUE);
         }

      }

      public void request(long var1) {
         if (SubscriptionHelper.validate(var1)) {
            BackpressureHelper.add(this.requested, var1);
         }

      }

      public void run() {
         this.timerFired = true;
         this.drain();
      }
   }
}
