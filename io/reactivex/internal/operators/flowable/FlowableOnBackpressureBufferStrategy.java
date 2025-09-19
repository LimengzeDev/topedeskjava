package io.reactivex.internal.operators.flowable;

import io.reactivex.BackpressureOverflowStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Action;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableOnBackpressureBufferStrategy<T> extends AbstractFlowableWithUpstream<T, T> {
   final long bufferSize;
   final Action onOverflow;
   final BackpressureOverflowStrategy strategy;

   public FlowableOnBackpressureBufferStrategy(Flowable<T> var1, long var2, Action var4, BackpressureOverflowStrategy var5) {
      super(var1);
      this.bufferSize = var2;
      this.onOverflow = var4;
      this.strategy = var5;
   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      this.source.subscribe((FlowableSubscriber)(new OnBackpressureBufferStrategySubscriber(var1, this.onOverflow, this.strategy, this.bufferSize)));
   }

   static final class OnBackpressureBufferStrategySubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
      private static final long serialVersionUID = 3240706908776709697L;
      final long bufferSize;
      volatile boolean cancelled;
      final Deque<T> deque;
      volatile boolean done;
      final Subscriber<? super T> downstream;
      Throwable error;
      final Action onOverflow;
      final AtomicLong requested;
      final BackpressureOverflowStrategy strategy;
      Subscription upstream;

      OnBackpressureBufferStrategySubscriber(Subscriber<? super T> var1, Action var2, BackpressureOverflowStrategy var3, long var4) {
         this.downstream = var1;
         this.onOverflow = var2;
         this.strategy = var3;
         this.bufferSize = var4;
         this.requested = new AtomicLong();
         this.deque = new ArrayDeque();
      }

      public void cancel() {
         this.cancelled = true;
         this.upstream.cancel();
         if (this.getAndIncrement() == 0) {
            this.clear(this.deque);
         }

      }

      void clear(Deque<T> param1) {
         // $FF: Couldn't be decompiled
      }

      void drain() {
         // $FF: Couldn't be decompiled
      }

      public void onComplete() {
         this.done = true;
         this.drain();
      }

      public void onError(Throwable var1) {
         if (this.done) {
            RxJavaPlugins.onError(var1);
         } else {
            this.error = var1;
            this.done = true;
            this.drain();
         }
      }

      public void onNext(T var1) {
         if (!this.done) {
            Deque var9 = this.deque;
            synchronized(var9){}

            boolean var2;
            boolean var3;
            label703: {
               Throwable var10000;
               boolean var10001;
               label704: {
                  long var5;
                  long var7;
                  try {
                     var5 = (long)var9.size();
                     var7 = this.bufferSize;
                  } catch (Throwable var81) {
                     var10000 = var81;
                     var10001 = false;
                     break label704;
                  }

                  label692: {
                     var2 = false;
                     boolean var4 = false;
                     var3 = true;
                     if (var5 == var7) {
                        int var84;
                        try {
                           var84 = null.$SwitchMap$io$reactivex$BackpressureOverflowStrategy[this.strategy.ordinal()];
                        } catch (Throwable var80) {
                           var10000 = var80;
                           var10001 = false;
                           break label704;
                        }

                        if (var84 != 1) {
                           if (var84 != 2) {
                              break label692;
                           }

                           try {
                              var9.poll();
                              var9.offer(var1);
                           } catch (Throwable var79) {
                              var10000 = var79;
                              var10001 = false;
                              break label704;
                           }
                        } else {
                           try {
                              var9.pollLast();
                              var9.offer(var1);
                           } catch (Throwable var78) {
                              var10000 = var78;
                              var10001 = false;
                              break label704;
                           }
                        }

                        var2 = true;
                     } else {
                        try {
                           var9.offer(var1);
                        } catch (Throwable var77) {
                           var10000 = var77;
                           var10001 = false;
                           break label704;
                        }

                        var2 = var4;
                     }

                     var3 = false;
                  }

                  label678:
                  try {
                     break label703;
                  } catch (Throwable var76) {
                     var10000 = var76;
                     var10001 = false;
                     break label678;
                  }
               }

               while(true) {
                  Throwable var82 = var10000;

                  try {
                     throw var82;
                  } catch (Throwable var74) {
                     var10000 = var74;
                     var10001 = false;
                     continue;
                  }
               }
            }

            if (var2) {
               Action var83 = this.onOverflow;
               if (var83 != null) {
                  try {
                     var83.run();
                  } catch (Throwable var75) {
                     Exceptions.throwIfFatal(var75);
                     this.upstream.cancel();
                     this.onError(var75);
                     return;
                  }
               }
            } else if (var3) {
               this.upstream.cancel();
               this.onError(new MissingBackpressureException());
            } else {
               this.drain();
            }

         }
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
