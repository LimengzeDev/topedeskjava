package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableBufferTimed<T, U extends Collection<? super T>> extends AbstractFlowableWithUpstream<T, U> {
   final Callable<U> bufferSupplier;
   final int maxSize;
   final boolean restartTimerOnMaxSize;
   final Scheduler scheduler;
   final long timeskip;
   final long timespan;
   final TimeUnit unit;

   public FlowableBufferTimed(Flowable<T> var1, long var2, long var4, TimeUnit var6, Scheduler var7, Callable<U> var8, int var9, boolean var10) {
      super(var1);
      this.timespan = var2;
      this.timeskip = var4;
      this.unit = var6;
      this.scheduler = var7;
      this.bufferSupplier = var8;
      this.maxSize = var9;
      this.restartTimerOnMaxSize = var10;
   }

   protected void subscribeActual(Subscriber<? super U> var1) {
      if (this.timespan == this.timeskip && this.maxSize == Integer.MAX_VALUE) {
         this.source.subscribe((FlowableSubscriber)(new BufferExactUnboundedSubscriber(new SerializedSubscriber(var1), this.bufferSupplier, this.timespan, this.unit, this.scheduler)));
      } else {
         Scheduler.Worker var2 = this.scheduler.createWorker();
         if (this.timespan == this.timeskip) {
            this.source.subscribe((FlowableSubscriber)(new BufferExactBoundedSubscriber(new SerializedSubscriber(var1), this.bufferSupplier, this.timespan, this.unit, this.maxSize, this.restartTimerOnMaxSize, var2)));
         } else {
            this.source.subscribe((FlowableSubscriber)(new BufferSkipBoundedSubscriber(new SerializedSubscriber(var1), this.bufferSupplier, this.timespan, this.timeskip, this.unit, var2)));
         }
      }
   }

   static final class BufferExactBoundedSubscriber<T, U extends Collection<? super T>> extends QueueDrainSubscriber<T, U, U> implements Subscription, Runnable, Disposable {
      U buffer;
      final Callable<U> bufferSupplier;
      long consumerIndex;
      final int maxSize;
      long producerIndex;
      final boolean restartTimerOnMaxSize;
      Disposable timer;
      final long timespan;
      final TimeUnit unit;
      Subscription upstream;
      final Scheduler.Worker w;

      BufferExactBoundedSubscriber(Subscriber<? super U> var1, Callable<U> var2, long var3, TimeUnit var5, int var6, boolean var7, Scheduler.Worker var8) {
         super(var1, new MpscLinkedQueue());
         this.bufferSupplier = var2;
         this.timespan = var3;
         this.unit = var5;
         this.maxSize = var6;
         this.restartTimerOnMaxSize = var7;
         this.w = var8;
      }

      public boolean accept(Subscriber<? super U> var1, U var2) {
         var1.onNext(var2);
         return true;
      }

      public void cancel() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.dispose();
         }

      }

      public void dispose() {
         // $FF: Couldn't be decompiled
      }

      public boolean isDisposed() {
         return this.w.isDisposed();
      }

      public void onComplete() {
         // $FF: Couldn't be decompiled
      }

      public void onError(Throwable param1) {
         // $FF: Couldn't be decompiled
      }

      public void onNext(T param1) {
         // $FF: Couldn't be decompiled
      }

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.validate(this.upstream, var1)) {
            this.upstream = var1;

            Collection var4;
            try {
               var4 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The supplied buffer is null");
            } catch (Throwable var6) {
               Exceptions.throwIfFatal(var6);
               this.w.dispose();
               var1.cancel();
               EmptySubscription.error(var6, this.downstream);
               return;
            }

            this.buffer = var4;
            this.downstream.onSubscribe(this);
            Scheduler.Worker var7 = this.w;
            long var2 = this.timespan;
            this.timer = var7.schedulePeriodically(this, var2, var2, this.unit);
            var1.request(Long.MAX_VALUE);
         }
      }

      public void request(long var1) {
         this.requested(var1);
      }

      public void run() {
         Collection var2;
         try {
            var2 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The supplied buffer is null");
         } catch (Throwable var39) {
            Exceptions.throwIfFatal(var39);
            this.cancel();
            this.downstream.onError(var39);
            return;
         }

         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label351: {
            Collection var1;
            try {
               var1 = this.buffer;
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label351;
            }

            label342: {
               if (var1 != null) {
                  try {
                     if (this.producerIndex == this.consumerIndex) {
                        break label342;
                     }
                  } catch (Throwable var43) {
                     var10000 = var43;
                     var10001 = false;
                     break label351;
                  }
               }

               try {
                  return;
               } catch (Throwable var42) {
                  var10000 = var42;
                  var10001 = false;
                  break label351;
               }
            }

            try {
               this.buffer = var2;
            } catch (Throwable var41) {
               var10000 = var41;
               var10001 = false;
               break label351;
            }

            this.fastPathOrderedEmitMax(var1, false, this);
            return;
         }

         while(true) {
            Throwable var45 = var10000;

            try {
               throw var45;
            } catch (Throwable var40) {
               var10000 = var40;
               var10001 = false;
               continue;
            }
         }
      }
   }

   static final class BufferExactUnboundedSubscriber<T, U extends Collection<? super T>> extends QueueDrainSubscriber<T, U, U> implements Subscription, Runnable, Disposable {
      U buffer;
      final Callable<U> bufferSupplier;
      final Scheduler scheduler;
      final AtomicReference<Disposable> timer = new AtomicReference();
      final long timespan;
      final TimeUnit unit;
      Subscription upstream;

      BufferExactUnboundedSubscriber(Subscriber<? super U> var1, Callable<U> var2, long var3, TimeUnit var5, Scheduler var6) {
         super(var1, new MpscLinkedQueue());
         this.bufferSupplier = var2;
         this.timespan = var3;
         this.unit = var5;
         this.scheduler = var6;
      }

      public boolean accept(Subscriber<? super U> var1, U var2) {
         this.downstream.onNext(var2);
         return true;
      }

      public void cancel() {
         this.cancelled = true;
         this.upstream.cancel();
         DisposableHelper.dispose(this.timer);
      }

      public void dispose() {
         this.cancel();
      }

      public boolean isDisposed() {
         boolean var1;
         if (this.timer.get() == DisposableHelper.DISPOSED) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void onComplete() {
         DisposableHelper.dispose(this.timer);
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label197: {
            Collection var1;
            try {
               var1 = this.buffer;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label197;
            }

            if (var1 == null) {
               label190:
               try {
                  return;
               } catch (Throwable var19) {
                  var10000 = var19;
                  var10001 = false;
                  break label190;
               }
            } else {
               label201: {
                  try {
                     this.buffer = null;
                  } catch (Throwable var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label201;
                  }

                  this.queue.offer(var1);
                  this.done = true;
                  if (this.enter()) {
                     QueueDrainHelper.drainMaxLoop(this.queue, this.downstream, false, (Disposable)null, this);
                  }

                  return;
               }
            }
         }

         while(true) {
            Throwable var22 = var10000;

            try {
               throw var22;
            } catch (Throwable var18) {
               var10000 = var18;
               var10001 = false;
               continue;
            }
         }
      }

      public void onError(Throwable param1) {
         // $FF: Couldn't be decompiled
      }

      public void onNext(T var1) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label176: {
            Collection var2;
            try {
               var2 = this.buffer;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label176;
            }

            if (var2 != null) {
               try {
                  var2.add(var1);
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label176;
               }
            }

            label165:
            try {
               return;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label165;
            }
         }

         while(true) {
            Throwable var23 = var10000;

            try {
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               continue;
            }
         }
      }

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.validate(this.upstream, var1)) {
            this.upstream = var1;

            Collection var4;
            try {
               var4 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The supplied buffer is null");
            } catch (Throwable var6) {
               Exceptions.throwIfFatal(var6);
               this.cancel();
               EmptySubscription.error(var6, this.downstream);
               return;
            }

            this.buffer = var4;
            this.downstream.onSubscribe(this);
            if (!this.cancelled) {
               var1.request(Long.MAX_VALUE);
               Scheduler var7 = this.scheduler;
               long var2 = this.timespan;
               Disposable var8 = var7.schedulePeriodicallyDirect(this, var2, var2, this.unit);
               if (!this.timer.compareAndSet((Object)null, var8)) {
                  var8.dispose();
               }
            }
         }

      }

      public void request(long var1) {
         this.requested(var1);
      }

      public void run() {
         Collection var2;
         try {
            var2 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The supplied buffer is null");
         } catch (Throwable var28) {
            Exceptions.throwIfFatal(var28);
            this.cancel();
            this.downstream.onError(var28);
            return;
         }

         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label231: {
            Collection var1;
            try {
               var1 = this.buffer;
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label231;
            }

            if (var1 == null) {
               label224:
               try {
                  return;
               } catch (Throwable var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label224;
               }
            } else {
               label227: {
                  try {
                     this.buffer = var2;
                  } catch (Throwable var31) {
                     var10000 = var31;
                     var10001 = false;
                     break label227;
                  }

                  this.fastPathEmitMax(var1, false, this);
                  return;
               }
            }
         }

         while(true) {
            Throwable var33 = var10000;

            try {
               throw var33;
            } catch (Throwable var29) {
               var10000 = var29;
               var10001 = false;
               continue;
            }
         }
      }
   }

   static final class BufferSkipBoundedSubscriber<T, U extends Collection<? super T>> extends QueueDrainSubscriber<T, U, U> implements Subscription, Runnable {
      final Callable<U> bufferSupplier;
      final List<U> buffers;
      final long timeskip;
      final long timespan;
      final TimeUnit unit;
      Subscription upstream;
      final Scheduler.Worker w;

      BufferSkipBoundedSubscriber(Subscriber<? super U> var1, Callable<U> var2, long var3, long var5, TimeUnit var7, Scheduler.Worker var8) {
         super(var1, new MpscLinkedQueue());
         this.bufferSupplier = var2;
         this.timespan = var3;
         this.timeskip = var5;
         this.unit = var7;
         this.w = var8;
         this.buffers = new LinkedList();
      }

      // $FF: synthetic method
      static void access$000(BufferSkipBoundedSubscriber var0, Object var1, boolean var2, Disposable var3) {
         var0.fastPathOrderedEmitMax(var1, var2, var3);
      }

      public boolean accept(Subscriber<? super U> var1, U var2) {
         var1.onNext(var2);
         return true;
      }

      public void cancel() {
         this.cancelled = true;
         this.upstream.cancel();
         this.w.dispose();
         this.clear();
      }

      void clear() {
         // $FF: Couldn't be decompiled
      }

      public void onComplete() {
         // $FF: Couldn't be decompiled
      }

      public void onError(Throwable var1) {
         this.done = true;
         this.w.dispose();
         this.clear();
         this.downstream.onError(var1);
      }

      public void onNext(T var1) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label198: {
            Iterator var2;
            try {
               var2 = this.buffers.iterator();
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label198;
            }

            while(true) {
               try {
                  if (var2.hasNext()) {
                     ((Collection)var2.next()).add(var1);
                     continue;
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break;
               }

               try {
                  return;
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break;
               }
            }
         }

         while(true) {
            Throwable var23 = var10000;

            try {
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               continue;
            }
         }
      }

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.validate(this.upstream, var1)) {
            this.upstream = var1;

            Collection var4;
            try {
               var4 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The supplied buffer is null");
            } catch (Throwable var6) {
               Exceptions.throwIfFatal(var6);
               this.w.dispose();
               var1.cancel();
               EmptySubscription.error(var6, this.downstream);
               return;
            }

            this.buffers.add(var4);
            this.downstream.onSubscribe(this);
            var1.request(Long.MAX_VALUE);
            Scheduler.Worker var7 = this.w;
            long var2 = this.timeskip;
            var7.schedulePeriodically(this, var2, var2, this.unit);
            this.w.schedule(new RemoveFromBuffer(this, var4), this.timespan, this.unit);
         }
      }

      public void request(long var1) {
         this.requested(var1);
      }

      public void run() {
         if (!this.cancelled) {
            Collection var1;
            try {
               var1 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The supplied buffer is null");
            } catch (Throwable var18) {
               Exceptions.throwIfFatal(var18);
               this.cancel();
               this.downstream.onError(var18);
               return;
            }

            synchronized(this){}

            Throwable var10000;
            boolean var10001;
            label211: {
               try {
                  if (this.cancelled) {
                     return;
                  }
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label211;
               }

               try {
                  this.buffers.add(var1);
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label211;
               }

               this.w.schedule(new RemoveFromBuffer(this, var1), this.timespan, this.unit);
               return;
            }

            while(true) {
               Throwable var22 = var10000;

               try {
                  throw var22;
               } catch (Throwable var19) {
                  var10000 = var19;
                  var10001 = false;
                  continue;
               }
            }
         }
      }

      final class RemoveFromBuffer implements Runnable {
         private final U buffer;
         final BufferSkipBoundedSubscriber this$0;

         RemoveFromBuffer(BufferSkipBoundedSubscriber var1, Collection var2) {
            this.this$0 = var1;
            this.buffer = var2;
         }

         public void run() {
            // $FF: Couldn't be decompiled
         }
      }
   }
}
