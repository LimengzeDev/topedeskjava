package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleFlatMap<T, R> extends Single<R> {
   final Function<? super T, ? extends SingleSource<? extends R>> mapper;
   final SingleSource<? extends T> source;

   public SingleFlatMap(SingleSource<? extends T> var1, Function<? super T, ? extends SingleSource<? extends R>> var2) {
      this.mapper = var2;
      this.source = var1;
   }

   protected void subscribeActual(SingleObserver<? super R> var1) {
      this.source.subscribe(new SingleFlatMapCallback(var1, this.mapper));
   }

   static final class SingleFlatMapCallback<T, R> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable {
      private static final long serialVersionUID = 3258103020495908596L;
      final SingleObserver<? super R> downstream;
      final Function<? super T, ? extends SingleSource<? extends R>> mapper;

      SingleFlatMapCallback(SingleObserver<? super R> var1, Function<? super T, ? extends SingleSource<? extends R>> var2) {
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
         SingleSource var4;
         try {
            var4 = (SingleSource)ObjectHelper.requireNonNull(this.mapper.apply(var1), "The single returned by the mapper is null");
         } catch (Throwable var3) {
            Exceptions.throwIfFatal(var3);
            this.downstream.onError(var3);
            return;
         }

         if (!this.isDisposed()) {
            var4.subscribe(new FlatMapSingleObserver(this, this.downstream));
         }

      }

      static final class FlatMapSingleObserver<R> implements SingleObserver<R> {
         final SingleObserver<? super R> downstream;
         final AtomicReference<Disposable> parent;

         FlatMapSingleObserver(AtomicReference<Disposable> var1, SingleObserver<? super R> var2) {
            this.parent = var1;
            this.downstream = var2;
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
   }
}
