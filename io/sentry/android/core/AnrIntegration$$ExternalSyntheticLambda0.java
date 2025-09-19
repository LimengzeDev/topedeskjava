package io.sentry.android.core;

import io.sentry.IHub;

// $FF: synthetic class
public final class AnrIntegration$$ExternalSyntheticLambda0 implements ANRWatchDog.ANRListener {
   public final AnrIntegration f$0;
   public final IHub f$1;
   public final SentryAndroidOptions f$2;

   // $FF: synthetic method
   public AnrIntegration$$ExternalSyntheticLambda0(AnrIntegration var1, IHub var2, SentryAndroidOptions var3) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
   }

   public final void onAppNotResponding(ApplicationNotResponding var1) {
      this.f$0.lambda$register$0$io-sentry-android-core-AnrIntegration(this.f$1, this.f$2, var1);
   }
}
