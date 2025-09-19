package io.sentry;

import java.util.concurrent.Callable;

// $FF: synthetic class
public final class SentryEnvelopeItem$$ExternalSyntheticLambda11 implements Callable {
   public final ISerializer f$0;
   public final UserFeedback f$1;

   // $FF: synthetic method
   public SentryEnvelopeItem$$ExternalSyntheticLambda11(ISerializer var1, UserFeedback var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final Object call() {
      return SentryEnvelopeItem.lambda$fromUserFeedback$6(this.f$0, this.f$1);
   }
}
