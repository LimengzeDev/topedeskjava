package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicQueueDisposable;
import java.util.Iterator;

public final class ObservableFromIterable<T> extends Observable<T> {
   final Iterable<? extends T> source;

   public ObservableFromIterable(Iterable<? extends T> var1) {
      this.source = var1;
   }

   public void subscribeActual(Observer<? super T> var1) {
      Iterator var3;
      try {
         var3 = this.source.iterator();
      } catch (Throwable var9) {
         Exceptions.throwIfFatal(var9);
         EmptyDisposable.error(var9, var1);
         return;
      }

      boolean var2;
      try {
         var2 = var3.hasNext();
      } catch (Throwable var8) {
         Exceptions.throwIfFatal(var8);
         EmptyDisposable.error(var8, var1);
         return;
      }

      if (!var2) {
         EmptyDisposable.complete(var1);
      } else {
         FromIterableDisposable var10 = new FromIterableDisposable(var1, var3);
         var1.onSubscribe(var10);
         if (!var10.fusionMode) {
            var10.run();
         }

      }
   }

   static final class FromIterableDisposable<T> extends BasicQueueDisposable<T> {
      boolean checkNext;
      volatile boolean disposed;
      boolean done;
      final Observer<? super T> downstream;
      boolean fusionMode;
      final Iterator<? extends T> it;

      FromIterableDisposable(Observer<? super T> var1, Iterator<? extends T> var2) {
         this.downstream = var1;
         this.it = var2;
      }

      public void clear() {
         this.done = true;
      }

      public void dispose() {
         this.disposed = true;
      }

      public boolean isDisposed() {
         return this.disposed;
      }

      public boolean isEmpty() {
         return this.done;
      }

      public T poll() {
         if (this.done) {
            return null;
         } else {
            if (this.checkNext) {
               if (!this.it.hasNext()) {
                  this.done = true;
                  return null;
               }
            } else {
               this.checkNext = true;
            }

            return ObjectHelper.requireNonNull(this.it.next(), "The iterator returned a null value");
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
         boolean var1;
         do {
            if (this.isDisposed()) {
               return;
            }

            Object var2;
            try {
               var2 = ObjectHelper.requireNonNull(this.it.next(), "The iterator returned a null value");
            } catch (Throwable var8) {
               Exceptions.throwIfFatal(var8);
               this.downstream.onError(var8);
               return;
            }

            this.downstream.onNext(var2);
            if (this.isDisposed()) {
               return;
            }

            try {
               var1 = this.it.hasNext();
            } catch (Throwable var7) {
               Exceptions.throwIfFatal(var7);
               this.downstream.onError(var7);
               return;
            }
         } while(var1);

         if (!this.isDisposed()) {
            this.downstream.onComplete();
         }

      }
   }
}
