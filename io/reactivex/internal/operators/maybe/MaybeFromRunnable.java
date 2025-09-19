package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

public final class MaybeFromRunnable<T> extends Maybe<T> implements Callable<T> {
   final Runnable runnable;

   public MaybeFromRunnable(Runnable var1) {
      this.runnable = var1;
   }

   public T call() throws Exception {
      this.runnable.run();
      return null;
   }

   protected void subscribeActual(MaybeObserver<? super T> var1) {
      Disposable var2 = Disposables.empty();
      var1.onSubscribe(var2);
      if (!var2.isDisposed()) {
         try {
            this.runnable.run();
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
}
