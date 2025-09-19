package io.sentry.android.core;

import io.sentry.ITransaction;
import io.sentry.Scope;
import io.sentry.ScopeCallback;

// $FF: synthetic class
public final class ActivityLifecycleIntegration$$ExternalSyntheticLambda2 implements ScopeCallback {
   public final ActivityLifecycleIntegration f$0;
   public final ITransaction f$1;

   // $FF: synthetic method
   public ActivityLifecycleIntegration$$ExternalSyntheticLambda2(ActivityLifecycleIntegration var1, ITransaction var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final void run(Scope var1) {
      this.f$0.lambda$finishTransaction$4$io-sentry-android-core-ActivityLifecycleIntegration(this.f$1, var1);
   }
}
