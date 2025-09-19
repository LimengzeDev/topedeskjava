package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableCache extends Completable implements CompletableObserver {
   static final InnerCompletableCache[] EMPTY = new InnerCompletableCache[0];
   static final InnerCompletableCache[] TERMINATED = new InnerCompletableCache[0];
   Throwable error;
   final AtomicReference<InnerCompletableCache[]> observers;
   final AtomicBoolean once;
   final CompletableSource source;

   public CompletableCache(CompletableSource var1) {
      this.source = var1;
      this.observers = new AtomicReference(EMPTY);
      this.once = new AtomicBoolean();
   }

   boolean add(InnerCompletableCache var1) {
      InnerCompletableCache[] var3;
      InnerCompletableCache[] var4;
      do {
         var3 = (InnerCompletableCache[])this.observers.get();
         if (var3 == TERMINATED) {
            return false;
         }

         int var2 = var3.length;
         var4 = new InnerCompletableCache[var2 + 1];
         System.arraycopy(var3, 0, var4, 0, var2);
         var4[var2] = var1;
      } while(!this.observers.compareAndSet(var3, var4));

      return true;
   }

   public void onComplete() {
      InnerCompletableCache[] var4 = (InnerCompletableCache[])this.observers.getAndSet(TERMINATED);
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         InnerCompletableCache var3 = var4[var1];
         if (!var3.get()) {
            var3.downstream.onComplete();
         }
      }

   }

   public void onError(Throwable var1) {
      this.error = var1;
      InnerCompletableCache[] var4 = (InnerCompletableCache[])this.observers.getAndSet(TERMINATED);
      int var3 = var4.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         InnerCompletableCache var5 = var4[var2];
         if (!var5.get()) {
            var5.downstream.onError(var1);
         }
      }

   }

   public void onSubscribe(Disposable var1) {
   }

   void remove(InnerCompletableCache var1) {
      InnerCompletableCache[] var6;
      InnerCompletableCache[] var7;
      do {
         var7 = (InnerCompletableCache[])this.observers.get();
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
            var6 = new InnerCompletableCache[var5 - 1];
            System.arraycopy(var7, 0, var6, 0, var3);
            System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
         }
      } while(!this.observers.compareAndSet(var7, var6));

   }

   protected void subscribeActual(CompletableObserver var1) {
      InnerCompletableCache var2 = new InnerCompletableCache(this, var1);
      var1.onSubscribe(var2);
      if (this.add(var2)) {
         if (var2.isDisposed()) {
            this.remove(var2);
         }

         if (this.once.compareAndSet(false, true)) {
            this.source.subscribe(this);
         }
      } else {
         Throwable var3 = this.error;
         if (var3 != null) {
            var1.onError(var3);
         } else {
            var1.onComplete();
         }
      }

   }

   final class InnerCompletableCache extends AtomicBoolean implements Disposable {
      private static final long serialVersionUID = 8943152917179642732L;
      final CompletableObserver downstream;
      final CompletableCache this$0;

      InnerCompletableCache(CompletableCache var1, CompletableObserver var2) {
         this.this$0 = var1;
         this.downstream = var2;
      }

      public void dispose() {
         if (this.compareAndSet(false, true)) {
            this.this$0.remove(this);
         }

      }

      public boolean isDisposed() {
         return this.get();
      }
   }
}
