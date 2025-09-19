package io.sentry;

import io.sentry.util.Objects;

public final class SendCachedEnvelopeFireAndForgetIntegration implements Integration {
   private final SendFireAndForgetFactory factory;

   public SendCachedEnvelopeFireAndForgetIntegration(SendFireAndForgetFactory var1) {
      this.factory = (SendFireAndForgetFactory)Objects.requireNonNull(var1, "SendFireAndForgetFactory is required");
   }

   // $FF: synthetic method
   static void lambda$register$0(SendFireAndForget var0, SentryOptions var1) {
      try {
         var0.send();
      } catch (Throwable var3) {
         var1.getLogger().log(SentryLevel.ERROR, "Failed trying to send cached events.", var3);
         return;
      }

   }

   public final void register(IHub var1, SentryOptions var2) {
      Objects.requireNonNull(var1, "Hub is required");
      Objects.requireNonNull(var2, "SentryOptions is required");
      String var3 = var2.getCacheDirPath();
      if (!this.factory.hasValidPath(var3, var2.getLogger())) {
         var2.getLogger().log(SentryLevel.ERROR, "No cache dir path is defined in options.");
      } else {
         SendFireAndForget var7 = this.factory.create(var1, var2);
         if (var7 == null) {
            var2.getLogger().log(SentryLevel.ERROR, "SendFireAndForget factory is null.");
         } else {
            try {
               ISentryExecutorService var8 = var2.getExecutorService();
               SendCachedEnvelopeFireAndForgetIntegration$$ExternalSyntheticLambda0 var4 = new SendCachedEnvelopeFireAndForgetIntegration$$ExternalSyntheticLambda0(var7, var2);
               var8.submit(var4);
               var2.getLogger().log(SentryLevel.DEBUG, "SendCachedEventFireAndForgetIntegration installed.");
            } catch (Throwable var6) {
               var2.getLogger().log(SentryLevel.ERROR, "Failed to call the executor. Cached events will not be sent", var6);
               return;
            }

         }
      }
   }

   public interface SendFireAndForget {
      void send();
   }

   public interface SendFireAndForgetDirPath {
      String getDirPath();
   }

   public interface SendFireAndForgetFactory {
      SendFireAndForget create(IHub var1, SentryOptions var2);

      boolean hasValidPath(String var1, ILogger var2);

      SendFireAndForget processDir(DirectoryProcessor var1, String var2, ILogger var3);
   }
}
