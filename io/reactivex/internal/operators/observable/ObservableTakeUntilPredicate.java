package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

public final class ObservableTakeUntilPredicate<T> extends AbstractObservableWithUpstream<T, T> {
   final Predicate<? super T> predicate;

   public ObservableTakeUntilPredicate(ObservableSource<T> var1, Predicate<? super T> var2) {
      super(var1);
      this.predicate = var2;
   }

   public void subscribeActual(Observer<? super T> var1) {
      this.source.subscribe(new TakeUntilPredicateObserver(var1, this.predicate));
   }

   static final class TakeUntilPredicateObserver<T> implements Observer<T>, Disposable {
      boolean done;
      final Observer<? super T> downstream;
      final Predicate<? super T> predicate;
      Disposable upstream;

      TakeUntilPredicateObserver(Observer<? super T> var1, Predicate<? super T> var2) {
         this.downstream = var1;
         this.predicate = var2;
      }

      public void dispose() {
         this.upstream.dispose();
      }

      public boolean isDisposed() {
         return this.upstream.isDisposed();
      }

      public void onComplete() {
         if (!this.done) {
            this.done = true;
            this.downstream.onComplete();
         }

      }

      public void onError(Throwable var1) {
         if (!this.done) {
            this.done = true;
            this.downstream.onError(var1);
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         if (!this.done) {
            this.downstream.onNext(var1);

            boolean var2;
            try {
               var2 = this.predicate.test(var1);
            } catch (Throwable var4) {
               Exceptions.throwIfFatal(var4);
               this.upstream.dispose();
               this.onError(var4);
               return;
            }

            if (var2) {
               this.done = true;
               this.upstream.dispose();
               this.downstream.onComplete();
            }
         }

      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }
   }
}
