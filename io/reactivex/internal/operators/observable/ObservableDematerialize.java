package io.reactivex.internal.operators.observable;

import io.reactivex.Notification;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

public final class ObservableDematerialize<T, R> extends AbstractObservableWithUpstream<T, R> {
   final Function<? super T, ? extends Notification<R>> selector;

   public ObservableDematerialize(ObservableSource<T> var1, Function<? super T, ? extends Notification<R>> var2) {
      super(var1);
      this.selector = var2;
   }

   public void subscribeActual(Observer<? super R> var1) {
      this.source.subscribe(new DematerializeObserver(var1, this.selector));
   }

   static final class DematerializeObserver<T, R> implements Observer<T>, Disposable {
      boolean done;
      final Observer<? super R> downstream;
      final Function<? super T, ? extends Notification<R>> selector;
      Disposable upstream;

      DematerializeObserver(Observer<? super R> var1, Function<? super T, ? extends Notification<R>> var2) {
         this.downstream = var1;
         this.selector = var2;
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
         if (this.done) {
            RxJavaPlugins.onError(var1);
         } else {
            this.done = true;
            this.downstream.onError(var1);
         }
      }

      public void onNext(T var1) {
         Notification var4;
         if (this.done) {
            if (var1 instanceof Notification) {
               var4 = (Notification)var1;
               if (var4.isOnError()) {
                  RxJavaPlugins.onError(var4.getError());
               }
            }

         } else {
            try {
               var4 = (Notification)ObjectHelper.requireNonNull(this.selector.apply(var1), "The selector returned a null Notification");
            } catch (Throwable var3) {
               Exceptions.throwIfFatal(var3);
               this.upstream.dispose();
               this.onError(var3);
               return;
            }

            if (var4.isOnError()) {
               this.upstream.dispose();
               this.onError(var4.getError());
            } else if (var4.isOnComplete()) {
               this.upstream.dispose();
               this.onComplete();
            } else {
               this.downstream.onNext(var4.getValue());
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
