package com.trello.rxlifecycle3;

import com.trello.rxlifecycle3.internal.Preconditions;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.CompletableTransformer;
import io.reactivex.Flowable;
import io.reactivex.FlowableTransformer;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.MaybeTransformer;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import javax.annotation.ParametersAreNonnullByDefault;
import org.reactivestreams.Publisher;

@ParametersAreNonnullByDefault
public final class LifecycleTransformer<T> implements ObservableTransformer<T, T>, FlowableTransformer<T, T>, SingleTransformer<T, T>, MaybeTransformer<T, T>, CompletableTransformer {
   final Observable<?> observable;

   LifecycleTransformer(Observable<?> var1) {
      Preconditions.checkNotNull(var1, "observable == null");
      this.observable = var1;
   }

   public CompletableSource apply(Completable var1) {
      return Completable.ambArray(var1, this.observable.flatMapCompletable(Functions.CANCEL_COMPLETABLE));
   }

   public MaybeSource<T> apply(Maybe<T> var1) {
      return var1.takeUntil((MaybeSource)this.observable.firstElement());
   }

   public ObservableSource<T> apply(Observable<T> var1) {
      return var1.takeUntil((ObservableSource)this.observable);
   }

   public SingleSource<T> apply(Single<T> var1) {
      return var1.takeUntil((SingleSource)this.observable.firstOrError());
   }

   public Publisher<T> apply(Flowable<T> var1) {
      return var1.takeUntil((Publisher)this.observable.toFlowable(BackpressureStrategy.LATEST));
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         LifecycleTransformer var2 = (LifecycleTransformer)var1;
         return this.observable.equals(var2.observable);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return this.observable.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("LifecycleTransformer{observable=");
      var1.append(this.observable);
      var1.append('}');
      return var1.toString();
   }
}
