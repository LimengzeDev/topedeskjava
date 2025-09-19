package io.reactivex.internal.operators.mixed;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableConcatMapMaybe<T, R> extends Flowable<R> {
   final ErrorMode errorMode;
   final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
   final int prefetch;
   final Flowable<T> source;

   public FlowableConcatMapMaybe(Flowable<T> var1, Function<? super T, ? extends MaybeSource<? extends R>> var2, ErrorMode var3, int var4) {
      this.source = var1;
      this.mapper = var2;
      this.errorMode = var3;
      this.prefetch = var4;
   }

   protected void subscribeActual(Subscriber<? super R> var1) {
      this.source.subscribe((FlowableSubscriber)(new ConcatMapMaybeSubscriber(var1, this.mapper, this.prefetch, this.errorMode)));
   }

   static final class ConcatMapMaybeSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
      static final int STATE_ACTIVE = 1;
      static final int STATE_INACTIVE = 0;
      static final int STATE_RESULT_VALUE = 2;
      private static final long serialVersionUID = -9140123220065488293L;
      volatile boolean cancelled;
      int consumed;
      volatile boolean done;
      final Subscriber<? super R> downstream;
      long emitted;
      final ErrorMode errorMode;
      final AtomicThrowable errors;
      final ConcatMapMaybeObserver<R> inner;
      R item;
      final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
      final int prefetch;
      final SimplePlainQueue<T> queue;
      final AtomicLong requested;
      volatile int state;
      Subscription upstream;

      ConcatMapMaybeSubscriber(Subscriber<? super R> var1, Function<? super T, ? extends MaybeSource<? extends R>> var2, int var3, ErrorMode var4) {
         this.downstream = var1;
         this.mapper = var2;
         this.prefetch = var3;
         this.errorMode = var4;
         this.requested = new AtomicLong();
         this.errors = new AtomicThrowable();
         this.inner = new ConcatMapMaybeObserver(this);
         this.queue = new SpscArrayQueue(var3);
      }

      public void cancel() {
         this.cancelled = true;
         this.upstream.cancel();
         this.inner.dispose();
         if (this.getAndIncrement() == 0) {
            this.queue.clear();
            this.item = null;
         }

      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            Subscriber var7 = this.downstream;
            ErrorMode var10 = this.errorMode;
            SimplePlainQueue var8 = this.queue;
            AtomicThrowable var9 = this.errors;
            AtomicLong var11 = this.requested;
            int var1 = this.prefetch;
            int var3 = var1 - (var1 >> 1);
            var1 = 1;

            while(true) {
               int var2;
               if (this.cancelled) {
                  var8.clear();
                  this.item = null;
               } else {
                  var2 = this.state;
                  if (var9.get() != null && (var10 == ErrorMode.IMMEDIATE || var10 == ErrorMode.BOUNDARY && var2 == 0)) {
                     var8.clear();
                     this.item = null;
                     var7.onError(var9.terminate());
                     return;
                  }

                  Object var12;
                  if (var2 == 0) {
                     boolean var6 = this.done;
                     var12 = var8.poll();
                     boolean var15;
                     if (var12 == null) {
                        var15 = true;
                     } else {
                        var15 = false;
                     }

                     if (var6 && var15) {
                        Throwable var16 = var9.terminate();
                        if (var16 == null) {
                           var7.onComplete();
                        } else {
                           var7.onError(var16);
                        }

                        return;
                     }

                     if (!var15) {
                        var2 = this.consumed + 1;
                        if (var2 == var3) {
                           this.consumed = 0;
                           this.upstream.request((long)var3);
                        } else {
                           this.consumed = var2;
                        }

                        MaybeSource var17;
                        try {
                           var17 = (MaybeSource)ObjectHelper.requireNonNull(this.mapper.apply(var12), "The mapper returned a null MaybeSource");
                        } catch (Throwable var14) {
                           Exceptions.throwIfFatal(var14);
                           this.upstream.cancel();
                           var8.clear();
                           var9.addThrowable(var14);
                           var7.onError(var9.terminate());
                           return;
                        }

                        this.state = 1;
                        var17.subscribe(this.inner);
                     }
                  } else if (var2 == 2) {
                     long var4 = this.emitted;
                     if (var4 != var11.get()) {
                        var12 = this.item;
                        this.item = null;
                        var7.onNext(var12);
                        this.emitted = var4 + 1L;
                        this.state = 0;
                        continue;
                     }
                  }
               }

               var2 = this.addAndGet(-var1);
               var1 = var2;
               if (var2 == 0) {
                  return;
               }
            }
         }
      }

      void innerComplete() {
         this.state = 0;
         this.drain();
      }

      void innerError(Throwable var1) {
         if (this.errors.addThrowable(var1)) {
            if (this.errorMode != ErrorMode.END) {
               this.upstream.cancel();
            }

            this.state = 0;
            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      void innerSuccess(R var1) {
         this.item = var1;
         this.state = 2;
         this.drain();
      }

      public void onComplete() {
         this.done = true;
         this.drain();
      }

      public void onError(Throwable var1) {
         if (this.errors.addThrowable(var1)) {
            if (this.errorMode == ErrorMode.IMMEDIATE) {
               this.inner.dispose();
            }

            this.done = true;
            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         if (!this.queue.offer(var1)) {
            this.upstream.cancel();
            this.onError(new MissingBackpressureException("queue full?!"));
         } else {
            this.drain();
         }
      }

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
            var1.request((long)this.prefetch);
         }

      }

      public void request(long var1) {
         BackpressureHelper.add(this.requested, var1);
         this.drain();
      }

      static final class ConcatMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R> {
         private static final long serialVersionUID = -3051469169682093892L;
         final ConcatMapMaybeSubscriber<?, R> parent;

         ConcatMapMaybeObserver(ConcatMapMaybeSubscriber<?, R> var1) {
            this.parent = var1;
         }

         void dispose() {
            DisposableHelper.dispose(this);
         }

         public void onComplete() {
            this.parent.innerComplete();
         }

         public void onError(Throwable var1) {
            this.parent.innerError(var1);
         }

         public void onSubscribe(Disposable var1) {
            DisposableHelper.replace(this, var1);
         }

         public void onSuccess(R var1) {
            this.parent.innerSuccess(var1);
         }
      }
   }
}
