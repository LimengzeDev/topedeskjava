package io.sentry;

import java.util.concurrent.Callable;

// $FF: synthetic class
public final class SentryEnvelopeItem$$ExternalSyntheticLambda1 implements Callable {
   public final SentryEnvelopeItem.CachedItem f$0;

   // $FF: synthetic method
   public SentryEnvelopeItem$$ExternalSyntheticLambda1(SentryEnvelopeItem.CachedItem var1) {
      this.f$0 = var1;
   }

   public final Object call() {
      return SentryEnvelopeItem.lambda$fromEvent$5(this.f$0);
   }
}
