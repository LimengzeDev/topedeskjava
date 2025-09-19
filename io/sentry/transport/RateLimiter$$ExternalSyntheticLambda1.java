package io.sentry.transport;

import io.sentry.hints.SubmissionResult;
import io.sentry.util.HintUtils;

// $FF: synthetic class
public final class RateLimiter$$ExternalSyntheticLambda1 implements HintUtils.SentryConsumer {
   public static final RateLimiter$$ExternalSyntheticLambda1 INSTANCE = new RateLimiter$$ExternalSyntheticLambda1();

   // $FF: synthetic method
   private RateLimiter$$ExternalSyntheticLambda1() {
   }

   public final void accept(Object var1) {
      RateLimiter.lambda$markHintWhenSendingFailed$0((SubmissionResult)var1);
   }
}
