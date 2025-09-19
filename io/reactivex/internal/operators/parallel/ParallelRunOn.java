package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.schedulers.SchedulerMultiWorkerSupport;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ParallelRunOn<T> extends ParallelFlowable<T> {
   final int prefetch;
   final Scheduler scheduler;
   final ParallelFlowable<? extends T> source;

   public ParallelRunOn(ParallelFlowable<? extends T> var1, Scheduler var2, int var3) {
      this.source = var1;
      this.scheduler = var2;
      this.prefetch = var3;
   }

   void createSubscriber(int var1, Subscriber<? super T>[] var2, Subscriber<T>[] var3, Scheduler.Worker var4) {
      Subscriber var5 = var2[var1];
      SpscArrayQueue var6 = new SpscArrayQueue(this.prefetch);
      if (var5 instanceof ConditionalSubscriber) {
         var3[var1] = new RunOnConditionalSubscriber((ConditionalSubscriber)var5, this.prefetch, var6, var4);
      } else {
         var3[var1] = new RunOnSubscriber(var5, this.prefetch, var6, var4);
      }

   }

   public int parallelism() {
      return this.source.parallelism();
   }

   public void subscribe(Subscriber<? super T>[] var1) {
      if (this.validate(var1)) {
         int var3 = var1.length;
         Subscriber[] var4 = new Subscriber[var3];
         Scheduler var5 = this.scheduler;
         if (var5 instanceof SchedulerMultiWorkerSupport) {
            ((SchedulerMultiWorkerSupport)var5).createWorkers(var3, new MultiWorkerCallback(this, var1, var4));
         } else {
            for(int var2 = 0; var2 < var3; ++var2) {
               this.createSubscriber(var2, var1, var4, this.scheduler.createWorker());
            }
         }

         this.source.subscribe(var4);
      }
   }

   abstract static class BaseRunOnSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {
      private static final long serialVersionUID = 9222303586456402150L;
      volatile boolean cancelled;
      int consumed;
      volatile boolean done;
      Throwable error;
      final int limit;
      final int prefetch;
      final SpscArrayQueue<T> queue;
      final AtomicLong requested = new AtomicLong();
      Subscription upstream;
      final Scheduler.Worker worker;

      BaseRunOnSubscriber(int var1, SpscArrayQueue<T> var2, Scheduler.Worker var3) {
         this.prefetch = var1;
         this.queue = var2;
         this.limit = var1 - (var1 >> 2);
         this.worker = var3;
      }

      public final void cancel() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            this.worker.dispose();
            if (this.getAndIncrement() == 0) {
               this.queue.clear();
            }
         }

      }

      public final void onComplete() {
         if (!this.done) {
            this.done = true;
            this.schedule();
         }
      }

      public final void onError(Throwable var1) {
         if (this.done) {
            RxJavaPlugins.onError(var1);
         } else {
            this.error = var1;
            this.done = true;
            this.schedule();
         }
      }

      public final void onNext(T var1) {
         if (!this.done) {
            if (!this.queue.offer(var1)) {
               this.upstream.cancel();
               this.onError(new MissingBackpressureException("Queue is full?!"));
            } else {
               this.schedule();
            }
         }
      }

      public final void request(long var1) {
         if (SubscriptionHelper.validate(var1)) {
            BackpressureHelper.add(this.requested, var1);
            this.schedule();
         }

      }

      final void schedule() {
         if (this.getAndIncrement() == 0) {
            this.worker.schedule(this);
         }

      }
   }

   final class MultiWorkerCallback implements SchedulerMultiWorkerSupport.WorkerCallback {
      final Subscriber<T>[] parents;
      final Subscriber<? super T>[] subscribers;
      final ParallelRunOn this$0;

      MultiWorkerCallback(ParallelRunOn var1, Subscriber[] var2, Subscriber[] var3) {
         this.this$0 = var1;
         this.subscribers = var2;
         this.parents = var3;
      }

      public void onWorker(int var1, Scheduler.Worker var2) {
         this.this$0.createSubscriber(var1, this.subscribers, this.parents, var2);
      }
   }

   static final class RunOnConditionalSubscriber<T> extends BaseRunOnSubscriber<T> {
      private static final long serialVersionUID = 1075119423897941642L;
      final ConditionalSubscriber<? super T> downstream;

      RunOnConditionalSubscriber(ConditionalSubscriber<? super T> var1, int var2, SpscArrayQueue<T> var3, Scheduler.Worker var4) {
         super(var2, var3, var4);
         this.downstream = var1;
      }

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
            var1.request((long)this.prefetch);
         }

      }

      public void run() {
         int var2 = this.consumed;
         SpscArrayQueue var14 = this.queue;
         ConditionalSubscriber var13 = this.downstream;
         int var4 = this.limit;
         int var1 = 1;

         while(true) {
            long var11 = this.requested.get();
            long var7 = 0L;

            int var5;
            Throwable var15;
            int var16;
            while(true) {
               long var18;
               var5 = (var18 = var7 - var11) == 0L ? 0 : (var18 < 0L ? -1 : 1);
               if (var5 == 0) {
                  break;
               }

               if (this.cancelled) {
                  var14.clear();
                  return;
               }

               boolean var6 = this.done;
               if (var6) {
                  var15 = this.error;
                  if (var15 != null) {
                     var14.clear();
                     var13.onError(var15);
                     this.worker.dispose();
                     return;
                  }
               }

               Object var17 = var14.poll();
               boolean var3;
               if (var17 == null) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (var6 && var3) {
                  var13.onComplete();
                  this.worker.dispose();
                  return;
               }

               if (var3) {
                  break;
               }

               long var9 = var7;
               if (var13.tryOnNext(var17)) {
                  var9 = var7 + 1L;
               }

               var16 = var2 + 1;
               var2 = var16;
               var7 = var9;
               if (var16 == var4) {
                  this.upstream.request((long)var16);
                  var2 = 0;
                  var7 = var9;
               }
            }

            if (var5 == 0) {
               if (this.cancelled) {
                  var14.clear();
                  return;
               }

               if (this.done) {
                  var15 = this.error;
                  if (var15 != null) {
                     var14.clear();
                     var13.onError(var15);
                     this.worker.dispose();
                     return;
                  }

                  if (var14.isEmpty()) {
                     var13.onComplete();
                     this.worker.dispose();
                     return;
                  }
               }
            }

            if (var7 != 0L && var11 != Long.MAX_VALUE) {
               this.requested.addAndGet(-var7);
            }

            var16 = this.get();
            if (var16 == var1) {
               this.consumed = var2;
               var16 = this.addAndGet(-var1);
               var1 = var16;
               if (var16 == 0) {
                  return;
               }
            } else {
               var1 = var16;
            }
         }
      }
   }

   static final class RunOnSubscriber<T> extends BaseRunOnSubscriber<T> {
      private static final long serialVersionUID = 1075119423897941642L;
      final Subscriber<? super T> downstream;

      RunOnSubscriber(Subscriber<? super T> var1, int var2, SpscArrayQueue<T> var3, Scheduler.Worker var4) {
         super(var2, var3, var4);
         this.downstream = var1;
      }

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
            var1.request((long)this.prefetch);
         }

      }

      public void run() {
         int var2 = this.consumed;
         SpscArrayQueue var14 = this.queue;
         Subscriber var13 = this.downstream;
         int var4 = this.limit;
         int var1 = 1;

         while(true) {
            long var10 = this.requested.get();
            long var6 = 0L;

            int var5;
            Throwable var15;
            int var16;
            while(true) {
               long var18;
               var5 = (var18 = var6 - var10) == 0L ? 0 : (var18 < 0L ? -1 : 1);
               if (var5 == 0) {
                  break;
               }

               if (this.cancelled) {
                  var14.clear();
                  return;
               }

               boolean var12 = this.done;
               if (var12) {
                  var15 = this.error;
                  if (var15 != null) {
                     var14.clear();
                     var13.onError(var15);
                     this.worker.dispose();
                     return;
                  }
               }

               Object var17 = var14.poll();
               boolean var3;
               if (var17 == null) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (var12 && var3) {
                  var13.onComplete();
                  this.worker.dispose();
                  return;
               }

               if (var3) {
                  break;
               }

               var13.onNext(var17);
               long var8 = var6 + 1L;
               var16 = var2 + 1;
               var2 = var16;
               var6 = var8;
               if (var16 == var4) {
                  this.upstream.request((long)var16);
                  var2 = 0;
                  var6 = var8;
               }
            }

            if (var5 == 0) {
               if (this.cancelled) {
                  var14.clear();
                  return;
               }

               if (this.done) {
                  var15 = this.error;
                  if (var15 != null) {
                     var14.clear();
                     var13.onError(var15);
                     this.worker.dispose();
                     return;
                  }

                  if (var14.isEmpty()) {
                     var13.onComplete();
                     this.worker.dispose();
                     return;
                  }
               }
            }

            if (var6 != 0L && var10 != Long.MAX_VALUE) {
               this.requested.addAndGet(-var6);
            }

            var16 = this.get();
            if (var16 == var1) {
               this.consumed = var2;
               var16 = this.addAndGet(-var1);
               var1 = var16;
               if (var16 == 0) {
                  return;
               }
            } else {
               var1 = var16;
            }
         }
      }
   }
}
