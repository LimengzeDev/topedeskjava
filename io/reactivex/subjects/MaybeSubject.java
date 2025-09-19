package io.reactivex.subjects;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeSubject<T> extends Maybe<T> implements MaybeObserver<T> {
   static final MaybeDisposable[] EMPTY = new MaybeDisposable[0];
   static final MaybeDisposable[] TERMINATED = new MaybeDisposable[0];
   Throwable error;
   final AtomicReference<MaybeDisposable<T>[]> observers;
   final AtomicBoolean once = new AtomicBoolean();
   T value;

   MaybeSubject() {
      this.observers = new AtomicReference(EMPTY);
   }

   @CheckReturnValue
   public static <T> MaybeSubject<T> create() {
      return new MaybeSubject();
   }

   boolean add(MaybeDisposable<T> var1) {
      MaybeDisposable[] var3;
      MaybeDisposable[] var4;
      do {
         var4 = (MaybeDisposable[])this.observers.get();
         if (var4 == TERMINATED) {
            return false;
         }

         int var2 = var4.length;
         var3 = new MaybeDisposable[var2 + 1];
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

   public boolean hasComplete() {
      boolean var1;
      if (this.observers.get() == TERMINATED && this.value == null && this.error == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasObservers() {
      boolean var1;
      if (((MaybeDisposable[])this.observers.get()).length != 0) {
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
      return ((MaybeDisposable[])this.observers.get()).length;
   }

   public void onComplete() {
      AtomicBoolean var3 = this.once;
      int var1 = 0;
      if (var3.compareAndSet(false, true)) {
         MaybeDisposable[] var4 = (MaybeDisposable[])this.observers.getAndSet(TERMINATED);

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
         MaybeDisposable[] var5 = (MaybeDisposable[])this.observers.getAndSet(TERMINATED);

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
         MaybeDisposable[] var5 = (MaybeDisposable[])this.observers.getAndSet(TERMINATED);

         for(int var3 = var5.length; var2 < var3; ++var2) {
            var5[var2].downstream.onSuccess(var1);
         }
      }

   }

   void remove(MaybeDisposable<T> var1) {
      MaybeDisposable[] var6;
      MaybeDisposable[] var7;
      do {
         var7 = (MaybeDisposable[])this.observers.get();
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
            var6 = new MaybeDisposable[var5 - 1];
            System.arraycopy(var7, 0, var6, 0, var3);
            System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
         }
      } while(!this.observers.compareAndSet(var7, var6));

   }

   protected void subscribeActual(MaybeObserver<? super T> var1) {
      MaybeDisposable var2 = new MaybeDisposable(var1, this);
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
            Object var4 = this.value;
            if (var4 == null) {
               var1.onComplete();
            } else {
               var1.onSuccess(var4);
            }
         }
      }

   }

   static final class MaybeDisposable<T> extends AtomicReference<MaybeSubject<T>> implements Disposable {
      private static final long serialVersionUID = -7650903191002190468L;
      final MaybeObserver<? super T> downstream;

      MaybeDisposable(MaybeObserver<? super T> var1, MaybeSubject<T> var2) {
         this.downstream = var1;
         this.lazySet(var2);
      }

      public void dispose() {
         MaybeSubject var1 = (MaybeSubject)this.getAndSet((Object)null);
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
