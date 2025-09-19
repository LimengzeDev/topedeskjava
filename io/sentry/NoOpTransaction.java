package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.TransactionNameSource;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public final class NoOpTransaction implements ITransaction {
   private static final NoOpTransaction instance = new NoOpTransaction();

   private NoOpTransaction() {
   }

   public static NoOpTransaction getInstance() {
      return instance;
   }

   public void finish() {
   }

   public void finish(SpanStatus var1) {
   }

   public Object getData(String var1) {
      return null;
   }

   public String getDescription() {
      return null;
   }

   public SentryId getEventId() {
      return SentryId.EMPTY_ID;
   }

   public Span getLatestActiveSpan() {
      return null;
   }

   public String getName() {
      return "";
   }

   public String getOperation() {
      return "";
   }

   public TracesSamplingDecision getSamplingDecision() {
      return null;
   }

   public SpanContext getSpanContext() {
      return new SpanContext(SentryId.EMPTY_ID, SpanId.EMPTY_ID, "op", (SpanId)null, (TracesSamplingDecision)null);
   }

   public List<Span> getSpans() {
      return Collections.emptyList();
   }

   public SpanStatus getStatus() {
      return null;
   }

   public String getTag(String var1) {
      return null;
   }

   public Throwable getThrowable() {
      return null;
   }

   public TransactionNameSource getTransactionNameSource() {
      return TransactionNameSource.CUSTOM;
   }

   public boolean isFinished() {
      return true;
   }

   public Boolean isProfileSampled() {
      return null;
   }

   public Boolean isSampled() {
      return null;
   }

   public void scheduleFinish() {
   }

   public void setData(String var1, Object var2) {
   }

   public void setDescription(String var1) {
   }

   public void setMeasurement(String var1, Number var2) {
   }

   public void setMeasurement(String var1, Number var2, MeasurementUnit var3) {
   }

   public void setName(String var1) {
   }

   public void setName(String var1, TransactionNameSource var2) {
   }

   public void setOperation(String var1) {
   }

   public void setStatus(SpanStatus var1) {
   }

   public void setTag(String var1, String var2) {
   }

   public void setThrowable(Throwable var1) {
   }

   public ISpan startChild(String var1) {
      return NoOpSpan.getInstance();
   }

   public ISpan startChild(String var1, String var2) {
      return NoOpSpan.getInstance();
   }

   public ISpan startChild(String var1, String var2, Date var3) {
      return NoOpSpan.getInstance();
   }

   public BaggageHeader toBaggageHeader(List<String> var1) {
      return new BaggageHeader("");
   }

   public SentryTraceHeader toSentryTrace() {
      return new SentryTraceHeader(SentryId.EMPTY_ID, SpanId.EMPTY_ID, false);
   }

   public TraceContext traceContext() {
      return new TraceContext(SentryId.EMPTY_ID, "");
   }
}
