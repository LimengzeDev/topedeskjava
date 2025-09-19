package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

public final class ObservableMapNotification<T, R> extends AbstractObservableWithUpstream<T, ObservableSource<? extends R>> {
   final Callable<? extends ObservableSource<? extends R>> onCompleteSupplier;
   final Function<? super Throwable, ? extends ObservableSource<? extends R>> onErrorMapper;
   final Function<? super T, ? extends ObservableSource<? extends R>> onNextMapper;

   public ObservableMapNotification(ObservableSource<T> var1, Function<? super T, ? extends ObservableSource<? extends R>> var2, Function<? super Throwable, ? extends ObservableSource<? extends R>> var3, Callable<? extends ObservableSource<? extends R>> var4) {
      super(var1);
      this.onNextMapper = var2;
      this.onErrorMapper = var3;
      this.onCompleteSupplier = var4;
   }

   public void subscribeActual(Observer<? super ObservableSource<? extends R>> var1) {
      this.source.subscribe(new MapNotificationObserver(var1, this.onNextMapper, this.onErrorMapper, this.onCompleteSupplier));
   }

   static final class MapNotificationObserver<T, R> implements Observer<T>, Disposable {
      final Observer<? super ObservableSource<? extends R>> downstream;
      final Callable<? extends ObservableSource<? extends R>> onCompleteSupplier;
      final Function<? super Throwable, ? extends ObservableSource<? extends R>> onErrorMapper;
      final Function<? super T, ? extends ObservableSource<? extends R>> onNextMapper;
      Disposable upstream;

      MapNotificationObserver(Observer<? super ObservableSource<? extends R>> var1, Function<? super T, ? extends ObservableSource<? extends R>> var2, Function<? super Throwable, ? extends ObservableSource<? extends R>> var3, Callable<? extends ObservableSource<? extends R>> var4) {
         this.downstream = var1;
         this.onNextMapper = var2;
         this.onErrorMapper = var3;
         this.onCompleteSupplier = var4;
      }

      public void dispose() {
         this.upstream.dispose();
      }

      public boolean isDisposed() {
         return this.upstream.isDisposed();
      }

      public void onComplete() {
         ObservableSource var1;
         try {
            var1 = (ObservableSource)ObjectHelper.requireNonNull(this.onCompleteSupplier.call(), "The onComplete ObservableSource returned is null");
         } catch (Throwable var3) {
            Exceptions.throwIfFatal(var3);
            this.downstream.onError(var3);
            return;
         }

         this.downstream.onNext(var1);
         this.downstream.onComplete();
      }

      public void onError(Throwable var1) {
         ObservableSource var2;
         try {
            var2 = (ObservableSource)ObjectHelper.requireNonNull(this.onErrorMapper.apply(var1), "The onError ObservableSource returned is null");
         } catch (Throwable var4) {
            Exceptions.throwIfFatal(var4);
            this.downstream.onError(new CompositeException(new Throwable[]{var1, var4}));
            return;
         }

         this.downstream.onNext(var2);
         this.downstream.onComplete();
      }

      public void onNext(T var1) {
         ObservableSource var4;
         try {
            var4 = (ObservableSource)ObjectHelper.requireNonNull(this.onNextMapper.apply(var1), "The onNext ObservableSource returned is null");
         } catch (Throwable var3) {
            Exceptions.throwIfFatal(var3);
            this.downstream.onError(var3);
            return;
         }

         this.downstream.onNext(var4);
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }
   }
}
