package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;

public final class SingleDoOnError<T> extends Single<T> {
   final Consumer<? super Throwable> onError;
   final SingleSource<T> source;

   public SingleDoOnError(SingleSource<T> var1, Consumer<? super Throwable> var2) {
      this.source = var1;
      this.onError = var2;
   }

   protected void subscribeActual(SingleObserver<? super T> var1) {
      this.source.subscribe(new DoOnError(this, var1));
   }

   final class DoOnError implements SingleObserver<T> {
      private final SingleObserver<? super T> downstream;
      final SingleDoOnError this$0;

      DoOnError(SingleDoOnError var1, SingleObserver var2) {
         this.this$0 = var1;
         this.downstream = var2;
      }

      public void onError(Throwable var1) {
         label20:
         try {
            this.this$0.onError.accept(var1);
         } catch (Throwable var4) {
            Exceptions.throwIfFatal(var4);
            var1 = new CompositeException(new Throwable[]{(Throwable)var1, var4});
            break label20;
         }

         this.downstream.onError((Throwable)var1);
      }

      public void onSubscribe(Disposable var1) {
         this.downstream.onSubscribe(var1);
      }

      public void onSuccess(T var1) {
         this.downstream.onSuccess(var1);
      }
   }
}
