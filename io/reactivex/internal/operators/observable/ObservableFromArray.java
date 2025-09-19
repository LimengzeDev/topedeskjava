package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicQueueDisposable;

public final class ObservableFromArray<T> extends Observable<T> {
   final T[] array;

   public ObservableFromArray(T[] var1) {
      this.array = var1;
   }

   public void subscribeActual(Observer<? super T> var1) {
      FromArrayDisposable var2 = new FromArrayDisposable(var1, this.array);
      var1.onSubscribe(var2);
      if (!var2.fusionMode) {
         var2.run();
      }
   }

   static final class FromArrayDisposable<T> extends BasicQueueDisposable<T> {
      final T[] array;
      volatile boolean disposed;
      final Observer<? super T> downstream;
      boolean fusionMode;
      int index;

      FromArrayDisposable(Observer<? super T> var1, T[] var2) {
         this.downstream = var1;
         this.array = var2;
      }

      public void clear() {
         this.index = this.array.length;
      }

      public void dispose() {
         this.disposed = true;
      }

      public boolean isDisposed() {
         return this.disposed;
      }

      public boolean isEmpty() {
         boolean var1;
         if (this.index == this.array.length) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public T poll() {
         int var1 = this.index;
         Object[] var2 = this.array;
         if (var1 != var2.length) {
            this.index = var1 + 1;
            return ObjectHelper.requireNonNull(var2[var1], "The array element is null");
         } else {
            return null;
         }
      }

      public int requestFusion(int var1) {
         if ((var1 & 1) != 0) {
            this.fusionMode = true;
            return 1;
         } else {
            return 0;
         }
      }

      void run() {
         Object[] var4 = this.array;
         int var2 = var4.length;

         for(int var1 = 0; var1 < var2 && !this.isDisposed(); ++var1) {
            Object var3 = var4[var1];
            if (var3 == null) {
               Observer var5 = this.downstream;
               StringBuilder var6 = new StringBuilder();
               var6.append("The element at index ");
               var6.append(var1);
               var6.append(" is null");
               var5.onError(new NullPointerException(var6.toString()));
               return;
            }

            this.downstream.onNext(var3);
         }

         if (!this.isDisposed()) {
            this.downstream.onComplete();
         }

      }
   }
}
