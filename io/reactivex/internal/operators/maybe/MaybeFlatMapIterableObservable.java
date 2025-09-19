package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicQueueDisposable;
import java.util.Iterator;

public final class MaybeFlatMapIterableObservable<T, R> extends Observable<R> {
   final Function<? super T, ? extends Iterable<? extends R>> mapper;
   final MaybeSource<T> source;

   public MaybeFlatMapIterableObservable(MaybeSource<T> var1, Function<? super T, ? extends Iterable<? extends R>> var2) {
      this.source = var1;
      this.mapper = var2;
   }

   protected void subscribeActual(Observer<? super R> var1) {
      this.source.subscribe(new FlatMapIterableObserver(var1, this.mapper));
   }

   static final class FlatMapIterableObserver<T, R> extends BasicQueueDisposable<R> implements MaybeObserver<T> {
      volatile boolean cancelled;
      final Observer<? super R> downstream;
      volatile Iterator<? extends R> it;
      final Function<? super T, ? extends Iterable<? extends R>> mapper;
      boolean outputFused;
      Disposable upstream;

      FlatMapIterableObserver(Observer<? super R> var1, Function<? super T, ? extends Iterable<? extends R>> var2) {
         this.downstream = var1;
         this.mapper = var2;
      }

      public void clear() {
         this.it = null;
      }

      public void dispose() {
         this.cancelled = true;
         this.upstream.dispose();
         this.upstream = DisposableHelper.DISPOSED;
      }

      public boolean isDisposed() {
         return this.cancelled;
      }

      public boolean isEmpty() {
         boolean var1;
         if (this.it == null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void onComplete() {
         this.downstream.onComplete();
      }

      public void onError(Throwable var1) {
         this.upstream = DisposableHelper.DISPOSED;
         this.downstream.onError(var1);
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }

      public void onSuccess(T var1) {
         Observer var3 = this.downstream;

         boolean var2;
         Iterator var4;
         try {
            var4 = ((Iterable)this.mapper.apply(var1)).iterator();
            var2 = var4.hasNext();
         } catch (Throwable var16) {
            Exceptions.throwIfFatal(var16);
            var3.onError(var16);
            return;
         }

         if (!var2) {
            var3.onComplete();
         } else {
            this.it = var4;
            if (this.outputFused) {
               var3.onNext((Object)null);
               var3.onComplete();
            } else {
               while(!this.cancelled) {
                  try {
                     var1 = var4.next();
                  } catch (Throwable var14) {
                     Exceptions.throwIfFatal(var14);
                     var3.onError(var14);
                     return;
                  }

                  var3.onNext(var1);
                  if (this.cancelled) {
                     return;
                  }

                  try {
                     var2 = var4.hasNext();
                  } catch (Throwable var15) {
                     Exceptions.throwIfFatal(var15);
                     var3.onError(var15);
                     return;
                  }

                  if (!var2) {
                     var3.onComplete();
                     return;
                  }
               }

            }
         }
      }

      public R poll() throws Exception {
         Iterator var1 = this.it;
         if (var1 != null) {
            Object var2 = ObjectHelper.requireNonNull(var1.next(), "The iterator returned a null value");
            if (!var1.hasNext()) {
               this.it = null;
            }

            return var2;
         } else {
            return null;
         }
      }

      public int requestFusion(int var1) {
         if ((var1 & 2) != 0) {
            this.outputFused = true;
            return 2;
         } else {
            return 0;
         }
      }
   }
}
