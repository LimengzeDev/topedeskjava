package io.sentry.android.core;

import io.sentry.ITransaction;
import io.sentry.Scope;

// $FF: synthetic class
public final class ActivityLifecycleIntegration$$ExternalSyntheticLambda1 implements Scope.IWithTransaction {
   public final ActivityLifecycleIntegration f$0;
   public final Scope f$1;
   public final ITransaction f$2;

   // $FF: synthetic method
   public ActivityLifecycleIntegration$$ExternalSyntheticLambda1(ActivityLifecycleIntegration var1, Scope var2, ITransaction var3) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
   }

   public final void accept(ITransaction var1) {
      this.f$0.lambda$applyScope$2$io-sentry-android-core-ActivityLifecycleIntegration(this.f$1, this.f$2, var1);
   }
}
