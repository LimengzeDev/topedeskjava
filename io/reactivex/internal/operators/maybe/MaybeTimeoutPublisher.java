package io.reactivex.internal.operators.maybe;

import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

public final class MaybeTimeoutPublisher<T, U> extends AbstractMaybeWithUpstream<T, T> {
   final MaybeSource<? extends T> fallback;
   final Publisher<U> other;

   public MaybeTimeoutPublisher(MaybeSource<T> var1, Publisher<U> var2, MaybeSource<? extends T> var3) {
      super(var1);
      this.other = var2;
      this.fallback = var3;
   }

   protected void subscribeActual(MaybeObserver<? super T> var1) {
      TimeoutMainMaybeObserver var2 = new TimeoutMainMaybeObserver(var1, this.fallback);
      var1.onSubscribe(var2);
      this.other.subscribe(var2.other);
      this.source.subscribe(var2);
   }

   static final class TimeoutFallbackMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {
      private static final long serialVersionUID = 8663801314800248617L;
      final MaybeObserver<? super T> downstream;

      TimeoutFallbackMaybeObserver(MaybeObserver<? super T> var1) {
         this.downstream = var1;
      }

      public void onComplete() {
         this.downstream.onComplete();
      }

      public void onError(Throwable var1) {
         this.downstream.onError(var1);
      }

      public void onSubscribe(Disposable var1) {
         DisposableHelper.setOnce(this, var1);
      }

      public void onSuccess(T var1) {
         this.downstream.onSuccess(var1);
      }
   }

   static final class TimeoutMainMaybeObserver<T, U> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {
      private static final long serialVersionUID = -5955289211445418871L;
      final MaybeObserver<? super T> downstream;
      final MaybeSource<? extends T> fallback;
      final TimeoutOtherMaybeObserver<T, U> other;
      final TimeoutFallbackMaybeObserver<T> otherObserver;

      TimeoutMainMaybeObserver(MaybeObserver<? super T> var1, MaybeSource<? extends T> var2) {
         this.downstream = var1;
         this.other = new TimeoutOtherMaybeObserver(this);
         this.fallback = var2;
         TimeoutFallbackMaybeObserver var3;
         if (var2 != null) {
            var3 = new TimeoutFallbackMaybeObserver(var1);
         } else {
            var3 = null;
         }

         this.otherObserver = var3;
      }

      public void dispose() {
         DisposableHelper.dispose(this);
         SubscriptionHelper.cancel(this.other);
         TimeoutFallbackMaybeObserver var1 = this.otherObserver;
         if (var1 != null) {
            DisposableHelper.dispose(var1);
         }

      }

      public boolean isDisposed() {
         return DisposableHelper.isDisposed((Disposable)this.get());
      }

      public void onComplete() {
         SubscriptionHelper.cancel(this.other);
         if (this.getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
            this.downstream.onComplete();
         }

      }

      public void onError(Throwable var1) {
         SubscriptionHelper.cancel(this.other);
         if (this.getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
            this.downstream.onError(var1);
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onSubscribe(Disposable var1) {
         DisposableHelper.setOnce(this, var1);
      }

      public void onSuccess(T var1) {
         SubscriptionHelper.cancel(this.other);
         if (this.getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
            this.downstream.onSuccess(var1);
         }

      }

      public void otherComplete() {
         if (DisposableHelper.dispose(this)) {
            MaybeSource var1 = this.fallback;
            if (var1 == null) {
               this.downstream.onError(new TimeoutException());
            } else {
               var1.subscribe(this.otherObserver);
            }
         }

      }

      public void otherError(Throwable var1) {
         if (DisposableHelper.dispose(this)) {
            this.downstream.onError(var1);
         } else {
            RxJavaPlugins.onError(var1);
         }

      }
   }

   static final class TimeoutOtherMaybeObserver<T, U> extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {
      private static final long serialVersionUID = 8663801314800248617L;
      final TimeoutMainMaybeObserver<T, U> parent;

      TimeoutOtherMaybeObserver(TimeoutMainMaybeObserver<T, U> var1) {
         this.parent = var1;
      }

      public void onComplete() {
         this.parent.otherComplete();
      }

      public void onError(Throwable var1) {
         this.parent.otherError(var1);
      }

      public void onNext(Object var1) {
         ((Subscription)this.get()).cancel();
         this.parent.otherComplete();
      }

      public void onSubscribe(Subscription var1) {
         SubscriptionHelper.setOnce(this, var1, Long.MAX_VALUE);
      }
   }
}
