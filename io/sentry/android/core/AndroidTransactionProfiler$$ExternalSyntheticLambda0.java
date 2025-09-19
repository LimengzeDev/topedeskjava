package io.sentry.android.core;

import io.sentry.ITransaction;

// $FF: synthetic class
public final class AndroidTransactionProfiler$$ExternalSyntheticLambda0 implements Runnable {
   public final AndroidTransactionProfiler f$0;
   public final ITransaction f$1;

   // $FF: synthetic method
   public AndroidTransactionProfiler$$ExternalSyntheticLambda0(AndroidTransactionProfiler var1, ITransaction var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final void run() {
      this.f$0.lambda$onTransactionStart$0$io-sentry-android-core-AndroidTransactionProfiler(this.f$1);
   }
}
