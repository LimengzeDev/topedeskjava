package io.sentry;

import io.sentry.clientreport.ClientReport;
import java.util.concurrent.Callable;

// $FF: synthetic class
public final class SentryEnvelopeItem$$ExternalSyntheticLambda12 implements Callable {
   public final ISerializer f$0;
   public final ClientReport f$1;

   // $FF: synthetic method
   public SentryEnvelopeItem$$ExternalSyntheticLambda12(ISerializer var1, ClientReport var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final Object call() {
      return SentryEnvelopeItem.lambda$fromClientReport$15(this.f$0, this.f$1);
   }
}
