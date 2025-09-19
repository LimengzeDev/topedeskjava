package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleCache<T> extends Single<T> implements SingleObserver<T> {
   static final CacheDisposable[] EMPTY = new CacheDisposable[0];
   static final CacheDisposable[] TERMINATED = new CacheDisposable[0];
   Throwable error;
   final AtomicReference<CacheDisposable<T>[]> observers;
   final SingleSource<? extends T> source;
   T value;
   final AtomicInteger wip;

   public SingleCache(SingleSource<? extends T> var1) {
      this.source = var1;
      this.wip = new AtomicInteger();
      this.observers = new AtomicReference(EMPTY);
   }

   boolean add(CacheDisposable<T> var1) {
      CacheDisposable[] var3;
      CacheDisposable[] var4;
      do {
         var3 = (CacheDisposable[])this.observers.get();
         if (var3 == TERMINATED) {
            return false;
         }

         int var2 = var3.length;
         var4 = new CacheDisposable[var2 + 1];
         System.arraycopy(var3, 0, var4, 0, var2);
         var4[var2] = var1;
      } while(!this.observers.compareAndSet(var3, var4));

      return true;
   }

   public void onError(Throwable var1) {
      this.error = var1;
      CacheDisposable[] var5 = (CacheDisposable[])this.observers.getAndSet(TERMINATED);
      int var3 = var5.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         CacheDisposable var4 = var5[var2];
         if (!var4.isDisposed()) {
            var4.downstream.onError(var1);
         }
      }

   }

   public void onSubscribe(Disposable var1) {
   }

   public void onSuccess(T var1) {
      this.value = var1;
      CacheDisposable[] var5 = (CacheDisposable[])this.observers.getAndSet(TERMINATED);
      int var3 = var5.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         CacheDisposable var4 = var5[var2];
         if (!var4.isDisposed()) {
            var4.downstream.onSuccess(var1);
         }
      }

   }

   void remove(CacheDisposable<T> var1) {
      CacheDisposable[] var6;
      CacheDisposable[] var7;
      do {
         var7 = (CacheDisposable[])this.observers.get();
         int var5 = var7.length;
         if (var5 == 0) {
            return;
         }

         byte var4 = -1;
         int var2 = 0;

         int var3;
         while(true) {
            var3 = var4;
            if (var2 >= var5) {
               break;
            }

            if (var7[var2] == var1) {
               var3 = var2;
               break;
            }

            ++var2;
         }

         if (var3 < 0) {
            return;
         }

         if (var5 == 1) {
            var6 = EMPTY;
         } else {
            var6 = new CacheDisposable[var5 - 1];
            System.arraycopy(var7, 0, var6, 0, var3);
            System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
         }
      } while(!this.observers.compareAndSet(var7, var6));

   }

   protected void subscribeActual(SingleObserver<? super T> var1) {
      CacheDisposable var2 = new CacheDisposable(var1, this);
      var1.onSubscribe(var2);
      if (this.add(var2)) {
         if (var2.isDisposed()) {
            this.remove(var2);
         }

         if (this.wip.getAndIncrement() == 0) {
            this.source.subscribe(this);
         }

      } else {
         Throwable var3 = this.error;
         if (var3 != null) {
            var1.onError(var3);
         } else {
            var1.onSuccess(this.value);
         }

      }
   }

   static final class CacheDisposable<T> extends AtomicBoolean implements Disposable {
      private static final long serialVersionUID = 7514387411091976596L;
      final SingleObserver<? super T> downstream;
      final SingleCache<T> parent;

      CacheDisposable(SingleObserver<? super T> var1, SingleCache<T> var2) {
         this.downstream = var1;
         this.parent = var2;
      }

      public void dispose() {
         if (this.compareAndSet(false, true)) {
            this.parent.remove(this);
         }

      }

      public boolean isDisposed() {
         return this.get();
      }
   }
}
