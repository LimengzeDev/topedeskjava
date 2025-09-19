package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeCache<T> extends Maybe<T> implements MaybeObserver<T> {
   static final CacheDisposable[] EMPTY = new CacheDisposable[0];
   static final CacheDisposable[] TERMINATED = new CacheDisposable[0];
   Throwable error;
   final AtomicReference<CacheDisposable<T>[]> observers;
   final AtomicReference<MaybeSource<T>> source;
   T value;

   public MaybeCache(MaybeSource<T> var1) {
      this.source = new AtomicReference(var1);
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

   public void onComplete() {
      CacheDisposable[] var3 = (CacheDisposable[])this.observers.getAndSet(TERMINATED);
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         CacheDisposable var4 = var3[var1];
         if (!var4.isDisposed()) {
            var4.downstream.onComplete();
         }
      }

   }

   public void onError(Throwable var1) {
      this.error = var1;
      CacheDisposable[] var4 = (CacheDisposable[])this.observers.getAndSet(TERMINATED);
      int var3 = var4.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         CacheDisposable var5 = var4[var2];
         if (!var5.isDisposed()) {
            var5.downstream.onError(var1);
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

   protected void subscribeActual(MaybeObserver<? super T> var1) {
      CacheDisposable var2 = new CacheDisposable(var1, this);
      var1.onSubscribe(var2);
      if (this.add(var2)) {
         if (var2.isDisposed()) {
            this.remove(var2);
         } else {
            MaybeSource var3 = (MaybeSource)this.source.getAndSet((Object)null);
            if (var3 != null) {
               var3.subscribe(this);
            }

         }
      } else {
         if (!var2.isDisposed()) {
            Throwable var4 = this.error;
            if (var4 != null) {
               var1.onError(var4);
            } else {
               Object var5 = this.value;
               if (var5 != null) {
                  var1.onSuccess(var5);
               } else {
                  var1.onComplete();
               }
            }
         }

      }
   }

   static final class CacheDisposable<T> extends AtomicReference<MaybeCache<T>> implements Disposable {
      private static final long serialVersionUID = -5791853038359966195L;
      final MaybeObserver<? super T> downstream;

      CacheDisposable(MaybeObserver<? super T> var1, MaybeCache<T> var2) {
         super(var2);
         this.downstream = var1;
      }

      public void dispose() {
         MaybeCache var1 = (MaybeCache)this.getAndSet((Object)null);
         if (var1 != null) {
            var1.remove(this);
         }

      }

      public boolean isDisposed() {
         boolean var1;
         if (this.get() == null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }
}
