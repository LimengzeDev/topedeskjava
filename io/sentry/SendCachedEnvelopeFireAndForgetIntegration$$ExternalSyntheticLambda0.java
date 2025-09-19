package io.sentry;

// $FF: synthetic class
public final class SendCachedEnvelopeFireAndForgetIntegration$$ExternalSyntheticLambda0 implements Runnable {
   public final SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForget f$0;
   public final SentryOptions f$1;

   // $FF: synthetic method
   public SendCachedEnvelopeFireAndForgetIntegration$$ExternalSyntheticLambda0(SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForget var1, SentryOptions var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final void run() {
      SendCachedEnvelopeFireAndForgetIntegration.lambda$register$0(this.f$0, this.f$1);
   }
}
