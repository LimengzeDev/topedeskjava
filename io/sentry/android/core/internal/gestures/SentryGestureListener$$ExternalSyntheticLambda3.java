package io.sentry.android.core.internal.gestures;

import io.sentry.ITransaction;
import io.sentry.Scope;
import io.sentry.ScopeCallback;

// $FF: synthetic class
public final class SentryGestureListener$$ExternalSyntheticLambda3 implements ScopeCallback {
   public final SentryGestureListener f$0;
   public final ITransaction f$1;

   // $FF: synthetic method
   public SentryGestureListener$$ExternalSyntheticLambda3(SentryGestureListener var1, ITransaction var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final void run(Scope var1) {
      this.f$0.lambda$startTracing$1$io-sentry-android-core-internal-gestures-SentryGestureListener(this.f$1, var1);
   }
}
