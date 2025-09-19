package io.sentry;

import io.sentry.hints.Resettable;
import io.sentry.util.HintUtils;

// $FF: synthetic class
public final class OutboxSender$$ExternalSyntheticLambda1 implements HintUtils.SentryConsumer {
   public static final OutboxSender$$ExternalSyntheticLambda1 INSTANCE = new OutboxSender$$ExternalSyntheticLambda1();

   // $FF: synthetic method
   private OutboxSender$$ExternalSyntheticLambda1() {
   }

   public final void accept(Object var1) {
      OutboxSender.lambda$processEnvelope$1((Resettable)var1);
   }
}
