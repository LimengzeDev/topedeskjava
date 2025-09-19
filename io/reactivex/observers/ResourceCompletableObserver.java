package io.reactivex.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

public abstract class ResourceCompletableObserver implements CompletableObserver, Disposable {
   private final ListCompositeDisposable resources = new ListCompositeDisposable();
   private final AtomicReference<Disposable> upstream = new AtomicReference();

   public final void add(Disposable var1) {
      ObjectHelper.requireNonNull(var1, "resource is null");
      this.resources.add(var1);
   }

   public final void dispose() {
      if (DisposableHelper.dispose(this.upstream)) {
         this.resources.dispose();
      }

   }

   public final boolean isDisposed() {
      return DisposableHelper.isDisposed((Disposable)this.upstream.get());
   }

   protected void onStart() {
   }

   public final void onSubscribe(Disposable var1) {
      if (EndConsumerHelper.setOnce(this.upstream, var1, this.getClass())) {
         this.onStart();
      }

   }
}
