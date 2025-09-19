package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.TransactionNameSource;
import java.util.List;

public interface ITransaction extends ISpan {
   SentryId getEventId();

   Span getLatestActiveSpan();

   String getName();

   TracesSamplingDecision getSamplingDecision();

   List<Span> getSpans();

   TransactionNameSource getTransactionNameSource();

   Boolean isProfileSampled();

   Boolean isSampled();

   void scheduleFinish();

   void setName(String var1);

   void setName(String var1, TransactionNameSource var2);
}
