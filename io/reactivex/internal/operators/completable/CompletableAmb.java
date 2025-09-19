package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

public final class CompletableAmb extends Completable {
   private final CompletableSource[] sources;
   private final Iterable<? extends CompletableSource> sourcesIterable;

   public CompletableAmb(CompletableSource[] var1, Iterable<? extends CompletableSource> var2) {
      this.sources = var1;
      this.sourcesIterable = var2;
   }

   public void subscribeActual(CompletableObserver var1) {
      CompletableSource[] var5 = this.sources;
      int var2;
      int var3;
      CompletableSource var7;
      if (var5 == null) {
         label399: {
            CompletableSource[] var4 = new CompletableSource[8];

            Throwable var10000;
            label400: {
               Iterator var6;
               boolean var10001;
               try {
                  var6 = this.sourcesIterable.iterator();
               } catch (Throwable var27) {
                  var10000 = var27;
                  var10001 = false;
                  break label400;
               }

               var2 = 0;

               while(true) {
                  var5 = var4;
                  var3 = var2;

                  try {
                     if (!var6.hasNext()) {
                        break label399;
                     }

                     var7 = (CompletableSource)var6.next();
                  } catch (Throwable var25) {
                     var10000 = var25;
                     var10001 = false;
                     break;
                  }

                  if (var7 == null) {
                     try {
                        NullPointerException var29 = new NullPointerException("One of the sources is null");
                        EmptyDisposable.error(var29, (CompletableObserver)var1);
                        return;
                     } catch (Throwable var24) {
                        var10000 = var24;
                        var10001 = false;
                        break;
                     }
                  }

                  var5 = var4;

                  try {
                     if (var2 == var4.length) {
                        var5 = new CompletableSource[(var2 >> 2) + var2];
                        System.arraycopy(var4, 0, var5, 0, var2);
                     }
                  } catch (Throwable var26) {
                     var10000 = var26;
                     var10001 = false;
                     break;
                  }

                  var5[var2] = var7;
                  ++var2;
                  var4 = var5;
               }
            }

            Throwable var28 = var10000;
            Exceptions.throwIfFatal(var28);
            EmptyDisposable.error(var28, var1);
            return;
         }
      } else {
         var3 = var5.length;
      }

      CompositeDisposable var30 = new CompositeDisposable();
      var1.onSubscribe(var30);
      AtomicBoolean var31 = new AtomicBoolean();

      for(var2 = 0; var2 < var3; ++var2) {
         var7 = var5[var2];
         if (var30.isDisposed()) {
            return;
         }

         if (var7 == null) {
            NullPointerException var32 = new NullPointerException("One of the sources is null");
            if (var31.compareAndSet(false, true)) {
               var30.dispose();
               var1.onError(var32);
            } else {
               RxJavaPlugins.onError(var32);
            }

            return;
         }

         var7.subscribe(new Amb(var31, var30, var1));
      }

      if (var3 == 0) {
         var1.onComplete();
      }

   }

   static final class Amb implements CompletableObserver {
      final CompletableObserver downstream;
      final AtomicBoolean once;
      final CompositeDisposable set;
      Disposable upstream;

      Amb(AtomicBoolean var1, CompositeDisposable var2, CompletableObserver var3) {
         this.once = var1;
         this.set = var2;
         this.downstream = var3;
      }

      public void onComplete() {
         if (this.once.compareAndSet(false, true)) {
            this.set.delete(this.upstream);
            this.set.dispose();
            this.downstream.onComplete();
         }

      }

      public void onError(Throwable var1) {
         if (this.once.compareAndSet(false, true)) {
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
   }
}
