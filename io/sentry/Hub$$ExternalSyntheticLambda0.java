package io.sentry;

// $FF: synthetic class
public final class Hub$$ExternalSyntheticLambda0 implements ScopeCallback {
   public final ITransaction f$0;

   // $FF: synthetic method
   public Hub$$ExternalSyntheticLambda0(ITransaction var1) {
      this.f$0 = var1;
   }

   public final void run(Scope var1) {
      Hub.lambda$createTransaction$0(this.f$0, var1);
   }
}
