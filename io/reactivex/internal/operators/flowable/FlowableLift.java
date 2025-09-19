package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableOperator;
import org.reactivestreams.Subscriber;

public final class FlowableLift<R, T> extends AbstractFlowableWithUpstream<T, R> {
   final FlowableOperator<? extends R, ? super T> operator;

   public FlowableLift(Flowable<T> var1, FlowableOperator<? extends R, ? super T> var2) {
      super(var1);
      this.operator = var2;
   }

   public void subscribeActual(Subscriber<? super R> param1) {
      // $FF: Couldn't be decompiled
   }
}
