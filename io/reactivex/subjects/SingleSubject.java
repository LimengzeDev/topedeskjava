package io.reactivex.subjects;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleSubject<T> extends Single<T> implements SingleObserver<T> {
   static final SingleDisposable[] EMPTY = new SingleDisposable[0];
   static final SingleDisposable[] TERMINATED = new SingleDisposable[0];
   Throwable error;
   final AtomicReference<SingleDisposable<T>[]> observers;
   final AtomicBoolean once = new AtomicBoolean();
   T value;

   SingleSubject() {
      this.observers = new AtomicReference(EMPTY);
   }

   @CheckReturnValue
   public static <T> SingleSubject<T> create() {
      return new SingleSubject();
   }

   boolean add(SingleDisposable<T> var1) {
      SingleDisposable[] var3;
      SingleDisposable[] var4;
      do {
         var4 = (SingleDisposable[])this.observers.get();
         if (var4 == TERMINATED) {
            return false;
         }

         int var2 = var4.length;
         var3 = new SingleDisposable[var2 + 1];
         System.arraycopy(var4, 0, var3, 0, var2);
         var3[var2] = var1;
      } while(!this.observers.compareAndSet(var4, var3));

      return true;
   }

   public Throwable getThrowable() {
      return this.observers.get() == TERMINATED ? this.error : null;
   }

   public T getValue() {
      return this.observers.get() == TERMINATED ? this.value : null;
   }

   public boolean hasObservers() {
      boolean var1;
      if (((SingleDisposable[])this.observers.get()).length != 0) {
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

   public boolean hasValue() {
      boolean var1;
      if (this.observers.get() == TERMINATED && this.value != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   int observerCount() {
      return ((SingleDisposable[])this.observers.get()).length;
   }

   public void onError(Throwable var1) {
      ObjectHelper.requireNonNull(var1, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
      AtomicBoolean var4 = this.once;
      int var2 = 0;
      if (var4.compareAndSet(false, true)) {
         this.error = var1;
         SingleDisposable[] var5 = (SingleDisposable[])this.observers.getAndSet(TERMINATED);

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

   public void onSuccess(T var1) {
      ObjectHelper.requireNonNull(var1, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
      AtomicBoolean var4 = this.once;
      int var2 = 0;
      if (var4.compareAndSet(false, true)) {
         this.value = var1;
         SingleDisposable[] var5 = (SingleDisposable[])this.observers.getAndSet(TERMINATED);

         for(int var3 = var5.length; var2 < var3; ++var2) {
            var5[var2].downstream.onSuccess(var1);
         }
      }

   }

   void remove(SingleDisposable<T> var1) {
      SingleDisposable[] var6;
      SingleDisposable[] var7;
      do {
         var7 = (SingleDisposable[])this.observers.get();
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
            var6 = new SingleDisposable[var5 - 1];
            System.arraycopy(var7, 0, var6, 0, var3);
            System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
         }
      } while(!this.observers.compareAndSet(var7, var6));

   }

   protected void subscribeActual(SingleObserver<? super T> var1) {
      SingleDisposable var2 = new SingleDisposable(var1, this);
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
            var1.onSuccess(this.value);
         }
      }

   }

   static final class SingleDisposable<T> extends AtomicReference<SingleSubject<T>> implements Disposable {
      private static final long serialVersionUID = -7650903191002190468L;
      final SingleObserver<? super T> downstream;

      SingleDisposable(SingleObserver<? super T> var1, SingleSubject<T> var2) {
         this.downstream = var1;
         this.lazySet(var2);
      }

      public void dispose() {
         SingleSubject var1 = (SingleSubject)this.getAndSet((Object)null);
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
