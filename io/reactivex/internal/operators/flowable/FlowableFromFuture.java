package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscriber;

public final class FlowableFromFuture<T> extends Flowable<T> {
   final Future<? extends T> future;
   final long timeout;
   final TimeUnit unit;

   public FlowableFromFuture(Future<? extends T> var1, long var2, TimeUnit var4) {
      this.future = var1;
      this.timeout = var2;
      this.unit = var4;
   }

   public void subscribeActual(Subscriber<? super T> var1) {
      DeferredScalarSubscription var3 = new DeferredScalarSubscription(var1);
      var1.onSubscribe(var3);

      Object var16;
      label149: {
         Throwable var10000;
         label144: {
            boolean var10001;
            TimeUnit var2;
            try {
               var2 = this.unit;
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label144;
            }

            if (var2 != null) {
               label138:
               try {
                  var16 = this.future.get(this.timeout, var2);
               } catch (Throwable var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label138;
               }
            } else {
               label140:
               try {
                  var16 = this.future.get();
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label140;
               }
            }
            break label149;
         }

         Throwable var17 = var10000;
         Exceptions.throwIfFatal(var17);
         if (!var3.isCancelled()) {
            var1.onError(var17);
         }

         return;
      }

      if (var16 == null) {
         var1.onError(new NullPointerException("The future returned null"));
      } else {
         var3.complete(var16);
      }

   }
}
