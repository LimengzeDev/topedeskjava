package io.reactivex.subjects;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableSubject extends Completable implements CompletableObserver {
   static final CompletableDisposable[] EMPTY = new CompletableDisposable[0];
   static final CompletableDisposable[] TERMINATED = new CompletableDisposable[0];
   Throwable error;
   final AtomicReference<CompletableDisposable[]> observers;
   final AtomicBoolean once = new AtomicBoolean();

   CompletableSubject() {
      this.observers = new AtomicReference(EMPTY);
   }

   @CheckReturnValue
   public static CompletableSubject create() {
      return new CompletableSubject();
   }

   boolean add(CompletableDisposable var1) {
      CompletableDisposable[] var3;
      CompletableDisposable[] var4;
      do {
         var3 = (CompletableDisposable[])this.observers.get();
         if (var3 == TERMINATED) {
            return false;
         }

         int var2 = var3.length;
         var4 = new CompletableDisposable[var2 + 1];
         System.arraycopy(var3, 0, var4, 0, var2);
         var4[var2] = var1;
      } while(!this.observers.compareAndSet(var3, var4));

      return true;
   }

   public Throwable getThrowable() {
      return this.observers.get() == TERMINATED ? this.error : null;
   }

   public boolean hasComplete() {
      boolean var1;
      if (this.observers.get() == TERMINATED && this.error == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasObservers() {
      boolean var1;
      if (((CompletableDisposable[])this.observers.get()).length != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasThrowable() {
      boolean var1;
      if (this.observers.get() == TERMINATED && this.error != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   int observerCount() {
      return ((CompletableDisposable[])this.observers.get()).length;
   }

   public void onComplete() {
      AtomicBoolean var3 = this.once;
      int var1 = 0;
      if (var3.compareAndSet(false, true)) {
         CompletableDisposable[] var4 = (CompletableDisposable[])this.observers.getAndSet(TERMINATED);

         for(int var2 = var4.length; var1 < var2; ++var1) {
            var4[var1].downstream.onComplete();
         }
      }

   }

   public void onError(Throwable var1) {
      ObjectHelper.requireNonNull(var1, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
      AtomicBoolean var4 = this.once;
      int var2 = 0;
      if (var4.compareAndSet(false, true)) {
         this.error = var1;
         CompletableDisposable[] var5 = (CompletableDisposable[])this.observers.getAndSet(TERMINATED);

         for(int var3 = var5.length; var2 < var3; ++var2) {
            var5[var2].downstream.onError(var1);
         }
      } else {
         RxJavaPlugins.onError(var1);
      }

   }

   public void onSubscribe(Disposable var1) {
      if (this.observers.get() == TERMINATED) {
         var1.dispose();
      }

   }

   void remove(CompletableDisposable var1) {
      CompletableDisposable[] var6;
      CompletableDisposable[] var7;
      do {
         var7 = (CompletableDisposable[])this.observers.get();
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
            var6 = new CompletableDisposable[var5 - 1];
            System.arraycopy(var7, 0, var6, 0, var3);
            System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
         }
      } while(!this.observers.compareAndSet(var7, var6));

   }

   protected void subscribeActual(CompletableObserver var1) {
      CompletableDisposable var2 = new CompletableDisposable(var1, this);
      var1.onSubscribe(var2);
      if (this.add(var2)) {
         if (var2.isDisposed()) {
            this.remove(var2);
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

   static final class CompletableDisposable extends AtomicReference<CompletableSubject> implements Disposable {
      private static final long serialVersionUID = -7650903191002190468L;
      final CompletableObserver downstream;

      CompletableDisposable(CompletableObserver var1, CompletableSubject var2) {
         this.downstream = var1;
         this.lazySet(var2);
      }

      public void dispose() {
         CompletableSubject var1 = (CompletableSubject)this.getAndSet((Object)null);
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
