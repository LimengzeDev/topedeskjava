package io.sentry;

import io.sentry.hints.Retryable;
import io.sentry.util.HintUtils;
import java.io.File;

// $FF: synthetic class
public final class EnvelopeSender$$ExternalSyntheticLambda2 implements HintUtils.SentryConsumer {
   public final EnvelopeSender f$0;
   public final Throwable f$1;
   public final File f$2;

   // $FF: synthetic method
   public EnvelopeSender$$ExternalSyntheticLambda2(EnvelopeSender var1, Throwable var2, File var3) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
   }

   public final void accept(Object var1) {
      this.f$0.lambda$processFile$1$io-sentry-EnvelopeSender(this.f$1, this.f$2, (Retryable)var1);
   }
}
