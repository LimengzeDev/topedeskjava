package io.reactivex.internal.operators.mixed;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableSwitchMapSingle<T, R> extends Flowable<R> {
   final boolean delayErrors;
   final Function<? super T, ? extends SingleSource<? extends R>> mapper;
   final Flowable<T> source;

   public FlowableSwitchMapSingle(Flowable<T> var1, Function<? super T, ? extends SingleSource<? extends R>> var2, boolean var3) {
      this.source = var1;
      this.mapper = var2;
      this.delayErrors = var3;
   }

   protected void subscribeActual(Subscriber<? super R> var1) {
      this.source.subscribe((FlowableSubscriber)(new SwitchMapSingleSubscriber(var1, this.mapper, this.delayErrors)));
   }

   static final class SwitchMapSingleSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
      static final SwitchMapSingleObserver<Object> INNER_DISPOSED = new SwitchMapSingleObserver((SwitchMapSingleSubscriber)null);
      private static final long serialVersionUID = -5402190102429853762L;
      volatile boolean cancelled;
      final boolean delayErrors;
      volatile boolean done;
      final Subscriber<? super R> downstream;
      long emitted;
      final AtomicThrowable errors;
      final AtomicReference<SwitchMapSingleObserver<R>> inner;
      final Function<? super T, ? extends SingleSource<? extends R>> mapper;
      final AtomicLong requested;
      Subscription upstream;

      SwitchMapSingleSubscriber(Subscriber<? super R> var1, Function<? super T, ? extends SingleSource<? extends R>> var2, boolean var3) {
         this.downstream = var1;
         this.mapper = var2;
         this.delayErrors = var3;
         this.errors = new AtomicThrowable();
         this.requested = new AtomicLong();
         this.inner = new AtomicReference();
      }

      public void cancel() {
         this.cancelled = true;
         this.upstream.cancel();
         this.disposeInner();
      }

      void disposeInner() {
         AtomicReference var2 = this.inner;
         SwitchMapSingleObserver var1 = INNER_DISPOSED;
         SwitchMapSingleObserver var3 = (SwitchMapSingleObserver)var2.getAndSet(var1);
         if (var3 != null && var3 != var1) {
            var3.dispose();
         }

      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            Subscriber var6 = this.downstream;
            AtomicThrowable var10 = this.errors;
            AtomicReference var7 = this.inner;
            AtomicLong var9 = this.requested;
            long var3 = this.emitted;
            int var1 = 1;

            while(true) {
               while(!this.cancelled) {
                  if (var10.get() != null && !this.delayErrors) {
                     var6.onError(var10.terminate());
                     return;
                  }

                  boolean var5 = this.done;
                  SwitchMapSingleObserver var8 = (SwitchMapSingleObserver)var7.get();
                  boolean var2;
                  if (var8 == null) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  if (var5 && var2) {
                     Throwable var12 = var10.terminate();
                     if (var12 != null) {
                        var6.onError(var12);
                     } else {
                        var6.onComplete();
                     }

                     return;
                  }

                  if (!var2 && var8.item != null && var3 != var9.get()) {
                     var7.compareAndSet(var8, (Object)null);
                     var6.onNext(var8.item);
                     ++var3;
                  } else {
                     this.emitted = var3;
                     int var11 = this.addAndGet(-var1);
                     var1 = var11;
                     if (var11 == 0) {
                        return;
                     }
                  }
               }

               return;
            }
         }
      }

      void innerError(SwitchMapSingleObserver<R> var1, Throwable var2) {
         if (this.inner.compareAndSet(var1, (Object)null) && this.errors.addThrowable(var2)) {
            if (!this.delayErrors) {
               this.upstream.cancel();
               this.disposeInner();
            }

            this.drain();
         } else {
            RxJavaPlugins.onError(var2);
         }
      }

      public void onComplete() {
         this.done = true;
         this.drain();
      }

      public void onError(Throwable var1) {
         if (this.errors.addThrowable(var1)) {
            if (!this.delayErrors) {
               this.disposeInner();
            }

            this.done = true;
            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         SwitchMapSingleObserver var2 = (SwitchMapSingleObserver)this.inner.get();
         if (var2 != null) {
            var2.dispose();
         }

         SingleSource var6;
         try {
            var6 = (SingleSource)ObjectHelper.requireNonNull(this.mapper.apply(var1), "The mapper returned a null SingleSource");
         } catch (Throwable var5) {
            Exceptions.throwIfFatal(var5);
            this.upstream.cancel();
            this.inner.getAndSet(INNER_DISPOSED);
            this.onError(var5);
            return;
         }

         SwitchMapSingleObserver var3 = new SwitchMapSingleObserver(this);

         while(true) {
            var2 = (SwitchMapSingleObserver)this.inner.get();
            if (var2 == INNER_DISPOSED) {
               break;
            }

            if (this.inner.compareAndSet(var2, var3)) {
               var6.subscribe(var3);
               break;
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
         BackpressureHelper.add(this.requested, var1);
         this.drain();
      }

      static final class SwitchMapSingleObserver<R> extends AtomicReference<Disposable> implements SingleObserver<R> {
         private static final long serialVersionUID = 8042919737683345351L;
         volatile R item;
         final SwitchMapSingleSubscriber<?, R> parent;

         SwitchMapSingleObserver(SwitchMapSingleSubscriber<?, R> var1) {
            this.parent = var1;
         }

         void dispose() {
            DisposableHelper.dispose(this);
         }

         public void onError(Throwable var1) {
            this.parent.innerError(this, var1);
         }

         public void onSubscribe(Disposable var1) {
            DisposableHelper.setOnce(this, var1);
         }

         public void onSuccess(R var1) {
            this.item = var1;
            this.parent.drain();
         }
      }
   }
}
