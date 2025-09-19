package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableWindowBoundarySupplier<T, B> extends AbstractObservableWithUpstream<T, Observable<T>> {
   final int capacityHint;
   final Callable<? extends ObservableSource<B>> other;

   public ObservableWindowBoundarySupplier(ObservableSource<T> var1, Callable<? extends ObservableSource<B>> var2, int var3) {
      super(var1);
      this.other = var2;
      this.capacityHint = var3;
   }

   public void subscribeActual(Observer<? super Observable<T>> var1) {
      WindowBoundaryMainObserver var2 = new WindowBoundaryMainObserver(var1, this.capacityHint, this.other);
      this.source.subscribe(var2);
   }

   static final class WindowBoundaryInnerObserver<T, B> extends DisposableObserver<B> {
      boolean done;
      final WindowBoundaryMainObserver<T, B> parent;

      WindowBoundaryInnerObserver(WindowBoundaryMainObserver<T, B> var1) {
         this.parent = var1;
      }

      public void onComplete() {
         if (!this.done) {
            this.done = true;
            this.parent.innerComplete();
         }
      }

      public void onError(Throwable var1) {
         if (this.done) {
            RxJavaPlugins.onError(var1);
         } else {
            this.done = true;
            this.parent.innerError(var1);
         }
      }

      public void onNext(B var1) {
         if (!this.done) {
            this.done = true;
            this.dispose();
            this.parent.innerNext(this);
         }
      }
   }

   static final class WindowBoundaryMainObserver<T, B> extends AtomicInteger implements Observer<T>, Disposable, Runnable {
      static final WindowBoundaryInnerObserver<Object, Object> BOUNDARY_DISPOSED = new WindowBoundaryInnerObserver((WindowBoundaryMainObserver)null);
      static final Object NEXT_WINDOW = new Object();
      private static final long serialVersionUID = 2233020065421370272L;
      final AtomicReference<WindowBoundaryInnerObserver<T, B>> boundaryObserver;
      final int capacityHint;
      volatile boolean done;
      final Observer<? super Observable<T>> downstream;
      final AtomicThrowable errors;
      final Callable<? extends ObservableSource<B>> other;
      final MpscLinkedQueue<Object> queue;
      final AtomicBoolean stopWindows;
      Disposable upstream;
      UnicastSubject<T> window;
      final AtomicInteger windows;

      WindowBoundaryMainObserver(Observer<? super Observable<T>> var1, int var2, Callable<? extends ObservableSource<B>> var3) {
         this.downstream = var1;
         this.capacityHint = var2;
         this.boundaryObserver = new AtomicReference();
         this.windows = new AtomicInteger(1);
         this.queue = new MpscLinkedQueue();
         this.errors = new AtomicThrowable();
         this.stopWindows = new AtomicBoolean();
         this.other = var3;
      }

      public void dispose() {
         if (this.stopWindows.compareAndSet(false, true)) {
            this.disposeBoundary();
            if (this.windows.decrementAndGet() == 0) {
               this.upstream.dispose();
            }
         }

      }

      void disposeBoundary() {
         AtomicReference var2 = this.boundaryObserver;
         WindowBoundaryInnerObserver var1 = BOUNDARY_DISPOSED;
         Disposable var3 = (Disposable)var2.getAndSet(var1);
         if (var3 != null && var3 != var1) {
            var3.dispose();
         }

      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            Observer var4 = this.downstream;
            MpscLinkedQueue var6 = this.queue;
            AtomicThrowable var5 = this.errors;
            int var1 = 1;

            int var12;
            label157:
            do {
               while(this.windows.get() != 0) {
                  UnicastSubject var7 = this.window;
                  boolean var3 = this.done;
                  Throwable var13;
                  if (var3 && var5.get() != null) {
                     var6.clear();
                     var13 = var5.terminate();
                     if (var7 != null) {
                        this.window = null;
                        var7.onError(var13);
                     }

                     var4.onError(var13);
                     return;
                  }

                  Object var8 = var6.poll();
                  boolean var2;
                  if (var8 == null) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  if (var3 && var2) {
                     var13 = var5.terminate();
                     if (var13 == null) {
                        if (var7 != null) {
                           this.window = null;
                           var7.onComplete();
                        }

                        var4.onComplete();
                     } else {
                        if (var7 != null) {
                           this.window = null;
                           var7.onError(var13);
                        }

                        var4.onError(var13);
                     }

                     return;
                  }

                  if (var2) {
                     var12 = this.addAndGet(-var1);
                     var1 = var12;
                     continue label157;
                  }

                  if (var8 != NEXT_WINDOW) {
                     var7.onNext(var8);
                  } else {
                     if (var7 != null) {
                        this.window = null;
                        var7.onComplete();
                     }

                     if (!this.stopWindows.get()) {
                        UnicastSubject var9 = UnicastSubject.create(this.capacityHint, this);
                        this.window = var9;
                        this.windows.getAndIncrement();

                        ObservableSource var14;
                        try {
                           var14 = (ObservableSource)ObjectHelper.requireNonNull(this.other.call(), "The other Callable returned a null ObservableSource");
                        } catch (Throwable var11) {
                           Exceptions.throwIfFatal(var11);
                           var5.addThrowable(var11);
                           this.done = true;
                           continue;
                        }

                        WindowBoundaryInnerObserver var15 = new WindowBoundaryInnerObserver(this);
                        if (this.boundaryObserver.compareAndSet((Object)null, var15)) {
                           var14.subscribe(var15);
                           var4.onNext(var9);
                        }
                     }
                  }
               }

               var6.clear();
               this.window = null;
               return;
            } while(var12 != 0);

         }
      }

      void innerComplete() {
         this.upstream.dispose();
         this.done = true;
         this.drain();
      }

      void innerError(Throwable var1) {
         this.upstream.dispose();
         if (this.errors.addThrowable(var1)) {
            this.done = true;
            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      void innerNext(WindowBoundaryInnerObserver<T, B> var1) {
         this.boundaryObserver.compareAndSet(var1, (Object)null);
         this.queue.offer(NEXT_WINDOW);
         this.drain();
      }

      public boolean isDisposed() {
         return this.stopWindows.get();
      }

      public void onComplete() {
         this.disposeBoundary();
         this.done = true;
         this.drain();
      }

      public void onError(Throwable var1) {
         this.disposeBoundary();
         if (this.errors.addThrowable(var1)) {
            this.done = true;
            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         this.queue.offer(var1);
         this.drain();
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
            this.queue.offer(NEXT_WINDOW);
            this.drain();
         }

      }

      public void run() {
         if (this.windows.decrementAndGet() == 0) {
            this.upstream.dispose();
         }

      }
   }
}
