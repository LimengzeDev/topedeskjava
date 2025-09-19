package io.sentry.transport;

import io.sentry.hints.Retryable;
import io.sentry.util.HintUtils;

// $FF: synthetic class
public final class AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda3 implements HintUtils.SentryConsumer {
   public static final AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda3 INSTANCE = new AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda3();

   // $FF: synthetic method
   private AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda3() {
   }

   public final void accept(Object var1) {
      AsyncHttpTransport.EnvelopeSender.lambda$flush$5((Retryable)var1);
   }
}
