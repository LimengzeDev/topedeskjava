package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.util.CollectionUtils;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SpanContext implements JsonUnknown, JsonSerializable {
   public static final String TYPE = "trace";
   protected String description;
   protected String op;
   private final SpanId parentSpanId;
   private transient TracesSamplingDecision samplingDecision;
   private final SpanId spanId;
   protected SpanStatus status;
   protected Map<String, String> tags;
   private final SentryId traceId;
   private Map<String, Object> unknown;

   public SpanContext(SpanContext var1) {
      this.tags = new ConcurrentHashMap();
      this.traceId = var1.traceId;
      this.spanId = var1.spanId;
      this.parentSpanId = var1.parentSpanId;
      this.samplingDecision = var1.samplingDecision;
      this.op = var1.op;
      this.description = var1.description;
      this.status = var1.status;
      Map var2 = CollectionUtils.newConcurrentHashMap(var1.tags);
      if (var2 != null) {
         this.tags = var2;
      }

   }

   public SpanContext(SentryId var1, SpanId var2, SpanId var3, String var4, String var5, TracesSamplingDecision var6, SpanStatus var7) {
      this.tags = new ConcurrentHashMap();
      this.traceId = (SentryId)Objects.requireNonNull(var1, "traceId is required");
      this.spanId = (SpanId)Objects.requireNonNull(var2, "spanId is required");
      this.op = (String)Objects.requireNonNull(var4, "operation is required");
      this.parentSpanId = var3;
      this.samplingDecision = var6;
      this.description = var5;
      this.status = var7;
   }

   public SpanContext(SentryId var1, SpanId var2, String var3, SpanId var4, TracesSamplingDecision var5) {
      this(var1, var2, var4, var3, (String)null, var5, (SpanStatus)null);
   }

   public SpanContext(String var1) {
      this(new SentryId(), new SpanId(), var1, (SpanId)null, (TracesSamplingDecision)null);
   }

   public SpanContext(String var1, TracesSamplingDecision var2) {
      this(new SentryId(), new SpanId(), var1, (SpanId)null, var2);
   }

   public String getDescription() {
      return this.description;
   }

   public String getOperation() {
      return this.op;
   }

   public SpanId getParentSpanId() {
      return this.parentSpanId;
   }

   public Boolean getProfileSampled() {
      TracesSamplingDecision var1 = this.samplingDecision;
      return var1 == null ? null : var1.getProfileSampled();
   }

   public Boolean getSampled() {
      TracesSamplingDecision var1 = this.samplingDecision;
      return var1 == null ? null : var1.getSampled();
   }

   public TracesSamplingDecision getSamplingDecision() {
      return this.samplingDecision;
   }

   public SpanId getSpanId() {
      return this.spanId;
   }

   public SpanStatus getStatus() {
      return this.status;
   }

   public Map<String, String> getTags() {
      return this.tags;
   }

   public SentryId getTraceId() {
      return this.traceId;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      var1.name("trace_id");
      this.traceId.serialize(var1, var2);
      var1.name("span_id");
      this.spanId.serialize(var1, var2);
      if (this.parentSpanId != null) {
         var1.name("parent_span_id");
         this.parentSpanId.serialize(var1, var2);
      }

      var1.name("op").value(this.op);
      if (this.description != null) {
         var1.name("description").value(this.description);
      }

      if (this.status != null) {
         var1.name("status").value(var2, this.status);
      }

      if (!this.tags.isEmpty()) {
         var1.name("tags").value(var2, this.tags);
      }

      Map var3 = this.unknown;
      if (var3 != null) {
         Iterator var5 = var3.keySet().iterator();

         while(var5.hasNext()) {
            String var4 = (String)var5.next();
            Object var6 = this.unknown.get(var4);
            var1.name(var4).value(var2, var6);
         }
      }

      var1.endObject();
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public void setOperation(String var1) {
      this.op = (String)Objects.requireNonNull(var1, "operation is required");
   }

   public void setSampled(Boolean var1) {
      if (var1 == null) {
         this.setSamplingDecision((TracesSamplingDecision)null);
      } else {
         this.setSamplingDecision(new TracesSamplingDecision(var1));
      }

   }

   public void setSampled(Boolean var1, Boolean var2) {
      if (var1 == null) {
         this.setSamplingDecision((TracesSamplingDecision)null);
      } else if (var2 == null) {
         this.setSamplingDecision(new TracesSamplingDecision(var1));
      } else {
         this.setSamplingDecision(new TracesSamplingDecision(var1, (Double)null, var2, (Double)null));
      }

   }

   public void setSamplingDecision(TracesSamplingDecision var1) {
      this.samplingDecision = var1;
   }

   public void setStatus(SpanStatus var1) {
      this.status = var1;
   }

   public void setTag(String var1, String var2) {
      Objects.requireNonNull(var1, "name is required");
      Objects.requireNonNull(var2, "value is required");
      this.tags.put(var1, var2);
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public static final class Deserializer implements JsonDeserializer<SpanContext> {
      public SpanContext deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         ConcurrentHashMap var11 = null;
         SentryId var10 = null;
         SpanId var9 = null;
         Object var4 = var9;
         SpanId var5 = var9;
         Object var6 = var9;
         Object var7 = var9;
         Object var8 = var9;

         while(var1.peek() == JsonToken.NAME) {
            String var13 = var1.nextName();
            var13.hashCode();
            switch (var13) {
               case "span_id":
                  var9 = (new SpanId.Deserializer()).deserialize(var1, var2);
                  break;
               case "parent_span_id":
                  var5 = (SpanId)var1.nextOrNull(var2, new SpanId.Deserializer());
                  break;
               case "description":
                  var6 = var1.nextString();
                  break;
               case "status":
                  var7 = (SpanStatus)var1.nextOrNull(var2, new SpanStatus.Deserializer());
                  break;
               case "op":
                  var4 = var1.nextString();
                  break;
               case "tags":
                  var8 = CollectionUtils.newConcurrentHashMap((Map)var1.nextObjectOrNull());
                  break;
               case "trace_id":
                  var10 = (new SentryId.Deserializer()).deserialize(var1, var2);
                  break;
               default:
                  ConcurrentHashMap var12 = var11;
                  if (var11 == null) {
                     var12 = new ConcurrentHashMap();
                  }

                  var1.nextUnknown(var2, var12, var13);
                  var11 = var12;
            }
         }

         IllegalStateException var14;
         if (var10 != null) {
            if (var9 != null) {
               if (var4 != null) {
                  SpanContext var15 = new SpanContext(var10, var9, (String)var4, var5, (TracesSamplingDecision)null);
                  var15.setDescription((String)var6);
                  var15.setStatus((SpanStatus)var7);
                  if (var8 != null) {
                     var15.tags = (Map)var8;
                  }

                  var15.setUnknown(var11);
                  var1.endObject();
                  return var15;
               } else {
                  var14 = new IllegalStateException("Missing required field \"op\"");
                  var2.log(SentryLevel.ERROR, "Missing required field \"op\"", (Throwable)var14);
                  throw var14;
               }
            } else {
               var14 = new IllegalStateException("Missing required field \"span_id\"");
               var2.log(SentryLevel.ERROR, "Missing required field \"span_id\"", (Throwable)var14);
               throw var14;
            }
         } else {
            var14 = new IllegalStateException("Missing required field \"trace_id\"");
            var2.log(SentryLevel.ERROR, "Missing required field \"trace_id\"", (Throwable)var14);
            throw var14;
         }
      }
   }

   public static final class JsonKeys {
      public static final String DESCRIPTION = "description";
      public static final String OP = "op";
      public static final String PARENT_SPAN_ID = "parent_span_id";
      public static final String SPAN_ID = "span_id";
      public static final String STATUS = "status";
      public static final String TAGS = "tags";
      public static final String TRACE_ID = "trace_id";
   }
}
