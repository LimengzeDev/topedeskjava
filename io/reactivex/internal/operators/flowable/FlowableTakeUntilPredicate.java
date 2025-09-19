package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableTakeUntilPredicate<T> extends AbstractFlowableWithUpstream<T, T> {
   final Predicate<? super T> predicate;

   public FlowableTakeUntilPredicate(Flowable<T> var1, Predicate<? super T> var2) {
      super(var1);
      this.predicate = var2;
   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      this.source.subscribe((FlowableSubscriber)(new InnerSubscriber(var1, this.predicate)));
   }

   static final class InnerSubscriber<T> implements FlowableSubscriber<T>, Subscription {
      boolean done;
      final Subscriber<? super T> downstream;
      final Predicate<? super T> predicate;
      Subscription upstream;

      InnerSubscriber(Subscriber<? super T> var1, Predicate<? super T> var2) {
         this.downstream = var1;
         this.predicate = var2;
      }

      public void cancel() {
         this.upstream.cancel();
      }

      public void onComplete() {
         if (!this.done) {
            this.done = true;
            this.downstream.onComplete();
         }

      }

      public void onError(Throwable var1) {
         if (!this.done) {
            this.done = true;
            this.downstream.onError(var1);
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         if (!this.done) {
            this.downstream.onNext(var1);

            boolean var2;
            try {
               var2 = this.predicate.test(var1);
            } catch (Throwable var4) {
               Exceptions.throwIfFatal(var4);
               this.upstream.cancel();
               this.onError(var4);
               return;
            }

            if (var2) {
               this.done = true;
               this.upstream.cancel();
               this.downstream.onComplete();
            }
         }

      }

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }

      public void request(long var1) {
         this.upstream.request(var1);
      }
   }
}
