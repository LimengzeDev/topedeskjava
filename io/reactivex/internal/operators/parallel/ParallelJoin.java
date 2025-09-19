package io.reactivex.internal.operators.parallel;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ParallelJoin<T> extends Flowable<T> {
   final boolean delayErrors;
   final int prefetch;
   final ParallelFlowable<? extends T> source;

   public ParallelJoin(ParallelFlowable<? extends T> var1, int var2, boolean var3) {
      this.source = var1;
      this.prefetch = var2;
      this.delayErrors = var3;
   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      Object var2;
      if (this.delayErrors) {
         var2 = new JoinSubscriptionDelayError(var1, this.source.parallelism(), this.prefetch);
      } else {
         var2 = new JoinSubscription(var1, this.source.parallelism(), this.prefetch);
      }

      var1.onSubscribe((Subscription)var2);
      this.source.subscribe(((JoinSubscriptionBase)var2).subscribers);
   }

   static final class JoinInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T> {
      private static final long serialVersionUID = 8410034718427740355L;
      final int limit;
      final JoinSubscriptionBase<T> parent;
      final int prefetch;
      long produced;
      volatile SimplePlainQueue<T> queue;

      JoinInnerSubscriber(JoinSubscriptionBase<T> var1, int var2) {
         this.parent = var1;
         this.prefetch = var2;
         this.limit = var2 - (var2 >> 2);
      }

      public boolean cancel() {
         return SubscriptionHelper.cancel(this);
      }

      SimplePlainQueue<T> getQueue() {
         SimplePlainQueue var2 = this.queue;
         Object var1 = var2;
         if (var2 == null) {
            var1 = new SpscArrayQueue(this.prefetch);
            this.queue = (SimplePlainQueue)var1;
         }

         return (SimplePlainQueue)var1;
      }

      public void onComplete() {
         this.parent.onComplete();
      }

      public void onError(Throwable var1) {
         this.parent.onError(var1);
      }

      public void onNext(T var1) {
         this.parent.onNext(this, var1);
      }

      public void onSubscribe(Subscription var1) {
         SubscriptionHelper.setOnce(this, var1, (long)this.prefetch);
      }

      public void request(long var1) {
         var1 += this.produced;
         if (var1 >= (long)this.limit) {
            this.produced = 0L;
            ((Subscription)this.get()).request(var1);
         } else {
            this.produced = var1;
         }

      }

      public void requestOne() {
         long var1 = this.produced + 1L;
         if (var1 == (long)this.limit) {
            this.produced = 0L;
            ((Subscription)this.get()).request(var1);
         } else {
            this.produced = var1;
         }

      }
   }

   static final class JoinSubscription<T> extends JoinSubscriptionBase<T> {
      private static final long serialVersionUID = 6312374661811000451L;

      JoinSubscription(Subscriber<? super T> var1, int var2, int var3) {
         super(var1, var2, var3);
      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            this.drainLoop();
         }
      }

      void drainLoop() {
         JoinInnerSubscriber[] var14 = this.subscribers;
         int var6 = var14.length;
         Subscriber var13 = this.downstream;
         int var2 = 1;

         while(true) {
            long var11 = this.requested.get();
            long var7 = 0L;

            boolean var1;
            int var3;
            boolean var4;
            long var9;
            Throwable var15;
            label89:
            do {
               var9 = var7;
               if (var7 == var11) {
                  break;
               }

               if (this.cancelled) {
                  this.cleanup();
                  return;
               }

               var15 = (Throwable)this.errors.get();
               if (var15 != null) {
                  this.cleanup();
                  var13.onError(var15);
                  return;
               }

               if (this.done.get() == 0) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               var3 = 0;
               var4 = true;

               boolean var5;
               for(var9 = var7; var3 < var14.length; var4 = var5) {
                  JoinInnerSubscriber var19 = var14[var3];
                  SimplePlainQueue var16 = var19.queue;
                  var7 = var9;
                  var5 = var4;
                  if (var16 != null) {
                     Object var21 = var16.poll();
                     var7 = var9;
                     var5 = var4;
                     if (var21 != null) {
                        var13.onNext(var21);
                        var19.requestOne();
                        var7 = var9 + 1L;
                        if (var7 == var11) {
                           var9 = var7;
                           break label89;
                        }

                        var5 = false;
                     }
                  }

                  ++var3;
                  var9 = var7;
               }

               if (var1 && var4) {
                  var13.onComplete();
                  return;
               }

               var7 = var9;
            } while(!var4);

            if (var9 == var11) {
               if (this.cancelled) {
                  this.cleanup();
                  return;
               }

               var15 = (Throwable)this.errors.get();
               if (var15 != null) {
                  this.cleanup();
                  var13.onError(var15);
                  return;
               }

               if (this.done.get() == 0) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               var3 = 0;

               boolean var18;
               while(true) {
                  if (var3 >= var6) {
                     var18 = true;
                     break;
                  }

                  SimplePlainQueue var20 = var14[var3].queue;
                  if (var20 != null && !var20.isEmpty()) {
                     var18 = false;
                     break;
                  }

                  ++var3;
               }

               if (var1 && var18) {
                  var13.onComplete();
                  return;
               }
            }

            if (var9 != 0L && var11 != Long.MAX_VALUE) {
               this.requested.addAndGet(-var9);
            }

            var3 = this.get();
            int var17 = var3;
            if (var3 == var2) {
               var2 = this.addAndGet(-var2);
               var17 = var2;
               if (var2 == 0) {
                  return;
               }
            }

            var2 = var17;
         }
      }

      public void onComplete() {
         this.done.decrementAndGet();
         this.drain();
      }

      public void onError(Throwable var1) {
         if (this.errors.compareAndSet((Object)null, var1)) {
            this.cancelAll();
            this.drain();
         } else if (var1 != this.errors.get()) {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(JoinInnerSubscriber<T> var1, T var2) {
         if (this.get() == 0 && this.compareAndSet(0, 1)) {
            if (this.requested.get() != 0L) {
               this.downstream.onNext(var2);
               if (this.requested.get() != Long.MAX_VALUE) {
                  this.requested.decrementAndGet();
               }

               var1.request(1L);
            } else if (!var1.getQueue().offer(var2)) {
               this.cancelAll();
               MissingBackpressureException var3 = new MissingBackpressureException("Queue full?!");
               if (this.errors.compareAndSet((Object)null, var3)) {
                  this.downstream.onError(var3);
               } else {
                  RxJavaPlugins.onError(var3);
               }

               return;
            }

            if (this.decrementAndGet() == 0) {
               return;
            }
         } else {
            if (!var1.getQueue().offer(var2)) {
               this.cancelAll();
               this.onError(new MissingBackpressureException("Queue full?!"));
               return;
            }

            if (this.getAndIncrement() != 0) {
               return;
            }
         }

         this.drainLoop();
      }
   }

   abstract static class JoinSubscriptionBase<T> extends AtomicInteger implements Subscription {
      private static final long serialVersionUID = 3100232009247827843L;
      volatile boolean cancelled;
      final AtomicInteger done = new AtomicInteger();
      final Subscriber<? super T> downstream;
      final AtomicThrowable errors = new AtomicThrowable();
      final AtomicLong requested = new AtomicLong();
      final JoinInnerSubscriber<T>[] subscribers;

      JoinSubscriptionBase(Subscriber<? super T> var1, int var2, int var3) {
         this.downstream = var1;
         JoinInnerSubscriber[] var5 = new JoinInnerSubscriber[var2];

         for(int var4 = 0; var4 < var2; ++var4) {
            var5[var4] = new JoinInnerSubscriber(this, var3);
         }

         this.subscribers = var5;
         this.done.lazySet(var2);
      }

      public void cancel() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.cancelAll();
            if (this.getAndIncrement() == 0) {
               this.cleanup();
            }
         }

      }

      void cancelAll() {
         JoinInnerSubscriber[] var3 = this.subscribers;
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3[var1].cancel();
         }

      }

      void cleanup() {
         JoinInnerSubscriber[] var3 = this.subscribers;
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3[var1].queue = null;
         }

      }

      abstract void drain();

      abstract void onComplete();

      abstract void onError(Throwable var1);

      abstract void onNext(JoinInnerSubscriber<T> var1, T var2);

      public void request(long var1) {
         if (SubscriptionHelper.validate(var1)) {
            BackpressureHelper.add(this.requested, var1);
            this.drain();
         }

      }
   }

   static final class JoinSubscriptionDelayError<T> extends JoinSubscriptionBase<T> {
      private static final long serialVersionUID = -5737965195918321883L;

      JoinSubscriptionDelayError(Subscriber<? super T> var1, int var2, int var3) {
         super(var1, var2, var3);
      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            this.drainLoop();
         }
      }

      void drainLoop() {
         JoinInnerSubscriber[] var13 = this.subscribers;
         int var6 = var13.length;
         Subscriber var14 = this.downstream;
         int var2 = 1;

         while(true) {
            long var11 = this.requested.get();
            long var9 = 0L;

            boolean var1;
            boolean var3;
            long var7;
            label91:
            do {
               var7 = var9;
               if (var9 == var11) {
                  break;
               }

               if (this.cancelled) {
                  this.cleanup();
                  return;
               }

               if (this.done.get() == 0) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               int var4 = 0;
               var3 = true;

               boolean var5;
               for(var7 = var9; var4 < var6; var3 = var5) {
                  JoinInnerSubscriber var15 = var13[var4];
                  SimplePlainQueue var16 = var15.queue;
                  var9 = var7;
                  var5 = var3;
                  if (var16 != null) {
                     Object var20 = var16.poll();
                     var9 = var7;
                     var5 = var3;
                     if (var20 != null) {
                        var14.onNext(var20);
                        var15.requestOne();
                        ++var7;
                        if (var7 == var11) {
                           break label91;
                        }

                        var5 = false;
                        var9 = var7;
                     }
                  }

                  ++var4;
                  var7 = var9;
               }

               if (var1 && var3) {
                  if ((Throwable)this.errors.get() != null) {
                     var14.onError(this.errors.terminate());
                  } else {
                     var14.onComplete();
                  }

                  return;
               }

               var9 = var7;
            } while(!var3);

            int var18;
            if (var7 == var11) {
               if (this.cancelled) {
                  this.cleanup();
                  return;
               }

               if (this.done.get() == 0) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               var18 = 0;

               while(true) {
                  if (var18 >= var6) {
                     var3 = true;
                     break;
                  }

                  SimplePlainQueue var19 = var13[var18].queue;
                  if (var19 != null && !var19.isEmpty()) {
                     var3 = false;
                     break;
                  }

                  ++var18;
               }

               if (var1 && var3) {
                  if ((Throwable)this.errors.get() != null) {
                     var14.onError(this.errors.terminate());
                  } else {
                     var14.onComplete();
                  }

                  return;
               }
            }

            if (var7 != 0L && var11 != Long.MAX_VALUE) {
               this.requested.addAndGet(-var7);
            }

            var18 = this.get();
            int var17 = var18;
            if (var18 == var2) {
               var2 = this.addAndGet(-var2);
               var17 = var2;
               if (var2 == 0) {
                  return;
               }
            }

            var2 = var17;
         }
      }

      void onComplete() {
         this.done.decrementAndGet();
         this.drain();
      }

      void onError(Throwable var1) {
         this.errors.addThrowable(var1);
         this.done.decrementAndGet();
         this.drain();
      }

      void onNext(JoinInnerSubscriber<T> var1, T var2) {
         if (this.get() == 0 && this.compareAndSet(0, 1)) {
            if (this.requested.get() != 0L) {
               this.downstream.onNext(var2);
               if (this.requested.get() != Long.MAX_VALUE) {
                  this.requested.decrementAndGet();
               }

               var1.request(1L);
            } else if (!var1.getQueue().offer(var2)) {
               var1.cancel();
               this.errors.addThrowable(new MissingBackpressureException("Queue full?!"));
               this.done.decrementAndGet();
               this.drainLoop();
               return;
            }

            if (this.decrementAndGet() == 0) {
               return;
            }
         } else {
            if (!var1.getQueue().offer(var2) && var1.cancel()) {
               this.errors.addThrowable(new MissingBackpressureException("Queue full?!"));
               this.done.decrementAndGet();
            }

            if (this.getAndIncrement() != 0) {
               return;
            }
         }

         this.drainLoop();
      }
   }
}
