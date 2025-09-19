package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.plugins.RxJavaPlugins;

public final class CompletableFromAction extends Completable {
   final Action run;

   public CompletableFromAction(Action var1) {
      this.run = var1;
   }

   protected void subscribeActual(CompletableObserver var1) {
      Disposable var2 = Disposables.empty();
      var1.onSubscribe(var2);

      try {
         this.run.run();
      } catch (Throwable var5) {
         Exceptions.throwIfFatal(var5);
         if (!var2.isDisposed()) {
            var1.onError(var5);
         } else {
            RxJavaPlugins.onError(var5);
         }

         return;
      }

      if (!var2.isDisposed()) {
         var1.onComplete();
      }

   }
}
