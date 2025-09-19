package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.concurrent.Callable;

public final class ObservableToListSingle<T, U extends Collection<? super T>> extends Single<U> implements FuseToObservable<U> {
   final Callable<U> collectionSupplier;
   final ObservableSource<T> source;

   public ObservableToListSingle(ObservableSource<T> var1, int var2) {
      this.source = var1;
      this.collectionSupplier = Functions.createArrayList(var2);
   }

   public ObservableToListSingle(ObservableSource<T> var1, Callable<U> var2) {
      this.source = var1;
      this.collectionSupplier = var2;
   }

   public Observable<U> fuseToObservable() {
      return RxJavaPlugins.onAssembly((Observable)(new ObservableToList(this.source, this.collectionSupplier)));
   }

   public void subscribeActual(SingleObserver<? super U> var1) {
      Collection var2;
      try {
         var2 = (Collection)ObjectHelper.requireNonNull(this.collectionSupplier.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
      } catch (Throwable var4) {
         Exceptions.throwIfFatal(var4);
         EmptyDisposable.error(var4, var1);
         return;
      }

      this.source.subscribe(new ToListObserver(var1, var2));
   }

   static final class ToListObserver<T, U extends Collection<? super T>> implements Observer<T>, Disposable {
      U collection;
      final SingleObserver<? super U> downstream;
      Disposable upstream;

      ToListObserver(SingleObserver<? super U> var1, U var2) {
         this.downstream = var1;
         this.collection = var2;
      }

      public void dispose() {
         this.upstream.dispose();
      }

      public boolean isDisposed() {
         return this.upstream.isDisposed();
      }

      public void onComplete() {
         Collection var1 = this.collection;
         this.collection = null;
         this.downstream.onSuccess(var1);
      }

      public void onError(Throwable var1) {
         this.collection = null;
         this.downstream.onError(var1);
      }

      public void onNext(T var1) {
         this.collection.add(var1);
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }
   }
}
