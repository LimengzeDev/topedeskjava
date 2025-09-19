package io.sentry.android.core.internal.gestures;

import io.sentry.ITransaction;
import io.sentry.Scope;

// $FF: synthetic class
public final class SentryGestureListener$$ExternalSyntheticLambda0 implements Scope.IWithTransaction {
   public final SentryGestureListener f$0;
   public final Scope f$1;

   // $FF: synthetic method
   public SentryGestureListener$$ExternalSyntheticLambda0(SentryGestureListener var1, Scope var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final void accept(ITransaction var1) {
      this.f$0.lambda$clearScope$3$io-sentry-android-core-internal-gestures-SentryGestureListener(this.f$1, var1);
   }
}
