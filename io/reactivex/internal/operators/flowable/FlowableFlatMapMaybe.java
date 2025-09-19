package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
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

public final class FlowableFlatMapMaybe<T, R> extends AbstractFlowableWithUpstream<T, R> {
   final boolean delayErrors;
   final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
   final int maxConcurrency;

   public FlowableFlatMapMaybe(Flowable<T> var1, Function<? super T, ? extends MaybeSource<? extends R>> var2, boolean var3, int var4) {
      super(var1);
      this.mapper = var2;
      this.delayErrors = var3;
      this.maxConcurrency = var4;
   }

   protected void subscribeActual(Subscriber<? super R> var1) {
      this.source.subscribe((FlowableSubscriber)(new FlatMapMaybeSubscriber(var1, this.mapper, this.delayErrors, this.maxConcurrency)));
   }

   static final class FlatMapMaybeSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
      private static final long serialVersionUID = 8600231336733376951L;
      final AtomicInteger active;
      volatile boolean cancelled;
      final boolean delayErrors;
      final Subscriber<? super R> downstream;
      final AtomicThrowable errors;
      final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
      final int maxConcurrency;
      final AtomicReference<SpscLinkedArrayQueue<R>> queue;
      final AtomicLong requested;
      final CompositeDisposable set;
      Subscription upstream;

      FlatMapMaybeSubscriber(Subscriber<? super R> var1, Function<? super T, ? extends MaybeSource<? extends R>> var2, boolean var3, int var4) {
         this.downstream = var1;
         this.mapper = var2;
         this.delayErrors = var3;
         this.maxConcurrency = var4;
         this.requested = new AtomicLong();
         this.set = new CompositeDisposable();
         this.errors = new AtomicThrowable();
         this.active = new AtomicInteger(1);
         this.queue = new AtomicReference();
      }

      public void cancel() {
         this.cancelled = true;
         this.upstream.cancel();
         this.set.dispose();
      }

