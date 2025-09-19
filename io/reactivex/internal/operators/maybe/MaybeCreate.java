package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Cancellable;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeCreate<T> extends Maybe<T> {
   final MaybeOnSubscribe<T> source;

   public MaybeCreate(MaybeOnSubscribe<T> var1) {
      this.source = var1;
   }

   protected void subscribeActual(MaybeObserver<? super T> var1) {
      Emitter var2 = new Emitter(var1);
      var1.onSubscribe(var2);

      try {
         this.source.subscribe(var2);
      } catch (Throwable var4) {
         Exceptions.throwIfFatal(var4);
         var2.onError(var4);
         return;
      }

   }

   static final class Emitter<T> extends AtomicReference<Disposable> implements MaybeEmitter<T>, Disposable {
      private static final long serialVersionUID = -2467358622224974244L;
      final MaybeObserver<? super T> downstream;

      Emitter(MaybeObserver<? super T> var1) {
         this.downstream = var1;
      }

      public void dispose() {
         DisposableHelper.dispose(this);
      }

      public boolean isDisposed() {
         return DisposableHelper.isDisposed((Disposable)this.get());
      }

      public void onComplete() {
         if (this.get() != DisposableHelper.DISPOSED) {
            Disposable var1 = (Disposable)this.getAndSet(DisposableHelper.DISPOSED);
            if (var1 != DisposableHelper.DISPOSED) {
               try {
                  this.downstream.onComplete();
               } finally {
                  if (var1 != null) {
                     var1.dispose();
                  }

               }
            }
         }

      }

      public void onError(Throwable var1) {
         if (!this.tryOnError(var1)) {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onSuccess(T var1) {
         if (this.get() != DisposableHelper.DISPOSED) {
            Disposable var2 = (Disposable)this.getAndSet(DisposableHelper.DISPOSED);
            if (var2 != DisposableHelper.DISPOSED) {
               label112: {
                  Throwable var10000;
                  boolean var10001;
                  if (var1 == null) {
                     label103:
                     try {
                        MaybeObserver var10 = this.downstream;
                        NullPointerException var3 = new NullPointerException("onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
                        var10.onError(var3);
                        break label112;
                     } catch (Throwable var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label103;
                     }
                  } else {
                     label105:
                     try {
                        this.downstream.onSuccess(var1);
                        break label112;
                     } catch (Throwable var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label105;
                     }
                  }

                  Throwable var11 = var10000;
                  if (var2 != null) {
                     var2.dispose();
                  }

                  throw var11;
               }

               if (var2 != null) {
                  var2.dispose();
               }
            }
         }

      }

      public void setCancellable(Cancellable var1) {
         this.setDisposable(new CancellableDisposable(var1));
      }

      public void setDisposable(Disposable var1) {
         DisposableHelper.set(this, var1);
      }

      public String toString() {
         return String.format("%s{%s}", this.getClass().getSimpleName(), super.toString());
      }

      public boolean tryOnError(Throwable var1) {
         Object var2 = var1;
         if (var1 == null) {
            var2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
         }

         if (this.get() != DisposableHelper.DISPOSED) {
            Disposable var5 = (Disposable)this.getAndSet(DisposableHelper.DISPOSED);
            if (var5 != DisposableHelper.DISPOSED) {
               try {
                  this.downstream.onError((Throwable)var2);
               } finally {
                  if (var5 != null) {
                     var5.dispose();
                  }

               }

               return true;
            }
         }

         return false;
      }
   }
}
