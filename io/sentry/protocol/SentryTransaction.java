package io.sentry.protocol;

import io.sentry.DateUtils;
import io.sentry.ILogger;
import io.sentry.JsonDeserializer;
import io.sentry.JsonObjectReader;
import io.sentry.JsonObjectWriter;
import io.sentry.JsonSerializable;
import io.sentry.JsonUnknown;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryTracer;
import io.sentry.Span;
import io.sentry.SpanContext;
import io.sentry.SpanStatus;
import io.sentry.TracesSamplingDecision;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class SentryTransaction extends SentryBaseEvent implements JsonUnknown, JsonSerializable {
   private final Map<String, MeasurementValue> measurements;
   private final List<SentrySpan> spans;
   private Double startTimestamp;
   private Double timestamp;
   private String transaction;
   private TransactionInfo transactionInfo;
   private final String type;
   private Map<String, Object> unknown;

   public SentryTransaction(SentryTracer var1) {
      super(var1.getEventId());
      this.spans = new ArrayList();
      this.type = "transaction";
      this.measurements = new HashMap();
      Objects.requireNonNull(var1, "sentryTracer is required");
      this.startTimestamp = DateUtils.dateToSeconds(var1.getStartTimestamp());
      this.timestamp = var1.getHighPrecisionTimestamp();
      this.transaction = var1.getName();
      Iterator var3 = var1.getChildren().iterator();

      while(var3.hasNext()) {
         Span var2 = (Span)var3.next();
         if (Boolean.TRUE.equals(var2.isSampled())) {
            this.spans.add(new SentrySpan(var2));
         }
      }

      Contexts var4 = this.getContexts();
      SpanContext var7 = var1.getSpanContext();
      var4.setTrace(new SpanContext(var7.getTraceId(), var7.getSpanId(), var7.getParentSpanId(), var7.getOperation(), var7.getDescription(), var7.getSamplingDecision(), var7.getStatus()));
      var3 = var7.getTags().entrySet().iterator();

      Map.Entry var5;
      while(var3.hasNext()) {
         var5 = (Map.Entry)var3.next();
         this.setTag((String)var5.getKey(), (String)var5.getValue());
      }

      Map var6 = var1.getData();
      if (var6 != null) {
         var3 = var6.entrySet().iterator();

         while(var3.hasNext()) {
            var5 = (Map.Entry)var3.next();
            this.setExtra((String)var5.getKey(), var5.getValue());
         }
      }

      this.transactionInfo = new TransactionInfo(var1.getTransactionNameSource().apiName());
   }

   public SentryTransaction(String var1, Double var2, Double var3, List<SentrySpan> var4, Map<String, MeasurementValue> var5, TransactionInfo var6) {
      ArrayList var8 = new ArrayList();
      this.spans = var8;
      this.type = "transaction";
      HashMap var7 = new HashMap();
      this.measurements = var7;
      this.transaction = var1;
      this.startTimestamp = var2;
      this.timestamp = var3;
      var8.addAll(var4);
      var7.putAll(var5);
      this.transactionInfo = var6;
   }

   private BigDecimal doubleToBigDecimal(Double var1) {
      return BigDecimal.valueOf(var1).setScale(6, RoundingMode.DOWN);
   }

   public Map<String, MeasurementValue> getMeasurements() {
      return this.measurements;
   }

   public TracesSamplingDecision getSamplingDecision() {
      SpanContext var1 = this.getContexts().getTrace();
      return var1 == null ? null : var1.getSamplingDecision();
   }

   public List<SentrySpan> getSpans() {
      return this.spans;
   }

   public Double getStartTimestamp() {
      return this.startTimestamp;
   }

   public SpanStatus getStatus() {
      SpanContext var1 = this.getContexts().getTrace();
      SpanStatus var2;
      if (var1 != null) {
         var2 = var1.getStatus();
      } else {
         var2 = null;
      }

      return var2;
   }

   public Double getTimestamp() {
      return this.timestamp;
   }

   public String getTransaction() {
      return this.transaction;
   }

   public String getType() {
      return "transaction";
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public boolean isFinished() {
      boolean var1;
      if (this.timestamp != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isSampled() {
      TracesSamplingDecision var1 = this.getSamplingDecision();
      return var1 == null ? false : var1.getSampled();
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.transaction != null) {
         var1.name("transaction").value(this.transaction);
      }

      var1.name("start_timestamp").value(var2, this.doubleToBigDecimal(this.startTimestamp));
      if (this.timestamp != null) {
         var1.name("timestamp").value(var2, this.doubleToBigDecimal(this.timestamp));
      }

      if (!this.spans.isEmpty()) {
         var1.name("spans").value(var2, this.spans);
      }

      var1.name("type").value("transaction");
      if (!this.measurements.isEmpty()) {
         var1.name("measurements").value(var2, this.measurements);
      }

      var1.name("transaction_info").value(var2, this.transactionInfo);
      (new SentryBaseEvent.Serializer()).serialize(this, var1, var2);
      Map var3 = this.unknown;
      if (var3 != null) {
         Iterator var4 = var3.keySet().iterator();

         while(var4.hasNext()) {
            String var6 = (String)var4.next();
            Object var5 = this.unknown.get(var6);
            var1.name(var6);
            var1.value(var2, var5);
         }
      }

      var1.endObject();
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public static final class Deserializer implements JsonDeserializer<SentryTransaction> {
      public SentryTransaction deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         SentryTransaction var7 = new SentryTransaction("", 0.0, (Double)null, new ArrayList(), new HashMap(), new TransactionInfo(TransactionNameSource.CUSTOM.apiName()));
         SentryBaseEvent.Deserializer var6 = new SentryBaseEvent.Deserializer();
         ConcurrentHashMap var4 = null;

         while(true) {
            while(var1.peek() == JsonToken.NAME) {
               String var8 = var1.nextName();
               var8.hashCode();
               Double var13;
               Date var14;
               boolean var10001;
               switch (var8) {
                  case "start_timestamp":
                     label110: {
                        try {
                           var13 = var1.nextDoubleOrNull();
                        } catch (NumberFormatException var12) {
                           var10001 = false;
                           break label110;
                        }

                        if (var13 == null) {
                           break;
                        }

                        try {
                           var7.startTimestamp = var13;
                           break;
                        } catch (NumberFormatException var11) {
                           var10001 = false;
                        }
                     }

                     var14 = var1.nextDateOrNull(var2);
                     if (var14 != null) {
                        var7.startTimestamp = DateUtils.dateToSeconds(var14);
                     }
                     break;
                  case "measurements":
                     Map var15 = var1.nextMapOrNull(var2, new MeasurementValue.Deserializer());
                     if (var15 != null) {
                        var7.measurements.putAll(var15);
                     }
                     break;
                  case "type":
                     var1.nextString();
                     break;
                  case "timestamp":
                     label111: {
                        try {
                           var13 = var1.nextDoubleOrNull();
                        } catch (NumberFormatException var10) {
                           var10001 = false;
                           break label111;
                        }

                        if (var13 == null) {
                           break;
                        }

                        try {
                           var7.timestamp = var13;
                           break;
                        } catch (NumberFormatException var9) {
                           var10001 = false;
                        }
                     }

                     var14 = var1.nextDateOrNull(var2);
                     if (var14 != null) {
                        var7.timestamp = DateUtils.dateToSeconds(var14);
                     }
                     break;
                  case "spans":
                     List var5 = var1.nextList(var2, new SentrySpan.Deserializer());
                     if (var5 != null) {
                        var7.spans.addAll(var5);
                     }
                     break;
                  case "transaction_info":
                     var7.transactionInfo = (new TransactionInfo.Deserializer()).deserialize(var1, var2);
                     break;
                  case "transaction":
                     var7.transaction = var1.nextStringOrNull();
                     break;
                  default:
                     if (!var6.deserializeValue(var7, var8, var1, var2)) {
                        ConcurrentHashMap var16 = var4;
                        if (var4 == null) {
                           var16 = new ConcurrentHashMap();
                        }

                        var1.nextUnknown(var2, var16, var8);
                        var4 = var16;
                     }
               }
            }

            var7.setUnknown(var4);
            var1.endObject();
            return var7;
         }
      }
   }

   public static final class JsonKeys {
      public static final String MEASUREMENTS = "measurements";
      public static final String SPANS = "spans";
      public static final String START_TIMESTAMP = "start_timestamp";
      public static final String TIMESTAMP = "timestamp";
      public static final String TRANSACTION = "transaction";
      public static final String TRANSACTION_INFO = "transaction_info";
      public static final String TYPE = "type";
   }
}
