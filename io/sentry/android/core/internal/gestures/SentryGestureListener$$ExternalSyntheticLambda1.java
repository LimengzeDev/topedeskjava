package io.sentry.android.core.internal.gestures;

import io.sentry.ITransaction;
import io.sentry.Scope;

// $FF: synthetic class
public final class SentryGestureListener$$ExternalSyntheticLambda1 implements Scope.IWithTransaction {
   public final SentryGestureListener f$0;
   public final Scope f$1;
   public final ITransaction f$2;

   // $FF: synthetic method
   public SentryGestureListener$$ExternalSyntheticLambda1(SentryGestureListener var1, Scope var2, ITransaction var3) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
   }

   public final void accept(ITransaction var1) {
      this.f$0.lambda$applyScope$4$io-sentry-android-core-internal-gestures-SentryGestureListener(this.f$1, this.f$2, var1);
   }
}
