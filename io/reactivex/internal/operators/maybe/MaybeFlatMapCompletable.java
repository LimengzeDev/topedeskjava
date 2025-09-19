package io.reactivex.internal.operators.maybe;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeFlatMapCompletable<T> extends Completable {
   final Function<? super T, ? extends CompletableSource> mapper;
   final MaybeSource<T> source;

   public MaybeFlatMapCompletable(MaybeSource<T> var1, Function<? super T, ? extends CompletableSource> var2) {
      this.source = var1;
      this.mapper = var2;
   }

   protected void subscribeActual(CompletableObserver var1) {
      FlatMapCompletableObserver var2 = new FlatMapCompletableObserver(var1, this.mapper);
      var1.onSubscribe(var2);
      this.source.subscribe(var2);
   }

   static final class FlatMapCompletableObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, CompletableObserver, Disposable {
      private static final long serialVersionUID = -2177128922851101253L;
      final CompletableObserver downstream;
      final Function<? super T, ? extends CompletableSource> mapper;

      FlatMapCompletableObserver(CompletableObserver var1, Function<? super T, ? extends CompletableSource> var2) {
         this.downstream = var1;
         this.mapper = var2;
      }

      public void dispose() {
         DisposableHelper.dispose(this);
      }

      public boolean isDisposed() {
         return DisposableHelper.isDisposed((Disposable)this.get());
      }

      public void onComplete() {
         this.downstream.onComplete();
      }

      public void onError(Throwable var1) {
         this.downstream.onError(var1);
      }

      public void onSubscribe(Disposable var1) {
         DisposableHelper.replace(this, var1);
      }

      public void onSuccess(T var1) {
         CompletableSource var4;
         try {
            var4 = (CompletableSource)ObjectHelper.requireNonNull(this.mapper.apply(var1), "The mapper returned a null CompletableSource");
         } catch (Throwable var3) {
            Exceptions.throwIfFatal(var3);
            this.onError(var3);
            return;
         }

         if (!this.isDisposed()) {
            var4.subscribe(this);
         }

      }
   }
}
