package io.reactivex.internal.operators.flowable;

import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Cancellable;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableCreate<T> extends Flowable<T> {
   final BackpressureStrategy backpressure;
   final FlowableOnSubscribe<T> source;

   public FlowableCreate(FlowableOnSubscribe<T> var1, BackpressureStrategy var2) {
      this.source = var1;
      this.backpressure = var2;
   }

   public void subscribeActual(Subscriber<? super T> var1) {
      int var2 = null.$SwitchMap$io$reactivex$BackpressureStrategy[this.backpressure.ordinal()];
      Object var3;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               if (var2 != 4) {
                  var3 = new BufferAsyncEmitter(var1, bufferSize());
               } else {
                  var3 = new LatestAsyncEmitter(var1);
               }
            } else {
               var3 = new DropAsyncEmitter(var1);
            }
         } else {
            var3 = new ErrorAsyncEmitter(var1);
         }
      } else {
         var3 = new MissingEmitter(var1);
      }

      var1.onSubscribe((Subscription)var3);

      try {
         this.source.subscribe((FlowableEmitter)var3);
      } catch (Throwable var5) {
         Exceptions.throwIfFatal(var5);
         ((BaseEmitter)var3).onError(var5);
         return;
      }

   }

   abstract static class BaseEmitter<T> extends AtomicLong implements FlowableEmitter<T>, Subscription {
      private static final long serialVersionUID = 7326289992464377023L;
      final Subscriber<? super T> downstream;
      final SequentialDisposable serial;

      BaseEmitter(Subscriber<? super T> var1) {
         this.downstream = var1;
         this.serial = new SequentialDisposable();
      }

      public final void cancel() {
         this.serial.dispose();
         this.onUnsubscribed();
      }

      protected void complete() {
         if (!this.isCancelled()) {
            try {
               this.downstream.onComplete();
            } finally {
               this.serial.dispose();
            }

         }
      }

      protected boolean error(Throwable var1) {
         Object var2 = var1;
         if (var1 == null) {
            var2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
         }

         if (this.isCancelled()) {
            return false;
         } else {
            try {
               this.downstream.onError((Throwable)var2);
            } finally {
               this.serial.dispose();
            }

            return true;
         }
      }

      public final boolean isCancelled() {
         return this.serial.isDisposed();
      }

      public void onComplete() {
         this.complete();
      }

      public final void onError(Throwable var1) {
         if (!this.tryOnError(var1)) {
            RxJavaPlugins.onError(var1);
         }

      }

      void onRequested() {
      }

      void onUnsubscribed() {
      }

      public final void request(long var1) {
         if (SubscriptionHelper.validate(var1)) {
            BackpressureHelper.add(this, var1);
            this.onRequested();
         }

      }

      public final long requested() {
         return this.get();
      }

      public final FlowableEmitter<T> serialize() {
         return new SerializedEmitter(this);
      }

      public final void setCancellable(Cancellable var1) {
         this.setDisposable(new CancellableDisposable(var1));
      }

      public final void setDisposable(Disposable var1) {
         this.serial.update(var1);
      }

      public String toString() {
         return String.format("%s{%s}", this.getClass().getSimpleName(), super.toString());
      }

      public boolean tryOnError(Throwable var1) {
         return this.error(var1);
      }
   }

   static final class BufferAsyncEmitter<T> extends BaseEmitter<T> {
      private static final long serialVersionUID = 2427151001689639875L;
      volatile boolean done;
      Throwable error;
      final SpscLinkedArrayQueue<T> queue;
      final AtomicInteger wip;

      BufferAsyncEmitter(Subscriber<? super T> var1, int var2) {
         super(var1);
         this.queue = new SpscLinkedArrayQueue(var2);
         this.wip = new AtomicInteger();
      }

      void drain() {
         if (this.wip.getAndIncrement() == 0) {
            Subscriber var11 = this.downstream;
            SpscLinkedArrayQueue var10 = this.queue;
            int var1 = 1;

            int var13;
            do {
               long var8 = this.get();
               long var6 = 0L;

               int var3;
               boolean var4;
               Throwable var14;
               while(true) {
                  long var15;
                  var3 = (var15 = var6 - var8) == 0L ? 0 : (var15 < 0L ? -1 : 1);
                  if (var3 == 0) {
                     break;
                  }

                  if (this.isCancelled()) {
                     var10.clear();
                     return;
                  }

                  var4 = this.done;
                  Object var12 = var10.poll();
                  boolean var2;
                  if (var12 == null) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  if (var4 && var2) {
                     var14 = this.error;
                     if (var14 != null) {
                        this.error(var14);
                     } else {
                        this.complete();
                     }

                     return;
                  }

                  if (var2) {
                     break;
                  }

                  var11.onNext(var12);
                  ++var6;
               }

               if (var3 == 0) {
                  if (this.isCancelled()) {
                     var10.clear();
                     return;
                  }

                  boolean var5 = this.done;
                  var4 = var10.isEmpty();
                  if (var5 && var4) {
                     var14 = this.error;
                     if (var14 != null) {
                        this.error(var14);
                     } else {
                        this.complete();
                     }

                     return;
                  }
               }

               if (var6 != 0L) {
                  BackpressureHelper.produced(this, var6);
               }

               var13 = this.wip.addAndGet(-var1);
               var1 = var13;
            } while(var13 != 0);

         }
      }

      public void onComplete() {
         this.done = true;
         this.drain();
      }

      public void onNext(T var1) {
         if (!this.done && !this.isCancelled()) {
            if (var1 == null) {
               this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
               return;
            }

            this.queue.offer(var1);
            this.drain();
         }

      }

      void onRequested() {
         this.drain();
      }

      void onUnsubscribed() {
         if (this.wip.getAndIncrement() == 0) {
            this.queue.clear();
         }

      }

      public boolean tryOnError(Throwable var1) {
         if (!this.done && !this.isCancelled()) {
            Object var2 = var1;
            if (var1 == null) {
               var2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }

            this.error = (Throwable)var2;
            this.done = true;
            this.drain();
            return true;
         } else {
            return false;
         }
      }
   }

   static final class DropAsyncEmitter<T> extends NoOverflowBaseAsyncEmitter<T> {
      private static final long serialVersionUID = 8360058422307496563L;

      DropAsyncEmitter(Subscriber<? super T> var1) {
         super(var1);
      }

      void onOverflow() {
      }
   }

   static final class ErrorAsyncEmitter<T> extends NoOverflowBaseAsyncEmitter<T> {
      private static final long serialVersionUID = 338953216916120960L;

      ErrorAsyncEmitter(Subscriber<? super T> var1) {
         super(var1);
      }

      void onOverflow() {
         this.onError(new MissingBackpressureException("create: could not emit value due to lack of requests"));
      }
   }

   static final class LatestAsyncEmitter<T> extends BaseEmitter<T> {
      private static final long serialVersionUID = 4023437720691792495L;
      volatile boolean done;
      Throwable error;
      final AtomicReference<T> queue = new AtomicReference();
      final AtomicInteger wip = new AtomicInteger();

      LatestAsyncEmitter(Subscriber<? super T> var1) {
         super(var1);
      }

      void drain() {
         if (this.wip.getAndIncrement() == 0) {
            Subscriber var11 = this.downstream;
            AtomicReference var10 = this.queue;
            int var1 = 1;

            int var13;
            do {
               long var8 = this.get();
               long var6 = 0L;

               boolean var2;
               boolean var3;
               int var4;
               boolean var5;
               Throwable var14;
               while(true) {
                  var3 = false;
                  long var15;
                  var4 = (var15 = var6 - var8) == 0L ? 0 : (var15 < 0L ? -1 : 1);
                  if (var4 == 0) {
                     break;
                  }

                  if (this.isCancelled()) {
                     var10.lazySet((Object)null);
                     return;
                  }

                  var5 = this.done;
                  Object var12 = var10.getAndSet((Object)null);
                  if (var12 == null) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  if (var5 && var2) {
                     var14 = this.error;
                     if (var14 != null) {
                        this.error(var14);
                     } else {
                        this.complete();
                     }

                     return;
                  }

                  if (var2) {
                     break;
                  }

                  var11.onNext(var12);
                  ++var6;
               }

               if (var4 == 0) {
                  if (this.isCancelled()) {
                     var10.lazySet((Object)null);
                     return;
                  }

                  var5 = this.done;
                  var2 = var3;
                  if (var10.get() == null) {
                     var2 = true;
                  }

                  if (var5 && var2) {
                     var14 = this.error;
                     if (var14 != null) {
                        this.error(var14);
                     } else {
                        this.complete();
                     }

                     return;
                  }
               }

               if (var6 != 0L) {
                  BackpressureHelper.produced(this, var6);
               }

               var13 = this.wip.addAndGet(-var1);
               var1 = var13;
            } while(var13 != 0);

         }
      }

      public void onComplete() {
         this.done = true;
         this.drain();
      }

      public void onNext(T var1) {
         if (!this.done && !this.isCancelled()) {
            if (var1 == null) {
               this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
               return;
            }

            this.queue.set(var1);
            this.drain();
         }

      }

      void onRequested() {
         this.drain();
      }

      void onUnsubscribed() {
         if (this.wip.getAndIncrement() == 0) {
            this.queue.lazySet((Object)null);
         }

      }

      public boolean tryOnError(Throwable var1) {
         if (!this.done && !this.isCancelled()) {
            if (var1 == null) {
               this.onError(new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources."));
            }

            this.error = var1;
            this.done = true;
            this.drain();
            return true;
         } else {
            return false;
         }
      }
   }

   static final class MissingEmitter<T> extends BaseEmitter<T> {
      private static final long serialVersionUID = 3776720187248809713L;

      MissingEmitter(Subscriber<? super T> var1) {
         super(var1);
      }

      public void onNext(T var1) {
         if (!this.isCancelled()) {
            if (var1 == null) {
               this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
               this.downstream.onNext(var1);

               long var2;
               do {
                  var2 = this.get();
               } while(var2 != 0L && !this.compareAndSet(var2, var2 - 1L));

            }
         }
      }
   }

   abstract static class NoOverflowBaseAsyncEmitter<T> extends BaseEmitter<T> {
      private static final long serialVersionUID = 4127754106204442833L;

      NoOverflowBaseAsyncEmitter(Subscriber<? super T> var1) {
         super(var1);
      }

      public final void onNext(T var1) {
         if (!this.isCancelled()) {
            if (var1 == null) {
               this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
               if (this.get() != 0L) {
                  this.downstream.onNext(var1);
                  BackpressureHelper.produced(this, 1L);
               } else {
                  this.onOverflow();
               }

            }
         }
      }

      abstract void onOverflow();
   }

   static final class SerializedEmitter<T> extends AtomicInteger implements FlowableEmitter<T> {
      private static final long serialVersionUID = 4883307006032401862L;
      volatile boolean done;
      final BaseEmitter<T> emitter;
      final AtomicThrowable error;
      final SimplePlainQueue<T> queue;

      SerializedEmitter(BaseEmitter<T> var1) {
         this.emitter = var1;
         this.error = new AtomicThrowable();
         this.queue = new SpscLinkedArrayQueue(16);
      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            this.drainLoop();
         }

      }

      void drainLoop() {
         BaseEmitter var6 = this.emitter;
         SimplePlainQueue var4 = this.queue;
         AtomicThrowable var7 = this.error;
         int var1 = 1;

         while(!var6.isCancelled()) {
            if (var7.get() != null) {
               var4.clear();
               var6.onError(var7.terminate());
               return;
            }

            boolean var3 = this.done;
            Object var5 = var4.poll();
            boolean var2;
            if (var5 == null) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (var3 && var2) {
               var6.onComplete();
               return;
            }

            if (var2) {
               int var8 = this.addAndGet(-var1);
               var1 = var8;
               if (var8 == 0) {
                  return;
               }
            } else {
               var6.onNext(var5);
            }
         }

         var4.clear();
      }

      public boolean isCancelled() {
         return this.emitter.isCancelled();
      }

      public void onComplete() {
         if (!this.emitter.isCancelled() && !this.done) {
            this.done = true;
            this.drain();
         }

      }

      public void onError(Throwable var1) {
         if (!this.tryOnError(var1)) {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T param1) {
         // $FF: Couldn't be decompiled
      }

      public long requested() {
         return this.emitter.requested();
      }

      public FlowableEmitter<T> serialize() {
         return this;
      }

      public void setCancellable(Cancellable var1) {
         this.emitter.setCancellable(var1);
      }

      public void setDisposable(Disposable var1) {
         this.emitter.setDisposable(var1);
      }

      public String toString() {
         return this.emitter.toString();
      }

      public boolean tryOnError(Throwable var1) {
         if (!this.emitter.isCancelled() && !this.done) {
            Object var2 = var1;
            if (var1 == null) {
               var2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }

            if (this.error.addThrowable((Throwable)var2)) {
               this.done = true;
               this.drain();
               return true;
            }
         }

         return false;
      }
   }
}
