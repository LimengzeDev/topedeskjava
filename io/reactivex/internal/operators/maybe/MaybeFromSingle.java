package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.HasUpstreamSingleSource;

public final class MaybeFromSingle<T> extends Maybe<T> implements HasUpstreamSingleSource<T> {
   final SingleSource<T> source;

   public MaybeFromSingle(SingleSource<T> var1) {
      this.source = var1;
   }

   public SingleSource<T> source() {
      return this.source;
   }

   protected void subscribeActual(MaybeObserver<? super T> var1) {
      this.source.subscribe(new FromSingleObserver(var1));
   }

   static final class FromSingleObserver<T> implements SingleObserver<T>, Disposable {
      final MaybeObserver<? super T> downstream;
      Disposable upstream;

      FromSingleObserver(MaybeObserver<? super T> var1) {
         this.downstream = var1;
      }

      public void dispose() {
         this.upstream.dispose();
         this.upstream = DisposableHelper.DISPOSED;
      }

      public boolean isDisposed() {
         return this.upstream.isDisposed();
      }

      public void onError(Throwable var1) {
         this.upstream = DisposableHelper.DISPOSED;
         this.downstream.onError(var1);
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }

      public void onSuccess(T var1) {
         this.upstream = DisposableHelper.DISPOSED;
         this.downstream.onSuccess(var1);
      }
   }
}
