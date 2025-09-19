package io.sentry.transport;

import io.sentry.DataCategory;
import io.sentry.Hint;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEnvelopeItem;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.clientreport.DiscardReason;
import io.sentry.hints.Retryable;
import io.sentry.hints.SubmissionResult;
import io.sentry.util.HintUtils;
import io.sentry.util.StringUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class RateLimiter {
   private static final int HTTP_RETRY_AFTER_DEFAULT_DELAY_MILLIS = 60000;
   private final ICurrentDateProvider currentDateProvider;
   private final SentryOptions options;
   private final Map<DataCategory, Date> sentryRetryAfterLimit;

   public RateLimiter(SentryOptions var1) {
      this(CurrentDateProvider.getInstance(), var1);
   }

   public RateLimiter(ICurrentDateProvider var1, SentryOptions var2) {
      this.sentryRetryAfterLimit = new ConcurrentHashMap();
      this.currentDateProvider = var1;
      this.options = var2;
   }

   private void applyRetryAfterOnlyIfLonger(DataCategory var1, Date var2) {
      Date var3 = (Date)this.sentryRetryAfterLimit.get(var1);
      if (var3 == null || var2.after(var3)) {
         this.sentryRetryAfterLimit.put(var1, var2);
      }

   }

   private DataCategory getCategoryFromItemType(String var1) {
      var1.hashCode();
      int var3 = var1.hashCode();
      byte var2 = -1;
      switch (var3) {
         case -1963501277:
            if (var1.equals("attachment")) {
               var2 = 0;
            }
            break;
         case 96891546:
            if (var1.equals("event")) {
               var2 = 1;
            }
            break;
         case 1984987798:
            if (var1.equals("session")) {
               var2 = 2;
            }
            break;
         case 2141246174:
            if (var1.equals("transaction")) {
               var2 = 3;
            }
      }

      switch (var2) {
         case 0:
            return DataCategory.Attachment;
         case 1:
            return DataCategory.Error;
         case 2:
            return DataCategory.Session;
         case 3:
            return DataCategory.Transaction;
         default:
            return DataCategory.Unknown;
      }
   }

   private boolean isRetryAfter(String var1) {
      DataCategory var2 = this.getCategoryFromItemType(var1);
      Date var4 = new Date(this.currentDateProvider.getCurrentTimeMillis());
      Date var3 = (Date)this.sentryRetryAfterLimit.get(DataCategory.All);
      if (var3 != null && !var4.after(var3)) {
         return true;
      } else if (DataCategory.Unknown.equals(var2)) {
         return false;
      } else {
         Date var5 = (Date)this.sentryRetryAfterLimit.get(var2);
         return var5 != null ? var4.after(var5) ^ true : false;
      }
   }

   // $FF: synthetic method
   static void lambda$markHintWhenSendingFailed$0(SubmissionResult var0) {
      var0.setResult(false);
   }

   // $FF: synthetic method
   static void lambda$markHintWhenSendingFailed$1(boolean var0, Retryable var1) {
      var1.setRetry(var0);
   }

   private static void markHintWhenSendingFailed(Hint var0, boolean var1) {
      HintUtils.runIfHasType(var0, SubmissionResult.class, RateLimiter$$ExternalSyntheticLambda1.INSTANCE);
      HintUtils.runIfHasType(var0, Retryable.class, new RateLimiter$$ExternalSyntheticLambda0(var1));
   }

   private long parseRetryAfterOrDefault(String var1) {
      long var4;
      if (var1 != null) {
         label23: {
            double var2;
            try {
               var2 = Double.parseDouble(var1);
            } catch (NumberFormatException var6) {
               break label23;
            }

            var4 = (long)(var2 * 1000.0);
            return var4;
         }
      }

      var4 = 60000L;
      return var4;
   }

   public SentryEnvelope filter(SentryEnvelope var1, Hint var2) {
      Iterator var5 = var1.getItems().iterator();
      ArrayList var3 = null;

      ArrayList var4;
      while(var5.hasNext()) {
         SentryEnvelopeItem var6 = (SentryEnvelopeItem)var5.next();
         if (this.isRetryAfter(var6.getHeader().getType().getItemType())) {
            var4 = var3;
            if (var3 == null) {
               var4 = new ArrayList();
            }

            var4.add(var6);
            this.options.getClientReportRecorder().recordLostEnvelopeItem(DiscardReason.RATELIMIT_BACKOFF, var6);
            var3 = var4;
         }
      }

      if (var3 != null) {
         this.options.getLogger().log(SentryLevel.INFO, "%d items will be dropped due rate limiting.", var3.size());
         var4 = new ArrayList();
         Iterator var8 = var1.getItems().iterator();

         while(var8.hasNext()) {
            SentryEnvelopeItem var7 = (SentryEnvelopeItem)var8.next();
            if (!var3.contains(var7)) {
               var4.add(var7);
            }
         }

         if (var4.isEmpty()) {
            this.options.getLogger().log(SentryLevel.INFO, "Envelope discarded due all items rate limited.");
            markHintWhenSendingFailed(var2, false);
            return null;
         } else {
            return new SentryEnvelope(var1.getHeader(), var4);
         }
      } else {
         return var1;
      }
   }

   public void updateRetryAfterLimits(String var1, String var2, int var3) {
      long var7;
      if (var1 != null) {
         String[] var9 = var1.split(",", -1);
         int var5 = var9.length;

         for(var3 = 0; var3 < var5; ++var3) {
            String[] var16 = var9[var3].replace(" ", "").split(":", -1);
            if (var16.length > 0) {
               var7 = this.parseRetryAfterOrDefault(var16[0]);
               if (var16.length > 1) {
                  var1 = var16[1];
                  Date var10 = new Date(this.currentDateProvider.getCurrentTimeMillis() + var7);
                  if (var1 != null && !var1.isEmpty()) {
                     String[] var11 = var1.split(";", -1);
                     int var6 = var11.length;

                     for(int var4 = 0; var4 < var6; ++var4) {
                        String var12 = var11[var4];
                        DataCategory var17 = DataCategory.Unknown;

                        label60: {
                           IllegalArgumentException var10000;
                           label59: {
                              boolean var10001;
                              try {
                                 var2 = StringUtils.capitalize(var12);
                              } catch (IllegalArgumentException var15) {
                                 var10000 = var15;
                                 var10001 = false;
                                 break label59;
                              }

                              if (var2 != null) {
                                 label53: {
                                    DataCategory var18;
                                    try {
                                       var18 = DataCategory.valueOf(var2);
                                    } catch (IllegalArgumentException var13) {
                                       var10000 = var13;
                                       var10001 = false;
                                       break label53;
                                    }

                                    var17 = var18;
                                    break label60;
                                 }
                              } else {
                                 try {
                                    this.options.getLogger().log(SentryLevel.ERROR, "Couldn't capitalize: %s", var12);
                                    break label60;
                                 } catch (IllegalArgumentException var14) {
                                    var10000 = var14;
                                    var10001 = false;
                                 }
                              }
                           }

                           IllegalArgumentException var20 = var10000;
                           this.options.getLogger().log(SentryLevel.INFO, var20, "Unknown category: %s", var12);
                        }

                        if (!DataCategory.Unknown.equals(var17)) {
                           this.applyRetryAfterOnlyIfLonger(var17, var10);
                        }
                     }
                  } else {
                     this.applyRetryAfterOnlyIfLonger(DataCategory.All, var10);
                  }
               }
            }
         }
      } else if (var3 == 429) {
         var7 = this.parseRetryAfterOrDefault(var2);
         Date var19 = new Date(this.currentDateProvider.getCurrentTimeMillis() + var7);
         this.applyRetryAfterOnlyIfLonger(DataCategory.All, var19);
      }

   }
}
