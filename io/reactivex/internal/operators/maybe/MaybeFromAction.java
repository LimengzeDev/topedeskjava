package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

public final class MaybeFromAction<T> extends Maybe<T> implements Callable<T> {
   final Action action;

   public MaybeFromAction(Action var1) {
      this.action = var1;
   }

   public T call() throws Exception {
      this.action.run();
      return null;
   }

   protected void subscribeActual(MaybeObserver<? super T> var1) {
      Disposable var3 = Disposables.empty();
      var1.onSubscribe(var3);
      if (!var3.isDisposed()) {
         try {
            this.action.run();
         } catch (Throwable var5) {
            Exceptions.throwIfFatal(var5);
            if (!var3.isDisposed()) {
               var1.onError(var5);
            } else {
               RxJavaPlugins.onError(var5);
            }

            return;
         }

         if (!var3.isDisposed()) {
            var1.onComplete();
         }
      }

   }
}
