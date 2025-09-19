package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

public final class SingleAmb<T> extends Single<T> {
   private final SingleSource<? extends T>[] sources;
   private final Iterable<? extends SingleSource<? extends T>> sourcesIterable;

   public SingleAmb(SingleSource<? extends T>[] var1, Iterable<? extends SingleSource<? extends T>> var2) {
      this.sources = var1;
      this.sourcesIterable = var2;
   }

   protected void subscribeActual(SingleObserver<? super T> var1) {
      Throwable var10000;
      label382: {
         SingleSource[] var5 = this.sources;
         int var2;
         int var3;
         if (var5 != null) {
            var3 = var5.length;
         } else {
            SingleSource[] var4 = new SingleSource[8];

            Iterator var6;
            boolean var10001;
            try {
               var6 = this.sourcesIterable.iterator();
            } catch (Throwable var25) {
               var10000 = var25;
               var10001 = false;
               break label382;
            }

            var2 = 0;

            while(true) {
               var5 = var4;
               var3 = var2;

               SingleSource var7;
               try {
                  if (!var6.hasNext()) {
                     break;
                  }

                  var7 = (SingleSource)var6.next();
               } catch (Throwable var26) {
                  var10000 = var26;
                  var10001 = false;
                  break label382;
               }

               if (var7 == null) {
                  try {
                     NullPointerException var29 = new NullPointerException("One of the sources is null");
                     EmptyDisposable.error(var29, (SingleObserver)var1);
                     return;
                  } catch (Throwable var24) {
                     var10000 = var24;
                     var10001 = false;
                     break label382;
                  }
               }

               var5 = var4;

               try {
                  if (var2 == var4.length) {
                     var5 = new SingleSource[(var2 >> 2) + var2];
                     System.arraycopy(var4, 0, var5, 0, var2);
                  }
               } catch (Throwable var27) {
                  var10000 = var27;
                  var10001 = false;
                  break label382;
               }

               var5[var2] = var7;
               ++var2;
               var4 = var5;
            }
         }

         AtomicBoolean var30 = new AtomicBoolean();
         CompositeDisposable var33 = new CompositeDisposable();
         var1.onSubscribe(var33);

         for(var2 = 0; var2 < var3; ++var2) {
            SingleSource var31 = var5[var2];
            if (var33.isDisposed()) {
               return;
            }

            if (var31 == null) {
               var33.dispose();
               NullPointerException var32 = new NullPointerException("One of the sources is null");
               if (var30.compareAndSet(false, true)) {
                  var1.onError(var32);
               } else {
                  RxJavaPlugins.onError(var32);
               }

               return;
            }

            var31.subscribe(new AmbSingleObserver(var1, var33, var30));
         }

         return;
      }

      Throwable var28 = var10000;
      Exceptions.throwIfFatal(var28);
      EmptyDisposable.error(var28, var1);
   }

   static final class AmbSingleObserver<T> implements SingleObserver<T> {
      final SingleObserver<? super T> downstream;
      final CompositeDisposable set;
      Disposable upstream;
      final AtomicBoolean winner;

      AmbSingleObserver(SingleObserver<? super T> var1, CompositeDisposable var2, AtomicBoolean var3) {
         this.downstream = var1;
         this.set = var2;
         this.winner = var3;
      }

      public void onError(Throwable var1) {
         if (this.winner.compareAndSet(false, true)) {
            this.set.delete(this.upstream);
            this.set.dispose();
            this.downstream.onError(var1);
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onSubscribe(Disposable var1) {
         this.upstream = var1;
         this.set.add(var1);
      }

      public void onSuccess(T var1) {
         if (this.winner.compareAndSet(false, true)) {
            this.set.delete(this.upstream);
            this.set.dispose();
            this.downstream.onSuccess(var1);
         }

      }
   }
}
