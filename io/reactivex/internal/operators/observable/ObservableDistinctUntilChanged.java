package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Function;
import io.reactivex.internal.observers.BasicFuseableObserver;

public final class ObservableDistinctUntilChanged<T, K> extends AbstractObservableWithUpstream<T, T> {
   final BiPredicate<? super K, ? super K> comparer;
   final Function<? super T, K> keySelector;

   public ObservableDistinctUntilChanged(ObservableSource<T> var1, Function<? super T, K> var2, BiPredicate<? super K, ? super K> var3) {
      super(var1);
      this.keySelector = var2;
      this.comparer = var3;
   }

   protected void subscribeActual(Observer<? super T> var1) {
      this.source.subscribe(new DistinctUntilChangedObserver(var1, this.keySelector, this.comparer));
   }

   static final class DistinctUntilChangedObserver<T, K> extends BasicFuseableObserver<T, T> {
      final BiPredicate<? super K, ? super K> comparer;
      boolean hasValue;
      final Function<? super T, K> keySelector;
      K last;

      DistinctUntilChangedObserver(Observer<? super T> var1, Function<? super T, K> var2, BiPredicate<? super K, ? super K> var3) {
         super(var1);
         this.keySelector = var2;
         this.comparer = var3;
      }

      public void onNext(T var1) {
         if (!this.done) {
            if (this.sourceMode != 0) {
               this.downstream.onNext(var1);
            } else {
               label53: {
                  boolean var2;
                  try {
                     Object var3 = this.keySelector.apply(var1);
                     if (!this.hasValue) {
                        this.hasValue = true;
                        this.last = var3;
                        break label53;
                     }

                     var2 = this.comparer.test(this.last, var3);
                     this.last = var3;
                  } catch (Throwable var5) {
                     this.fail(var5);
                     return;
                  }

                  if (var2) {
                     return;
                  }
               }

               this.downstream.onNext(var1);
            }
         }
      }

      public T poll() throws Exception {
         while(true) {
            Object var1 = this.qd.poll();
            if (var1 == null) {
               return null;
            }

            Object var2 = this.keySelector.apply(var1);
            if (!this.hasValue) {
               this.hasValue = true;
               this.last = var2;
               return var1;
            }

            if (!this.comparer.test(this.last, var2)) {
               this.last = var2;
               return var1;
            }

            this.last = var2;
         }
      }

      public int requestFusion(int var1) {
         return this.transitiveBoundaryFusion(var1);
      }
   }
}
