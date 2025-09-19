package io.sentry.transport;

import io.sentry.hints.SubmissionResult;
import io.sentry.util.HintUtils;

// $FF: synthetic class
public final class AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda1 implements HintUtils.SentryConsumer {
   public final AsyncHttpTransport.EnvelopeSender f$0;
   public final TransportResult f$1;

   // $FF: synthetic method
   public AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda1(AsyncHttpTransport.EnvelopeSender var1, TransportResult var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final void accept(Object var1) {
      this.f$0.lambda$run$0$io-sentry-transport-AsyncHttpTransport$EnvelopeSender(this.f$1, (SubmissionResult)var1);
   }
}
