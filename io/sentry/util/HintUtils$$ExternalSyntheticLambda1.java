package io.sentry.util;

import io.sentry.ILogger;

// $FF: synthetic class
public final class HintUtils$$ExternalSyntheticLambda1 implements HintUtils.SentryHintFallback {
   public final ILogger f$0;

   // $FF: synthetic method
   public HintUtils$$ExternalSyntheticLambda1(ILogger var1) {
      this.f$0 = var1;
   }

   public final void accept(Object var1, Class var2) {
      HintUtils.lambda$runIfHasTypeLogIfNot$3(this.f$0, var1, var2);
   }
}
