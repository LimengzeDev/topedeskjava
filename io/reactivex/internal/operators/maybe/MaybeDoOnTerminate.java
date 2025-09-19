package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;

public final class MaybeDoOnTerminate<T> extends Maybe<T> {
   final Action onTerminate;
   final MaybeSource<T> source;

   public MaybeDoOnTerminate(MaybeSource<T> var1, Action var2) {
      this.source = var1;
      this.onTerminate = var2;
   }

   protected void subscribeActual(MaybeObserver<? super T> var1) {
      this.source.subscribe(new DoOnTerminate(this, var1));
   }

   final class DoOnTerminate implements MaybeObserver<T> {
      final MaybeObserver<? super T> downstream;
      final MaybeDoOnTerminate this$0;

      DoOnTerminate(MaybeDoOnTerminate var1, MaybeObserver var2) {
         this.this$0 = var1;
         this.downstream = var2;
      }

      public void onComplete() {
         try {
            this.this$0.onTerminate.run();
         } catch (Throwable var3) {
            Exceptions.throwIfFatal(var3);
            this.downstream.onError(var3);
            return;
         }

         this.downstream.onComplete();
      }

      public void onError(Throwable var1) {
         label20:
         try {
            this.this$0.onTerminate.run();
         } catch (Throwable var4) {
            Exceptions.throwIfFatal(var4);
            var1 = new CompositeException(new Throwable[]{(Throwable)var1, var4});
            break label20;
         }

         this.downstream.onError((Throwable)var1);
      }

      public void onSubscribe(Disposable var1) {
         this.downstream.onSubscribe(var1);
      }

      public void onSuccess(T var1) {
         try {
            this.this$0.onTerminate.run();
         } catch (Throwable var3) {
            Exceptions.throwIfFatal(var3);
            this.downstream.onError(var3);
            return;
         }

         this.downstream.onSuccess(var1);
      }
   }
}
