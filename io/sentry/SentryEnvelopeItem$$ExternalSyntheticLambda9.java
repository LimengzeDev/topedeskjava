package io.sentry;

import java.util.concurrent.Callable;

// $FF: synthetic class
public final class SentryEnvelopeItem$$ExternalSyntheticLambda9 implements Callable {
   public final ISerializer f$0;
   public final SentryBaseEvent f$1;

   // $FF: synthetic method
   public SentryEnvelopeItem$$ExternalSyntheticLambda9(ISerializer var1, SentryBaseEvent var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final Object call() {
      return SentryEnvelopeItem.lambda$fromEvent$3(this.f$0, this.f$1);
   }
}
