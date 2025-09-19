package io.sentry;

import io.sentry.hints.Flushable;
import io.sentry.hints.Retryable;
import io.sentry.util.Objects;
import java.io.File;

public final class EnvelopeSender extends DirectoryProcessor implements IEnvelopeSender {
   private final IHub hub;
   private final ILogger logger;
   private final ISerializer serializer;

   public EnvelopeSender(IHub var1, ISerializer var2, ILogger var3, long var4) {
      super(var3, var4);
      this.hub = (IHub)Objects.requireNonNull(var1, "Hub is required.");
      this.serializer = (ISerializer)Objects.requireNonNull(var2, "Serializer is required.");
      this.logger = (ILogger)Objects.requireNonNull(var3, "Logger is required.");
   }

   private void safeDelete(File var1, String var2) {
      try {
         if (!var1.delete()) {
            this.logger.log(SentryLevel.ERROR, "Failed to delete '%s' %s", var1.getAbsolutePath(), var2);
         }
      } catch (Throwable var5) {
         this.logger.log(SentryLevel.ERROR, var5, "Failed to delete '%s' %s", var1.getAbsolutePath(), var2);
         return;
      }

   }

   protected boolean isRelevantFileName(String var1) {
      return var1.endsWith(".envelope");
   }

   // $FF: synthetic method
   public void lambda$processFile$0$io_sentry_EnvelopeSender/* $FF was: lambda$processFile$0$io-sentry-EnvelopeSender*/(Flushable var1) {
      if (!var1.waitFlush()) {
         this.logger.log(SentryLevel.WARNING, "Timed out waiting for envelope submission.");
      }

   }

   // $FF: synthetic method
   public void lambda$processFile$1$io_sentry_EnvelopeSender/* $FF was: lambda$processFile$1$io-sentry-EnvelopeSender*/(Throwable var1, File var2, Retryable var3) {
      var3.setRetry(false);
      this.logger.log(SentryLevel.INFO, var1, "File '%s' won't retry.", var2.getAbsolutePath());
   }

   // $FF: synthetic method
   public void lambda$processFile$2$io_sentry_EnvelopeSender/* $FF was: lambda$processFile$2$io-sentry-EnvelopeSender*/(File var1, Retryable var2) {
      if (!var2.isRetry()) {
         this.safeDelete(var1, "after trying to capture it");
         this.logger.log(SentryLevel.DEBUG, "Deleted file %s.", var1.getAbsolutePath());
      } else {
         this.logger.log(SentryLevel.INFO, "File not deleted since retry was marked. %s.", var1.getAbsolutePath());
      }

   }

   public void processEnvelopeFile(String var1, Hint var2) {
      Objects.requireNonNull(var1, "Path is required.");
      this.processFile(new File(var1), var2);
   }

   protected void processFile(File param1, Hint param2) {
      // $FF: Couldn't be decompiled
   }
}
