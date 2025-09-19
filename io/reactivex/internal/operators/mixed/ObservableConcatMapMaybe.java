package io.reactivex.internal.operators.mixed;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableConcatMapMaybe<T, R> extends Observable<R> {
   final ErrorMode errorMode;
   final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
   final int prefetch;
   final Observable<T> source;

   public ObservableConcatMapMaybe(Observable<T> var1, Function<? super T, ? extends MaybeSource<? extends R>> var2, ErrorMode var3, int var4) {
      this.source = var1;
      this.mapper = var2;
      this.errorMode = var3;
      this.prefetch = var4;
   }

   protected void subscribeActual(Observer<? super R> var1) {
      if (!ScalarXMapZHelper.tryAsMaybe(this.source, this.mapper, var1)) {
         this.source.subscribe((Observer)(new ConcatMapMaybeMainObserver(var1, this.mapper, this.prefetch, this.errorMode)));
      }

   }

   static final class ConcatMapMaybeMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
      static final int STATE_ACTIVE = 1;
      static final int STATE_INACTIVE = 0;
      static final int STATE_RESULT_VALUE = 2;
      private static final long serialVersionUID = -9140123220065488293L;
      volatile boolean cancelled;
      volatile boolean done;
      final Observer<? super R> downstream;
      final ErrorMode errorMode;
      final AtomicThrowable errors;
      final ConcatMapMaybeObserver<R> inner;
      R item;
      final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
      final SimplePlainQueue<T> queue;
      volatile int state;
      Disposable upstream;

      ConcatMapMaybeMainObserver(Observer<? super R> var1, Function<? super T, ? extends MaybeSource<? extends R>> var2, int var3, ErrorMode var4) {
         this.downstream = var1;
         this.mapper = var2;
         this.errorMode = var4;
         this.errors = new AtomicThrowable();
         this.inner = new ConcatMapMaybeObserver(this);
         this.queue = new SpscLinkedArrayQueue(var3);
      }

      public void dispose() {
         this.cancelled = true;
         this.upstream.dispose();
         this.inner.dispose();
         if (this.getAndIncrement() == 0) {
            this.queue.clear();
            this.item = null;
         }

      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            Observer var5 = this.downstream;
            ErrorMode var8 = this.errorMode;
            SimplePlainQueue var6 = this.queue;
            AtomicThrowable var7 = this.errors;
            int var1 = 1;

            while(true) {
               if (this.cancelled) {
                  var6.clear();
                  this.item = null;
               } else {
                  int var3 = this.state;
                  if (var7.get() != null && (var8 == ErrorMode.IMMEDIATE || var8 == ErrorMode.BOUNDARY && var3 == 0)) {
                     var6.clear();
                     this.item = null;
                     var5.onError(var7.terminate());
                     return;
                  }

                  boolean var2 = false;
                  Object var9;
                  if (var3 == 0) {
                     boolean var4 = this.done;
                     var9 = var6.poll();
                     if (var9 == null) {
                        var2 = true;
                     }

                     if (var4 && var2) {
                        Throwable var13 = var7.terminate();
                        if (var13 == null) {
                           var5.onComplete();
                        } else {
                           var5.onError(var13);
                        }

                        return;
                     }

                     if (!var2) {
                        MaybeSource var14;
                        try {
                           var14 = (MaybeSource)ObjectHelper.requireNonNull(this.mapper.apply(var9), "The mapper returned a null MaybeSource");
                        } catch (Throwable var11) {
                           Exceptions.throwIfFatal(var11);
                           this.upstream.dispose();
                           var6.clear();
                           var7.addThrowable(var11);
                           var5.onError(var7.terminate());
                           return;
                        }

                        this.state = 1;
                        var14.subscribe(this.inner);
                     }
                  } else if (var3 == 2) {
                     var9 = this.item;
                     this.item = null;
                     var5.onNext(var9);
                     this.state = 0;
                     continue;
                  }
               }

               int var12 = this.addAndGet(-var1);
               var1 = var12;
               if (var12 == 0) {
                  return;
               }
            }
         }
      }

      void innerComplete() {
         this.state = 0;
         this.drain();
      }

      void innerError(Throwable var1) {
         if (this.errors.addThrowable(var1)) {
            if (this.errorMode != ErrorMode.END) {
               this.upstream.dispose();
            }

            this.state = 0;
            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      void innerSuccess(R var1) {
         this.item = var1;
         this.state = 2;
         this.drain();
      }

      public boolean isDisposed() {
         return this.cancelled;
      }

      public void onComplete() {
         this.done = true;
         this.drain();
      }

      public void onError(Throwable var1) {
         if (this.errors.addThrowable(var1)) {
            if (this.errorMode == ErrorMode.IMMEDIATE) {
               this.inner.dispose();
            }

            this.done = true;
            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         this.queue.offer(var1);
         this.drain();
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }

      static final class ConcatMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R> {
         private static final long serialVersionUID = -3051469169682093892L;
         final ConcatMapMaybeMainObserver<?, R> parent;

         ConcatMapMaybeObserver(ConcatMapMaybeMainObserver<?, R> var1) {
            this.parent = var1;
         }

         void dispose() {
            DisposableHelper.dispose(this);
         }

         public void onComplete() {
            this.parent.innerComplete();
         }

         public void onError(Throwable var1) {
            this.parent.innerError(var1);
         }

         public void onSubscribe(Disposable var1) {
            DisposableHelper.replace(this, var1);
         }

         public void onSuccess(R var1) {
            this.parent.innerSuccess(var1);
         }
      }
   }
}
