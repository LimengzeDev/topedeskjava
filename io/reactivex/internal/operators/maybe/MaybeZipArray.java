package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeZipArray<T, R> extends Maybe<R> {
   final MaybeSource<? extends T>[] sources;
   final Function<? super Object[], ? extends R> zipper;

   public MaybeZipArray(MaybeSource<? extends T>[] var1, Function<? super Object[], ? extends R> var2) {
      this.sources = var1;
      this.zipper = var2;
   }

   protected void subscribeActual(MaybeObserver<? super R> var1) {
      MaybeSource[] var5 = this.sources;
      int var3 = var5.length;
      int var2 = 0;
      if (var3 == 1) {
         var5[0].subscribe(new MaybeMap.MapMaybeObserver(var1, new SingletonArrayFunc(this)));
      } else {
         ZipCoordinator var4 = new ZipCoordinator(var1, var3, this.zipper);
         var1.onSubscribe(var4);

         while(var2 < var3) {
            if (var4.isDisposed()) {
               return;
            }

            MaybeSource var6 = var5[var2];
            if (var6 == null) {
               var4.innerError(new NullPointerException("One of the sources is null"), var2);
               return;
            }

            var6.subscribe(var4.observers[var2]);
            ++var2;
         }

      }
   }

   final class SingletonArrayFunc implements Function<T, R> {
      final MaybeZipArray this$0;

      SingletonArrayFunc(MaybeZipArray var1) {
         this.this$0 = var1;
      }

      public R apply(T var1) throws Exception {
         return ObjectHelper.requireNonNull(this.this$0.zipper.apply(new Object[]{var1}), "The zipper returned a null value");
      }
   }

   static final class ZipCoordinator<T, R> extends AtomicInteger implements Disposable {
      private static final long serialVersionUID = -5556924161382950569L;
      final MaybeObserver<? super R> downstream;
      final ZipMaybeObserver<T>[] observers;
      final Object[] values;
      final Function<? super Object[], ? extends R> zipper;

      ZipCoordinator(MaybeObserver<? super R> var1, int var2, Function<? super Object[], ? extends R> var3) {
         super(var2);
         this.downstream = var1;
         this.zipper = var3;
         ZipMaybeObserver[] var5 = new ZipMaybeObserver[var2];

         for(int var4 = 0; var4 < var2; ++var4) {
            var5[var4] = new ZipMaybeObserver(this, var4);
         }

         this.observers = var5;
         this.values = new Object[var2];
      }

      public void dispose() {
         int var1 = 0;
         if (this.getAndSet(0) > 0) {
            ZipMaybeObserver[] var3 = this.observers;

            for(int var2 = var3.length; var1 < var2; ++var1) {
               var3[var1].dispose();
            }
         }

      }

      void disposeExcept(int var1) {
         ZipMaybeObserver[] var5 = this.observers;
         int var4 = var5.length;
         int var2 = 0;

         while(true) {
            int var3 = var1;
            if (var2 >= var1) {
               while(true) {
                  ++var3;
                  if (var3 >= var4) {
                     return;
                  }

                  var5[var3].dispose();
               }
            }

            var5[var2].dispose();
            ++var2;
         }
      }

      void innerComplete(int var1) {
         if (this.getAndSet(0) > 0) {
            this.disposeExcept(var1);
            this.downstream.onComplete();
         }

      }

      void innerError(Throwable var1, int var2) {
         if (this.getAndSet(0) > 0) {
            this.disposeExcept(var2);
            this.downstream.onError(var1);
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      void innerSuccess(T var1, int var2) {
         this.values[var2] = var1;
         if (this.decrementAndGet() == 0) {
            try {
               var1 = ObjectHelper.requireNonNull(this.zipper.apply(this.values), "The zipper returned a null value");
            } catch (Throwable var4) {
               Exceptions.throwIfFatal(var4);
               this.downstream.onError(var4);
               return;
            }

            this.downstream.onSuccess(var1);
         }

      }

      public boolean isDisposed() {
         boolean var1;
         if (this.get() <= 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   static final class ZipMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {
      private static final long serialVersionUID = 3323743579927613702L;
      final int index;
      final ZipCoordinator<T, ?> parent;

      ZipMaybeObserver(ZipCoordinator<T, ?> var1, int var2) {
         this.parent = var1;
         this.index = var2;
      }

      public void dispose() {
         DisposableHelper.dispose(this);
      }

      public void onComplete() {
         this.parent.innerComplete(this.index);
      }

      public void onError(Throwable var1) {
         this.parent.innerError(var1, this.index);
      }

      public void onSubscribe(Disposable var1) {
         DisposableHelper.setOnce(this, var1);
      }

      public void onSuccess(T var1) {
         this.parent.innerSuccess(var1, this.index);
      }
   }
}
