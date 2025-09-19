package io.sentry;

import io.sentry.hints.Flushable;
import io.sentry.util.HintUtils;

// $FF: synthetic class
public final class EnvelopeSender$$ExternalSyntheticLambda0 implements HintUtils.SentryConsumer {
   public final EnvelopeSender f$0;

   // $FF: synthetic method
   public EnvelopeSender$$ExternalSyntheticLambda0(EnvelopeSender var1) {
      this.f$0 = var1;
   }

   public final void accept(Object var1) {
      this.f$0.lambda$processFile$0$io-sentry-EnvelopeSender((Flushable)var1);
   }
}
