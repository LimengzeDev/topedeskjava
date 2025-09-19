package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Cancellable;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableCreate<T> extends Observable<T> {
   final ObservableOnSubscribe<T> source;

   public ObservableCreate(ObservableOnSubscribe<T> var1) {
      this.source = var1;
   }

   protected void subscribeActual(Observer<? super T> var1) {
      CreateEmitter var2 = new CreateEmitter(var1);
      var1.onSubscribe(var2);

      try {
         this.source.subscribe(var2);
      } catch (Throwable var4) {
         Exceptions.throwIfFatal(var4);
         var2.onError(var4);
         return;
      }

   }

   static final class CreateEmitter<T> extends AtomicReference<Disposable> implements ObservableEmitter<T>, Disposable {
      private static final long serialVersionUID = -3434801548987643227L;
      final Observer<? super T> observer;

      CreateEmitter(Observer<? super T> var1) {
         this.observer = var1;
      }

      public void dispose() {
         DisposableHelper.dispose(this);
      }

      public boolean isDisposed() {
         return DisposableHelper.isDisposed((Disposable)this.get());
      }

      public void onComplete() {
         if (!this.isDisposed()) {
            try {
               this.observer.onComplete();
            } finally {
               this.dispose();
            }
         }

      }

      public void onError(Throwable var1) {
         if (!this.tryOnError(var1)) {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         if (var1 == null) {
            this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
         } else {
            if (!this.isDisposed()) {
               this.observer.onNext(var1);
            }

         }
      }

      public ObservableEmitter<T> serialize() {
         return new SerializedEmitter(this);
      }

      public void setCancellable(Cancellable var1) {
         this.setDisposable(new CancellableDisposable(var1));
      }

      public void setDisposable(Disposable var1) {
         DisposableHelper.set(this, var1);
      }

      public String toString() {
         return String.format("%s{%s}", this.getClass().getSimpleName(), super.toString());
      }

      public boolean tryOnError(Throwable var1) {
         Object var2 = var1;
         if (var1 == null) {
            var2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
         }

         if (!this.isDisposed()) {
            try {
               this.observer.onError((Throwable)var2);
            } finally {
               this.dispose();
            }

            return true;
         } else {
            return false;
         }
      }
   }

   static final class SerializedEmitter<T> extends AtomicInteger implements ObservableEmitter<T> {
      private static final long serialVersionUID = 4883307006032401862L;
      volatile boolean done;
      final ObservableEmitter<T> emitter;
      final AtomicThrowable error;
      final SpscLinkedArrayQueue<T> queue;

      SerializedEmitter(ObservableEmitter<T> var1) {
         this.emitter = var1;
         this.error = new AtomicThrowable();
         this.queue = new SpscLinkedArrayQueue(16);
      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            this.drainLoop();
         }

      }

      void drainLoop() {
         ObservableEmitter var5 = this.emitter;
         SpscLinkedArrayQueue var6 = this.queue;
         AtomicThrowable var4 = this.error;
         int var1 = 1;

         while(!var5.isDisposed()) {
            if (var4.get() != null) {
               var6.clear();
               var5.onError(var4.terminate());
               return;
            }

            boolean var3 = this.done;
            Object var7 = var6.poll();
            boolean var2;
            if (var7 == null) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (var3 && var2) {
               var5.onComplete();
               return;
            }

            if (var2) {
               int var8 = this.addAndGet(-var1);
               var1 = var8;
               if (var8 == 0) {
                  return;
               }
            } else {
               var5.onNext(var7);
            }
         }

         var6.clear();
      }

      public boolean isDisposed() {
         return this.emitter.isDisposed();
      }

      public void onComplete() {
         if (!this.emitter.isDisposed() && !this.done) {
            this.done = true;
            this.drain();
         }

      }

      public void onError(Throwable var1) {
         if (!this.tryOnError(var1)) {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T param1) {
         // $FF: Couldn't be decompiled
      }

      public ObservableEmitter<T> serialize() {
         return this;
      }

      public void setCancellable(Cancellable var1) {
         this.emitter.setCancellable(var1);
      }

      public void setDisposable(Disposable var1) {
         this.emitter.setDisposable(var1);
      }

      public String toString() {
         return this.emitter.toString();
      }

      public boolean tryOnError(Throwable var1) {
         if (!this.emitter.isDisposed() && !this.done) {
            Object var2 = var1;
            if (var1 == null) {
               var2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }

            if (this.error.addThrowable((Throwable)var2)) {
               this.done = true;
               this.drain();
               return true;
            }
         }

         return false;
      }
   }
}
