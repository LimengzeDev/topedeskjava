package io.sentry;

// $FF: synthetic class
public final class ShutdownHookIntegration$$ExternalSyntheticLambda0 implements Runnable {
   public final IHub f$0;
   public final SentryOptions f$1;

   // $FF: synthetic method
   public ShutdownHookIntegration$$ExternalSyntheticLambda0(IHub var1, SentryOptions var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final void run() {
      ShutdownHookIntegration.lambda$register$0(this.f$0, this.f$1);
   }
}
