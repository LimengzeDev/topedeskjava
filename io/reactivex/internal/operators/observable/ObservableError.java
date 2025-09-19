package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

public final class ObservableError<T> extends Observable<T> {
   final Callable<? extends Throwable> errorSupplier;

   public ObservableError(Callable<? extends Throwable> var1) {
      this.errorSupplier = var1;
   }

   public void subscribeActual(Observer<? super T> var1) {
      Throwable var2;
      label20:
      try {
         var2 = (Throwable)ObjectHelper.requireNonNull(this.errorSupplier.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
      } catch (Throwable var4) {
         var2 = var4;
         Exceptions.throwIfFatal(var4);
         break label20;
      }

      EmptyDisposable.error(var2, var1);
   }
}
