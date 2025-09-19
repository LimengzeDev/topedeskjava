package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableOnBackpressureLatest<T> extends AbstractFlowableWithUpstream<T, T> {
   public FlowableOnBackpressureLatest(Flowable<T> var1) {
      super(var1);
   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      this.source.subscribe((FlowableSubscriber)(new BackpressureLatestSubscriber(var1)));
   }

   static final class BackpressureLatestSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
      private static final long serialVersionUID = 163080509307634843L;
      volatile boolean cancelled;
      final AtomicReference<T> current = new AtomicReference();
      volatile boolean done;
      final Subscriber<? super T> downstream;
      Throwable error;
      final AtomicLong requested = new AtomicLong();
      Subscription upstream;

      BackpressureLatestSubscriber(Subscriber<? super T> var1) {
         this.downstream = var1;
      }

      public void cancel() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            if (this.getAndIncrement() == 0) {
               this.current.lazySet((Object)null);
            }
         }

      }

      boolean checkTerminated(boolean var1, boolean var2, Subscriber<?> var3, AtomicReference<T> var4) {
         if (this.cancelled) {
            var4.lazySet((Object)null);
            return true;
         } else {
            if (var1) {
               Throwable var5 = this.error;
               if (var5 != null) {
                  var4.lazySet((Object)null);
                  var3.onError(var5);
                  return true;
               }

               if (var2) {
                  var3.onComplete();
                  return true;
               }
            }

            return false;
         }
      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            Subscriber var11 = this.downstream;
            AtomicLong var12 = this.requested;
            AtomicReference var10 = this.current;
            int var1 = 1;

            int var2;
            do {
               long var6 = 0L;

               boolean var3;
               boolean var4;
               boolean var5;
               while(true) {
                  long var8 = var12.get();
                  var4 = false;
                  if (var6 == var8) {
                     break;
                  }

                  var5 = this.done;
                  Object var13 = var10.getAndSet((Object)null);
                  if (var13 == null) {
                     var3 = true;
                  } else {
                     var3 = false;
                  }

                  if (this.checkTerminated(var5, var3, var11, var10)) {
                     return;
                  }

                  if (var3) {
                     break;
                  }

                  var11.onNext(var13);
                  ++var6;
               }

               if (var6 == var12.get()) {
                  var5 = this.done;
                  var3 = var4;
                  if (var10.get() == null) {
                     var3 = true;
                  }

                  if (this.checkTerminated(var5, var3, var11, var10)) {
                     return;
                  }
               }

               if (var6 != 0L) {
                  BackpressureHelper.produced(var12, var6);
               }

               var2 = this.addAndGet(-var1);
               var1 = var2;
            } while(var2 != 0);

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
         this.current.lazySet(var1);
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
            this.drain();
         }

      }
   }
}
