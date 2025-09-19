package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class PublishSubject<T> extends Subject<T> {
   static final PublishDisposable[] EMPTY = new PublishDisposable[0];
   static final PublishDisposable[] TERMINATED = new PublishDisposable[0];
   Throwable error;
   final AtomicReference<PublishDisposable<T>[]> subscribers;

   PublishSubject() {
      this.subscribers = new AtomicReference(EMPTY);
   }

   @CheckReturnValue
   public static <T> PublishSubject<T> create() {
      return new PublishSubject();
   }

   boolean add(PublishDisposable<T> var1) {
      PublishDisposable[] var3;
      PublishDisposable[] var4;
      do {
         var4 = (PublishDisposable[])this.subscribers.get();
         if (var4 == TERMINATED) {
            return false;
         }

         int var2 = var4.length;
         var3 = new PublishDisposable[var2 + 1];
         System.arraycopy(var4, 0, var3, 0, var2);
         var3[var2] = var1;
      } while(!this.subscribers.compareAndSet(var4, var3));

      return true;
   }

   public Throwable getThrowable() {
      return this.subscribers.get() == TERMINATED ? this.error : null;
   }

   public boolean hasComplete() {
      boolean var1;
      if (this.subscribers.get() == TERMINATED && this.error == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasObservers() {
      boolean var1;
      if (((PublishDisposable[])this.subscribers.get()).length != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasThrowable() {
      boolean var1;
      if (this.subscribers.get() == TERMINATED && this.error != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void onComplete() {
      Object var3 = this.subscribers.get();
      PublishDisposable[] var4 = TERMINATED;
      if (var3 != var4) {
         PublishDisposable[] var5 = (PublishDisposable[])this.subscribers.getAndSet(var4);
         int var2 = var5.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var5[var1].onComplete();
         }

      }
   }

   public void onError(Throwable var1) {
      ObjectHelper.requireNonNull(var1, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
      Object var4 = this.subscribers.get();
      PublishDisposable[] var5 = TERMINATED;
      if (var4 == var5) {
         RxJavaPlugins.onError(var1);
      } else {
         this.error = var1;
         PublishDisposable[] var6 = (PublishDisposable[])this.subscribers.getAndSet(var5);
         int var3 = var6.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var6[var2].onError(var1);
         }

      }
   }

   public void onNext(T var1) {
      ObjectHelper.requireNonNull(var1, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
      PublishDisposable[] var4 = (PublishDisposable[])this.subscribers.get();
      int var3 = var4.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4[var2].onNext(var1);
      }

   }

   public void onSubscribe(Disposable var1) {
      if (this.subscribers.get() == TERMINATED) {
         var1.dispose();
      }

   }

   void remove(PublishDisposable<T> var1) {
      while(true) {
         PublishDisposable[] var7 = (PublishDisposable[])this.subscribers.get();
         if (var7 != TERMINATED && var7 != EMPTY) {
            int var5 = var7.length;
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

            PublishDisposable[] var6;
            if (var5 == 1) {
               var6 = EMPTY;
            } else {
               var6 = new PublishDisposable[var5 - 1];
               System.arraycopy(var7, 0, var6, 0, var3);
               System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
            }

            if (!this.subscribers.compareAndSet(var7, var6)) {
               continue;
            }
         }

         return;
      }
   }

   protected void subscribeActual(Observer<? super T> var1) {
      PublishDisposable var2 = new PublishDisposable(var1, this);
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

   static final class PublishDisposable<T> extends AtomicBoolean implements Disposable {
      private static final long serialVersionUID = 3562861878281475070L;
      final Observer<? super T> downstream;
      final PublishSubject<T> parent;

      PublishDisposable(Observer<? super T> var1, PublishSubject<T> var2) {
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

      public void onComplete() {
         if (!this.get()) {
            this.downstream.onComplete();
         }

      }

      public void onError(Throwable var1) {
         if (this.get()) {
            RxJavaPlugins.onError(var1);
         } else {
            this.downstream.onError(var1);
         }

      }

      public void onNext(T var1) {
         if (!this.get()) {
            this.downstream.onNext(var1);
         }

      }
   }
}
