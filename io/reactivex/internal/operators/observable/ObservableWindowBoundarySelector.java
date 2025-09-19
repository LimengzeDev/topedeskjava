package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableWindowBoundarySelector<T, B, V> extends AbstractObservableWithUpstream<T, Observable<T>> {
   final int bufferSize;
   final Function<? super B, ? extends ObservableSource<V>> close;
   final ObservableSource<B> open;

   public ObservableWindowBoundarySelector(ObservableSource<T> var1, ObservableSource<B> var2, Function<? super B, ? extends ObservableSource<V>> var3, int var4) {
      super(var1);
      this.open = var2;
      this.close = var3;
      this.bufferSize = var4;
   }

   public void subscribeActual(Observer<? super Observable<T>> var1) {
      this.source.subscribe(new WindowBoundaryMainObserver(new SerializedObserver(var1), this.open, this.close, this.bufferSize));
   }

   static final class OperatorWindowBoundaryCloseObserver<T, V> extends DisposableObserver<V> {
      boolean done;
      final WindowBoundaryMainObserver<T, ?, V> parent;
      final UnicastSubject<T> w;

      OperatorWindowBoundaryCloseObserver(WindowBoundaryMainObserver<T, ?, V> var1, UnicastSubject<T> var2) {
         this.parent = var1;
         this.w = var2;
      }

      public void onComplete() {
         if (!this.done) {
            this.done = true;
            this.parent.close(this);
         }
      }

      public void onError(Throwable var1) {
         if (this.done) {
            RxJavaPlugins.onError(var1);
         } else {
            this.done = true;
            this.parent.error(var1);
         }
      }

      public void onNext(V var1) {
         this.dispose();
         this.onComplete();
      }
   }

   static final class OperatorWindowBoundaryOpenObserver<T, B> extends DisposableObserver<B> {
      final WindowBoundaryMainObserver<T, B, ?> parent;

      OperatorWindowBoundaryOpenObserver(WindowBoundaryMainObserver<T, B, ?> var1) {
         this.parent = var1;
      }

      public void onComplete() {
         this.parent.onComplete();
      }

      public void onError(Throwable var1) {
         this.parent.error(var1);
      }

      public void onNext(B var1) {
         this.parent.open(var1);
      }
   }

   static final class WindowBoundaryMainObserver<T, B, V> extends QueueDrainObserver<T, Object, Observable<T>> implements Disposable {
      final AtomicReference<Disposable> boundary = new AtomicReference();
      final int bufferSize;
      final Function<? super B, ? extends ObservableSource<V>> close;
      final ObservableSource<B> open;
      final CompositeDisposable resources;
      final AtomicBoolean stopWindows;
      Disposable upstream;
      final AtomicLong windows;
      final List<UnicastSubject<T>> ws;

      WindowBoundaryMainObserver(Observer<? super Observable<T>> var1, ObservableSource<B> var2, Function<? super B, ? extends ObservableSource<V>> var3, int var4) {
         super(var1, new MpscLinkedQueue());
         AtomicLong var5 = new AtomicLong();
         this.windows = var5;
         this.stopWindows = new AtomicBoolean();
         this.open = var2;
         this.close = var3;
         this.bufferSize = var4;
         this.resources = new CompositeDisposable();
         this.ws = new ArrayList();
         var5.lazySet(1L);
      }

      public void accept(Observer<? super Observable<T>> var1, Object var2) {
      }

      void close(OperatorWindowBoundaryCloseObserver<T, V> var1) {
         this.resources.delete(var1);
         this.queue.offer(new WindowOperation(var1.w, (Object)null));
         if (this.enter()) {
            this.drainLoop();
         }

      }

      public void dispose() {
         if (this.stopWindows.compareAndSet(false, true)) {
            DisposableHelper.dispose(this.boundary);
            if (this.windows.decrementAndGet() == 0L) {
               this.upstream.dispose();
            }
         }

      }

      void disposeBoundary() {
         this.resources.dispose();
         DisposableHelper.dispose(this.boundary);
      }

      void drainLoop() {
         MpscLinkedQueue var5 = (MpscLinkedQueue)this.queue;
         Observer var6 = this.downstream;
         List var4 = this.ws;
         int var1 = 1;

         int var11;
         do {
            while(true) {
               boolean var3 = this.done;
               Object var8 = var5.poll();
               boolean var2;
               if (var8 == null) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (var3 && var2) {
                  this.disposeBoundary();
                  Throwable var13 = this.error;
                  Iterator var12;
                  if (var13 != null) {
                     var12 = var4.iterator();

                     while(var12.hasNext()) {
                        ((UnicastSubject)var12.next()).onError(var13);
                     }
                  } else {
                     var12 = var4.iterator();

                     while(var12.hasNext()) {
                        ((UnicastSubject)var12.next()).onComplete();
                     }
                  }

                  var4.clear();
                  return;
               }

               if (var2) {
                  var11 = this.leave(-var1);
                  var1 = var11;
                  break;
               }

               if (var8 instanceof WindowOperation) {
                  WindowOperation var14 = (WindowOperation)var8;
                  if (var14.w != null) {
                     if (var4.remove(var14.w)) {
                        var14.w.onComplete();
                        if (this.windows.decrementAndGet() == 0L) {
                           this.disposeBoundary();
                           return;
                        }
                     }
                  } else if (!this.stopWindows.get()) {
                     UnicastSubject var16 = UnicastSubject.create(this.bufferSize);
                     var4.add(var16);
                     var6.onNext(var16);

                     ObservableSource var15;
                     try {
                        var15 = (ObservableSource)ObjectHelper.requireNonNull(this.close.apply(var14.open), "The ObservableSource supplied is null");
                     } catch (Throwable var10) {
                        Exceptions.throwIfFatal(var10);
                        this.stopWindows.set(true);
                        var6.onError(var10);
                        continue;
                     }

                     OperatorWindowBoundaryCloseObserver var17 = new OperatorWindowBoundaryCloseObserver(this, var16);
                     if (this.resources.add(var17)) {
                        this.windows.getAndIncrement();
                        var15.subscribe(var17);
                     }
                  }
               } else {
                  Iterator var7 = var4.iterator();

                  while(var7.hasNext()) {
                     ((UnicastSubject)var7.next()).onNext(NotificationLite.getValue(var8));
                  }
               }
            }
         } while(var11 != 0);

      }

      void error(Throwable var1) {
         this.upstream.dispose();
         this.resources.dispose();
         this.onError(var1);
      }

      public boolean isDisposed() {
         return this.stopWindows.get();
      }

      public void onComplete() {
         if (!this.done) {
            this.done = true;
            if (this.enter()) {
               this.drainLoop();
            }

            if (this.windows.decrementAndGet() == 0L) {
               this.resources.dispose();
            }

            this.downstream.onComplete();
         }
      }

      public void onError(Throwable var1) {
         if (this.done) {
            RxJavaPlugins.onError(var1);
         } else {
            this.error = var1;
            this.done = true;
            if (this.enter()) {
               this.drainLoop();
            }

            if (this.windows.decrementAndGet() == 0L) {
               this.resources.dispose();
            }

            this.downstream.onError(var1);
         }
      }

      public void onNext(T var1) {
         if (this.fastEnter()) {
            Iterator var2 = this.ws.iterator();

            while(var2.hasNext()) {
               ((UnicastSubject)var2.next()).onNext(var1);
            }

            if (this.leave(-1) == 0) {
               return;
            }
         } else {
            this.queue.offer(NotificationLite.next(var1));
            if (!this.enter()) {
               return;
            }
         }

         this.drainLoop();
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
            if (this.stopWindows.get()) {
               return;
            }

            OperatorWindowBoundaryOpenObserver var2 = new OperatorWindowBoundaryOpenObserver(this);
            if (this.boundary.compareAndSet((Object)null, var2)) {
               this.open.subscribe(var2);
            }
         }

      }

      void open(B var1) {
         this.queue.offer(new WindowOperation((UnicastSubject)null, var1));
         if (this.enter()) {
            this.drainLoop();
         }

      }
   }

   static final class WindowOperation<T, B> {
      final B open;
      final UnicastSubject<T> w;

      WindowOperation(UnicastSubject<T> var1, B var2) {
         this.w = var1;
         this.open = var2;
      }
   }
}
