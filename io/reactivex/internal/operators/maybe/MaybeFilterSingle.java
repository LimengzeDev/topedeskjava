package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;

public final class MaybeFilterSingle<T> extends Maybe<T> {
   final Predicate<? super T> predicate;
   final SingleSource<T> source;

   public MaybeFilterSingle(SingleSource<T> var1, Predicate<? super T> var2) {
      this.source = var1;
      this.predicate = var2;
   }

   protected void subscribeActual(MaybeObserver<? super T> var1) {
      this.source.subscribe(new FilterMaybeObserver(var1, this.predicate));
   }

   static final class FilterMaybeObserver<T> implements SingleObserver<T>, Disposable {
      final MaybeObserver<? super T> downstream;
      final Predicate<? super T> predicate;
      Disposable upstream;

      FilterMaybeObserver(MaybeObserver<? super T> var1, Predicate<? super T> var2) {
         this.downstream = var1;
         this.predicate = var2;
      }

      public void dispose() {
         Disposable var1 = this.upstream;
         this.upstream = DisposableHelper.DISPOSED;
         var1.dispose();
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
         boolean var2;
         try {
            var2 = this.predicate.test(var1);
         } catch (Throwable var4) {
            Exceptions.throwIfFatal(var4);
            this.downstream.onError(var4);
            return;
         }

         if (var2) {
            this.downstream.onSuccess(var1);
         } else {
            this.downstream.onComplete();
         }

      }
   }
}
