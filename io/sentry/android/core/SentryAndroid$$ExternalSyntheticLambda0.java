package io.sentry.android.core;

import android.content.Context;
import io.sentry.ILogger;
import io.sentry.Sentry;
import io.sentry.SentryOptions;

// $FF: synthetic class
public final class SentryAndroid$$ExternalSyntheticLambda0 implements Sentry.OptionsConfiguration {
   public final Context f$0;
   public final ILogger f$1;
   public final Sentry.OptionsConfiguration f$2;

   // $FF: synthetic method
   public SentryAndroid$$ExternalSyntheticLambda0(Context var1, ILogger var2, Sentry.OptionsConfiguration var3) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
   }

   public final void configure(SentryOptions var1) {
      SentryAndroid.lambda$init$1(this.f$0, this.f$1, this.f$2, (SentryAndroidOptions)var1);
   }
}
