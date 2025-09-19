package io.sentry.android.core;

import io.sentry.SendCachedEnvelopeFireAndForgetIntegration;

// $FF: synthetic class
public final class AndroidOptionsInitializer$$ExternalSyntheticLambda1 implements SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForgetDirPath {
   public final SentryAndroidOptions f$0;

   // $FF: synthetic method
   public AndroidOptionsInitializer$$ExternalSyntheticLambda1(SentryAndroidOptions var1) {
      this.f$0 = var1;
   }

   public final String getDirPath() {
      return AndroidOptionsInitializer.lambda$installDefaultIntegrations$1(this.f$0);
   }
}
