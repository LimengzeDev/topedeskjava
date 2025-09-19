package io.sentry;

import java.util.concurrent.Callable;

// $FF: synthetic class
public final class SentryEnvelopeItem$$ExternalSyntheticLambda17 implements Callable {
   public final SentryEnvelopeItem.CachedItem f$0;

   // $FF: synthetic method
   public SentryEnvelopeItem$$ExternalSyntheticLambda17(SentryEnvelopeItem.CachedItem var1) {
      this.f$0 = var1;
   }

   public final Object call() {
      return SentryEnvelopeItem.lambda$fromEvent$4(this.f$0);
   }
}
