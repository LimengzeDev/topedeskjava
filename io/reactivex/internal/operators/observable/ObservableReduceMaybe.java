package io.reactivex.internal.operators.observable;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

public final class ObservableReduceMaybe<T> extends Maybe<T> {
   final BiFunction<T, T, T> reducer;
   final ObservableSource<T> source;

   public ObservableReduceMaybe(ObservableSource<T> var1, BiFunction<T, T, T> var2) {
      this.source = var1;
      this.reducer = var2;
   }

   protected void subscribeActual(MaybeObserver<? super T> var1) {
      this.source.subscribe(new ReduceObserver(var1, this.reducer));
   }

   static final class ReduceObserver<T> implements Observer<T>, Disposable {
      boolean done;
      final MaybeObserver<? super T> downstream;
      final BiFunction<T, T, T> reducer;
      Disposable upstream;
      T value;

      ReduceObserver(MaybeObserver<? super T> var1, BiFunction<T, T, T> var2) {
         this.downstream = var1;
         this.reducer = var2;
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
            Object var1 = this.value;
            this.value = null;
            if (var1 != null) {
               this.downstream.onSuccess(var1);
            } else {
               this.downstream.onComplete();
            }

         }
      }

      public void onError(Throwable var1) {
         if (this.done) {
            RxJavaPlugins.onError(var1);
         } else {
            this.done = true;
            this.value = null;
            this.downstream.onError(var1);
         }
      }

      public void onNext(T var1) {
         if (!this.done) {
            Object var2 = this.value;
            if (var2 == null) {
               this.value = var1;
            } else {
               try {
                  this.value = ObjectHelper.requireNonNull(this.reducer.apply(var2, var1), "The reducer returned a null value");
               } catch (Throwable var4) {
                  Exceptions.throwIfFatal(var4);
                  this.upstream.dispose();
                  this.onError(var4);
                  return;
               }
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
