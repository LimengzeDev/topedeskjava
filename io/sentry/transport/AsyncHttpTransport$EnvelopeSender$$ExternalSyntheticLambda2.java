package io.sentry.transport;

import io.sentry.hints.Retryable;
import io.sentry.util.HintUtils;

// $FF: synthetic class
public final class AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda2 implements HintUtils.SentryConsumer {
   public static final AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda2 INSTANCE = new AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda2();

   // $FF: synthetic method
   private AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda2() {
   }

   public final void accept(Object var1) {
      AsyncHttpTransport.EnvelopeSender.lambda$flush$3((Retryable)var1);
   }
}
