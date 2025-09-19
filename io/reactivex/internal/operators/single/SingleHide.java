package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

public final class SingleHide<T> extends Single<T> {
   final SingleSource<? extends T> source;

   public SingleHide(SingleSource<? extends T> var1) {
      this.source = var1;
   }

   protected void subscribeActual(SingleObserver<? super T> var1) {
      this.source.subscribe(new HideSingleObserver(var1));
   }

   static final class HideSingleObserver<T> implements SingleObserver<T>, Disposable {
      final SingleObserver<? super T> downstream;
      Disposable upstream;

      HideSingleObserver(SingleObserver<? super T> var1) {
         this.downstream = var1;
      }

      public void dispose() {
         this.upstream.dispose();
      }

      public boolean isDisposed() {
         return this.upstream.isDisposed();
      }

      public void onError(Throwable var1) {
         this.downstream.onError(var1);
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }

      public void onSuccess(T var1) {
         this.downstream.onSuccess(var1);
      }
   }
}