      void clear() {
         SpscLinkedArrayQueue var1 = (SpscLinkedArrayQueue)this.queue.get();
         if (var1 != null) {
            var1.clear();
         }

      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            this.drainLoop();
         }

      }

      void drainLoop() {
         Subscriber var11 = this.downstream;
         AtomicInteger var12 = this.active;
         AtomicReference var13 = this.queue;
         int var1 = 1;

         int var14;
         do {
            long var8 = this.requested.get();
            long var6 = 0L;

            boolean var2;
            boolean var3;
            boolean var4;
            int var5;
            SpscLinkedArrayQueue var10;
            Throwable var16;
            while(true) {
               var4 = false;
               long var17;
               var5 = (var17 = var6 - var8) == 0L ? 0 : (var17 < 0L ? -1 : 1);
               if (var5 == 0) {
                  break;
               }

               if (this.cancelled) {
                  this.clear();
                  return;
               }

               if (!this.delayErrors && (Throwable)this.errors.get() != null) {
                  var16 = this.errors.terminate();
                  this.clear();
                  var11.onError(var16);
                  return;
               }

               if (var12.get() == 0) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               var10 = (SpscLinkedArrayQueue)var13.get();
               Object var15;
               if (var10 != null) {
                  var15 = var10.poll();
               } else {
                  var15 = null;
               }

               if (var15 == null) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (var2 && var3) {
                  var16 = this.errors.terminate();
                  if (var16 != null) {
                     var11.onError(var16);
                  } else {
                     var11.onComplete();
                  }

                  return;
               }

               if (var3) {
                  break;
               }

               var11.onNext(var15);
               ++var6;
            }

            if (var5 == 0) {
               if (this.cancelled) {
                  this.clear();
                  return;
               }

               if (!this.delayErrors && (Throwable)this.errors.get() != null) {
                  var16 = this.errors.terminate();
                  this.clear();
                  var11.onError(var16);
                  return;
               }

               if (var12.get() == 0) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               label94: {
                  var10 = (SpscLinkedArrayQueue)var13.get();
                  if (var10 != null) {
                     var3 = var4;
                     if (!var10.isEmpty()) {
                        break label94;
                     }
                  }

                  var3 = true;
               }

               if (var2 && var3) {
                  var16 = this.errors.terminate();
                  if (var16 != null) {
                     var11.onError(var16);
                  } else {
                     var11.onComplete();
                  }

                  return;
               }
            }

            if (var6 != 0L) {
               BackpressureHelper.produced(this.requested, var6);
               if (this.maxConcurrency != Integer.MAX_VALUE) {
                  this.upstream.request(var6);
               }
            }

            var14 = this.addAndGet(-var1);
            var1 = var14;
         } while(var14 != 0);

      }

      SpscLinkedArrayQueue<R> getOrCreateQueue() {
         SpscLinkedArrayQueue var1;
         do {
            var1 = (SpscLinkedArrayQueue)this.queue.get();
            if (var1 != null) {
               return var1;
            }

            var1 = new SpscLinkedArrayQueue(Flowable.bufferSize());
         } while(!this.queue.compareAndSet((Object)null, var1));

         return var1;
      }

      void innerComplete(FlatMapMaybeSubscriber<T, R>.InnerObserver var1) {
         this.set.delete(var1);
         if (this.get() == 0) {
            boolean var2 = false;
            if (this.compareAndSet(0, 1)) {
               if (this.active.decrementAndGet() == 0) {
                  var2 = true;
               }

               SpscLinkedArrayQueue var3 = (SpscLinkedArrayQueue)this.queue.get();
               if (!var2 || var3 != null && !var3.isEmpty()) {
                  if (this.maxConcurrency != Integer.MAX_VALUE) {
                     this.upstream.request(1L);
                  }

                  if (this.decrementAndGet() == 0) {
                     return;
                  }

                  this.drainLoop();
                  return;
               }

               Throwable var4 = this.errors.terminate();
               if (var4 != null) {
                  this.downstream.onError(var4);
               } else {
                  this.downstream.onComplete();
               }

               return;
            }
         }

         this.active.decrementAndGet();
         if (this.maxConcurrency != Integer.MAX_VALUE) {
            this.upstream.request(1L);
         }

         this.drain();
      }

      void innerError(FlatMapMaybeSubscriber<T, R>.InnerObserver var1, Throwable var2) {
         this.set.delete(var1);
         if (this.errors.addThrowable(var2)) {
            if (!this.delayErrors) {
               this.upstream.cancel();
               this.set.dispose();
            } else if (this.maxConcurrency != Integer.MAX_VALUE) {
               this.upstream.request(1L);
            }

            this.active.decrementAndGet();
            this.drain();
         } else {
            RxJavaPlugins.onError(var2);
         }

      }

      void innerSuccess(FlatMapMaybeSubscriber<T, R>.InnerObserver param1, R param2) {
         // $FF: Couldn't be decompiled
      }

      public void onComplete() {
         this.active.decrementAndGet();
         this.drain();
      }

      public void onError(Throwable var1) {
         this.active.decrementAndGet();
         if (this.errors.addThrowable(var1)) {
            if (!this.delayErrors) {
               this.set.dispose();
            }

            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         MaybeSource var2;
         try {
            var2 = (MaybeSource)ObjectHelper.requireNonNull(this.mapper.apply(var1), "The mapper returned a null MaybeSource");
         } catch (Throwable var4) {
            Exceptions.throwIfFatal(var4);
            this.upstream.cancel();
            this.onError(var4);
            return;
         }

         this.active.getAndIncrement();
         InnerObserver var5 = new InnerObserver(this);
         if (!this.cancelled && this.set.add(var5)) {
            var2.subscribe(var5);
         }

      }

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
            int var2 = this.maxConcurrency;
            if (var2 == Integer.MAX_VALUE) {
               var1.request(Long.MAX_VALUE);
            } else {
               var1.request((long)var2);
            }
         }

      }

      public void request(long var1) {
         if (SubscriptionHelper.validate(var1)) {
            BackpressureHelper.add(this.requested, var1);
            this.drain();
         }

      }

      final class InnerObserver extends AtomicReference<Disposable> implements MaybeObserver<R>, Disposable {
         private static final long serialVersionUID = -502562646270949838L;
         final FlatMapMaybeSubscriber this$0;

         InnerObserver(FlatMapMaybeSubscriber var1) {
            this.this$0 = var1;
         }

         public void dispose() {
            DisposableHelper.dispose(this);
         }

         public boolean isDisposed() {
            return DisposableHelper.isDisposed((Disposable)this.get());
         }

         public void onComplete() {
            this.this$0.innerComplete(this);
         }

         public void onError(Throwable var1) {
            this.this$0.innerError(this, var1);
         }

         public void onSubscribe(Disposable var1) {
            DisposableHelper.setOnce(this, var1);
         }

         public void onSuccess(R var1) {
            this.this$0.innerSuccess(this, var1);
         }
      }
   }
}
