package io.reactivex.internal.operators.observable;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableMergeWithMaybe<T> extends AbstractObservableWithUpstream<T, T> {
   final MaybeSource<? extends T> other;

   public ObservableMergeWithMaybe(Observable<T> var1, MaybeSource<? extends T> var2) {
      super(var1);
      this.other = var2;
   }

   protected void subscribeActual(Observer<? super T> var1) {
      MergeWithObserver var2 = new MergeWithObserver(var1);
      var1.onSubscribe(var2);
      this.source.subscribe(var2);
      this.other.subscribe(var2.otherObserver);
   }

   static final class MergeWithObserver<T> extends AtomicInteger implements Observer<T>, Disposable {
      static final int OTHER_STATE_CONSUMED_OR_EMPTY = 2;
      static final int OTHER_STATE_HAS_VALUE = 1;
      private static final long serialVersionUID = -4592979584110982903L;
      volatile boolean disposed;
      final Observer<? super T> downstream;
      final AtomicThrowable error;
      final AtomicReference<Disposable> mainDisposable;
      volatile boolean mainDone;
      final OtherObserver<T> otherObserver;
      volatile int otherState;
      volatile SimplePlainQueue<T> queue;
      T singleItem;

      MergeWithObserver(Observer<? super T> var1) {
         this.downstream = var1;
         this.mainDisposable = new AtomicReference();
         this.otherObserver = new OtherObserver(this);
         this.error = new AtomicThrowable();
      }

      public void dispose() {
         this.disposed = true;
         DisposableHelper.dispose(this.mainDisposable);
         DisposableHelper.dispose(this.otherObserver);
         if (this.getAndIncrement() == 0) {
            this.queue = null;
            this.singleItem = null;
         }

      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            this.drainLoop();
         }

      }

      void drainLoop() {
         Observer var6 = this.downstream;
         int var1 = 1;

         while(!this.disposed) {
            if (this.error.get() != null) {
               this.singleItem = null;
               this.queue = null;
               var6.onError(this.error.terminate());
               return;
            }

            int var3 = this.otherState;
            int var2 = var3;
            Object var5;
            if (var3 == 1) {
               var5 = this.singleItem;
               this.singleItem = null;
               this.otherState = 2;
               var6.onNext(var5);
               var2 = 2;
            }

            boolean var4 = this.mainDone;
            SimplePlainQueue var8 = this.queue;
            if (var8 != null) {
               var5 = var8.poll();
            } else {
               var5 = null;
            }

            boolean var7;
            if (var5 == null) {
               var7 = true;
            } else {
               var7 = false;
            }

            if (var4 && var7 && var2 == 2) {
               this.queue = null;
               var6.onComplete();
               return;
            }

            if (var7) {
               var2 = this.addAndGet(-var1);
               var1 = var2;
               if (var2 == 0) {
                  return;
               }
            } else {
               var6.onNext(var5);
            }
         }

         this.singleItem = null;
         this.queue = null;
      }

      SimplePlainQueue<T> getOrCreateQueue() {
         SimplePlainQueue var2 = this.queue;
         Object var1 = var2;
         if (var2 == null) {
            var1 = new SpscLinkedArrayQueue(Observable.bufferSize());
            this.queue = (SimplePlainQueue)var1;
         }

         return (SimplePlainQueue)var1;
      }

      public boolean isDisposed() {
         return DisposableHelper.isDisposed((Disposable)this.mainDisposable.get());
      }

      public void onComplete() {
         this.mainDone = true;
         this.drain();
      }

      public void onError(Throwable var1) {
         if (this.error.addThrowable(var1)) {
            DisposableHelper.dispose(this.otherObserver);
            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         if (this.compareAndSet(0, 1)) {
            this.downstream.onNext(var1);
            if (this.decrementAndGet() == 0) {
               return;
            }
         } else {
            this.getOrCreateQueue().offer(var1);
            if (this.getAndIncrement() != 0) {
               return;
            }
         }

         this.drainLoop();
      }

      public void onSubscribe(Disposable var1) {
         DisposableHelper.setOnce(this.mainDisposable, var1);
      }

      void otherComplete() {
         this.otherState = 2;
         this.drain();
      }

      void otherError(Throwable var1) {
         if (this.error.addThrowable(var1)) {
            DisposableHelper.dispose(this.mainDisposable);
            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      void otherSuccess(T var1) {
         if (this.compareAndSet(0, 1)) {
            this.downstream.onNext(var1);
            this.otherState = 2;
         } else {
            this.singleItem = var1;
            this.otherState = 1;
            if (this.getAndIncrement() != 0) {
               return;
            }
         }

         this.drainLoop();
      }

      static final class OtherObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {
         private static final long serialVersionUID = -2935427570954647017L;
         final MergeWithObserver<T> parent;

         OtherObserver(MergeWithObserver<T> var1) {
            this.parent = var1;
         }

         public void onComplete() {
            this.parent.otherComplete();
         }

         public void onError(Throwable var1) {
            this.parent.otherError(var1);
         }

         public void onSubscribe(Disposable var1) {
            DisposableHelper.setOnce(this, var1);
         }

         public void onSuccess(T var1) {
            this.parent.otherSuccess(var1);
         }
      }
   }
}
