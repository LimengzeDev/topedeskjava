package io.reactivex.internal.operators.parallel;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ParallelReduceFull<T> extends Flowable<T> {
   final BiFunction<T, T, T> reducer;
   final ParallelFlowable<? extends T> source;

   public ParallelReduceFull(ParallelFlowable<? extends T> var1, BiFunction<T, T, T> var2) {
      this.source = var1;
      this.reducer = var2;
   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      ParallelReduceFullMainSubscriber var2 = new ParallelReduceFullMainSubscriber(var1, this.source.parallelism(), this.reducer);
      var1.onSubscribe(var2);
      this.source.subscribe(var2.subscribers);
   }

   static final class ParallelReduceFullInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T> {
      private static final long serialVersionUID = -7954444275102466525L;
      boolean done;
      final ParallelReduceFullMainSubscriber<T> parent;
      final BiFunction<T, T, T> reducer;
      T value;

      ParallelReduceFullInnerSubscriber(ParallelReduceFullMainSubscriber<T> var1, BiFunction<T, T, T> var2) {
         this.parent = var1;
         this.reducer = var2;
      }

      void cancel() {
         SubscriptionHelper.cancel(this);
      }

      public void onComplete() {
         if (!this.done) {
            this.done = true;
            this.parent.innerComplete(this.value);
         }

      }

      public void onError(Throwable var1) {
         if (this.done) {
            RxJavaPlugins.onError(var1);
         } else {
            this.done = true;
            this.parent.innerError(var1);
         }
      }

      public void onNext(T var1) {
         if (!this.done) {
            Object var2 = this.value;
            if (var2 == null) {
               this.value = var1;
            } else {
               try {
                  var1 = ObjectHelper.requireNonNull(this.reducer.apply(var2, var1), "The reducer returned a null value");
               } catch (Throwable var4) {
                  Exceptions.throwIfFatal(var4);
                  ((Subscription)this.get()).cancel();
                  this.onError(var4);
                  return;
               }

               this.value = var1;
            }
         }

      }

      public void onSubscribe(Subscription var1) {
         SubscriptionHelper.setOnce(this, var1, Long.MAX_VALUE);
      }
   }

   static final class ParallelReduceFullMainSubscriber<T> extends DeferredScalarSubscription<T> {
      private static final long serialVersionUID = -5370107872170712765L;
      final AtomicReference<SlotPair<T>> current = new AtomicReference();
      final AtomicReference<Throwable> error = new AtomicReference();
      final BiFunction<T, T, T> reducer;
      final AtomicInteger remaining = new AtomicInteger();
      final ParallelReduceFullInnerSubscriber<T>[] subscribers;

      ParallelReduceFullMainSubscriber(Subscriber<? super T> var1, int var2, BiFunction<T, T, T> var3) {
         super(var1);
         ParallelReduceFullInnerSubscriber[] var5 = new ParallelReduceFullInnerSubscriber[var2];

         for(int var4 = 0; var4 < var2; ++var4) {
            var5[var4] = new ParallelReduceFullInnerSubscriber(this, var3);
         }

         this.subscribers = var5;
         this.reducer = var3;
         this.remaining.lazySet(var2);
      }

      SlotPair<T> addValue(T var1) {
         while(true) {
            SlotPair var4 = (SlotPair)this.current.get();
            SlotPair var3 = var4;
            if (var4 == null) {
               var4 = new SlotPair();
               var3 = var4;
               if (!this.current.compareAndSet((Object)null, var4)) {
                  continue;
               }
            }

            int var2 = var3.tryAcquireSlot();
            if (var2 >= 0) {
               if (var2 == 0) {
                  var3.first = var1;
               } else {
                  var3.second = var1;
               }

               if (var3.releaseSlot()) {
                  this.current.compareAndSet(var3, (Object)null);
                  return var3;
               }

               return null;
            }

            this.current.compareAndSet(var3, (Object)null);
         }
      }

      public void cancel() {
         ParallelReduceFullInnerSubscriber[] var3 = this.subscribers;
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3[var1].cancel();
         }

      }

      void innerComplete(T var1) {
         SlotPair var4;
         if (var1 != null) {
            while(true) {
               var4 = this.addValue(var1);
               if (var4 == null) {
                  break;
               }

               try {
                  var1 = ObjectHelper.requireNonNull(this.reducer.apply(var4.first, var4.second), "The reducer returned a null value");
               } catch (Throwable var3) {
                  Exceptions.throwIfFatal(var3);
                  this.innerError(var3);
                  return;
               }
            }
         }

         if (this.remaining.decrementAndGet() == 0) {
            var4 = (SlotPair)this.current.get();
            this.current.lazySet((Object)null);
            if (var4 != null) {
               this.complete(var4.first);
            } else {
               this.downstream.onComplete();
            }
         }

      }

      void innerError(Throwable var1) {
         if (this.error.compareAndSet((Object)null, var1)) {
            this.cancel();
            this.downstream.onError(var1);
         } else if (var1 != this.error.get()) {
            RxJavaPlugins.onError(var1);
         }

      }
   }

   static final class SlotPair<T> extends AtomicInteger {
      private static final long serialVersionUID = 473971317683868662L;
      T first;
      final AtomicInteger releaseIndex = new AtomicInteger();
      T second;

      boolean releaseSlot() {
         boolean var1;
         if (this.releaseIndex.incrementAndGet() == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      int tryAcquireSlot() {
         int var1;
         do {
            var1 = this.get();
            if (var1 >= 2) {
               return -1;
            }
         } while(!this.compareAndSet(var1, var1 + 1));

         return var1;
      }
   }
}
