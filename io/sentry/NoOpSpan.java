package io.sentry;

import io.sentry.protocol.SentryId;
import java.util.Date;
import java.util.List;

public final class NoOpSpan implements ISpan {
   private static final NoOpSpan instance = new NoOpSpan();

   private NoOpSpan() {
   }

   public static NoOpSpan getInstance() {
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

   public String getOperation() {
      return "";
   }

   public SpanContext getSpanContext() {
      return new SpanContext(SentryId.EMPTY_ID, SpanId.EMPTY_ID, "op", (SpanId)null, (TracesSamplingDecision)null);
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

   public boolean isFinished() {
      return false;
   }

   public void setData(String var1, Object var2) {
   }

   public void setDescription(String var1) {
   }

   public void setMeasurement(String var1, Number var2) {
   }

   public void setMeasurement(String var1, Number var2, MeasurementUnit var3) {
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
      return getInstance();
   }

   public ISpan startChild(String var1, String var2) {
      return getInstance();
   }

   public ISpan startChild(String var1, String var2, Date var3) {
      return getInstance();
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
