package io.sentry;

import java.util.concurrent.Callable;

// $FF: synthetic class
public final class SentryEnvelopeItem$$ExternalSyntheticLambda3 implements Callable {
   public final SentryEnvelopeItem.CachedItem f$0;

   // $FF: synthetic method
   public SentryEnvelopeItem$$ExternalSyntheticLambda3(SentryEnvelopeItem.CachedItem var1) {
      this.f$0 = var1;
   }

   public final Object call() {
      return SentryEnvelopeItem.lambda$fromProfilingTrace$14(this.f$0);
   }
}
