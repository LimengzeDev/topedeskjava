package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.observers.SerializedObserver;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableWithLatestFrom<T, U, R> extends AbstractObservableWithUpstream<T, R> {
   final BiFunction<? super T, ? super U, ? extends R> combiner;
   final ObservableSource<? extends U> other;

   public ObservableWithLatestFrom(ObservableSource<T> var1, BiFunction<? super T, ? super U, ? extends R> var2, ObservableSource<? extends U> var3) {
      super(var1);
      this.combiner = var2;
      this.other = var3;
   }

   public void subscribeActual(Observer<? super R> var1) {
      SerializedObserver var2 = new SerializedObserver(var1);
      WithLatestFromObserver var3 = new WithLatestFromObserver(var2, this.combiner);
      var2.onSubscribe(var3);
      this.other.subscribe(new WithLatestFromOtherObserver(this, var3));
      this.source.subscribe(var3);
   }

   static final class WithLatestFromObserver<T, U, R> extends AtomicReference<U> implements Observer<T>, Disposable {
      private static final long serialVersionUID = -312246233408980075L;
      final BiFunction<? super T, ? super U, ? extends R> combiner;
      final Observer<? super R> downstream;
      final AtomicReference<Disposable> other = new AtomicReference();
      final AtomicReference<Disposable> upstream = new AtomicReference();

      WithLatestFromObserver(Observer<? super R> var1, BiFunction<? super T, ? super U, ? extends R> var2) {
         this.downstream = var1;
         this.combiner = var2;
      }

      public void dispose() {
         DisposableHelper.dispose(this.upstream);
         DisposableHelper.dispose(this.other);
      }

      public boolean isDisposed() {
         return DisposableHelper.isDisposed((Disposable)this.upstream.get());
      }

      public void onComplete() {
         DisposableHelper.dispose(this.other);
         this.downstream.onComplete();
      }

      public void onError(Throwable var1) {
         DisposableHelper.dispose(this.other);
         this.downstream.onError(var1);
      }

      public void onNext(T var1) {
         Object var2 = this.get();
         if (var2 != null) {
            try {
               var1 = ObjectHelper.requireNonNull(this.combiner.apply(var1, var2), "The combiner returned a null value");
            } catch (Throwable var4) {
               Exceptions.throwIfFatal(var4);
               this.dispose();
               this.downstream.onError(var4);
               return;
            }

            this.downstream.onNext(var1);
         }

      }

      public void onSubscribe(Disposable var1) {
         DisposableHelper.setOnce(this.upstream, var1);
      }

      public void otherError(Throwable var1) {
         DisposableHelper.dispose(this.upstream);
         this.downstream.onError(var1);
      }

      public boolean setOther(Disposable var1) {
         return DisposableHelper.setOnce(this.other, var1);
      }
   }

   final class WithLatestFromOtherObserver implements Observer<U> {
      private final WithLatestFromObserver<T, U, R> parent;
      final ObservableWithLatestFrom this$0;

      WithLatestFromOtherObserver(ObservableWithLatestFrom var1, WithLatestFromObserver var2) {
         this.this$0 = var1;
         this.parent = var2;
      }

      public void onComplete() {
      }

      public void onError(Throwable var1) {
         this.parent.otherError(var1);
      }

      public void onNext(U var1) {
         this.parent.lazySet(var1);
      }

      public void onSubscribe(Disposable var1) {
         this.parent.setOther(var1);
      }
   }
}
