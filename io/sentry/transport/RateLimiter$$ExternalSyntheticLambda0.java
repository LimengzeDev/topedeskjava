package io.sentry.transport;

import io.sentry.hints.Retryable;
import io.sentry.util.HintUtils;

// $FF: synthetic class
public final class RateLimiter$$ExternalSyntheticLambda0 implements HintUtils.SentryConsumer {
   public final boolean f$0;

   // $FF: synthetic method
   public RateLimiter$$ExternalSyntheticLambda0(boolean var1) {
      this.f$0 = var1;
   }

   public final void accept(Object var1) {
      RateLimiter.lambda$markHintWhenSendingFailed$1(this.f$0, (Retryable)var1);
   }
}
