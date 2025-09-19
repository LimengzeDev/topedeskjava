package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.DefaultObserver;
import java.util.NoSuchElementException;

public final class BlockingObservableMostRecent<T> implements Iterable<T> {
   final T initialValue;
   final ObservableSource<T> source;

   public BlockingObservableMostRecent(ObservableSource<T> var1, T var2) {
      this.source = var1;
      this.initialValue = var2;
   }

   public java.util.Iterator<T> iterator() {
      MostRecentObserver var1 = new MostRecentObserver(this.initialValue);
      this.source.subscribe(var1);
      return var1.getIterable();
   }

   static final class MostRecentObserver<T> extends DefaultObserver<T> {
      volatile Object value;

      MostRecentObserver(T var1) {
         this.value = NotificationLite.next(var1);
      }

      public MostRecentObserver<T>.Iterator getIterable() {
         return new Iterator(this);
      }

      public void onComplete() {
         this.value = NotificationLite.complete();
      }

      public void onError(Throwable var1) {
         this.value = NotificationLite.error(var1);
      }

      public void onNext(T var1) {
         this.value = NotificationLite.next(var1);
      }

      final class Iterator implements java.util.Iterator<T> {
         private Object buf;
         final MostRecentObserver this$0;

         Iterator(MostRecentObserver var1) {
            this.this$0 = var1;
         }

         public boolean hasNext() {
            Object var1 = this.this$0.value;
            this.buf = var1;
            return NotificationLite.isComplete(var1) ^ true;
         }

         public T next() {
            Object var1;
            try {
               if (this.buf == null) {
                  this.buf = this.this$0.value;
               }

               if (NotificationLite.isComplete(this.buf)) {
                  NoSuchElementException var4 = new NoSuchElementException();
                  throw var4;
               }

               if (NotificationLite.isError(this.buf)) {
                  throw ExceptionHelper.wrapOrThrow(NotificationLite.getError(this.buf));
               }

               var1 = NotificationLite.getValue(this.buf);
            } finally {
               this.buf = null;
            }

            return var1;
         }

         public void remove() {
            throw new UnsupportedOperationException("Read only iterator");
         }
      }
   }
}
