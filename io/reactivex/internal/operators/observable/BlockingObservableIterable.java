package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public final class BlockingObservableIterable<T> implements Iterable<T> {
   final int bufferSize;
   final ObservableSource<? extends T> source;

   public BlockingObservableIterable(ObservableSource<? extends T> var1, int var2) {
      this.source = var1;
      this.bufferSize = var2;
   }

   public Iterator<T> iterator() {
      BlockingObservableIterator var1 = new BlockingObservableIterator(this.bufferSize);
      this.source.subscribe(var1);
      return var1;
   }

   static final class BlockingObservableIterator<T> extends AtomicReference<Disposable> implements Observer<T>, Iterator<T>, Disposable {
      private static final long serialVersionUID = 6695226475494099826L;
      final Condition condition;
      volatile boolean done;
      volatile Throwable error;
      final Lock lock;
      final SpscLinkedArrayQueue<T> queue;

      BlockingObservableIterator(int var1) {
         this.queue = new SpscLinkedArrayQueue(var1);
         ReentrantLock var2 = new ReentrantLock();
         this.lock = var2;
         this.condition = var2.newCondition();
      }

      public void dispose() {
         DisposableHelper.dispose(this);
         this.signalConsumer();
      }

      public boolean hasNext() {
         Throwable var3;
         label128:
         while(!this.isDisposed()) {
            boolean var2 = this.done;
            boolean var1 = this.queue.isEmpty();
            if (var2) {
               var3 = this.error;
               if (var3 != null) {
                  throw ExceptionHelper.wrapOrThrow(var3);
               }

               if (var1) {
                  return false;
               }
            }

            if (var1) {
               InterruptedException var10000;
               label121: {
                  boolean var10001;
                  try {
                     BlockingHelper.verifyNonBlocking();
                     this.lock.lock();
                  } catch (InterruptedException var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label121;
                  }

                  while(true) {
                     boolean var8 = false;

                     try {
                        var8 = true;
                        if (!this.done) {
                           if (this.queue.isEmpty()) {
                              if (!this.isDisposed()) {
                                 this.condition.await();
                                 var8 = false;
                                 continue;
                              }

                              var8 = false;
                           } else {
                              var8 = false;
                           }
                        } else {
                           var8 = false;
                        }
                     } finally {
                        if (var8) {
                           try {
                              this.lock.unlock();
                           } catch (InterruptedException var9) {
                              var10000 = var9;
                              var10001 = false;
                              break;
                           }
                        }
                     }

                     try {
                        this.lock.unlock();
                        continue label128;
                     } catch (InterruptedException var10) {
                        var10000 = var10;
                        var10001 = false;
                        break;
                     }
                  }
               }

               InterruptedException var13 = var10000;
               DisposableHelper.dispose(this);
               this.signalConsumer();
               throw ExceptionHelper.wrapOrThrow(var13);
            }

            return true;
         }

         var3 = this.error;
         if (var3 == null) {
            return false;
         } else {
            throw ExceptionHelper.wrapOrThrow(var3);
         }
      }

      public boolean isDisposed() {
         return DisposableHelper.isDisposed((Disposable)this.get());
      }

      public T next() {
         if (this.hasNext()) {
            return this.queue.poll();
         } else {
            throw new NoSuchElementException();
         }
      }

      public void onComplete() {
         this.done = true;
         this.signalConsumer();
      }

      public void onError(Throwable var1) {
         this.error = var1;
         this.done = true;
         this.signalConsumer();
      }

      public void onNext(T var1) {
         this.queue.offer(var1);
         this.signalConsumer();
      }

      public void onSubscribe(Disposable var1) {
         DisposableHelper.setOnce(this, var1);
      }

      public void remove() {
         throw new UnsupportedOperationException("remove");
      }

      void signalConsumer() {
         this.lock.lock();

         try {
            this.condition.signalAll();
         } finally {
            this.lock.unlock();
         }

      }
   }
}
