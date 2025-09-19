package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class MaybeConcatArrayDelayError<T> extends Flowable<T> {
   final MaybeSource<? extends T>[] sources;

   public MaybeConcatArrayDelayError(MaybeSource<? extends T>[] var1) {
      this.sources = var1;
   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      ConcatMaybeObserver var2 = new ConcatMaybeObserver(var1, this.sources);
      var1.onSubscribe(var2);
      var2.drain();
   }

   static final class ConcatMaybeObserver<T> extends AtomicInteger implements MaybeObserver<T>, Subscription {
      private static final long serialVersionUID = 3520831347801429610L;
      final AtomicReference<Object> current;
      final SequentialDisposable disposables;
      final Subscriber<? super T> downstream;
      final AtomicThrowable errors;
      int index;
      long produced;
      final AtomicLong requested;
      final MaybeSource<? extends T>[] sources;

      ConcatMaybeObserver(Subscriber<? super T> var1, MaybeSource<? extends T>[] var2) {
         this.downstream = var1;
         this.sources = var2;
         this.requested = new AtomicLong();
         this.disposables = new SequentialDisposable();
         this.current = new AtomicReference(NotificationLite.COMPLETE);
         this.errors = new AtomicThrowable();
      }

      public void cancel() {
         this.disposables.dispose();
      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            AtomicReference var5 = this.current;
            Subscriber var4 = this.downstream;
            SequentialDisposable var6 = this.disposables;

            do {
               if (var6.isDisposed()) {
                  var5.lazySet((Object)null);
                  return;
               }

               Object var7 = var5.get();
               if (var7 != null) {
                  NotificationLite var8 = NotificationLite.COMPLETE;
                  boolean var1 = true;
                  if (var7 != var8) {
                     long var2 = this.produced;
                     if (var2 != this.requested.get()) {
                        this.produced = var2 + 1L;
                        var5.lazySet((Object)null);
                        var4.onNext(var7);
                     } else {
                        var1 = false;
                     }
                  } else {
                     var5.lazySet((Object)null);
                  }

                  if (var1 && !var6.isDisposed()) {
                     int var9 = this.index;
                     MaybeSource[] var10 = this.sources;
                     if (var9 == var10.length) {
                        if ((Throwable)this.errors.get() != null) {
                           var4.onError(this.errors.terminate());
                        } else {
                           var4.onComplete();
                        }

                        return;
                     }

                     this.index = var9 + 1;
                     var10[var9].subscribe(this);
                  }
               }
            } while(this.decrementAndGet() != 0);

         }
      }

      public void onComplete() {
         this.current.lazySet(NotificationLite.COMPLETE);
         this.drain();
      }

      public void onError(Throwable var1) {
         this.current.lazySet(NotificationLite.COMPLETE);
         if (this.errors.addThrowable(var1)) {
            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onSubscribe(Disposable var1) {
         this.disposables.replace(var1);
      }

      public void onSuccess(T var1) {
         this.current.lazySet(var1);
         this.drain();
      }

      public void request(long var1) {
         if (SubscriptionHelper.validate(var1)) {
            BackpressureHelper.add(this.requested, var1);
            this.drain();
         }

      }
   }
}
