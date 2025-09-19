package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

public final class MaybeAmb<T> extends Maybe<T> {
   private final MaybeSource<? extends T>[] sources;
   private final Iterable<? extends MaybeSource<? extends T>> sourcesIterable;

   public MaybeAmb(MaybeSource<? extends T>[] var1, Iterable<? extends MaybeSource<? extends T>> var2) {
      this.sources = var1;
      this.sourcesIterable = var2;
   }

   protected void subscribeActual(MaybeObserver<? super T> var1) {
      MaybeSource[] var5 = this.sources;
      int var2;
      int var3;
      MaybeSource var7;
      if (var5 == null) {
         label399: {
            MaybeSource[] var4 = new MaybeSource[8];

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

                     var7 = (MaybeSource)var6.next();
                  } catch (Throwable var25) {
                     var10000 = var25;
                     var10001 = false;
                     break;
                  }

                  if (var7 == null) {
                     try {
                        NullPointerException var29 = new NullPointerException("One of the sources is null");
                        EmptyDisposable.error(var29, (MaybeObserver)var1);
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
                        var5 = new MaybeSource[(var2 >> 2) + var2];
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

      CompositeDisposable var31 = new CompositeDisposable();
      var1.onSubscribe(var31);
      AtomicBoolean var30 = new AtomicBoolean();

      for(var2 = 0; var2 < var3; ++var2) {
         var7 = var5[var2];
         if (var31.isDisposed()) {
            return;
         }

         if (var7 == null) {
            var31.dispose();
            NullPointerException var32 = new NullPointerException("One of the MaybeSources is null");
            if (var30.compareAndSet(false, true)) {
               var1.onError(var32);
            } else {
               RxJavaPlugins.onError(var32);
            }

            return;
         }

         var7.subscribe(new AmbMaybeObserver(var1, var31, var30));
      }

      if (var3 == 0) {
         var1.onComplete();
      }

   }

   static final class AmbMaybeObserver<T> implements MaybeObserver<T> {
      final MaybeObserver<? super T> downstream;
      final CompositeDisposable set;
      Disposable upstream;
      final AtomicBoolean winner;

      AmbMaybeObserver(MaybeObserver<? super T> var1, CompositeDisposable var2, AtomicBoolean var3) {
         this.downstream = var1;
         this.set = var2;
         this.winner = var3;
      }

      public void onComplete() {
         if (this.winner.compareAndSet(false, true)) {
            this.set.delete(this.upstream);
            this.set.dispose();
            this.downstream.onComplete();
         }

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
