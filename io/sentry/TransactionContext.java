package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.TransactionNameSource;
import io.sentry.util.Objects;

public final class TransactionContext extends SpanContext {
   private Baggage baggage;
   private final String name;
   private TracesSamplingDecision parentSamplingDecision;
   private final TransactionNameSource transactionNameSource;

   public TransactionContext(String var1, TransactionNameSource var2, String var3) {
      this(var1, var2, var3, (TracesSamplingDecision)null);
   }

   public TransactionContext(String var1, TransactionNameSource var2, String var3, TracesSamplingDecision var4) {
      super(var3);
      this.name = (String)Objects.requireNonNull(var1, "name is required");
      this.transactionNameSource = var2;
      this.setSamplingDecision(var4);
   }

   public TransactionContext(String var1, String var2) {
      this(var1, (String)var2, (TracesSamplingDecision)null);
   }

   public TransactionContext(String var1, String var2, TracesSamplingDecision var3) {
      this(var1, TransactionNameSource.CUSTOM, var2, var3);
   }

   private TransactionContext(String var1, String var2, SentryId var3, SpanId var4, TransactionNameSource var5, SpanId var6, TracesSamplingDecision var7, Baggage var8) {
      super(var3, var4, var2, var6, (TracesSamplingDecision)null);
      this.name = (String)Objects.requireNonNull(var1, "name is required");
      this.parentSamplingDecision = var7;
      this.transactionNameSource = var5;
      this.baggage = var8;
   }

   public static TransactionContext fromSentryTrace(String var0, TransactionNameSource var1, String var2, SentryTraceHeader var3) {
      Boolean var7 = var3.isSampled();
      SentryId var4 = var3.getTraceId();
      SpanId var5 = new SpanId();
      SpanId var6 = var3.getSpanId();
      TracesSamplingDecision var8;
      if (var7 == null) {
         var8 = null;
      } else {
         var8 = new TracesSamplingDecision(var7);
      }

      return new TransactionContext(var0, var2, var4, var5, var1, var6, var8, (Baggage)null);
   }

   public static TransactionContext fromSentryTrace(String var0, TransactionNameSource var1, String var2, SentryTraceHeader var3, Baggage var4) {
      Boolean var7 = var3.isSampled();
      TracesSamplingDecision var6;
      if (var7 == null) {
         var6 = null;
      } else {
         var6 = new TracesSamplingDecision(var7);
      }

      if (var4 != null) {
         var4.freeze();
         Double var8 = var4.getSampleRateDouble();
         boolean var5;
         if (var7 != null) {
            var5 = var7;
         } else {
            var5 = true;
         }

         var7 = var5;
         if (var8 != null) {
            var6 = new TracesSamplingDecision(var7, var8);
         } else {
            var6 = new TracesSamplingDecision(var7);
         }
      }

      return new TransactionContext(var0, var2, var3.getTraceId(), new SpanId(), var1, var3.getSpanId(), var6, var4);
   }

   public static TransactionContext fromSentryTrace(String var0, String var1, SentryTraceHeader var2) {
      return fromSentryTrace(var0, TransactionNameSource.CUSTOM, var1, var2, (Baggage)null);
   }

   public Baggage getBaggage() {
      return this.baggage;
   }

   public String getName() {
      return this.name;
   }

   public Boolean getParentSampled() {
      TracesSamplingDecision var1 = this.parentSamplingDecision;
      return var1 == null ? null : var1.getSampled();
   }

   public TracesSamplingDecision getParentSamplingDecision() {
      return this.parentSamplingDecision;
   }

   public TransactionNameSource getTransactionNameSource() {
      return this.transactionNameSource;
   }

   public void setParentSampled(Boolean var1) {
      if (var1 == null) {
         this.parentSamplingDecision = null;
      } else {
         this.parentSamplingDecision = new TracesSamplingDecision(var1);
      }

   }

   public void setParentSampled(Boolean var1, Boolean var2) {
      if (var1 == null) {
         this.parentSamplingDecision = null;
      } else if (var2 == null) {
         this.parentSamplingDecision = new TracesSamplingDecision(var1);
      } else {
         this.parentSamplingDecision = new TracesSamplingDecision(var1, (Double)null, var2, (Double)null);
      }

   }
}
