package io.sentry;

import io.sentry.util.Objects;

public final class SendFireAndForgetEnvelopeSender implements SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForgetFactory {
   private final SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForgetDirPath sendFireAndForgetDirPath;

   public SendFireAndForgetEnvelopeSender(SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForgetDirPath var1) {
      this.sendFireAndForgetDirPath = (SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForgetDirPath)Objects.requireNonNull(var1, "SendFireAndForgetDirPath is required");
   }

   public SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForget create(IHub var1, SentryOptions var2) {
      Objects.requireNonNull(var1, "Hub is required");
      Objects.requireNonNull(var2, "SentryOptions is required");
      String var3 = this.sendFireAndForgetDirPath.getDirPath();
      if (var3 != null && this.hasValidPath(var3, var2.getLogger())) {
         return this.processDir(new EnvelopeSender(var1, var2.getSerializer(), var2.getLogger(), var2.getFlushTimeoutMillis()), var3, var2.getLogger());
      } else {
         var2.getLogger().log(SentryLevel.ERROR, "No cache dir path is defined in options.");
         return null;
      }
   }

   // $FF: synthetic method
   public boolean hasValidPath(String var1, ILogger var2) {
      return SendCachedEnvelopeFireAndForgetIntegration$SendFireAndForgetFactory$-CC.$default$hasValidPath(this, var1, var2);
   }

   // $FF: synthetic method
   public SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForget processDir(DirectoryProcessor var1, String var2, ILogger var3) {
      return SendCachedEnvelopeFireAndForgetIntegration$SendFireAndForgetFactory$-CC.$default$processDir(this, var1, var2, var3);
   }
}
