package io.sentry;

import java.util.concurrent.Callable;

// $FF: synthetic class
public final class SentryEnvelopeItem$$ExternalSyntheticLambda10 implements Callable {
   public final ISerializer f$0;
   public final Session f$1;

   // $FF: synthetic method
   public SentryEnvelopeItem$$ExternalSyntheticLambda10(ISerializer var1, Session var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final Object call() {
      return SentryEnvelopeItem.lambda$fromSession$0(this.f$0, this.f$1);
   }
}
