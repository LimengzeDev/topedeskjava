package io.sentry.transport;

import io.sentry.hints.SubmissionResult;
import io.sentry.util.HintUtils;

// $FF: synthetic class
public final class AsyncHttpTransport$$ExternalSyntheticLambda1 implements HintUtils.SentryConsumer {
   public static final AsyncHttpTransport$$ExternalSyntheticLambda1 INSTANCE = new AsyncHttpTransport$$ExternalSyntheticLambda1();

   // $FF: synthetic method
   private AsyncHttpTransport$$ExternalSyntheticLambda1() {
   }

   public final void accept(Object var1) {
      AsyncHttpTransport.lambda$markHintWhenSendingFailed$1((SubmissionResult)var1);
   }
}
