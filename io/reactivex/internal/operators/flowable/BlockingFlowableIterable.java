package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.reactivestreams.Subscription;

public final class BlockingFlowableIterable<T> implements Iterable<T> {
   final int bufferSize;
   final Flowable<T> source;

   public BlockingFlowableIterable(Flowable<T> var1, int var2) {
      this.source = var1;
      this.bufferSize = var2;
   }

   public Iterator<T> iterator() {
      BlockingFlowableIterator var1 = new BlockingFlowableIterator(this.bufferSize);
      this.source.subscribe((FlowableSubscriber)var1);
      return var1;
   }

   static final class BlockingFlowableIterator<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Iterator<T>, Runnable, Disposable {
      private static final long serialVersionUID = 6695226475494099826L;
      final long batchSize;
      final Condition condition;
      volatile boolean done;
      volatile Throwable error;
      final long limit;
      final Lock lock;
      long produced;
      final SpscArrayQueue<T> queue;

      BlockingFlowableIterator(int var1) {
         this.queue = new SpscArrayQueue(var1);
         this.batchSize = (long)var1;
         this.limit = (long)(var1 - (var1 >> 2));
         ReentrantLock var2 = new ReentrantLock();
         this.lock = var2;
         this.condition = var2.newCondition();
      }

      public void dispose() {
         SubscriptionHelper.cancel(this);
         this.signalConsumer();
      }

      public boolean hasNext() {
         Throwable var3;
         for(; !this.isDisposed(); this.lock.unlock()) {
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

            if (!var1) {
               return true;
            }

            BlockingHelper.verifyNonBlocking();
            this.lock.lock();

            while(true) {
               boolean var6 = false;

               try {
                  var6 = true;
                  if (!this.done) {
                     if (this.queue.isEmpty()) {
                        if (!this.isDisposed()) {
                           this.condition.await();
                           var6 = false;
                           continue;
                        }

                        var6 = false;
                        break;
                     }

                     var6 = false;
                     break;
                  }

                  var6 = false;
                  break;
               } catch (InterruptedException var7) {
                  this.run();
                  throw ExceptionHelper.wrapOrThrow(var7);
               } finally {
                  if (var6) {
                     this.lock.unlock();
                  }
               }
            }
         }

         var3 = this.error;
         if (var3 == null) {
            return false;
         } else {
            throw ExceptionHelper.wrapOrThrow(var3);
         }
      }

      public boolean isDisposed() {
         boolean var1;
         if (this.get() == SubscriptionHelper.CANCELLED) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public T next() {
         if (this.hasNext()) {
            Object var3 = this.queue.poll();
            long var1 = this.produced + 1L;
            if (var1 == this.limit) {
               this.produced = 0L;
               ((Subscription)this.get()).request(var1);
            } else {
               this.produced = var1;
            }

            return var3;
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
         if (!this.queue.offer(var1)) {
            SubscriptionHelper.cancel(this);
            this.onError(new MissingBackpressureException("Queue full?!"));
         } else {
            this.signalConsumer();
         }

      }

      public void onSubscribe(Subscription var1) {
         SubscriptionHelper.setOnce(this, var1, this.batchSize);
      }

      public void remove() {
         throw new UnsupportedOperationException("remove");
      }

      public void run() {
         SubscriptionHelper.cancel(this);
         this.signalConsumer();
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
