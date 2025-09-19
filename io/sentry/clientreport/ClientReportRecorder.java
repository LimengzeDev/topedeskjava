package io.sentry.clientreport;

import io.sentry.DataCategory;
import io.sentry.DateUtils;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEnvelopeItem;
import io.sentry.SentryItemType;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public final class ClientReportRecorder implements IClientReportRecorder {
   private final SentryOptions options;
   private final IClientReportStorage storage;

   public ClientReportRecorder(SentryOptions var1) {
      this.options = var1;
      this.storage = new AtomicClientReportStorage();
   }

   private DataCategory categoryFromItemType(SentryItemType var1) {
      if (SentryItemType.Event.equals(var1)) {
         return DataCategory.Error;
      } else if (SentryItemType.Session.equals(var1)) {
         return DataCategory.Session;
      } else if (SentryItemType.Transaction.equals(var1)) {
         return DataCategory.Transaction;
      } else if (SentryItemType.UserFeedback.equals(var1)) {
         return DataCategory.UserReport;
      } else {
         return SentryItemType.Attachment.equals(var1) ? DataCategory.Attachment : DataCategory.Default;
      }
   }

   private void recordLostEventInternal(String var1, String var2, Long var3) {
      ClientReportKey var4 = new ClientReportKey(var1, var2);
      this.storage.addCount(var4, var3);
   }

   private void restoreCountsFromClientReport(ClientReport var1) {
      if (var1 != null) {
         Iterator var3 = var1.getDiscardedEvents().iterator();

         while(var3.hasNext()) {
            DiscardedEvent var2 = (DiscardedEvent)var3.next();
            this.recordLostEventInternal(var2.getReason(), var2.getCategory(), var2.getQuantity());
         }

      }
   }

   public SentryEnvelope attachReportToEnvelope(SentryEnvelope var1) {
      ClientReport var4 = this.resetCountsAndGenerateClientReport();
      if (var4 == null) {
         return var1;
      } else {
         Throwable var10000;
         label133: {
            boolean var10001;
            Iterator var2;
            ArrayList var3;
            try {
               this.options.getLogger().log(SentryLevel.DEBUG, "Attaching client report to envelope.");
               var3 = new ArrayList();
               var2 = var1.getItems().iterator();
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label133;
            }

            while(true) {
               try {
                  if (var2.hasNext()) {
                     var3.add((SentryEnvelopeItem)var2.next());
                     continue;
                  }
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break;
               }

               try {
                  var3.add(SentryEnvelopeItem.fromClientReport(this.options.getSerializer(), var4));
                  SentryEnvelope var18 = new SentryEnvelope(var1.getHeader(), var3);
                  return var18;
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var17 = var10000;
         this.options.getLogger().log(SentryLevel.ERROR, var17, "Unable to attach client report to envelope.");
         return var1;
      }
   }

   public void recordLostEnvelope(DiscardReason var1, SentryEnvelope var2) {
      if (var2 != null) {
         Throwable var10000;
         label82: {
            boolean var10001;
            Iterator var10;
            try {
               var10 = var2.getItems().iterator();
            } catch (Throwable var8) {
               var10000 = var8;
               var10001 = false;
               break label82;
            }

            while(true) {
               try {
                  if (!var10.hasNext()) {
                     return;
                  }

                  this.recordLostEnvelopeItem(var1, (SentryEnvelopeItem)var10.next());
               } catch (Throwable var7) {
                  var10000 = var7;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var9 = var10000;
         this.options.getLogger().log(SentryLevel.ERROR, var9, "Unable to record lost envelope.");
      }
   }

   public void recordLostEnvelopeItem(DiscardReason param1, SentryEnvelopeItem param2) {
      // $FF: Couldn't be decompiled
   }

   public void recordLostEvent(DiscardReason var1, DataCategory var2) {
      try {
         this.recordLostEventInternal(var1.getReason(), var2.getCategory(), 1L);
      } catch (Throwable var4) {
         this.options.getLogger().log(SentryLevel.ERROR, var4, "Unable to record lost event.");
         return;
      }

   }

   ClientReport resetCountsAndGenerateClientReport() {
      Date var1 = DateUtils.getCurrentDateTime();
      List var2 = this.storage.resetCountsAndGet();
      return var2.isEmpty() ? null : new ClientReport(var1, var2);
   }
}
