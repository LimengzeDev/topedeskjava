package io.sentry;

import java.util.concurrent.Callable;

// $FF: synthetic class
public final class SentryEnvelopeItem$$ExternalSyntheticLambda0 implements Callable {
   public final Attachment f$0;
   public final long f$1;

   // $FF: synthetic method
   public SentryEnvelopeItem$$ExternalSyntheticLambda0(Attachment var1, long var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final Object call() {
      return SentryEnvelopeItem.lambda$fromAttachment$9(this.f$0, this.f$1);
   }
}
