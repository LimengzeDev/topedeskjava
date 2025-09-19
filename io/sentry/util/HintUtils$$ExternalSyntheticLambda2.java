package io.sentry.util;

// $FF: synthetic class
public final class HintUtils$$ExternalSyntheticLambda2 implements HintUtils.SentryHintFallback {
   public final HintUtils.SentryNullableConsumer f$0;

   // $FF: synthetic method
   public HintUtils$$ExternalSyntheticLambda2(HintUtils.SentryNullableConsumer var1) {
      this.f$0 = var1;
   }

   public final void accept(Object var1, Class var2) {
      HintUtils.lambda$runIfDoesNotHaveType$1(this.f$0, var1, var2);
   }
}
