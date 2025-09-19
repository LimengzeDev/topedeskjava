package io.sentry;

import io.sentry.exception.ExceptionMechanismException;
import io.sentry.hints.DiskFlushNotification;
import io.sentry.hints.Flushable;
import io.sentry.hints.SessionEnd;
import io.sentry.protocol.Mechanism;
import io.sentry.util.HintUtils;
import io.sentry.util.Objects;
import java.io.Closeable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public final class UncaughtExceptionHandlerIntegration implements Integration, Thread.UncaughtExceptionHandler, Closeable {
   private Thread.UncaughtExceptionHandler defaultExceptionHandler;
   private IHub hub;
   private SentryOptions options;
   private boolean registered;
   private final UncaughtExceptionHandler threadAdapter;

   public UncaughtExceptionHandlerIntegration() {
      this(UncaughtExceptionHandler.Adapter.getInstance());
   }

   UncaughtExceptionHandlerIntegration(UncaughtExceptionHandler var1) {
      this.registered = false;
      this.threadAdapter = (UncaughtExceptionHandler)Objects.requireNonNull(var1, "threadAdapter is required.");
   }

   static Throwable getUnhandledThrowable(Thread var0, Throwable var1) {
      Mechanism var2 = new Mechanism();
      var2.setHandled(false);
      var2.setType("UncaughtExceptionHandler");
      return new ExceptionMechanismException(var2, var1, var0);
   }

   public void close() {
      if (this == this.threadAdapter.getDefaultUncaughtExceptionHandler()) {
         this.threadAdapter.setDefaultUncaughtExceptionHandler(this.defaultExceptionHandler);
         SentryOptions var1 = this.options;
         if (var1 != null) {
            var1.getLogger().log(SentryLevel.DEBUG, "UncaughtExceptionHandlerIntegration removed.");
         }
      }

   }

   public final void register(IHub var1, SentryOptions var2) {
      if (this.registered) {
         var2.getLogger().log(SentryLevel.ERROR, "Attempt to register a UncaughtExceptionHandlerIntegration twice.");
      } else {
         this.registered = true;
         this.hub = (IHub)Objects.requireNonNull(var1, "Hub is required");
         SentryOptions var5 = (SentryOptions)Objects.requireNonNull(var2, "SentryOptions is required");
         this.options = var5;
         var5.getLogger().log(SentryLevel.DEBUG, "UncaughtExceptionHandlerIntegration enabled: %s", this.options.isEnableUncaughtExceptionHandler());
         if (this.options.isEnableUncaughtExceptionHandler()) {
            Thread.UncaughtExceptionHandler var3 = this.threadAdapter.getDefaultUncaughtExceptionHandler();
            if (var3 != null) {
               ILogger var6 = this.options.getLogger();
               SentryLevel var4 = SentryLevel.DEBUG;
               StringBuilder var7 = new StringBuilder();
               var7.append("default UncaughtExceptionHandler class='");
               var7.append(var3.getClass().getName());
               var7.append("'");
               var6.log(var4, var7.toString());
               this.defaultExceptionHandler = var3;
            }

            this.threadAdapter.setDefaultUncaughtExceptionHandler(this);
            this.options.getLogger().log(SentryLevel.DEBUG, "UncaughtExceptionHandlerIntegration installed.");
         }

      }
   }

   public void uncaughtException(Thread var1, Throwable var2) {
      SentryOptions var3 = this.options;
      if (var3 != null && this.hub != null) {
         var3.getLogger().log(SentryLevel.INFO, "Uncaught exception received.");

         label47:
         try {
            UncaughtExceptionHint var8 = new UncaughtExceptionHint(this.options.getFlushTimeoutMillis(), this.options.getLogger());
            Throwable var5 = getUnhandledThrowable(var1, var2);
            SentryEvent var4 = new SentryEvent(var5);
            var4.setLevel(SentryLevel.FATAL);
            Hint var9 = HintUtils.createWithTypeCheckHint(var8);
            this.hub.captureEvent(var4, var9);
            if (!var8.waitFlush()) {
               this.options.getLogger().log(SentryLevel.WARNING, "Timed out waiting to flush event to disk before crashing. Event: %s", var4.getEventId());
            }
         } catch (Throwable var7) {
            this.options.getLogger().log(SentryLevel.ERROR, "Error sending uncaught exception to Sentry.", var7);
            break label47;
         }

         if (this.defaultExceptionHandler != null) {
            this.options.getLogger().log(SentryLevel.INFO, "Invoking inner uncaught exception handler.");
            this.defaultExceptionHandler.uncaughtException(var1, var2);
         } else if (this.options.isPrintUncaughtStackTrace()) {
            var2.printStackTrace();
         }
      }

   }

   private static final class UncaughtExceptionHint implements DiskFlushNotification, Flushable, SessionEnd {
      private final long flushTimeoutMillis;
      private final CountDownLatch latch;
      private final ILogger logger;

      UncaughtExceptionHint(long var1, ILogger var3) {
         this.flushTimeoutMillis = var1;
         this.latch = new CountDownLatch(1);
         this.logger = var3;
      }

      public void markFlushed() {
         this.latch.countDown();
      }

      public boolean waitFlush() {
         try {
            boolean var1 = this.latch.await(this.flushTimeoutMillis, TimeUnit.MILLISECONDS);
            return var1;
         } catch (InterruptedException var3) {
            Thread.currentThread().interrupt();
            this.logger.log(SentryLevel.ERROR, "Exception while awaiting for flush in UncaughtExceptionHint", (Throwable)var3);
            return false;
         }
      }
   }
}
