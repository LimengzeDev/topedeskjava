package io.sentry.android.core;

import android.os.FileObserver;
import io.sentry.Hint;
import io.sentry.IEnvelopeSender;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.hints.ApplyScopeData;
import io.sentry.hints.Cached;
import io.sentry.hints.Flushable;
import io.sentry.hints.Resettable;
import io.sentry.hints.Retryable;
import io.sentry.hints.SubmissionResult;
import io.sentry.util.HintUtils;
import io.sentry.util.Objects;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

final class EnvelopeFileObserver extends FileObserver {
   private final IEnvelopeSender envelopeSender;
   private final long flushTimeoutMillis;
   private final ILogger logger;
   private final String rootPath;

   EnvelopeFileObserver(String var1, IEnvelopeSender var2, ILogger var3, long var4) {
      super(var1);
      this.rootPath = var1;
      this.envelopeSender = (IEnvelopeSender)Objects.requireNonNull(var2, "Envelope sender is required.");
      this.logger = (ILogger)Objects.requireNonNull(var3, "Logger is required.");
      this.flushTimeoutMillis = var4;
   }

   public void onEvent(int var1, String var2) {
      if (var2 != null && var1 == 8) {
         this.logger.log(SentryLevel.DEBUG, "onEvent fired for EnvelopeFileObserver with event type %d on path: %s for file %s.", var1, this.rootPath, var2);
         Hint var3 = HintUtils.createWithTypeCheckHint(new CachedEnvelopeHint(this.flushTimeoutMillis, this.logger));
         IEnvelopeSender var4 = this.envelopeSender;
         StringBuilder var5 = new StringBuilder();
         var5.append(this.rootPath);
         var5.append(File.separator);
         var5.append(var2);
         var4.processEnvelopeFile(var5.toString(), var3);
      }

   }

   private static final class CachedEnvelopeHint implements Cached, Retryable, SubmissionResult, Flushable, ApplyScopeData, Resettable {
      private final long flushTimeoutMillis;
      private CountDownLatch latch;
      private final ILogger logger;
      boolean retry;
      boolean succeeded;

      public CachedEnvelopeHint(long var1, ILogger var3) {
         this.reset();
         this.flushTimeoutMillis = var1;
         this.logger = (ILogger)Objects.requireNonNull(var3, "ILogger is required.");
      }

      public boolean isRetry() {
         return this.retry;
      }

      public boolean isSuccess() {
         return this.succeeded;
      }

      public void reset() {
         this.latch = new CountDownLatch(1);
         this.retry = false;
         this.succeeded = false;
      }

      public void setResult(boolean var1) {
         this.succeeded = var1;
         this.latch.countDown();
      }

      public void setRetry(boolean var1) {
         this.retry = var1;
      }

      public boolean waitFlush() {
         try {
            boolean var1 = this.latch.await(this.flushTimeoutMillis, TimeUnit.MILLISECONDS);
            return var1;
         } catch (InterruptedException var3) {
            Thread.currentThread().interrupt();
            this.logger.log(SentryLevel.ERROR, "Exception while awaiting on lock.", (Throwable)var3);
            return false;
         }
      }
   }
}
