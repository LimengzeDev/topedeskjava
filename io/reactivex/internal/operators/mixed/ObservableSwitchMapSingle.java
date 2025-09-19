package io.reactivex.internal.operators.mixed;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableSwitchMapSingle<T, R> extends Observable<R> {
   final boolean delayErrors;
   final Function<? super T, ? extends SingleSource<? extends R>> mapper;
   final Observable<T> source;

   public ObservableSwitchMapSingle(Observable<T> var1, Function<? super T, ? extends SingleSource<? extends R>> var2, boolean var3) {
      this.source = var1;
      this.mapper = var2;
      this.delayErrors = var3;
   }

   protected void subscribeActual(Observer<? super R> var1) {
      if (!ScalarXMapZHelper.tryAsSingle(this.source, this.mapper, var1)) {
         this.source.subscribe((Observer)(new SwitchMapSingleMainObserver(var1, this.mapper, this.delayErrors)));
      }

   }

   static final class SwitchMapSingleMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
      static final SwitchMapSingleObserver<Object> INNER_DISPOSED = new SwitchMapSingleObserver((SwitchMapSingleMainObserver)null);
      private static final long serialVersionUID = -5402190102429853762L;
      volatile boolean cancelled;
      final boolean delayErrors;
      volatile boolean done;
      final Observer<? super R> downstream;
      final AtomicThrowable errors;
      final AtomicReference<SwitchMapSingleObserver<R>> inner;
      final Function<? super T, ? extends SingleSource<? extends R>> mapper;
      Disposable upstream;

      SwitchMapSingleMainObserver(Observer<? super R> var1, Function<? super T, ? extends SingleSource<? extends R>> var2, boolean var3) {
         this.downstream = var1;
         this.mapper = var2;
         this.delayErrors = var3;
         this.errors = new AtomicThrowable();
         this.inner = new AtomicReference();
      }

      public void dispose() {
         this.cancelled = true;
         this.upstream.dispose();
         this.disposeInner();
      }

      void disposeInner() {
         AtomicReference var2 = this.inner;
         SwitchMapSingleObserver var1 = INNER_DISPOSED;
         SwitchMapSingleObserver var3 = (SwitchMapSingleObserver)var2.getAndSet(var1);
         if (var3 != null && var3 != var1) {
            var3.dispose();
         }

      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            Observer var4 = this.downstream;
            AtomicThrowable var7 = this.errors;
            AtomicReference var5 = this.inner;
            int var1 = 1;

            while(true) {
               while(!this.cancelled) {
                  if (var7.get() != null && !this.delayErrors) {
                     var4.onError(var7.terminate());
                     return;
                  }

                  boolean var3 = this.done;
                  SwitchMapSingleObserver var6 = (SwitchMapSingleObserver)var5.get();
                  boolean var2;
                  if (var6 == null) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  if (var3 && var2) {
                     Throwable var9 = var7.terminate();
                     if (var9 != null) {
                        var4.onError(var9);
                     } else {
                        var4.onComplete();
                     }

                     return;
                  }

                  if (!var2 && var6.item != null) {
                     var5.compareAndSet(var6, (Object)null);
                     var4.onNext(var6.item);
                  } else {
                     int var8 = this.addAndGet(-var1);
                     var1 = var8;
                     if (var8 == 0) {
                        return;
                     }
                  }
               }

               return;
            }
         }
      }

      void innerError(SwitchMapSingleObserver<R> var1, Throwable var2) {
         if (this.inner.compareAndSet(var1, (Object)null) && this.errors.addThrowable(var2)) {
            if (!this.delayErrors) {
               this.upstream.dispose();
               this.disposeInner();
            }

            this.drain();
         } else {
            RxJavaPlugins.onError(var2);
         }
      }

      public boolean isDisposed() {
         return this.cancelled;
      }

      public void onComplete() {
         this.done = true;
         this.drain();
      }

      public void onError(Throwable var1) {
         if (this.errors.addThrowable(var1)) {
            if (!this.delayErrors) {
               this.disposeInner();
            }

            this.done = true;
            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         SwitchMapSingleObserver var2 = (SwitchMapSingleObserver)this.inner.get();
         if (var2 != null) {
            var2.dispose();
         }

         SingleSource var7;
         try {
            var7 = (SingleSource)ObjectHelper.requireNonNull(this.mapper.apply(var1), "The mapper returned a null SingleSource");
         } catch (Throwable var5) {
            Exceptions.throwIfFatal(var5);
            this.upstream.dispose();
            this.inner.getAndSet(INNER_DISPOSED);
            this.onError(var5);
            return;
         }

         SwitchMapSingleObserver var3 = new SwitchMapSingleObserver(this);

         while(true) {
            SwitchMapSingleObserver var6 = (SwitchMapSingleObserver)this.inner.get();
            if (var6 == INNER_DISPOSED) {
               break;
            }

            if (this.inner.compareAndSet(var6, var3)) {
               var7.subscribe(var3);
               break;
            }
         }

      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }

      static final class SwitchMapSingleObserver<R> extends AtomicReference<Disposable> implements SingleObserver<R> {
         private static final long serialVersionUID = 8042919737683345351L;
         volatile R item;
         final SwitchMapSingleMainObserver<?, R> parent;

         SwitchMapSingleObserver(SwitchMapSingleMainObserver<?, R> var1) {
            this.parent = var1;
         }

         void dispose() {
            DisposableHelper.dispose(this);
         }

         public void onError(Throwable var1) {
            this.parent.innerError(this, var1);
         }

         public void onSubscribe(Disposable var1) {
            DisposableHelper.setOnce(this, var1);
         }

         public void onSuccess(R var1) {
            this.item = var1;
            this.parent.drain();
         }
      }
   }
}
