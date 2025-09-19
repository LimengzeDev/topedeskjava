package io.sentry.android.core;

import io.sentry.IHub;
import io.sentry.ILogger;
import io.sentry.Integration;
import io.sentry.OutboxSender;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.Objects;
import java.io.Closeable;

public abstract class EnvelopeFileObserverIntegration implements Integration, Closeable {
   private ILogger logger;
   private EnvelopeFileObserver observer;

   public static EnvelopeFileObserverIntegration getOutboxFileObserver() {
      return new OutboxEnvelopeFileObserverIntegration();
   }

   public void close() {
      EnvelopeFileObserver var1 = this.observer;
      if (var1 != null) {
         var1.stopWatching();
         ILogger var2 = this.logger;
         if (var2 != null) {
            var2.log(SentryLevel.DEBUG, "EnvelopeFileObserverIntegration removed.");
         }
      }

   }

   abstract String getPath(SentryOptions var1);

   public final void register(IHub var1, SentryOptions var2) {
      Objects.requireNonNull(var1, "Hub is required");
      Objects.requireNonNull(var2, "SentryOptions is required");
      this.logger = var2.getLogger();
      String var3 = this.getPath(var2);
      if (var3 == null) {
         this.logger.log(SentryLevel.WARNING, "Null given as a path to EnvelopeFileObserverIntegration. Nothing will be registered.");
      } else {
         this.logger.log(SentryLevel.DEBUG, "Registering EnvelopeFileObserverIntegration for path: %s", var3);
         EnvelopeFileObserver var6 = new EnvelopeFileObserver(var3, new OutboxSender(var1, var2.getEnvelopeReader(), var2.getSerializer(), this.logger, var2.getFlushTimeoutMillis()), this.logger, var2.getFlushTimeoutMillis());
         this.observer = var6;

         try {
            var6.startWatching();
            this.logger.log(SentryLevel.DEBUG, "EnvelopeFileObserverIntegration installed.");
         } catch (Throwable var5) {
            var2.getLogger().log(SentryLevel.ERROR, "Failed to initialize EnvelopeFileObserverIntegration.", var5);
            return;
         }
      }

   }

   private static final class OutboxEnvelopeFileObserverIntegration extends EnvelopeFileObserverIntegration {
      private OutboxEnvelopeFileObserverIntegration() {
      }

      // $FF: synthetic method
      OutboxEnvelopeFileObserverIntegration(Object var1) {
         this();
      }

      protected String getPath(SentryOptions var1) {
         return var1.getOutboxPath();
      }
   }
}
