package io.sentry.transport;

import io.sentry.SentryEnvelope;
import io.sentry.util.HintUtils;

// $FF: synthetic class
public final class AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda6 implements HintUtils.SentryNullableConsumer {
   public final AsyncHttpTransport.EnvelopeSender f$0;
   public final SentryEnvelope f$1;

   // $FF: synthetic method
   public AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda6(AsyncHttpTransport.EnvelopeSender var1, SentryEnvelope var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final void accept(Object var1) {
      this.f$0.lambda$flush$2$io-sentry-transport-AsyncHttpTransport$EnvelopeSender(this.f$1, var1);
   }
}
