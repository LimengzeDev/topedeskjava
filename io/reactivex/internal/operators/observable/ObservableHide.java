package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

public final class ObservableHide<T> extends AbstractObservableWithUpstream<T, T> {
   public ObservableHide(ObservableSource<T> var1) {
      super(var1);
   }

   protected void subscribeActual(Observer<? super T> var1) {
      this.source.subscribe(new HideDisposable(var1));
   }

   static final class HideDisposable<T> implements Observer<T>, Disposable {
      final Observer<? super T> downstream;
      Disposable upstream;

      HideDisposable(Observer<? super T> var1) {
         this.downstream = var1;
      }

      public void dispose() {
         this.upstream.dispose();
      }

      public boolean isDisposed() {
         return this.upstream.isDisposed();
      }

      public void onComplete() {
         this.downstream.onComplete();
      }

      public void onError(Throwable var1) {
         this.downstream.onError(var1);
      }

      public void onNext(T var1) {
         this.downstream.onNext(var1);
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }
   }
}
