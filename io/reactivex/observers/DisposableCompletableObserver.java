package io.reactivex.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

public abstract class DisposableCompletableObserver implements CompletableObserver, Disposable {
   final AtomicReference<Disposable> upstream = new AtomicReference();

   public final void dispose() {
      DisposableHelper.dispose(this.upstream);
   }

   public final boolean isDisposed() {
      boolean var1;
      if (this.upstream.get() == DisposableHelper.DISPOSED) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected void onStart() {
   }

   public final void onSubscribe(Disposable var1) {
      if (EndConsumerHelper.setOnce(this.upstream, var1, this.getClass())) {
         this.onStart();
      }

   }
}
