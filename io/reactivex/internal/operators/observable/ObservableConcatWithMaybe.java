package io.reactivex.internal.operators.observable;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableConcatWithMaybe<T> extends AbstractObservableWithUpstream<T, T> {
   final MaybeSource<? extends T> other;

   public ObservableConcatWithMaybe(Observable<T> var1, MaybeSource<? extends T> var2) {
      super(var1);
      this.other = var2;
   }

   protected void subscribeActual(Observer<? super T> var1) {
      this.source.subscribe(new ConcatWithObserver(var1, this.other));
   }

   static final class ConcatWithObserver<T> extends AtomicReference<Disposable> implements Observer<T>, MaybeObserver<T>, Disposable {
      private static final long serialVersionUID = -1953724749712440952L;
      final Observer<? super T> downstream;
      boolean inMaybe;
      MaybeSource<? extends T> other;

      ConcatWithObserver(Observer<? super T> var1, MaybeSource<? extends T> var2) {
         this.downstream = var1;
         this.other = var2;
      }

      public void dispose() {
         DisposableHelper.dispose(this);
      }

      public boolean isDisposed() {
         return DisposableHelper.isDisposed((Disposable)this.get());
      }

      public void onComplete() {
         if (this.inMaybe) {
            this.downstream.onComplete();
         } else {
            this.inMaybe = true;
            DisposableHelper.replace(this, (Disposable)null);
            MaybeSource var1 = this.other;
            this.other = null;
            var1.subscribe(this);
         }

      }

      public void onError(Throwable var1) {
         this.downstream.onError(var1);
      }

      public void onNext(T var1) {
         this.downstream.onNext(var1);
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.setOnce(this, var1) && !this.inMaybe) {
            this.downstream.onSubscribe(this);
         }

      }

      public void onSuccess(T var1) {
         this.downstream.onNext(var1);
         this.downstream.onComplete();
      }
   }
}
