package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;

public final class SingleDoOnEvent<T> extends Single<T> {
   final BiConsumer<? super T, ? super Throwable> onEvent;
   final SingleSource<T> source;

   public SingleDoOnEvent(SingleSource<T> var1, BiConsumer<? super T, ? super Throwable> var2) {
      this.source = var1;
      this.onEvent = var2;
   }

   protected void subscribeActual(SingleObserver<? super T> var1) {
      this.source.subscribe(new DoOnEvent(this, var1));
   }

   final class DoOnEvent implements SingleObserver<T> {
      private final SingleObserver<? super T> downstream;
      final SingleDoOnEvent this$0;

      DoOnEvent(SingleDoOnEvent var1, SingleObserver var2) {
         this.this$0 = var1;
         this.downstream = var2;
      }

      public void onError(Throwable var1) {
         label20:
         try {
            this.this$0.onEvent.accept((Object)null, var1);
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
         try {
            this.this$0.onEvent.accept(var1, (Object)null);
         } catch (Throwable var3) {
            Exceptions.throwIfFatal(var3);
            this.downstream.onError(var3);
            return;
         }

         this.downstream.onSuccess(var1);
      }
   }
}
