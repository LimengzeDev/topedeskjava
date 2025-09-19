package io.sentry;

// $FF: synthetic class
public final class SentryTracer$$ExternalSyntheticLambda0 implements Scope.IWithTransaction {
   public final SentryTracer f$0;
   public final Scope f$1;

   // $FF: synthetic method
   public SentryTracer$$ExternalSyntheticLambda0(SentryTracer var1, Scope var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final void accept(ITransaction var1) {
      this.f$0.lambda$finish$1$io-sentry-SentryTracer(this.f$1, var1);
   }
}
