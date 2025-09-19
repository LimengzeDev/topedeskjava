package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.reactivestreams.Subscriber;

public final class MaybeMergeArray<T> extends Flowable<T> {
   final MaybeSource<? extends T>[] sources;

   public MaybeMergeArray(MaybeSource<? extends T>[] var1) {
      this.sources = var1;
   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      MaybeSource[] var5 = this.sources;
      int var2 = var5.length;
      Object var4;
      if (var2 <= bufferSize()) {
         var4 = new MpscFillOnceSimpleQueue(var2);
      } else {
         var4 = new ClqSimpleQueue();
      }

      MergeMaybeObserver var8 = new MergeMaybeObserver(var1, var2, (SimpleQueueWithConsumerIndex)var4);
      var1.onSubscribe(var8);
      AtomicThrowable var7 = var8.error;
      int var3 = var5.length;

      for(var2 = 0; var2 < var3; ++var2) {
         MaybeSource var6 = var5[var2];
         if (var8.isCancelled() || var7.get() != null) {
            break;
         }

         var6.subscribe(var8);
      }

   }

   static final class ClqSimpleQueue<T> extends ConcurrentLinkedQueue<T> implements SimpleQueueWithConsumerIndex<T> {
      private static final long serialVersionUID = -4025173261791142821L;
      int consumerIndex;
      final AtomicInteger producerIndex = new AtomicInteger();

      public int consumerIndex() {
         return this.consumerIndex;
      }

      public void drop() {
         this.poll();
      }

      public boolean offer(T var1) {
         this.producerIndex.getAndIncrement();
         return super.offer(var1);
      }

      public boolean offer(T var1, T var2) {
         throw new UnsupportedOperationException();
      }

      public T poll() {
         Object var1 = super.poll();
         if (var1 != null) {
            ++this.consumerIndex;
         }

         return var1;
      }

      public int producerIndex() {
         return this.producerIndex.get();
      }
   }

   static final class MergeMaybeObserver<T> extends BasicIntQueueSubscription<T> implements MaybeObserver<T> {
      private static final long serialVersionUID = -660395290758764731L;
      volatile boolean cancelled;
      long consumed;
      final Subscriber<? super T> downstream;
      final AtomicThrowable error;
      boolean outputFused;
      final SimpleQueueWithConsumerIndex<Object> queue;
      final AtomicLong requested;
      final CompositeDisposable set;
      final int sourceCount;

      MergeMaybeObserver(Subscriber<? super T> var1, int var2, SimpleQueueWithConsumerIndex<Object> var3) {
         this.downstream = var1;
         this.sourceCount = var2;
         this.set = new CompositeDisposable();
         this.requested = new AtomicLong();
         this.error = new AtomicThrowable();
         this.queue = var3;
      }

