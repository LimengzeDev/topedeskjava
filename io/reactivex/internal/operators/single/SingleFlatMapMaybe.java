package io.reactivex.internal.operators.single;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleFlatMapMaybe<T, R> extends Maybe<R> {
   final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
   final SingleSource<? extends T> source;

   public SingleFlatMapMaybe(SingleSource<? extends T> var1, Function<? super T, ? extends MaybeSource<? extends R>> var2) {
      this.mapper = var2;
      this.source = var1;
   }

   protected void subscribeActual(MaybeObserver<? super R> var1) {
      this.source.subscribe(new FlatMapSingleObserver(var1, this.mapper));
   }

   static final class FlatMapMaybeObserver<R> implements MaybeObserver<R> {
      final MaybeObserver<? super R> downstream;
      final AtomicReference<Disposable> parent;

      FlatMapMaybeObserver(AtomicReference<Disposable> var1, MaybeObserver<? super R> var2) {
         this.parent = var1;
         this.downstream = var2;
      }

      public void onComplete() {
         this.downstream.onComplete();
      }

      public void onError(Throwable var1) {
         this.downstream.onError(var1);
      }

      public void onSubscribe(Disposable var1) {
         DisposableHelper.replace(this.parent, var1);
      }

      public void onSuccess(R var1) {
         this.downstream.onSuccess(var1);
      }
   }

   static final class FlatMapSingleObserver<T, R> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable {
      private static final long serialVersionUID = -5843758257109742742L;
      final MaybeObserver<? super R> downstream;
      final Function<? super T, ? extends MaybeSource<? extends R>> mapper;

      FlatMapSingleObserver(MaybeObserver<? super R> var1, Function<? super T, ? extends MaybeSource<? extends R>> var2) {
         this.downstream = var1;
         this.mapper = var2;
      }

      public void dispose() {
         DisposableHelper.dispose(this);
      }

      public boolean isDisposed() {
         return DisposableHelper.isDisposed((Disposable)this.get());
      }

      public void onError(Throwable var1) {
         this.downstream.onError(var1);
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.setOnce(this, var1)) {
            this.downstream.onSubscribe(this);
         }

      }

      public void onSuccess(T var1) {
         MaybeSource var4;
         try {
            var4 = (MaybeSource)ObjectHelper.requireNonNull(this.mapper.apply(var1), "The mapper returned a null MaybeSource");
         } catch (Throwable var3) {
            Exceptions.throwIfFatal(var3);
            this.onError(var3);
            return;
         }

         if (!this.isDisposed()) {
            var4.subscribe(new FlatMapMaybeObserver(this, this.downstream));
         }

      }
   }
}
