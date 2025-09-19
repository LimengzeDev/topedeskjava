package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.observers.BasicFuseableObserver;

public final class ObservableDoAfterNext<T> extends AbstractObservableWithUpstream<T, T> {
   final Consumer<? super T> onAfterNext;

   public ObservableDoAfterNext(ObservableSource<T> var1, Consumer<? super T> var2) {
      super(var1);
      this.onAfterNext = var2;
   }

   protected void subscribeActual(Observer<? super T> var1) {
      this.source.subscribe(new DoAfterObserver(var1, this.onAfterNext));
   }

   static final class DoAfterObserver<T> extends BasicFuseableObserver<T, T> {
      final Consumer<? super T> onAfterNext;

      DoAfterObserver(Observer<? super T> var1, Consumer<? super T> var2) {
         super(var1);
         this.onAfterNext = var2;
      }

      public void onNext(T var1) {
         this.downstream.onNext(var1);
         if (this.sourceMode == 0) {
            try {
               this.onAfterNext.accept(var1);
            } catch (Throwable var3) {
               this.fail(var3);
               return;
            }
         }

      }

      public T poll() throws Exception {
         Object var1 = this.qd.poll();
         if (var1 != null) {
            this.onAfterNext.accept(var1);
         }

         return var1;
      }

      public int requestFusion(int var1) {
         return this.transitiveBoundaryFusion(var1);
      }
   }
}
