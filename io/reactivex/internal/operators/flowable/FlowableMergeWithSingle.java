package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableMergeWithSingle<T> extends AbstractFlowableWithUpstream<T, T> {
   final SingleSource<? extends T> other;

   public FlowableMergeWithSingle(Flowable<T> var1, SingleSource<? extends T> var2) {
      super(var1);
      this.other = var2;
   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      MergeWithObserver var2 = new MergeWithObserver(var1);
      var1.onSubscribe(var2);
      this.source.subscribe((FlowableSubscriber)var2);
      this.other.subscribe(var2.otherObserver);
   }

   static final class MergeWithObserver<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
      static final int OTHER_STATE_CONSUMED_OR_EMPTY = 2;
      static final int OTHER_STATE_HAS_VALUE = 1;
      private static final long serialVersionUID = -4592979584110982903L;
      volatile boolean cancelled;
      int consumed;
      final Subscriber<? super T> downstream;
      long emitted;
      final AtomicThrowable error;
      final int limit;
      volatile boolean mainDone;
      final AtomicReference<Subscription> mainSubscription;
      final OtherObserver<T> otherObserver;
      volatile int otherState;
      final int prefetch;
      volatile SimplePlainQueue<T> queue;
      final AtomicLong requested;
      T singleItem;

      MergeWithObserver(Subscriber<? super T> var1) {
         this.downstream = var1;
         this.mainSubscription = new AtomicReference();
         this.otherObserver = new OtherObserver(this);
         this.error = new AtomicThrowable();
         this.requested = new AtomicLong();
         int var2 = Flowable.bufferSize();
         this.prefetch = var2;
         this.limit = var2 - (var2 >> 2);
      }

      public void cancel() {
         this.cancelled = true;
         SubscriptionHelper.cancel(this.mainSubscription);
         DisposableHelper.dispose(this.otherObserver);
         if (this.getAndIncrement() == 0) {
            this.queue = null;
            this.singleItem = null;
         }

      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            this.drainLoop();
         }

      }

      void drainLoop() {
         Subscriber var13 = this.downstream;
         long var8 = this.emitted;
         int var1 = this.consumed;
         int var4 = this.limit;
         int var2 = 1;

         while(true) {
            long var10 = this.requested.get();

            while(true) {
               long var16;
               int var6 = (var16 = var8 - var10) == 0L ? 0 : (var16 < 0L ? -1 : 1);
               boolean var3;
               boolean var7;
               SimplePlainQueue var12;
               if (var6 != 0) {
                  if (this.cancelled) {
                     this.singleItem = null;
                     this.queue = null;
                     return;
                  }

                  if (this.error.get() != null) {
                     this.singleItem = null;
                     this.queue = null;
                     var13.onError(this.error.terminate());
                     return;
                  }

                  int var5 = this.otherState;
                  Object var15;
                  if (var5 == 1) {
                     var15 = this.singleItem;
                     this.singleItem = null;
                     this.otherState = 2;
                     var13.onNext(var15);
                     ++var8;
                     continue;
                  }

                  var7 = this.mainDone;
                  var12 = this.queue;
                  if (var12 != null) {
                     var15 = var12.poll();
                  } else {
                     var15 = null;
                  }

                  if (var15 == null) {
                     var3 = true;
                  } else {
                     var3 = false;
                  }

                  if (var7 && var3 && var5 == 2) {
                     this.queue = null;
                     var13.onComplete();
                     return;
                  }

                  if (!var3) {
                     var13.onNext(var15);
                     ++var8;
                     int var14 = var1 + 1;
                     var1 = var14;
                     if (var14 == var4) {
                        ((Subscription)this.mainSubscription.get()).request((long)var4);
                        var1 = 0;
                     }
                     continue;
                  }
               }

               if (var6 == 0) {
                  if (this.cancelled) {
                     this.singleItem = null;
                     this.queue = null;
                     return;
                  }

                  if (this.error.get() != null) {
                     this.singleItem = null;
                     this.queue = null;
                     var13.onError(this.error.terminate());
                     return;
                  }

                  var7 = this.mainDone;
                  var12 = this.queue;
                  if (var12 != null && !var12.isEmpty()) {
                     var3 = false;
                  } else {
                     var3 = true;
                  }

                  if (var7 && var3 && this.otherState == 2) {
                     this.queue = null;
                     var13.onComplete();
                     return;
                  }
               }

               this.emitted = var8;
               this.consumed = var1;
               var2 = this.addAndGet(-var2);
               if (var2 == 0) {
                  return;
               }
               break;
            }
         }
      }

      SimplePlainQueue<T> getOrCreateQueue() {
         SimplePlainQueue var2 = this.queue;
         Object var1 = var2;
         if (var2 == null) {
            var1 = new SpscArrayQueue(Flowable.bufferSize());
            this.queue = (SimplePlainQueue)var1;
         }

         return (SimplePlainQueue)var1;
      }

      public void onComplete() {
         this.mainDone = true;
         this.drain();
      }

      public void onError(Throwable var1) {
         if (this.error.addThrowable(var1)) {
            DisposableHelper.dispose(this.otherObserver);
            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         if (this.compareAndSet(0, 1)) {
            long var3 = this.emitted;
            if (this.requested.get() != var3) {
               SimplePlainQueue var5 = this.queue;
               if (var5 != null && !var5.isEmpty()) {
                  var5.offer(var1);
               } else {
                  this.emitted = var3 + 1L;
                  this.downstream.onNext(var1);
                  int var2 = this.consumed + 1;
                  if (var2 == this.limit) {
                     this.consumed = 0;
                     ((Subscription)this.mainSubscription.get()).request((long)var2);
                  } else {
                     this.consumed = var2;
                  }
               }
            } else {
               this.getOrCreateQueue().offer(var1);
            }

            if (this.decrementAndGet() == 0) {
               return;
            }
         } else {
            this.getOrCreateQueue().offer(var1);
            if (this.getAndIncrement() != 0) {
               return;
            }
         }

         this.drainLoop();
      }

      public void onSubscribe(Subscription var1) {
         SubscriptionHelper.setOnce(this.mainSubscription, var1, (long)this.prefetch);
      }

      void otherError(Throwable var1) {
         if (this.error.addThrowable(var1)) {
            SubscriptionHelper.cancel(this.mainSubscription);
            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      void otherSuccess(T var1) {
         if (this.compareAndSet(0, 1)) {
            long var2 = this.emitted;
            if (this.requested.get() != var2) {
               this.emitted = var2 + 1L;
               this.downstream.onNext(var1);
               this.otherState = 2;
            } else {
               this.singleItem = var1;
               this.otherState = 1;
               if (this.decrementAndGet() == 0) {
                  return;
               }
            }
         } else {
            this.singleItem = var1;
            this.otherState = 1;
            if (this.getAndIncrement() != 0) {
               return;
            }
         }

         this.drainLoop();
      }

      public void request(long var1) {
         BackpressureHelper.add(this.requested, var1);
         this.drain();
      }

      static final class OtherObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T> {
         private static final long serialVersionUID = -2935427570954647017L;
         final MergeWithObserver<T> parent;

         OtherObserver(MergeWithObserver<T> var1) {
            this.parent = var1;
         }

         public void onError(Throwable var1) {
            this.parent.otherError(var1);
         }

         public void onSubscribe(Disposable var1) {
            DisposableHelper.setOnce(this, var1);
         }

         public void onSuccess(T var1) {
            this.parent.otherSuccess(var1);
         }
      }
   }
}
