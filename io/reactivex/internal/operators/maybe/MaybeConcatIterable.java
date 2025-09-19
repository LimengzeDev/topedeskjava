package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class MaybeConcatIterable<T> extends Flowable<T> {
   final Iterable<? extends MaybeSource<? extends T>> sources;

   public MaybeConcatIterable(Iterable<? extends MaybeSource<? extends T>> var1) {
      this.sources = var1;
   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      Iterator var2;
      try {
         var2 = (Iterator)ObjectHelper.requireNonNull(this.sources.iterator(), "The sources Iterable returned a null Iterator");
      } catch (Throwable var4) {
         Exceptions.throwIfFatal(var4);
         EmptySubscription.error(var4, var1);
         return;
      }

      ConcatMaybeObserver var5 = new ConcatMaybeObserver(var1, var2);
      var1.onSubscribe(var5);
      var5.drain();
   }

   static final class ConcatMaybeObserver<T> extends AtomicInteger implements MaybeObserver<T>, Subscription {
      private static final long serialVersionUID = 3520831347801429610L;
      final AtomicReference<Object> current;
      final SequentialDisposable disposables;
      final Subscriber<? super T> downstream;
      long produced;
      final AtomicLong requested;
      final Iterator<? extends MaybeSource<? extends T>> sources;

      ConcatMaybeObserver(Subscriber<? super T> var1, Iterator<? extends MaybeSource<? extends T>> var2) {
         this.downstream = var1;
         this.sources = var2;
         this.requested = new AtomicLong();
         this.disposables = new SequentialDisposable();
         this.current = new AtomicReference(NotificationLite.COMPLETE);
      }

      public void cancel() {
         this.disposables.dispose();
      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            AtomicReference var6 = this.current;
            Subscriber var5 = this.downstream;
            SequentialDisposable var7 = this.disposables;

            do {
               if (var7.isDisposed()) {
                  var6.lazySet((Object)null);
                  return;
               }

               Object var8 = var6.get();
               if (var8 != null) {
                  NotificationLite var9 = NotificationLite.COMPLETE;
                  boolean var1 = true;
                  if (var8 != var9) {
                     long var3 = this.produced;
                     if (var3 != this.requested.get()) {
                        this.produced = var3 + 1L;
                        var6.lazySet((Object)null);
                        var5.onNext(var8);
                     } else {
                        var1 = false;
                     }
                  } else {
                     var6.lazySet((Object)null);
                  }

                  if (var1 && !var7.isDisposed()) {
                     boolean var2;
                     try {
                        var2 = this.sources.hasNext();
                     } catch (Throwable var15) {
                        Exceptions.throwIfFatal(var15);
                        var5.onError(var15);
                        return;
                     }

                     if (var2) {
                        MaybeSource var16;
                        try {
                           var16 = (MaybeSource)ObjectHelper.requireNonNull(this.sources.next(), "The source Iterator returned a null MaybeSource");
                        } catch (Throwable var14) {
                           Exceptions.throwIfFatal(var14);
                           var5.onError(var14);
                           return;
                        }

                        var16.subscribe(this);
                     } else {
                        var5.onComplete();
                     }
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
         this.downstream.onError(var1);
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
