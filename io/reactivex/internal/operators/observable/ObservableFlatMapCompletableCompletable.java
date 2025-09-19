package io.reactivex.internal.operators.observable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableFlatMapCompletableCompletable<T> extends Completable implements FuseToObservable<T> {
   final boolean delayErrors;
   final Function<? super T, ? extends CompletableSource> mapper;
   final ObservableSource<T> source;

   public ObservableFlatMapCompletableCompletable(ObservableSource<T> var1, Function<? super T, ? extends CompletableSource> var2, boolean var3) {
      this.source = var1;
      this.mapper = var2;
      this.delayErrors = var3;
   }

   public Observable<T> fuseToObservable() {
      return RxJavaPlugins.onAssembly((Observable)(new ObservableFlatMapCompletable(this.source, this.mapper, this.delayErrors)));
   }

   protected void subscribeActual(CompletableObserver var1) {
      this.source.subscribe(new FlatMapCompletableMainObserver(var1, this.mapper, this.delayErrors));
   }

   static final class FlatMapCompletableMainObserver<T> extends AtomicInteger implements Disposable, Observer<T> {
      private static final long serialVersionUID = 8443155186132538303L;
      final boolean delayErrors;
      volatile boolean disposed;
      final CompletableObserver downstream;
      final AtomicThrowable errors;
      final Function<? super T, ? extends CompletableSource> mapper;
      final CompositeDisposable set;
      Disposable upstream;

      FlatMapCompletableMainObserver(CompletableObserver var1, Function<? super T, ? extends CompletableSource> var2, boolean var3) {
         this.downstream = var1;
         this.mapper = var2;
         this.delayErrors = var3;
         this.errors = new AtomicThrowable();
         this.set = new CompositeDisposable();
         this.lazySet(1);
      }

      public void dispose() {
         this.disposed = true;
         this.upstream.dispose();
         this.set.dispose();
      }

      void innerComplete(FlatMapCompletableMainObserver<T>.InnerObserver var1) {
         this.set.delete(var1);
         this.onComplete();
      }

      void innerError(FlatMapCompletableMainObserver<T>.InnerObserver var1, Throwable var2) {
         this.set.delete(var1);
         this.onError(var2);
      }

      public boolean isDisposed() {
         return this.upstream.isDisposed();
      }

      public void onComplete() {
         if (this.decrementAndGet() == 0) {
            Throwable var1 = this.errors.terminate();
            if (var1 != null) {
               this.downstream.onError(var1);
            } else {
               this.downstream.onComplete();
            }
         }

      }

      public void onError(Throwable var1) {
         if (this.errors.addThrowable(var1)) {
            if (this.delayErrors) {
               if (this.decrementAndGet() == 0) {
                  var1 = this.errors.terminate();
                  this.downstream.onError(var1);
               }
            } else {
               this.dispose();
               if (this.getAndSet(0) > 0) {
                  var1 = this.errors.terminate();
                  this.downstream.onError(var1);
               }
            }
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         CompletableSource var2;
         try {
            var2 = (CompletableSource)ObjectHelper.requireNonNull(this.mapper.apply(var1), "The mapper returned a null CompletableSource");
         } catch (Throwable var4) {
            Exceptions.throwIfFatal(var4);
            this.upstream.dispose();
            this.onError(var4);
            return;
         }

         this.getAndIncrement();
         InnerObserver var5 = new InnerObserver(this);
         if (!this.disposed && this.set.add(var5)) {
            var2.subscribe(var5);
         }

      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }

      final class InnerObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {
         private static final long serialVersionUID = 8606673141535671828L;
         final FlatMapCompletableMainObserver this$0;

         InnerObserver(FlatMapCompletableMainObserver var1) {
            this.this$0 = var1;
         }

         public void dispose() {
            DisposableHelper.dispose(this);
         }

         public boolean isDisposed() {
            return DisposableHelper.isDisposed((Disposable)this.get());
         }

         public void onComplete() {
            this.this$0.innerComplete(this);
         }

         public void onError(Throwable var1) {
            this.this$0.innerError(this, var1);
         }

         public void onSubscribe(Disposable var1) {
            DisposableHelper.setOnce(this, var1);
         }
      }
   }
}
