package io.reactivex.internal.operators.observable;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableFlatMapMaybe<T, R> extends AbstractObservableWithUpstream<T, R> {
   final boolean delayErrors;
   final Function<? super T, ? extends MaybeSource<? extends R>> mapper;

   public ObservableFlatMapMaybe(ObservableSource<T> var1, Function<? super T, ? extends MaybeSource<? extends R>> var2, boolean var3) {
      super(var1);
      this.mapper = var2;
      this.delayErrors = var3;
   }

   protected void subscribeActual(Observer<? super R> var1) {
      this.source.subscribe(new FlatMapMaybeObserver(var1, this.mapper, this.delayErrors));
   }

   static final class FlatMapMaybeObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
      private static final long serialVersionUID = 8600231336733376951L;
      final AtomicInteger active;
      volatile boolean cancelled;
      final boolean delayErrors;
      final Observer<? super R> downstream;
      final AtomicThrowable errors;
      final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
      final AtomicReference<SpscLinkedArrayQueue<R>> queue;
      final CompositeDisposable set;
      Disposable upstream;

      FlatMapMaybeObserver(Observer<? super R> var1, Function<? super T, ? extends MaybeSource<? extends R>> var2, boolean var3) {
         this.downstream = var1;
         this.mapper = var2;
         this.delayErrors = var3;
         this.set = new CompositeDisposable();
         this.errors = new AtomicThrowable();
         this.active = new AtomicInteger(1);
         this.queue = new AtomicReference();
      }

      void clear() {
         SpscLinkedArrayQueue var1 = (SpscLinkedArrayQueue)this.queue.get();
         if (var1 != null) {
            var1.clear();
         }

      }

      public void dispose() {
         this.cancelled = true;
         this.upstream.dispose();
         this.set.dispose();
      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            this.drainLoop();
         }

      }

      void drainLoop() {
         Observer var5 = this.downstream;
         AtomicInteger var6 = this.active;
         AtomicReference var7 = this.queue;
         int var1 = 1;

         while(!this.cancelled) {
            Throwable var10;
            if (!this.delayErrors && (Throwable)this.errors.get() != null) {
               var10 = this.errors.terminate();
               this.clear();
               var5.onError(var10);
               return;
            }

            int var2 = var6.get();
            boolean var3 = false;
            boolean var8;
            if (var2 == 0) {
               var8 = true;
            } else {
               var8 = false;
            }

            SpscLinkedArrayQueue var4 = (SpscLinkedArrayQueue)var7.get();
            Object var9;
            if (var4 != null) {
               var9 = var4.poll();
            } else {
               var9 = null;
            }

            if (var9 == null) {
               var3 = true;
            }

            if (var8 && var3) {
               var10 = this.errors.terminate();
               if (var10 != null) {
                  var5.onError(var10);
               } else {
                  var5.onComplete();
               }

               return;
            }

            if (var3) {
               var2 = this.addAndGet(-var1);
               var1 = var2;
               if (var2 == 0) {
                  return;
               }
            } else {
               var5.onNext(var9);
            }
         }

         this.clear();
      }

      SpscLinkedArrayQueue<R> getOrCreateQueue() {
         SpscLinkedArrayQueue var1;
         do {
            var1 = (SpscLinkedArrayQueue)this.queue.get();
            if (var1 != null) {
               return var1;
            }

            var1 = new SpscLinkedArrayQueue(Observable.bufferSize());
         } while(!this.queue.compareAndSet((Object)null, var1));

         return var1;
      }

      void innerComplete(FlatMapMaybeObserver<T, R>.InnerObserver var1) {
         this.set.delete(var1);
         if (this.get() == 0) {
            boolean var2 = false;
            if (this.compareAndSet(0, 1)) {
               if (this.active.decrementAndGet() == 0) {
                  var2 = true;
               }

               SpscLinkedArrayQueue var3 = (SpscLinkedArrayQueue)this.queue.get();
               if (!var2 || var3 != null && !var3.isEmpty()) {
                  if (this.decrementAndGet() == 0) {
                     return;
                  }

                  this.drainLoop();
                  return;
               }

               Throwable var4 = this.errors.terminate();
               if (var4 != null) {
                  this.downstream.onError(var4);
               } else {
                  this.downstream.onComplete();
               }

               return;
            }
         }

         this.active.decrementAndGet();
         this.drain();
      }

      void innerError(FlatMapMaybeObserver<T, R>.InnerObserver var1, Throwable var2) {
         this.set.delete(var1);
         if (this.errors.addThrowable(var2)) {
            if (!this.delayErrors) {
               this.upstream.dispose();
               this.set.dispose();
            }

            this.active.decrementAndGet();
            this.drain();
         } else {
            RxJavaPlugins.onError(var2);
         }

      }

      void innerSuccess(FlatMapMaybeObserver<T, R>.InnerObserver param1, R param2) {
         // $FF: Couldn't be decompiled
      }

      public boolean isDisposed() {
         return this.cancelled;
      }

      public void onComplete() {
         this.active.decrementAndGet();
         this.drain();
      }

      public void onError(Throwable var1) {
         this.active.decrementAndGet();
         if (this.errors.addThrowable(var1)) {
            if (!this.delayErrors) {
               this.set.dispose();
            }

            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         MaybeSource var2;
         try {
            var2 = (MaybeSource)ObjectHelper.requireNonNull(this.mapper.apply(var1), "The mapper returned a null MaybeSource");
         } catch (Throwable var4) {
            Exceptions.throwIfFatal(var4);
            this.upstream.dispose();
            this.onError(var4);
            return;
         }

         this.active.getAndIncrement();
         InnerObserver var5 = new InnerObserver(this);
         if (!this.cancelled && this.set.add(var5)) {
            var2.subscribe(var5);
         }

      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }

      final class InnerObserver extends AtomicReference<Disposable> implements MaybeObserver<R>, Disposable {
         private static final long serialVersionUID = -502562646270949838L;
         final FlatMapMaybeObserver this$0;

         InnerObserver(FlatMapMaybeObserver var1) {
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

         public void onSuccess(R var1) {
            this.this$0.innerSuccess(this, var1);
         }
      }
   }
}
