package io.sentry.android.core;

import io.sentry.IHub;
import io.sentry.Integration;
import io.sentry.SendCachedEnvelopeFireAndForgetIntegration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.Objects;

final class SendCachedEnvelopeIntegration implements Integration {
   private final SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForgetFactory factory;
   private final boolean hasStartupCrashMarker;

   public SendCachedEnvelopeIntegration(SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForgetFactory var1, boolean var2) {
      this.factory = (SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForgetFactory)Objects.requireNonNull(var1, "SendFireAndForgetFactory is required");
      this.hasStartupCrashMarker = var2;
   }

   // $FF: synthetic method
   static void lambda$register$0(SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForget var0, SentryAndroidOptions var1) {
      try {
         var0.send();
      } catch (Throwable var3) {
         var1.getLogger().log(SentryLevel.ERROR, "Failed trying to send cached events.", var3);
         return;
      }

   }

   public void register(IHub param1, SentryOptions param2) {
      // $FF: Couldn't be decompiled
   }
}