      public void cancel() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.set.dispose();
            if (this.getAndIncrement() == 0) {
               this.queue.clear();
            }
         }

      }

      public void clear() {
         this.queue.clear();
      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            if (this.outputFused) {
               this.drainFused();
            } else {
               this.drainNormal();
            }

         }
      }

      void drainFused() {
         Subscriber var3 = this.downstream;
         SimpleQueueWithConsumerIndex var4 = this.queue;
         int var1 = 1;

         while(!this.cancelled) {
            Throwable var5 = (Throwable)this.error.get();
            if (var5 != null) {
               var4.clear();
               var3.onError(var5);
               return;
            }

            boolean var2;
            if (var4.producerIndex() == this.sourceCount) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (!var4.isEmpty()) {
               var3.onNext((Object)null);
            }

            if (var2) {
               var3.onComplete();
               return;
            }

            int var6 = this.addAndGet(-var1);
            var1 = var6;
            if (var6 == 0) {
               return;
            }
         }

         var4.clear();
      }

      void drainNormal() {
         Subscriber var8 = this.downstream;
         SimpleQueueWithConsumerIndex var9 = this.queue;
         long var3 = this.consumed;
         int var1 = 1;

         int var2;
         do {
            long var5 = this.requested.get();

            while(true) {
               long var10;
               var2 = (var10 = var3 - var5) == 0L ? 0 : (var10 < 0L ? -1 : 1);
               if (var2 == 0) {
                  break;
               }

               if (this.cancelled) {
                  var9.clear();
                  return;
               }

               if ((Throwable)this.error.get() != null) {
                  var9.clear();
                  var8.onError(this.error.terminate());
                  return;
               }

               if (var9.consumerIndex() == this.sourceCount) {
                  var8.onComplete();
                  return;
               }

               Object var7 = var9.poll();
               if (var7 == null) {
                  break;
               }

               if (var7 != NotificationLite.COMPLETE) {
                  var8.onNext(var7);
                  ++var3;
               }
            }

            if (var2 == 0) {
               if ((Throwable)this.error.get() != null) {
                  var9.clear();
                  var8.onError(this.error.terminate());
                  return;
               }

               while(var9.peek() == NotificationLite.COMPLETE) {
                  var9.drop();
               }

               if (var9.consumerIndex() == this.sourceCount) {
                  var8.onComplete();
                  return;
               }
            }

            this.consumed = var3;
            var2 = this.addAndGet(-var1);
            var1 = var2;
         } while(var2 != 0);

      }

      boolean isCancelled() {
         return this.cancelled;
      }

      public boolean isEmpty() {
         return this.queue.isEmpty();
      }

      public void onComplete() {
         this.queue.offer(NotificationLite.COMPLETE);
         this.drain();
      }

      public void onError(Throwable var1) {
         if (this.error.addThrowable(var1)) {
            this.set.dispose();
            this.queue.offer(NotificationLite.COMPLETE);
            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onSubscribe(Disposable var1) {
         this.set.add(var1);
      }

      public void onSuccess(T var1) {
         this.queue.offer(var1);
         this.drain();
      }

      public T poll() throws Exception {
         Object var1;
         do {
            var1 = this.queue.poll();
         } while(var1 == NotificationLite.COMPLETE);

         return var1;
      }

      public void request(long var1) {
         if (SubscriptionHelper.validate(var1)) {
            BackpressureHelper.add(this.requested, var1);
            this.drain();
         }

      }

      public int requestFusion(int var1) {
         if ((var1 & 2) != 0) {
            this.outputFused = true;
            return 2;
         } else {
            return 0;
         }
      }
   }

   static final class MpscFillOnceSimpleQueue<T> extends AtomicReferenceArray<T> implements SimpleQueueWithConsumerIndex<T> {
      private static final long serialVersionUID = -7969063454040569579L;
      int consumerIndex;
      final AtomicInteger producerIndex = new AtomicInteger();

      MpscFillOnceSimpleQueue(int var1) {
         super(var1);
      }

      public void clear() {
         while(this.poll() != null && !this.isEmpty()) {
         }

      }

      public int consumerIndex() {
         return this.consumerIndex;
      }

      public void drop() {
         int var1 = this.consumerIndex;
         this.lazySet(var1, (Object)null);
         this.consumerIndex = var1 + 1;
      }

      public boolean isEmpty() {
         boolean var1;
         if (this.consumerIndex == this.producerIndex()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean offer(T var1) {
         ObjectHelper.requireNonNull(var1, "value is null");
         int var2 = this.producerIndex.getAndIncrement();
         if (var2 < this.length()) {
            this.lazySet(var2, var1);
            return true;
         } else {
            return false;
         }
      }

      public boolean offer(T var1, T var2) {
         throw new UnsupportedOperationException();
      }

      public T peek() {
         int var1 = this.consumerIndex;
         return var1 == this.length() ? null : this.get(var1);
      }

      public T poll() {
         int var1 = this.consumerIndex;
         if (var1 == this.length()) {
            return null;
         } else {
            AtomicInteger var2 = this.producerIndex;

            do {
               Object var3 = this.get(var1);
               if (var3 != null) {
                  this.consumerIndex = var1 + 1;
                  this.lazySet(var1, (Object)null);
                  return var3;
               }
            } while(var2.get() != var1);

            return null;
         }
      }

      public int producerIndex() {
         return this.producerIndex.get();
      }
   }

   interface SimpleQueueWithConsumerIndex<T> extends SimpleQueue<T> {
      int consumerIndex();

      void drop();

      T peek();

      T poll();

      int producerIndex();
   }
}
