package io.sentry.transport;

import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.RequestDetails;
import io.sentry.SentryEnvelope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.cache.IEnvelopeCache;
import io.sentry.clientreport.DiscardReason;
import io.sentry.hints.Cached;
import io.sentry.hints.DiskFlushNotification;
import io.sentry.hints.Retryable;
import io.sentry.hints.SubmissionResult;
import io.sentry.util.HintUtils;
import io.sentry.util.LogUtils;
import io.sentry.util.Objects;
import java.io.IOException;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class AsyncHttpTransport implements ITransport {
   private final HttpConnection connection;
   private final IEnvelopeCache envelopeCache;
   private final QueuedThreadPoolExecutor executor;
   private final SentryOptions options;
   private final RateLimiter rateLimiter;
   private final ITransportGate transportGate;

   public AsyncHttpTransport(SentryOptions var1, RateLimiter var2, ITransportGate var3, RequestDetails var4) {
      this(initExecutor(var1.getMaxQueueSize(), var1.getEnvelopeDiskCache(), var1.getLogger()), var1, var2, var3, new HttpConnection(var1, var4, var2));
   }

   public AsyncHttpTransport(QueuedThreadPoolExecutor var1, SentryOptions var2, RateLimiter var3, ITransportGate var4, HttpConnection var5) {
      this.executor = (QueuedThreadPoolExecutor)Objects.requireNonNull(var1, "executor is required");
      this.envelopeCache = (IEnvelopeCache)Objects.requireNonNull(var2.getEnvelopeDiskCache(), "envelopeCache is required");
      this.options = (SentryOptions)Objects.requireNonNull(var2, "options is required");
      this.rateLimiter = (RateLimiter)Objects.requireNonNull(var3, "rateLimiter is required");
      this.transportGate = (ITransportGate)Objects.requireNonNull(var4, "transportGate is required");
      this.connection = (HttpConnection)Objects.requireNonNull(var5, "httpConnection is required");
   }

   private static QueuedThreadPoolExecutor initExecutor(int var0, IEnvelopeCache var1, ILogger var2) {
      AsyncHttpTransport$$ExternalSyntheticLambda2 var3 = new AsyncHttpTransport$$ExternalSyntheticLambda2(var1, var2);
      return new QueuedThreadPoolExecutor(1, var0, new AsyncConnectionThreadFactory(), var3, var2);
   }

   // $FF: synthetic method
   static void lambda$initExecutor$0(IEnvelopeCache var0, ILogger var1, Runnable var2, ThreadPoolExecutor var3) {
      if (var2 instanceof EnvelopeSender) {
         EnvelopeSender var4 = (EnvelopeSender)var2;
         if (!HintUtils.hasType(var4.hint, Cached.class)) {
            var0.store(var4.envelope, var4.hint);
         }

         markHintWhenSendingFailed(var4.hint, true);
         var1.log(SentryLevel.WARNING, "Envelope rejected");
      }

   }

   // $FF: synthetic method
   static void lambda$markHintWhenSendingFailed$1(SubmissionResult var0) {
      var0.setResult(false);
   }

   // $FF: synthetic method
   static void lambda$markHintWhenSendingFailed$2(boolean var0, Retryable var1) {
      var1.setRetry(var0);
   }

   private static void markHintWhenSendingFailed(Hint var0, boolean var1) {
      HintUtils.runIfHasType(var0, SubmissionResult.class, AsyncHttpTransport$$ExternalSyntheticLambda1.INSTANCE);
      HintUtils.runIfHasType(var0, Retryable.class, new AsyncHttpTransport$$ExternalSyntheticLambda0(var1));
   }

   public void close() throws IOException {
      this.executor.shutdown();
      this.options.getLogger().log(SentryLevel.DEBUG, "Shutting down");

      try {
         if (!this.executor.awaitTermination(1L, TimeUnit.MINUTES)) {
            this.options.getLogger().log(SentryLevel.WARNING, "Failed to shutdown the async connection async sender within 1 minute. Trying to force it now.");
            this.executor.shutdownNow();
         }
      } catch (InterruptedException var2) {
         this.options.getLogger().log(SentryLevel.DEBUG, "Thread interrupted while closing the connection.");
         Thread.currentThread().interrupt();
      }

   }

   public void flush(long var1) {
      this.executor.waitTillIdle(var1);
   }

   // $FF: synthetic method
   public void send(SentryEnvelope var1) {
      ITransport$-CC.$default$send(this, var1);
   }

   public void send(SentryEnvelope var1, Hint var2) throws IOException {
      Object var5 = this.envelopeCache;
      boolean var4 = HintUtils.hasType(var2, Cached.class);
      boolean var3 = false;
      if (var4) {
         var5 = NoOpEnvelopeCache.getInstance();
         this.options.getLogger().log(SentryLevel.DEBUG, "Captured Envelope is already cached");
         var3 = true;
      }

      SentryEnvelope var6 = this.rateLimiter.filter(var1, var2);
      if (var6 == null) {
         if (var3) {
            this.envelopeCache.discard(var1);
         }
      } else {
         var1 = var6;
         if (HintUtils.hasType(var2, DiskFlushNotification.class)) {
            var1 = this.options.getClientReportRecorder().attachReportToEnvelope(var6);
         }

         Future var7 = this.executor.submit(new EnvelopeSender(this, var1, var2, (IEnvelopeCache)var5));
         if (var7 != null && var7.isCancelled()) {
            this.options.getClientReportRecorder().recordLostEnvelope(DiscardReason.QUEUE_OVERFLOW, var1);
         }
      }

   }

   private static final class AsyncConnectionThreadFactory implements ThreadFactory {
      private int cnt;

      private AsyncConnectionThreadFactory() {
      }

      // $FF: synthetic method
      AsyncConnectionThreadFactory(Object var1) {
         this();
      }

      public Thread newThread(Runnable var1) {
         StringBuilder var3 = new StringBuilder();
         var3.append("SentryAsyncConnection-");
         int var2 = this.cnt++;
         var3.append(var2);
         Thread var4 = new Thread(var1, var3.toString());
         var4.setDaemon(true);
         return var4;
      }
   }

   private final class EnvelopeSender implements Runnable {
      private final SentryEnvelope envelope;
      private final IEnvelopeCache envelopeCache;
      private final TransportResult failedResult;
      private final Hint hint;
      final AsyncHttpTransport this$0;

      EnvelopeSender(AsyncHttpTransport var1, SentryEnvelope var2, Hint var3, IEnvelopeCache var4) {
         this.this$0 = var1;
         this.failedResult = TransportResult.error();
         this.envelope = (SentryEnvelope)Objects.requireNonNull(var2, "Envelope is required.");
         this.hint = var3;
         this.envelopeCache = (IEnvelopeCache)Objects.requireNonNull(var4, "EnvelopeCache is required.");
      }

      private TransportResult flush() {
         TransportResult var1 = this.failedResult;
         this.envelopeCache.store(this.envelope, this.hint);
         HintUtils.runIfHasType(this.hint, DiskFlushNotification.class, new AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda0(this));
         if (this.this$0.transportGate.isConnected()) {
            SentryEnvelope var2 = this.this$0.options.getClientReportRecorder().attachReportToEnvelope(this.envelope);

            try {
               var1 = this.this$0.connection.send(var2);
               if (!var1.isSuccess()) {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("The transport failed to send the envelope with response code ");
                  var3.append(var1.getResponseCode());
                  String var8 = var3.toString();
                  this.this$0.options.getLogger().log(SentryLevel.ERROR, var8);
                  if (var1.getResponseCode() >= 400 && var1.getResponseCode() != 429) {
                     Hint var4 = this.hint;
                     AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda6 var6 = new AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda6(this, var2);
                     HintUtils.runIfDoesNotHaveType(var4, Retryable.class, var6);
                  }

                  IllegalStateException var7 = new IllegalStateException(var8);
                  throw var7;
               }

               this.envelopeCache.discard(this.envelope);
            } catch (IOException var5) {
               HintUtils.runIfHasType(this.hint, Retryable.class, AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda2.INSTANCE, new AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda5(this, var2));
               throw new IllegalStateException("Sending the event failed.", var5);
            }
         } else {
            HintUtils.runIfHasType(this.hint, Retryable.class, AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda3.INSTANCE, new AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda4(this));
         }

         return var1;
      }

      // $FF: synthetic method
      static void lambda$flush$3(Retryable var0) {
         var0.setRetry(true);
      }

      // $FF: synthetic method
      static void lambda$flush$5(Retryable var0) {
         var0.setRetry(true);
      }

      // $FF: synthetic method
      public void lambda$flush$1$io_sentry_transport_AsyncHttpTransport$EnvelopeSender/* $FF was: lambda$flush$1$io-sentry-transport-AsyncHttpTransport$EnvelopeSender*/(DiskFlushNotification var1) {
         var1.markFlushed();
         this.this$0.options.getLogger().log(SentryLevel.DEBUG, "Disk flush envelope fired");
      }

      // $FF: synthetic method
      public void lambda$flush$2$io_sentry_transport_AsyncHttpTransport$EnvelopeSender/* $FF was: lambda$flush$2$io-sentry-transport-AsyncHttpTransport$EnvelopeSender*/(SentryEnvelope var1, Object var2) {
         this.this$0.options.getClientReportRecorder().recordLostEnvelope(DiscardReason.NETWORK_ERROR, var1);
      }

      // $FF: synthetic method
      public void lambda$flush$4$io_sentry_transport_AsyncHttpTransport$EnvelopeSender/* $FF was: lambda$flush$4$io-sentry-transport-AsyncHttpTransport$EnvelopeSender*/(SentryEnvelope var1, Object var2, Class var3) {
         LogUtils.logNotInstanceOf(var3, var2, this.this$0.options.getLogger());
         this.this$0.options.getClientReportRecorder().recordLostEnvelope(DiscardReason.NETWORK_ERROR, var1);
      }

      // $FF: synthetic method
      public void lambda$flush$6$io_sentry_transport_AsyncHttpTransport$EnvelopeSender/* $FF was: lambda$flush$6$io-sentry-transport-AsyncHttpTransport$EnvelopeSender*/(Object var1, Class var2) {
         LogUtils.logNotInstanceOf(var2, var1, this.this$0.options.getLogger());
         this.this$0.options.getClientReportRecorder().recordLostEnvelope(DiscardReason.NETWORK_ERROR, this.envelope);
      }

      // $FF: synthetic method
      public void lambda$run$0$io_sentry_transport_AsyncHttpTransport$EnvelopeSender/* $FF was: lambda$run$0$io-sentry-transport-AsyncHttpTransport$EnvelopeSender*/(TransportResult var1, SubmissionResult var2) {
         this.this$0.options.getLogger().log(SentryLevel.DEBUG, "Marking envelope submission result: %s", var1.isSuccess());
         var2.setResult(var1.isSuccess());
      }

      public void run() {
         TransportResult var1 = this.failedResult;

         TransportResult var2;
         label115: {
            Throwable var10000;
            label116: {
               boolean var10001;
               try {
                  var2 = this.flush();
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label116;
               }

               var1 = var2;

               label106:
               try {
                  this.this$0.options.getLogger().log(SentryLevel.DEBUG, "Envelope flushed");
                  break label115;
               } catch (Throwable var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label106;
               }
            }

            Throwable var15 = var10000;

            try {
               this.this$0.options.getLogger().log(SentryLevel.ERROR, var15, "Envelope submission failed");
               throw var15;
            } finally {
               HintUtils.runIfHasType(this.hint, SubmissionResult.class, new AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda1(this, var1));
            }
         }

         HintUtils.runIfHasType(this.hint, SubmissionResult.class, new AsyncHttpTransport$EnvelopeSender$$ExternalSyntheticLambda1(this, var2));
      }
   }
}
