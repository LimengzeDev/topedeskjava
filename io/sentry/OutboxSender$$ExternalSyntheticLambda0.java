package io.sentry;

import io.sentry.hints.Retryable;
import io.sentry.util.HintUtils;
import java.io.File;

// $FF: synthetic class
public final class OutboxSender$$ExternalSyntheticLambda0 implements HintUtils.SentryConsumer {
   public final OutboxSender f$0;
   public final File f$1;

   // $FF: synthetic method
   public OutboxSender$$ExternalSyntheticLambda0(OutboxSender var1, File var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final void accept(Object var1) {
      this.f$0.lambda$processFile$0$io-sentry-OutboxSender(this.f$1, (Retryable)var1);
   }
}
