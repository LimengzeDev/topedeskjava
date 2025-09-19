package io.sentry.android.core;

import io.sentry.ITransaction;
import io.sentry.Scope;

// $FF: synthetic class
public final class ActivityLifecycleIntegration$$ExternalSyntheticLambda0 implements Scope.IWithTransaction {
   public final ITransaction f$0;
   public final Scope f$1;

   // $FF: synthetic method
   public ActivityLifecycleIntegration$$ExternalSyntheticLambda0(ITransaction var1, Scope var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final void accept(ITransaction var1) {
      ActivityLifecycleIntegration.lambda$clearScope$3(this.f$0, this.f$1, var1);
   }
}
