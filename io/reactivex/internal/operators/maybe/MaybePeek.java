package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

public final class MaybePeek<T> extends AbstractMaybeWithUpstream<T, T> {
   final Action onAfterTerminate;
   final Action onCompleteCall;
   final Action onDisposeCall;
   final Consumer<? super Throwable> onErrorCall;
   final Consumer<? super Disposable> onSubscribeCall;
   final Consumer<? super T> onSuccessCall;

   public MaybePeek(MaybeSource<T> var1, Consumer<? super Disposable> var2, Consumer<? super T> var3, Consumer<? super Throwable> var4, Action var5, Action var6, Action var7) {
      super(var1);
      this.onSubscribeCall = var2;
      this.onSuccessCall = var3;
      this.onErrorCall = var4;
      this.onCompleteCall = var5;
      this.onAfterTerminate = var6;
      this.onDisposeCall = var7;
   }

   protected void subscribeActual(MaybeObserver<? super T> var1) {
      this.source.subscribe(new MaybePeekObserver(var1, this));
   }

   static final class MaybePeekObserver<T> implements MaybeObserver<T>, Disposable {
      final MaybeObserver<? super T> downstream;
      final MaybePeek<T> parent;
      Disposable upstream;

      MaybePeekObserver(MaybeObserver<? super T> var1, MaybePeek<T> var2) {
         this.downstream = var1;
         this.parent = var2;
      }

      public void dispose() {
         label20:
         try {
            this.parent.onDisposeCall.run();
         } catch (Throwable var3) {
            Exceptions.throwIfFatal(var3);
            RxJavaPlugins.onError(var3);
            break label20;
         }

         this.upstream.dispose();
         this.upstream = DisposableHelper.DISPOSED;
      }

      public boolean isDisposed() {
         return this.upstream.isDisposed();
      }

      void onAfterTerminate() {
         try {
            this.parent.onAfterTerminate.run();
         } catch (Throwable var3) {
            Exceptions.throwIfFatal(var3);
            RxJavaPlugins.onError(var3);
            return;
         }

      }

      public void onComplete() {
         if (this.upstream != DisposableHelper.DISPOSED) {
            try {
               this.parent.onCompleteCall.run();
            } catch (Throwable var3) {
               Exceptions.throwIfFatal(var3);
               this.onErrorInner(var3);
               return;
            }

            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onComplete();
            this.onAfterTerminate();
         }
      }

      public void onError(Throwable var1) {
         if (this.upstream == DisposableHelper.DISPOSED) {
            RxJavaPlugins.onError(var1);
         } else {
            this.onErrorInner(var1);
         }
      }

      void onErrorInner(Throwable var1) {
         label20:
         try {
            this.parent.onErrorCall.accept(var1);
         } catch (Throwable var4) {
            Exceptions.throwIfFatal(var4);
            var1 = new CompositeException(new Throwable[]{(Throwable)var1, var4});
            break label20;
         }

         this.upstream = DisposableHelper.DISPOSED;
         this.downstream.onError((Throwable)var1);
         this.onAfterTerminate();
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            try {
               this.parent.onSubscribeCall.accept(var1);
            } catch (Throwable var4) {
               Exceptions.throwIfFatal(var4);
               var1.dispose();
               this.upstream = DisposableHelper.DISPOSED;
               EmptyDisposable.error(var4, this.downstream);
               return;
            }

            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }

      public void onSuccess(T var1) {
         if (this.upstream != DisposableHelper.DISPOSED) {
            try {
               this.parent.onSuccessCall.accept(var1);
            } catch (Throwable var3) {
               Exceptions.throwIfFatal(var3);
               this.onErrorInner(var3);
               return;
            }

            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onSuccess(var1);
            this.onAfterTerminate();
         }
      }
   }
}
