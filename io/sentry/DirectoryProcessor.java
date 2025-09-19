package io.sentry;

import io.sentry.hints.Cached;
import io.sentry.hints.Flushable;
import io.sentry.hints.Retryable;
import io.sentry.hints.SubmissionResult;
import io.sentry.util.HintUtils;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

abstract class DirectoryProcessor {
   private final long flushTimeoutMillis;
   private final ILogger logger;

   DirectoryProcessor(ILogger var1, long var2) {
      this.logger = var1;
      this.flushTimeoutMillis = var2;
   }

   protected abstract boolean isRelevantFileName(String var1);

   // $FF: synthetic method
   public boolean lambda$processDirectory$0$io_sentry_DirectoryProcessor/* $FF was: lambda$processDirectory$0$io-sentry-DirectoryProcessor*/(File var1, String var2) {
      return this.isRelevantFileName(var2);
   }

   public void processDirectory(File var1) {
      Throwable var10000;
      label822: {
         boolean var10001;
         try {
            this.logger.log(SentryLevel.DEBUG, "Processing dir. %s", var1.getAbsolutePath());
            if (!var1.exists()) {
               this.logger.log(SentryLevel.WARNING, "Directory '%s' doesn't exist. No cached events to send.", var1.getAbsolutePath());
               return;
            }
         } catch (Throwable var96) {
            var10000 = var96;
            var10001 = false;
            break label822;
         }

         try {
            if (!var1.isDirectory()) {
               this.logger.log(SentryLevel.ERROR, "Cache dir %s is not a directory.", var1.getAbsolutePath());
               return;
            }
         } catch (Throwable var97) {
            var10000 = var97;
            var10001 = false;
            break label822;
         }

         File[] var4;
         try {
            var4 = var1.listFiles();
         } catch (Throwable var95) {
            var10000 = var95;
            var10001 = false;
            break label822;
         }

         if (var4 == null) {
            label780:
            try {
               this.logger.log(SentryLevel.ERROR, "Cache dir %s is null.", var1.getAbsolutePath());
               return;
            } catch (Throwable var89) {
               var10000 = var89;
               var10001 = false;
               break label780;
            }
         } else {
            label823: {
               File[] var99;
               SentryLevel var6;
               ILogger var7;
               try {
                  DirectoryProcessor$$ExternalSyntheticLambda0 var5 = new DirectoryProcessor$$ExternalSyntheticLambda0(this);
                  var99 = var1.listFiles(var5);
                  var7 = this.logger;
                  var6 = SentryLevel.DEBUG;
               } catch (Throwable var94) {
                  var10000 = var94;
                  var10001 = false;
                  break label823;
               }

               int var2;
               if (var99 != null) {
                  try {
                     var2 = var99.length;
                  } catch (Throwable var93) {
                     var10000 = var93;
                     var10001 = false;
                     break label823;
                  }
               } else {
                  var2 = 0;
               }

               int var3;
               try {
                  var7.log(var6, "Processing %d items from cache dir %s", var2, var1.getAbsolutePath());
                  var3 = var4.length;
               } catch (Throwable var92) {
                  var10000 = var92;
                  var10001 = false;
                  break label823;
               }

               var2 = 0;

               while(true) {
                  if (var2 >= var3) {
                     return;
                  }

                  File var100 = var4[var2];

                  label791: {
                     try {
                        if (!var100.isFile()) {
                           this.logger.log(SentryLevel.DEBUG, "File %s is not a File.", var100.getAbsolutePath());
                           break label791;
                        }
                     } catch (Throwable var91) {
                        var10000 = var91;
                        var10001 = false;
                        break;
                     }

                     try {
                        this.logger.log(SentryLevel.DEBUG, "Processing file: %s", var100.getAbsolutePath());
                        SendCachedEnvelopeHint var101 = new SendCachedEnvelopeHint(this.flushTimeoutMillis, this.logger);
                        this.processFile(var100, HintUtils.createWithTypeCheckHint(var101));
                     } catch (Throwable var90) {
                        var10000 = var90;
                        var10001 = false;
                        break;
                     }
                  }

                  ++var2;
               }
            }
         }
      }

      Throwable var98 = var10000;
      this.logger.log(SentryLevel.ERROR, var98, "Failed processing '%s'", var1.getAbsolutePath());
   }

   protected abstract void processFile(File var1, Hint var2);

   private static final class SendCachedEnvelopeHint implements Cached, Retryable, SubmissionResult, Flushable {
      private final long flushTimeoutMillis;
      private final CountDownLatch latch;
      private final ILogger logger;
      boolean retry = false;
      boolean succeeded = false;

      public SendCachedEnvelopeHint(long var1, ILogger var3) {
         this.flushTimeoutMillis = var1;
         this.latch = new CountDownLatch(1);
         this.logger = var3;
      }

      public boolean isRetry() {
         return this.retry;
      }

      public boolean isSuccess() {
         return this.succeeded;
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
