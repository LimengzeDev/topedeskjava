package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableOperator;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

public final class ObservableLift<R, T> extends AbstractObservableWithUpstream<T, R> {
   final ObservableOperator<? extends R, ? super T> operator;

   public ObservableLift(ObservableSource<T> var1, ObservableOperator<? extends R, ? super T> var2) {
      super(var1);
      this.operator = var2;
   }

   public void subscribeActual(Observer<? super R> var1) {
      label30: {
         NullPointerException var7;
         try {
            try {
               Observer var9 = this.operator.apply(var1);
               StringBuilder var8 = new StringBuilder();
               var8.append("Operator ");
               var8.append(this.operator);
               var8.append(" returned a null Observer");
               var1 = (Observer)ObjectHelper.requireNonNull(var9, var8.toString());
               break label30;
            } catch (NullPointerException var5) {
               var7 = var5;
            }
         } catch (Throwable var6) {
            Exceptions.throwIfFatal(var6);
            RxJavaPlugins.onError(var6);
            NullPointerException var2 = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            var2.initCause(var6);
            throw var2;
         }

         throw var7;
      }

      this.source.subscribe(var1);
   }
}
