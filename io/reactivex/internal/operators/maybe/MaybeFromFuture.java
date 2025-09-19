package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public final class MaybeFromFuture<T> extends Maybe<T> {
   final Future<? extends T> future;
   final long timeout;
   final TimeUnit unit;

   public MaybeFromFuture(Future<? extends T> var1, long var2, TimeUnit var4) {
      this.future = var1;
      this.timeout = var2;
      this.unit = var4;
   }

   protected void subscribeActual(MaybeObserver<? super T> var1) {
      Disposable var6 = Disposables.empty();
      var1.onSubscribe(var6);
      if (!var6.isDisposed()) {
         Object var4;
         label169: {
            Throwable var10000;
            label160: {
               boolean var10001;
               long var2;
               try {
                  var2 = this.timeout;
               } catch (Throwable var18) {
                  var10000 = var18;
                  var10001 = false;
                  break label160;
               }

               if (var2 <= 0L) {
                  label154:
                  try {
                     var4 = this.future.get();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label154;
                  }
               } else {
                  label156:
                  try {
                     var4 = this.future.get(var2, this.unit);
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label156;
                  }
               }
               break label169;
            }

            Throwable var19 = var10000;
            Throwable var5 = var19;
            if (var19 instanceof ExecutionException) {
               var5 = var19.getCause();
            }

            Exceptions.throwIfFatal(var5);
            if (!var6.isDisposed()) {
               var1.onError(var5);
            }

            return;
         }

         if (!var6.isDisposed()) {
            if (var4 == null) {
               var1.onComplete();
            } else {
               var1.onSuccess(var4);
            }
         }
      }

   }
}
