package io.reactivex.internal.observers;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

public final class BiConsumerSingleObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable {
   private static final long serialVersionUID = 4943102778943297569L;
   final BiConsumer<? super T, ? super Throwable> onCallback;

   public BiConsumerSingleObserver(BiConsumer<? super T, ? super Throwable> var1) {
      this.onCallback = var1;
   }

   public void dispose() {
      DisposableHelper.dispose(this);
   }

   public boolean isDisposed() {
      boolean var1;
      if (this.get() == DisposableHelper.DISPOSED) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void onError(Throwable var1) {
      try {
         this.lazySet(DisposableHelper.DISPOSED);
         this.onCallback.accept((Object)null, var1);
      } catch (Throwable var4) {
         Exceptions.throwIfFatal(var4);
         RxJavaPlugins.onError(new CompositeException(new Throwable[]{var1, var4}));
         return;
      }

   }

   public void onSubscribe(Disposable var1) {
      DisposableHelper.setOnce(this, var1);
   }

   public void onSuccess(T var1) {
      try {
         this.lazySet(DisposableHelper.DISPOSED);
         this.onCallback.accept(var1, (Object)null);
      } catch (Throwable var3) {
         Exceptions.throwIfFatal(var3);
         RxJavaPlugins.onError(var3);
         return;
      }

   }
}
