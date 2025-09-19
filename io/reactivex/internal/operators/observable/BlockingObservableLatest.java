package io.reactivex.internal.operators.observable;

import io.reactivex.Notification;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

public final class BlockingObservableLatest<T> implements Iterable<T> {
   final ObservableSource<T> source;

   public BlockingObservableLatest(ObservableSource<T> var1) {
      this.source = var1;
   }

   public Iterator<T> iterator() {
      BlockingObservableLatestIterator var1 = new BlockingObservableLatestIterator();
      Observable.wrap(this.source).materialize().subscribe((Observer)var1);
      return var1;
   }

   static final class BlockingObservableLatestIterator<T> extends DisposableObserver<Notification<T>> implements Iterator<T> {
      Notification<T> iteratorNotification;
      final Semaphore notify = new Semaphore(0);
      final AtomicReference<Notification<T>> value = new AtomicReference();

      public boolean hasNext() {
         Notification var1 = this.iteratorNotification;
         if (var1 != null && var1.isOnError()) {
            throw ExceptionHelper.wrapOrThrow(this.iteratorNotification.getError());
         } else {
            if (this.iteratorNotification == null) {
               try {
                  BlockingHelper.verifyNonBlocking();
                  this.notify.acquire();
               } catch (InterruptedException var2) {
                  this.dispose();
                  this.iteratorNotification = Notification.createOnError(var2);
                  throw ExceptionHelper.wrapOrThrow(var2);
               }

               var1 = (Notification)this.value.getAndSet((Object)null);
               this.iteratorNotification = var1;
               if (var1.isOnError()) {
                  throw ExceptionHelper.wrapOrThrow(var1.getError());
               }
            }

            return this.iteratorNotification.isOnNext();
         }
      }

      public T next() {
         if (this.hasNext()) {
            Object var1 = this.iteratorNotification.getValue();
            this.iteratorNotification = null;
            return var1;
         } else {
            throw new NoSuchElementException();
         }
      }

      public void onComplete() {
      }

      public void onError(Throwable var1) {
         RxJavaPlugins.onError(var1);
      }

      public void onNext(Notification<T> var1) {
         boolean var2;
         if (this.value.getAndSet(var1) == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            this.notify.release();
         }

      }

      public void remove() {
         throw new UnsupportedOperationException("Read-only iterator.");
      }
   }
}
