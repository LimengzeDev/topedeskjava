package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Action;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableOnBackpressureBuffer<T> extends AbstractFlowableWithUpstream<T, T> {
   final int bufferSize;
   final boolean delayError;
   final Action onOverflow;
   final boolean unbounded;

   public FlowableOnBackpressureBuffer(Flowable<T> var1, int var2, boolean var3, boolean var4, Action var5) {
      super(var1);
      this.bufferSize = var2;
      this.unbounded = var3;
      this.delayError = var4;
      this.onOverflow = var5;
   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      this.source.subscribe((FlowableSubscriber)(new BackpressureBufferSubscriber(var1, this.bufferSize, this.unbounded, this.delayError, this.onOverflow)));
   }

   static final class BackpressureBufferSubscriber<T> extends BasicIntQueueSubscription<T> implements FlowableSubscriber<T> {
      private static final long serialVersionUID = -2514538129242366402L;
      volatile boolean cancelled;
      final boolean delayError;
      volatile boolean done;
      final Subscriber<? super T> downstream;
      Throwable error;
      final Action onOverflow;
      boolean outputFused;
      final SimplePlainQueue<T> queue;
      final AtomicLong requested = new AtomicLong();
      Subscription upstream;

      BackpressureBufferSubscriber(Subscriber<? super T> var1, int var2, boolean var3, boolean var4, Action var5) {
         this.downstream = var1;
         this.onOverflow = var5;
         this.delayError = var4;
         Object var6;
         if (var3) {
            var6 = new SpscLinkedArrayQueue(var2);
         } else {
            var6 = new SpscArrayQueue(var2);
         }

         this.queue = (SimplePlainQueue)var6;
      }

      public void cancel() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            if (this.getAndIncrement() == 0) {
               this.queue.clear();
            }
         }

      }

      boolean checkTerminated(boolean var1, boolean var2, Subscriber<? super T> var3) {
         if (this.cancelled) {
            this.queue.clear();
            return true;
         } else {
            if (var1) {
               Throwable var4;
               if (this.delayError) {
                  if (var2) {
                     var4 = this.error;
                     if (var4 != null) {
                        var3.onError(var4);
                     } else {
                        var3.onComplete();
                     }

                     return true;
                  }
               } else {
                  var4 = this.error;
                  if (var4 != null) {
                     this.queue.clear();
                     var3.onError(var4);
                     return true;
                  }

                  if (var2) {
                     var3.onComplete();
                     return true;
                  }
               }
            }

            return false;
         }
      }

      public void clear() {
         this.queue.clear();
      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            SimplePlainQueue var9 = this.queue;
            Subscriber var11 = this.downstream;
            int var1 = 1;

            int var2;
            do {
               if (this.checkTerminated(this.done, var9.isEmpty(), var11)) {
                  return;
               }

               long var7 = this.requested.get();
               long var5 = 0L;

               while(true) {
                  long var12;
                  var2 = (var12 = var5 - var7) == 0L ? 0 : (var12 < 0L ? -1 : 1);
                  if (var2 == 0) {
                     break;
                  }

                  boolean var4 = this.done;
                  Object var10 = var9.poll();
                  boolean var3;
                  if (var10 == null) {
                     var3 = true;
                  } else {
                     var3 = false;
                  }

                  if (this.checkTerminated(var4, var3, var11)) {
                     return;
                  }

                  if (var3) {
                     break;
                  }

                  var11.onNext(var10);
                  ++var5;
               }

               if (var2 == 0 && this.checkTerminated(this.done, var9.isEmpty(), var11)) {
                  return;
               }

               if (var5 != 0L && var7 != Long.MAX_VALUE) {
                  this.requested.addAndGet(-var5);
               }

               var2 = this.addAndGet(-var1);
               var1 = var2;
            } while(var2 != 0);
         }

      }

      public boolean isEmpty() {
         return this.queue.isEmpty();
      }

      public void onComplete() {
         this.done = true;
         if (this.outputFused) {
            this.downstream.onComplete();
         } else {
            this.drain();
         }

      }

      public void onError(Throwable var1) {
         this.error = var1;
         this.done = true;
         if (this.outputFused) {
            this.downstream.onError(var1);
         } else {
            this.drain();
         }

      }

      public void onNext(T var1) {
         if (!this.queue.offer(var1)) {
            this.upstream.cancel();
            MissingBackpressureException var2 = new MissingBackpressureException("Buffer is full");

            label41:
            try {
               this.onOverflow.run();
            } catch (Throwable var4) {
               Exceptions.throwIfFatal(var4);
               var2.initCause(var4);
               break label41;
            }

            this.onError(var2);
         } else {
            if (this.outputFused) {
               this.downstream.onNext((Object)null);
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

      public T poll() throws Exception {
         return this.queue.poll();
      }

      public void request(long var1) {
         if (!this.outputFused && SubscriptionHelper.validate(var1)) {
            BackpressureHelper.add(this.requested, var1);
            this.drain();
         }

      }

      public int requestFusion(int var1) {
         if ((var1 & 2) != 0) {
            this.outputFused = true;
            return 2;
         } else {
            return 0;
         }
      }
   }
}
