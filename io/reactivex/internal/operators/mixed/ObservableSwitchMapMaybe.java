package io.reactivex.internal.operators.mixed;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableSwitchMapMaybe<T, R> extends Observable<R> {
   final boolean delayErrors;
   final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
   final Observable<T> source;

   public ObservableSwitchMapMaybe(Observable<T> var1, Function<? super T, ? extends MaybeSource<? extends R>> var2, boolean var3) {
      this.source = var1;
      this.mapper = var2;
      this.delayErrors = var3;
   }

   protected void subscribeActual(Observer<? super R> var1) {
      if (!ScalarXMapZHelper.tryAsMaybe(this.source, this.mapper, var1)) {
         this.source.subscribe((Observer)(new SwitchMapMaybeMainObserver(var1, this.mapper, this.delayErrors)));
      }

   }

   static final class SwitchMapMaybeMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
      static final SwitchMapMaybeObserver<Object> INNER_DISPOSED = new SwitchMapMaybeObserver((SwitchMapMaybeMainObserver)null);
      private static final long serialVersionUID = -5402190102429853762L;
      volatile boolean cancelled;
      final boolean delayErrors;
      volatile boolean done;
      final Observer<? super R> downstream;
      final AtomicThrowable errors;
      final AtomicReference<SwitchMapMaybeObserver<R>> inner;
      final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
      Disposable upstream;

      SwitchMapMaybeMainObserver(Observer<? super R> var1, Function<? super T, ? extends MaybeSource<? extends R>> var2, boolean var3) {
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
         SwitchMapMaybeObserver var1 = INNER_DISPOSED;
         SwitchMapMaybeObserver var3 = (SwitchMapMaybeObserver)var2.getAndSet(var1);
         if (var3 != null && var3 != var1) {
            var3.dispose();
         }

      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            Observer var4 = this.downstream;
            AtomicThrowable var5 = this.errors;
            AtomicReference var6 = this.inner;
            int var1 = 1;

            while(true) {
               while(!this.cancelled) {
                  if (var5.get() != null && !this.delayErrors) {
                     var4.onError(var5.terminate());
                     return;
                  }

                  boolean var3 = this.done;
                  SwitchMapMaybeObserver var7 = (SwitchMapMaybeObserver)var6.get();
                  boolean var2;
                  if (var7 == null) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  if (var3 && var2) {
                     Throwable var9 = var5.terminate();
                     if (var9 != null) {
                        var4.onError(var9);
                     } else {
                        var4.onComplete();
                     }

                     return;
                  }

                  if (!var2 && var7.item != null) {
                     var6.compareAndSet(var7, (Object)null);
                     var4.onNext(var7.item);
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

      void innerComplete(SwitchMapMaybeObserver<R> var1) {
         if (this.inner.compareAndSet(var1, (Object)null)) {
            this.drain();
         }

      }

      void innerError(SwitchMapMaybeObserver<R> var1, Throwable var2) {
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
         SwitchMapMaybeObserver var2 = (SwitchMapMaybeObserver)this.inner.get();
         if (var2 != null) {
            var2.dispose();
         }

         MaybeSource var7;
         try {
            var7 = (MaybeSource)ObjectHelper.requireNonNull(this.mapper.apply(var1), "The mapper returned a null MaybeSource");
         } catch (Throwable var5) {
            Exceptions.throwIfFatal(var5);
            this.upstream.dispose();
            this.inner.getAndSet(INNER_DISPOSED);
            this.onError(var5);
            return;
         }

         SwitchMapMaybeObserver var6 = new SwitchMapMaybeObserver(this);

         while(true) {
            SwitchMapMaybeObserver var3 = (SwitchMapMaybeObserver)this.inner.get();
            if (var3 == INNER_DISPOSED) {
               break;
            }

            if (this.inner.compareAndSet(var3, var6)) {
               var7.subscribe(var6);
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

      static final class SwitchMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R> {
         private static final long serialVersionUID = 8042919737683345351L;
         volatile R item;
         final SwitchMapMaybeMainObserver<?, R> parent;

         SwitchMapMaybeObserver(SwitchMapMaybeMainObserver<?, R> var1) {
            this.parent = var1;
         }

         void dispose() {
            DisposableHelper.dispose(this);
         }

         public void onComplete() {
            this.parent.innerComplete(this);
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
