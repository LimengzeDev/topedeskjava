package io.sentry.clientreport;

import io.sentry.DataCategory;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEnvelopeItem;

public final class NoOpClientReportRecorder implements IClientReportRecorder {
   public SentryEnvelope attachReportToEnvelope(SentryEnvelope var1) {
      return var1;
   }

   public void recordLostEnvelope(DiscardReason var1, SentryEnvelope var2) {
   }

   public void recordLostEnvelopeItem(DiscardReason var1, SentryEnvelopeItem var2) {
   }

   public void recordLostEvent(DiscardReason var1, DataCategory var2) {
   }
}
