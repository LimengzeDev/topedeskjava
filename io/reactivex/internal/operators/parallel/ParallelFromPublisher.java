package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.parallel.ParallelFlowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ParallelFromPublisher<T> extends ParallelFlowable<T> {
   final int parallelism;
   final int prefetch;
   final Publisher<? extends T> source;

   public ParallelFromPublisher(Publisher<? extends T> var1, int var2, int var3) {
      this.source = var1;
      this.parallelism = var2;
      this.prefetch = var3;
   }

   public int parallelism() {
      return this.parallelism;
   }

   public void subscribe(Subscriber<? super T>[] var1) {
      if (this.validate(var1)) {
         this.source.subscribe(new ParallelDispatcher(var1, this.prefetch));
      }
   }

   static final class ParallelDispatcher<T> extends AtomicInteger implements FlowableSubscriber<T> {
      private static final long serialVersionUID = -4470634016609963609L;
      volatile boolean cancelled;
      volatile boolean done;
      final long[] emissions;
      Throwable error;
      int index;
      final int limit;
      final int prefetch;
      int produced;
      SimpleQueue<T> queue;
      final AtomicLongArray requests;
      int sourceMode;
      final AtomicInteger subscriberCount = new AtomicInteger();
      final Subscriber<? super T>[] subscribers;
      Subscription upstream;

      ParallelDispatcher(Subscriber<? super T>[] var1, int var2) {
         this.subscribers = var1;
         this.prefetch = var2;
         this.limit = var2 - (var2 >> 2);
         int var3 = var1.length;
         var2 = var3 + var3;
         AtomicLongArray var4 = new AtomicLongArray(var2 + 1);
         this.requests = var4;
         var4.lazySet(var2, (long)var3);
         this.emissions = new long[var3];
      }

      void cancel(int var1) {
         if (this.requests.decrementAndGet(var1) == 0L) {
            this.cancelled = true;
            this.upstream.cancel();
            if (this.getAndIncrement() == 0) {
               this.queue.clear();
            }
         }

      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            if (this.sourceMode == 1) {
               this.drainSync();
            } else {
               this.drainAsync();
            }

         }
      }

      void drainAsync() {
         SimpleQueue var21 = this.queue;
         Subscriber[] var18 = this.subscribers;
         AtomicLongArray var20 = this.requests;
         long[] var19 = this.emissions;
         int var11 = var19.length;
         int var3 = this.index;
         int var5 = this.produced;
         int var2 = 1;

         while(true) {
            byte var10 = 0;
            byte var9 = 0;
            byte var8 = 0;
            int var7 = 0;

            int var1;
            int var4;
            int var6;
            do {
               if (this.cancelled) {
                  var21.clear();
                  return;
               }

               boolean var12 = this.done;
               if (var12) {
                  Throwable var22 = this.error;
                  if (var22 != null) {
                     var21.clear();
                     var2 = var18.length;

                     for(var1 = var8; var1 < var2; ++var1) {
                        var18[var1].onError(var22);
                     }

                     return;
                  }
               }

               boolean var13 = var21.isEmpty();
               if (var12 && var13) {
                  var2 = var18.length;

                  for(var1 = var10; var1 < var2; ++var1) {
                     var18[var1].onComplete();
                  }

                  return;
               }

               if (var13) {
                  var1 = var3;
                  var4 = var5;
                  break;
               }

               long var14 = var20.get(var3);
               long var16 = var19[var3];
               if (var14 != var16 && var20.get(var11 + var3) == 0L) {
                  Object var26;
                  try {
                     var26 = var21.poll();
                  } catch (Throwable var24) {
                     Throwable var25 = var24;
                     Exceptions.throwIfFatal(var24);
                     this.upstream.cancel();
                     var2 = var18.length;

                     for(var1 = var9; var1 < var2; ++var1) {
                        var18[var1].onError(var25);
                     }

                     return;
                  }

                  if (var26 == null) {
                     var1 = var3;
                     var4 = var5;
                     break;
                  }

                  var18[var3].onNext(var26);
                  var19[var3] = var16 + 1L;
                  var1 = var5 + 1;
                  var4 = var1;
                  if (var1 == this.limit) {
                     this.upstream.request((long)var1);
                     var4 = 0;
                  }

                  var6 = 0;
               } else {
                  var6 = var7 + 1;
                  var4 = var5;
               }

               ++var3;
               var1 = var3;
               if (var3 == var11) {
                  var1 = 0;
               }

               var3 = var1;
               var5 = var4;
               var7 = var6;
            } while(var6 != var11);

            var3 = this.get();
            if (var3 == var2) {
               this.index = var1;
               this.produced = var4;
               var6 = this.addAndGet(-var2);
               var3 = var1;
               var5 = var4;
               var2 = var6;
               if (var6 == 0) {
                  return;
               }
            } else {
               var2 = var3;
               var3 = var1;
               var5 = var4;
            }
         }
      }

      void drainSync() {
         SimpleQueue var17 = this.queue;
         Subscriber[] var14 = this.subscribers;
         AtomicLongArray var16 = this.requests;
         long[] var15 = this.emissions;
         int var9 = var15.length;
         int var1 = this.index;
         int var2 = 1;

         while(true) {
            byte var7 = 0;
            byte var8 = 0;
            byte var6 = 0;
            int var5 = 0;
            int var4 = var1;

            int var3;
            do {
               if (this.cancelled) {
                  var17.clear();
                  return;
               }

               if (var17.isEmpty()) {
                  var2 = var14.length;

                  for(var1 = var6; var1 < var2; ++var1) {
                     var14[var1].onComplete();
                  }

                  return;
               }

               long var10 = var16.get(var4);
               long var12 = var15[var4];
               if (var10 != var12 && var16.get(var9 + var4) == 0L) {
                  Object var18;
                  try {
                     var18 = var17.poll();
                  } catch (Throwable var20) {
                     Throwable var21 = var20;
                     Exceptions.throwIfFatal(var20);
                     this.upstream.cancel();
                     var2 = var14.length;

                     for(var1 = var8; var1 < var2; ++var1) {
                        var14[var1].onError(var21);
                     }

                     return;
                  }

                  if (var18 == null) {
                     var2 = var14.length;

                     for(var1 = var7; var1 < var2; ++var1) {
                        var14[var1].onComplete();
                     }

                     return;
                  }

                  var14[var4].onNext(var18);
                  var15[var4] = var12 + 1L;
                  var3 = 0;
               } else {
                  var3 = var5 + 1;
               }

               ++var4;
               var1 = var4;
               if (var4 == var9) {
                  var1 = 0;
               }

               var4 = var1;
               var5 = var3;
            } while(var3 != var9);

            var3 = this.get();
            if (var3 == var2) {
               this.index = var1;
               var3 = this.addAndGet(-var2);
               var2 = var3;
               if (var3 == 0) {
                  return;
               }
            } else {
               var2 = var3;
            }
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
         if (this.sourceMode == 0 && !this.queue.offer(var1)) {
            this.upstream.cancel();
            this.onError(new MissingBackpressureException("Queue is full?"));
         } else {
            this.drain();
         }
      }

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            if (var1 instanceof QueueSubscription) {
               QueueSubscription var3 = (QueueSubscription)var1;
               int var2 = var3.requestFusion(7);
               if (var2 == 1) {
                  this.sourceMode = var2;
                  this.queue = var3;
                  this.done = true;
                  this.setupSubscribers();
                  this.drain();
                  return;
               }

               if (var2 == 2) {
                  this.sourceMode = var2;
                  this.queue = var3;
                  this.setupSubscribers();
                  var1.request((long)this.prefetch);
                  return;
               }
            }

            this.queue = new SpscArrayQueue(this.prefetch);
            this.setupSubscribers();
            var1.request((long)this.prefetch);
         }

      }

      void setupSubscribers() {
         Subscriber[] var4 = this.subscribers;
         int var3 = var4.length;

         int var2;
         for(int var1 = 0; var1 < var3; var1 = var2) {
            if (this.cancelled) {
               return;
            }

            AtomicInteger var5 = this.subscriberCount;
            var2 = var1 + 1;
            var5.lazySet(var2);
            var4[var1].onSubscribe(new RailSubscription(this, var1, var3));
         }

      }

      final class RailSubscription implements Subscription {
         final int j;
         final int m;
         final ParallelDispatcher this$0;

         RailSubscription(ParallelDispatcher var1, int var2, int var3) {
            this.this$0 = var1;
            this.j = var2;
            this.m = var3;
         }

         public void cancel() {
            AtomicLongArray var2 = this.this$0.requests;
            int var1 = this.m;
            if (var2.compareAndSet(this.j + var1, 0L, 1L)) {
               ParallelDispatcher var3 = this.this$0;
               var1 = this.m;
               var3.cancel(var1 + var1);
            }

         }

         public void request(long var1) {
            if (SubscriptionHelper.validate(var1)) {
               AtomicLongArray var7 = this.this$0.requests;

               long var3;
               long var5;
               do {
                  var3 = var7.get(this.j);
                  if (var3 == Long.MAX_VALUE) {
                     return;
                  }

                  var5 = BackpressureHelper.addCap(var3, var1);
               } while(!var7.compareAndSet(this.j, var3, var5));

               if (this.this$0.subscriberCount.get() == this.m) {
                  this.this$0.drain();
               }
            }

         }
      }
   }
}
