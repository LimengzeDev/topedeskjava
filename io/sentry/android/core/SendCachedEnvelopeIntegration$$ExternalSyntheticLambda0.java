package io.sentry.android.core;

import io.sentry.SendCachedEnvelopeFireAndForgetIntegration;

// $FF: synthetic class
public final class SendCachedEnvelopeIntegration$$ExternalSyntheticLambda0 implements Runnable {
   public final SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForget f$0;
   public final SentryAndroidOptions f$1;

   // $FF: synthetic method
   public SendCachedEnvelopeIntegration$$ExternalSyntheticLambda0(SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForget var1, SentryAndroidOptions var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final void run() {
      SendCachedEnvelopeIntegration.lambda$register$0(this.f$0, this.f$1);
   }
}
