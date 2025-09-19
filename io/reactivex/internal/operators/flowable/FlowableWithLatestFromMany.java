package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableWithLatestFromMany<T, R> extends AbstractFlowableWithUpstream<T, R> {
   final Function<? super Object[], R> combiner;
   final Publisher<?>[] otherArray;
   final Iterable<? extends Publisher<?>> otherIterable;

   public FlowableWithLatestFromMany(Flowable<T> var1, Iterable<? extends Publisher<?>> var2, Function<? super Object[], R> var3) {
      super(var1);
      this.otherArray = null;
      this.otherIterable = var2;
      this.combiner = var3;
   }

   public FlowableWithLatestFromMany(Flowable<T> var1, Publisher<?>[] var2, Function<? super Object[], R> var3) {
      super(var1);
      this.otherArray = var2;
      this.otherIterable = null;
      this.combiner = var3;
   }

   protected void subscribeActual(Subscriber<? super R> var1) {
      Publisher[] var5 = this.otherArray;
      int var3;
      if (var5 == null) {
         label210: {
            Publisher[] var4 = new Publisher[8];

            Throwable var10000;
            label211: {
               Iterator var6;
               boolean var10001;
               try {
                  var6 = this.otherIterable.iterator();
               } catch (Throwable var19) {
                  var10000 = var19;
                  var10001 = false;
                  break label211;
               }

               int var2 = 0;

               while(true) {
                  var5 = var4;
                  var3 = var2;

                  Publisher var7;
                  try {
                     if (!var6.hasNext()) {
                        break label210;
                     }

                     var7 = (Publisher)var6.next();
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break;
                  }

                  var5 = var4;

                  try {
                     if (var2 == var4.length) {
                        var5 = (Publisher[])Arrays.copyOf(var4, (var2 >> 1) + var2);
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break;
                  }

                  var5[var2] = var7;
                  ++var2;
                  var4 = var5;
               }
            }

            Throwable var20 = var10000;
            Exceptions.throwIfFatal(var20);
            EmptySubscription.error(var20, var1);
            return;
         }
      } else {
         var3 = var5.length;
      }

      if (var3 == 0) {
         (new FlowableMap(this.source, new SingletonArrayFunc(this))).subscribeActual(var1);
      } else {
         WithLatestFromSubscriber var21 = new WithLatestFromSubscriber(var1, this.combiner, var3);
         var1.onSubscribe(var21);
         var21.subscribe(var5, var3);
         this.source.subscribe((FlowableSubscriber)var21);
      }
   }

   final class SingletonArrayFunc implements Function<T, R> {
      final FlowableWithLatestFromMany this$0;

      SingletonArrayFunc(FlowableWithLatestFromMany var1) {
         this.this$0 = var1;
      }

      public R apply(T var1) throws Exception {
         return ObjectHelper.requireNonNull(this.this$0.combiner.apply(new Object[]{var1}), "The combiner returned a null value");
      }
   }

   static final class WithLatestFromSubscriber<T, R> extends AtomicInteger implements ConditionalSubscriber<T>, Subscription {
      private static final long serialVersionUID = 1577321883966341961L;
      final Function<? super Object[], R> combiner;
      volatile boolean done;
      final Subscriber<? super R> downstream;
      final AtomicThrowable error;
      final AtomicLong requested;
      final WithLatestInnerSubscriber[] subscribers;
      final AtomicReference<Subscription> upstream;
      final AtomicReferenceArray<Object> values;

      WithLatestFromSubscriber(Subscriber<? super R> var1, Function<? super Object[], R> var2, int var3) {
         this.downstream = var1;
         this.combiner = var2;
         WithLatestInnerSubscriber[] var5 = new WithLatestInnerSubscriber[var3];

         for(int var4 = 0; var4 < var3; ++var4) {
            var5[var4] = new WithLatestInnerSubscriber(this, var4);
         }

         this.subscribers = var5;
         this.values = new AtomicReferenceArray(var3);
         this.upstream = new AtomicReference();
         this.requested = new AtomicLong();
         this.error = new AtomicThrowable();
      }

      public void cancel() {
         SubscriptionHelper.cancel(this.upstream);
         WithLatestInnerSubscriber[] var3 = this.subscribers;
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3[var1].dispose();
         }

      }

      void cancelAllBut(int var1) {
         WithLatestInnerSubscriber[] var3 = this.subscribers;

         for(int var2 = 0; var2 < var3.length; ++var2) {
            if (var2 != var1) {
               var3[var2].dispose();
            }
         }

      }

      void innerComplete(int var1, boolean var2) {
         if (!var2) {
            this.done = true;
            SubscriptionHelper.cancel(this.upstream);
            this.cancelAllBut(var1);
            HalfSerializer.onComplete((Subscriber)this.downstream, this, this.error);
         }

      }

      void innerError(int var1, Throwable var2) {
         this.done = true;
         SubscriptionHelper.cancel(this.upstream);
         this.cancelAllBut(var1);
         HalfSerializer.onError((Subscriber)this.downstream, var2, this, this.error);
      }

      void innerNext(int var1, Object var2) {
         this.values.set(var1, var2);
      }

      public void onComplete() {
         if (!this.done) {
            this.done = true;
            this.cancelAllBut(-1);
            HalfSerializer.onComplete((Subscriber)this.downstream, this, this.error);
         }

      }

      public void onError(Throwable var1) {
         if (this.done) {
            RxJavaPlugins.onError(var1);
         } else {
            this.done = true;
            this.cancelAllBut(-1);
            HalfSerializer.onError((Subscriber)this.downstream, var1, this, this.error);
         }
      }

      public void onNext(T var1) {
         if (!this.tryOnNext(var1) && !this.done) {
            ((Subscription)this.upstream.get()).request(1L);
         }

      }

      public void onSubscribe(Subscription var1) {
         SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, var1);
      }

      public void request(long var1) {
         SubscriptionHelper.deferredRequest(this.upstream, this.requested, var1);
      }

      void subscribe(Publisher<?>[] var1, int var2) {
         WithLatestInnerSubscriber[] var4 = this.subscribers;
         AtomicReference var5 = this.upstream;

         for(int var3 = 0; var3 < var2; ++var3) {
            if (var5.get() == SubscriptionHelper.CANCELLED) {
               return;
            }

            var1[var3].subscribe(var4[var3]);
         }

      }

      public boolean tryOnNext(T var1) {
         if (this.done) {
            return false;
         } else {
            AtomicReferenceArray var4 = this.values;
            int var3 = var4.length();
            Object[] var5 = new Object[var3 + 1];
            var5[0] = var1;

            for(int var2 = 0; var2 < var3; var5[var2] = var1) {
               var1 = var4.get(var2);
               if (var1 == null) {
                  return false;
               }

               ++var2;
            }

            try {
               var1 = ObjectHelper.requireNonNull(this.combiner.apply(var5), "The combiner returned a null value");
            } catch (Throwable var7) {
               Exceptions.throwIfFatal(var7);
               this.cancel();
               this.onError(var7);
               return false;
            }

            HalfSerializer.onNext((Subscriber)this.downstream, var1, this, this.error);
            return true;
         }
      }
   }

   static final class WithLatestInnerSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {
      private static final long serialVersionUID = 3256684027868224024L;
      boolean hasValue;
      final int index;
      final WithLatestFromSubscriber<?, ?> parent;

      WithLatestInnerSubscriber(WithLatestFromSubscriber<?, ?> var1, int var2) {
         this.parent = var1;
         this.index = var2;
      }

      void dispose() {
         SubscriptionHelper.cancel(this);
      }

      public void onComplete() {
         this.parent.innerComplete(this.index, this.hasValue);
      }

      public void onError(Throwable var1) {
         this.parent.innerError(this.index, var1);
      }

      public void onNext(Object var1) {
         if (!this.hasValue) {
            this.hasValue = true;
         }

         this.parent.innerNext(this.index, var1);
      }

      public void onSubscribe(Subscription var1) {
         SubscriptionHelper.setOnce(this, var1, Long.MAX_VALUE);
      }
   }
}
