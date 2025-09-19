package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.util.Objects;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public final class Span implements ISpan {
   private final SpanContext context;
   private final Map<String, Object> data;
   private Long endNanos;
   private final AtomicBoolean finished;
   private final IHub hub;
   private SpanFinishedCallback spanFinishedCallback;
   private final Long startNanos;
   private final Date startTimestamp;
   private Throwable throwable;
   private Double timestamp;
   private final SentryTracer transaction;

   public Span(TransactionContext var1, SentryTracer var2, IHub var3, Date var4) {
      this.finished = new AtomicBoolean(false);
      this.data = new ConcurrentHashMap();
      this.context = (SpanContext)Objects.requireNonNull(var1, "context is required");
      this.transaction = (SentryTracer)Objects.requireNonNull(var2, "sentryTracer is required");
      this.hub = (IHub)Objects.requireNonNull(var3, "hub is required");
      this.spanFinishedCallback = null;
      if (var4 != null) {
         this.startTimestamp = var4;
         this.startNanos = null;
      } else {
         this.startTimestamp = DateUtils.getCurrentDateTime();
         this.startNanos = System.nanoTime();
      }

   }

   Span(SentryId var1, SpanId var2, SentryTracer var3, String var4, IHub var5) {
      this(var1, var2, var3, var4, var5, (Date)null, (SpanFinishedCallback)null);
   }

   Span(SentryId var1, SpanId var2, SentryTracer var3, String var4, IHub var5, Date var6, SpanFinishedCallback var7) {
      this.finished = new AtomicBoolean(false);
      this.data = new ConcurrentHashMap();
      this.context = new SpanContext(var1, new SpanId(), var4, var2, var3.getSamplingDecision());
      this.transaction = (SentryTracer)Objects.requireNonNull(var3, "transaction is required");
      this.hub = (IHub)Objects.requireNonNull(var5, "hub is required");
      this.spanFinishedCallback = var7;
      if (var6 != null) {
         this.startTimestamp = var6;
         this.startNanos = null;
      } else {
         this.startTimestamp = DateUtils.getCurrentDateTime();
         this.startNanos = System.nanoTime();
      }

   }

   private Double getDurationInMillis(Long var1) {
      return this.startNanos != null && var1 != null ? DateUtils.nanosToMillis((double)(var1 - this.startNanos)) : null;
   }

   public void finish() {
      this.finish(this.context.getStatus());
   }

   public void finish(SpanStatus var1) {
      this.finish(var1, DateUtils.dateToSeconds(DateUtils.getCurrentDateTime()), (Long)null);
   }

   void finish(SpanStatus var1, Double var2, Long var3) {
      if (this.finished.compareAndSet(false, true)) {
         this.context.setStatus(var1);
         this.timestamp = var2;
         Throwable var6 = this.throwable;
         if (var6 != null) {
            this.hub.setSpanContext(var6, this, this.transaction.getName());
         }

         SpanFinishedCallback var7 = this.spanFinishedCallback;
         if (var7 != null) {
            var7.execute(this);
         }

         long var4;
         if (var3 == null) {
            var4 = System.nanoTime();
         } else {
            var4 = var3;
         }

         this.endNanos = var4;
      }
   }

   public Object getData(String var1) {
      return this.data.get(var1);
   }

   public Map<String, Object> getData() {
      return this.data;
   }

   public String getDescription() {
      return this.context.getDescription();
   }

   Long getEndNanos() {
      return this.endNanos;
   }

   public Double getHighPrecisionTimestamp() {
      return this.getHighPrecisionTimestamp(this.endNanos);
   }

   Double getHighPrecisionTimestamp(Long var1) {
      Double var2 = this.getDurationInMillis(var1);
      if (var2 != null) {
         return DateUtils.millisToSeconds((double)this.startTimestamp.getTime() + var2);
      } else {
         var2 = this.timestamp;
         return var2 != null ? var2 : null;
      }
   }

   public String getOperation() {
      return this.context.getOperation();
   }

   public SpanId getParentSpanId() {
      return this.context.getParentSpanId();
   }

   public TracesSamplingDecision getSamplingDecision() {
      return this.context.getSamplingDecision();
   }

   public SpanContext getSpanContext() {
      return this.context;
   }

   public SpanId getSpanId() {
      return this.context.getSpanId();
   }

   public Date getStartTimestamp() {
      return this.startTimestamp;
   }

   public SpanStatus getStatus() {
      return this.context.getStatus();
   }

   public String getTag(String var1) {
      return (String)this.context.getTags().get(var1);
   }

   public Map<String, String> getTags() {
      return this.context.getTags();
   }

   public Throwable getThrowable() {
      return this.throwable;
   }

   public Double getTimestamp() {
      return this.timestamp;
   }

   public SentryId getTraceId() {
      return this.context.getTraceId();
   }

   public boolean isFinished() {
      return this.finished.get();
   }

   public Boolean isProfileSampled() {
      return this.context.getProfileSampled();
   }

   public Boolean isSampled() {
      return this.context.getSampled();
   }

   public void setData(String var1, Object var2) {
      if (!this.finished.get()) {
         this.data.put(var1, var2);
      }
   }

   public void setDescription(String var1) {
      if (!this.finished.get()) {
         this.context.setDescription(var1);
      }
   }

   public void setMeasurement(String var1, Number var2) {
      this.transaction.setMeasurement(var1, var2);
   }

   public void setMeasurement(String var1, Number var2, MeasurementUnit var3) {
      this.transaction.setMeasurement(var1, var2, var3);
   }

   public void setOperation(String var1) {
      if (!this.finished.get()) {
         this.context.setOperation(var1);
      }
   }

   void setSpanFinishedCallback(SpanFinishedCallback var1) {
      this.spanFinishedCallback = var1;
   }

   public void setStatus(SpanStatus var1) {
      if (!this.finished.get()) {
         this.context.setStatus(var1);
      }
   }

   public void setTag(String var1, String var2) {
      if (!this.finished.get()) {
         this.context.setTag(var1, var2);
      }
   }

   public void setThrowable(Throwable var1) {
      if (!this.finished.get()) {
         this.throwable = var1;
      }
   }

   public ISpan startChild(String var1) {
      String var2 = (String)null;
      return this.startChild(var1, (String)null);
   }

   public ISpan startChild(String var1, String var2) {
      return (ISpan)(this.finished.get() ? NoOpSpan.getInstance() : this.transaction.startChild(this.context.getSpanId(), var1, var2));
   }

   public ISpan startChild(String var1, String var2, Date var3) {
      return (ISpan)(this.finished.get() ? NoOpSpan.getInstance() : this.transaction.startChild(this.context.getSpanId(), var1, var2, var3));
   }

   public BaggageHeader toBaggageHeader(List<String> var1) {
      return this.transaction.toBaggageHeader(var1);
   }

   public SentryTraceHeader toSentryTrace() {
      return new SentryTraceHeader(this.context.getTraceId(), this.context.getSpanId(), this.context.getSampled());
   }

   public TraceContext traceContext() {
      return this.transaction.traceContext();
   }
}
