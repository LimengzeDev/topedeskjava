package io.reactivex.internal.operators.observable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableMergeWithCompletable<T> extends AbstractObservableWithUpstream<T, T> {
   final CompletableSource other;

   public ObservableMergeWithCompletable(Observable<T> var1, CompletableSource var2) {
      super(var1);
      this.other = var2;
   }

   protected void subscribeActual(Observer<? super T> var1) {
      MergeWithObserver var2 = new MergeWithObserver(var1);
      var1.onSubscribe(var2);
      this.source.subscribe(var2);
      this.other.subscribe(var2.otherObserver);
   }

   static final class MergeWithObserver<T> extends AtomicInteger implements Observer<T>, Disposable {
      private static final long serialVersionUID = -4592979584110982903L;
      final Observer<? super T> downstream;
      final AtomicThrowable error;
      final AtomicReference<Disposable> mainDisposable;
      volatile boolean mainDone;
      volatile boolean otherDone;
      final OtherObserver otherObserver;

      MergeWithObserver(Observer<? super T> var1) {
         this.downstream = var1;
         this.mainDisposable = new AtomicReference();
         this.otherObserver = new OtherObserver(this);
         this.error = new AtomicThrowable();
      }

      public void dispose() {
         DisposableHelper.dispose(this.mainDisposable);
         DisposableHelper.dispose(this.otherObserver);
      }

      public boolean isDisposed() {
         return DisposableHelper.isDisposed((Disposable)this.mainDisposable.get());
      }

      public void onComplete() {
         this.mainDone = true;
         if (this.otherDone) {
            HalfSerializer.onComplete((Observer)this.downstream, this, this.error);
         }

      }

      public void onError(Throwable var1) {
         DisposableHelper.dispose(this.otherObserver);
         HalfSerializer.onError((Observer)this.downstream, var1, this, this.error);
      }

      public void onNext(T var1) {
         HalfSerializer.onNext((Observer)this.downstream, var1, this, this.error);
      }

      public void onSubscribe(Disposable var1) {
         DisposableHelper.setOnce(this.mainDisposable, var1);
      }

      void otherComplete() {
         this.otherDone = true;
         if (this.mainDone) {
            HalfSerializer.onComplete((Observer)this.downstream, this, this.error);
         }

      }

      void otherError(Throwable var1) {
         DisposableHelper.dispose(this.mainDisposable);
         HalfSerializer.onError((Observer)this.downstream, var1, this, this.error);
      }

      static final class OtherObserver extends AtomicReference<Disposable> implements CompletableObserver {
         private static final long serialVersionUID = -2935427570954647017L;
         final MergeWithObserver<?> parent;

         OtherObserver(MergeWithObserver<?> var1) {
            this.parent = var1;
         }

         public void onComplete() {
            this.parent.otherComplete();
         }

         public void onError(Throwable var1) {
            this.parent.otherError(var1);
         }

         public void onSubscribe(Disposable var1) {
            DisposableHelper.setOnce(this, var1);
         }
      }
   }
}
