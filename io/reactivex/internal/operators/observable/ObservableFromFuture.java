package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public final class ObservableFromFuture<T> extends Observable<T> {
   final Future<? extends T> future;
   final long timeout;
   final TimeUnit unit;

   public ObservableFromFuture(Future<? extends T> var1, long var2, TimeUnit var4) {
      this.future = var1;
      this.timeout = var2;
      this.unit = var4;
   }

   public void subscribeActual(Observer<? super T> var1) {
      DeferredScalarDisposable var3 = new DeferredScalarDisposable(var1);
      var1.onSubscribe(var3);
      if (!var3.isDisposed()) {
         Object var24;
         label194: {
            Throwable var10000;
            label190: {
               boolean var10001;
               TimeUnit var2;
               try {
                  var2 = this.unit;
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label190;
               }

               if (var2 != null) {
                  try {
                     var24 = this.future.get(this.timeout, var2);
                  } catch (Throwable var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label190;
                  }
               } else {
                  try {
                     var24 = this.future.get();
                  } catch (Throwable var21) {
                     var10000 = var21;
                     var10001 = false;
                     break label190;
                  }
               }

               label176:
               try {
                  var24 = ObjectHelper.requireNonNull(var24, "Future returned null");
                  break label194;
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label176;
               }
            }

            Throwable var25 = var10000;
            Exceptions.throwIfFatal(var25);
            if (!var3.isDisposed()) {
               var1.onError(var25);
            }

            return;
         }

         var3.complete(var24);
      }

   }
}
