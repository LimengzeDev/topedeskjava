package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ObservableUsing<T, D> extends Observable<T> {
   final Consumer<? super D> disposer;
   final boolean eager;
   final Callable<? extends D> resourceSupplier;
   final Function<? super D, ? extends ObservableSource<? extends T>> sourceSupplier;

   public ObservableUsing(Callable<? extends D> var1, Function<? super D, ? extends ObservableSource<? extends T>> var2, Consumer<? super D> var3, boolean var4) {
      this.resourceSupplier = var1;
      this.sourceSupplier = var2;
      this.disposer = var3;
      this.eager = var4;
   }

   public void subscribeActual(Observer<? super T> var1) {
      Object var2;
      try {
         var2 = this.resourceSupplier.call();
      } catch (Throwable var15) {
         Exceptions.throwIfFatal(var15);
         EmptyDisposable.error(var15, var1);
         return;
      }

      ObservableSource var3;
      try {
         var3 = (ObservableSource)ObjectHelper.requireNonNull(this.sourceSupplier.apply(var2), "The sourceSupplier returned a null ObservableSource");
      } catch (Throwable var14) {
         Exceptions.throwIfFatal(var14);

         try {
            this.disposer.accept(var2);
         } catch (Throwable var13) {
            Exceptions.throwIfFatal(var13);
            EmptyDisposable.error(new CompositeException(new Throwable[]{var14, var13}), (Observer)var1);
            return;
         }

         EmptyDisposable.error(var14, var1);
         return;
      }

      var3.subscribe(new UsingObserver(var1, var2, this.disposer, this.eager));
   }

   static final class UsingObserver<T, D> extends AtomicBoolean implements Observer<T>, Disposable {
      private static final long serialVersionUID = 5904473792286235046L;
      final Consumer<? super D> disposer;
      final Observer<? super T> downstream;
      final boolean eager;
      final D resource;
      Disposable upstream;

      UsingObserver(Observer<? super T> var1, D var2, Consumer<? super D> var3, boolean var4) {
         this.downstream = var1;
         this.resource = var2;
         this.disposer = var3;
         this.eager = var4;
      }

      public void dispose() {
         this.disposeAfter();
         this.upstream.dispose();
      }

      void disposeAfter() {
         if (this.compareAndSet(false, true)) {
            try {
               this.disposer.accept(this.resource);
            } catch (Throwable var3) {
               Exceptions.throwIfFatal(var3);
               RxJavaPlugins.onError(var3);
               return;
            }
         }

      }

      public boolean isDisposed() {
         return this.get();
      }

      public void onComplete() {
         if (this.eager) {
            if (this.compareAndSet(false, true)) {
               try {
                  this.disposer.accept(this.resource);
               } catch (Throwable var3) {
                  Exceptions.throwIfFatal(var3);
                  this.downstream.onError(var3);
                  return;
               }
            }

            this.upstream.dispose();
            this.downstream.onComplete();
         } else {
            this.downstream.onComplete();
            this.upstream.dispose();
            this.disposeAfter();
         }

      }

      public void onError(Throwable var1) {
         if (this.eager) {
            Object var2 = var1;
            if (this.compareAndSet(false, true)) {
               label43: {
                  try {
                     this.disposer.accept(this.resource);
                  } catch (Throwable var4) {
                     Exceptions.throwIfFatal(var4);
                     var2 = new CompositeException(new Throwable[]{var1, var4});
                     break label43;
                  }

                  var2 = var1;
               }
            }

            this.upstream.dispose();
            this.downstream.onError((Throwable)var2);
         } else {
            this.downstream.onError(var1);
            this.upstream.dispose();
            this.disposeAfter();
         }

      }

      public void onNext(T var1) {
         this.downstream.onNext(var1);
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }
   }
}
