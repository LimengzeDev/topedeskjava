package io.sentry.protocol;

import io.sentry.DateUtils;
import io.sentry.ILogger;
import io.sentry.JsonDeserializer;
import io.sentry.JsonObjectReader;
import io.sentry.JsonObjectWriter;
import io.sentry.JsonSerializable;
import io.sentry.JsonUnknown;
import io.sentry.SentryLevel;
import io.sentry.Span;
import io.sentry.SpanId;
import io.sentry.SpanStatus;
import io.sentry.util.CollectionUtils;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class SentrySpan implements JsonUnknown, JsonSerializable {
   private final Map<String, Object> data;
   private final String description;
   private final String op;
   private final SpanId parentSpanId;
   private final SpanId spanId;
   private final Double startTimestamp;
   private final SpanStatus status;
   private final Map<String, String> tags;
   private final Double timestamp;
   private final SentryId traceId;
   private Map<String, Object> unknown;

   public SentrySpan(Span var1) {
      this(var1, var1.getData());
   }

   public SentrySpan(Span var1, Map<String, Object> var2) {
      Objects.requireNonNull(var1, "span is required");
      this.description = var1.getDescription();
      this.op = var1.getOperation();
      this.spanId = var1.getSpanId();
      this.parentSpanId = var1.getParentSpanId();
      this.traceId = var1.getTraceId();
      this.status = var1.getStatus();
      Object var3 = CollectionUtils.newConcurrentHashMap(var1.getTags());
      if (var3 == null) {
         var3 = new ConcurrentHashMap();
      }

      this.tags = (Map)var3;
      this.timestamp = var1.getHighPrecisionTimestamp();
      this.startTimestamp = DateUtils.dateToSeconds(var1.getStartTimestamp());
      this.data = var2;
   }

   public SentrySpan(Double var1, Double var2, SentryId var3, SpanId var4, SpanId var5, String var6, String var7, SpanStatus var8, Map<String, String> var9, Map<String, Object> var10) {
      this.startTimestamp = var1;
      this.timestamp = var2;
      this.traceId = var3;
      this.spanId = var4;
      this.parentSpanId = var5;
      this.op = var6;
      this.description = var7;
      this.status = var8;
      this.tags = var9;
      this.data = var10;
   }

   private BigDecimal doubleToBigDecimal(Double var1) {
      return BigDecimal.valueOf(var1).setScale(6, RoundingMode.DOWN);
   }

   public Map<String, Object> getData() {
      return this.data;
   }

   public String getDescription() {
      return this.description;
   }

   public String getOp() {
      return this.op;
   }

   public SpanId getParentSpanId() {
      return this.parentSpanId;
   }

   public SpanId getSpanId() {
      return this.spanId;
   }

   public Double getStartTimestamp() {
      return this.startTimestamp;
   }

   public SpanStatus getStatus() {
      return this.status;
   }

   public Map<String, String> getTags() {
      return this.tags;
   }

   public Double getTimestamp() {
      return this.timestamp;
   }

   public SentryId getTraceId() {
      return this.traceId;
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

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      var1.name("start_timestamp").value(var2, this.doubleToBigDecimal(this.startTimestamp));
      if (this.timestamp != null) {
         var1.name("timestamp").value(var2, this.doubleToBigDecimal(this.timestamp));
      }

      var1.name("trace_id").value(var2, this.traceId);
      var1.name("span_id").value(var2, this.spanId);
      if (this.parentSpanId != null) {
         var1.name("parent_span_id").value(var2, this.parentSpanId);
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

      if (this.data != null) {
         var1.name("data").value(var2, this.data);
      }

      Map var3 = this.unknown;
      if (var3 != null) {
         Iterator var6 = var3.keySet().iterator();

         while(var6.hasNext()) {
            String var5 = (String)var6.next();
            Object var4 = this.unknown.get(var5);
            var1.name(var5);
            var1.value(var2, var4);
         }
      }

      var1.endObject();
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public static final class Deserializer implements JsonDeserializer<SentrySpan> {
      private Exception missingRequiredFieldException(String var1, ILogger var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Missing required field \"");
         var3.append(var1);
         var3.append("\"");
         String var5 = var3.toString();
         IllegalStateException var4 = new IllegalStateException(var5);
         var2.log(SentryLevel.ERROR, var5, (Throwable)var4);
         return var4;
      }

      public SentrySpan deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         Map var5 = null;
         Double var11 = null;
         Double var10 = null;
         SentryId var9 = null;
         SpanId var8 = null;
         SpanId var7 = null;
         String var6 = null;
         String var14 = null;
         SpanStatus var13 = null;
         Map var12 = null;

         ConcurrentHashMap var4;
         String var33;
         for(var4 = null; var1.peek() == JsonToken.NAME; var6 = var33) {
            var16.hashCode();
            byte var3 = -1;
            switch (var16) {
               case "span_id":
                  var3 = 0;
                  break;
               case "parent_span_id":
                  var3 = 1;
                  break;
               case "description":
                  var3 = 2;
                  break;
               case "start_timestamp":
                  var3 = 3;
                  break;
               case "status":
                  var3 = 4;
                  break;
               case "op":
                  var3 = 5;
                  break;
               case "data":
                  var3 = 6;
                  break;
               case "tags":
                  var3 = 7;
                  break;
               case "timestamp":
                  var3 = 8;
                  break;
               case "trace_id":
                  var3 = 9;
            }

            Map var28;
            SpanId var30;
            SpanId var32;
            label140: {
               SpanStatus var23;
               String var24;
               SpanId var27;
               label126: {
                  SpanId var15;
                  String var17;
                  Map var18;
                  label125: {
                     switch (var3) {
                        case 0:
                           var8 = (new SpanId.Deserializer()).deserialize(var1, var2);
                           break;
                        case 1:
                           var7 = (SpanId)var1.nextOrNull(var2, new SpanId.Deserializer());
                           break;
                        case 2:
                           var14 = var1.nextStringOrNull();
                           var28 = var5;
                           var30 = var8;
                           var32 = var7;
                           var33 = var6;
                           break label140;
                        case 3:
                           try {
                              var11 = var1.nextDoubleOrNull();
                           } catch (NumberFormatException var19) {
                              Date var26 = var1.nextDateOrNull(var2);
                              if (var26 != null) {
                                 var11 = DateUtils.dateToSeconds(var26);
                              } else {
                                 var11 = null;
                              }
                           }
                           break;
                        case 4:
                           SpanStatus var31 = (SpanStatus)var1.nextOrNull(var2, new SpanStatus.Deserializer());
                           var28 = var12;
                           var12 = var5;
                           var27 = var8;
                           var8 = var7;
                           var24 = var6;
                           var23 = var31;
                           var5 = var28;
                           break label126;
                        case 5:
                           var6 = var1.nextStringOrNull();
                           break;
                        case 6:
                           var18 = (Map)var1.nextObjectOrNull();
                           var12 = var5;
                           var15 = var8;
                           var30 = var7;
                           var17 = var6;
                           break label125;
                        case 7:
                           var5 = (Map)var1.nextObjectOrNull();
                           break;
                        case 8:
                           try {
                              var10 = var1.nextDoubleOrNull();
                           } catch (NumberFormatException var20) {
                              Date var25 = var1.nextDateOrNull(var2);
                              if (var25 != null) {
                                 var10 = DateUtils.dateToSeconds(var25);
                              } else {
                                 var10 = null;
                              }
                           }
                           break;
                        case 9:
                           var9 = (new SentryId.Deserializer()).deserialize(var1, var2);
                           break;
                        default:
                           ConcurrentHashMap var29 = var4;
                           if (var4 == null) {
                              var29 = new ConcurrentHashMap();
                           }

                           var1.nextUnknown(var2, var29, var16);
                           var4 = var29;
                     }

                     var18 = var12;
                     var17 = var6;
                     var30 = var7;
                     var15 = var8;
                     var12 = var5;
                  }

                  var23 = var13;
                  var5 = var18;
                  var24 = var17;
                  var8 = var30;
                  var27 = var15;
               }

               var28 = var12;
               var30 = var27;
               var32 = var8;
               var33 = var24;
               var13 = var23;
               var12 = var5;
            }

            var5 = var28;
            var8 = var30;
            var7 = var32;
         }

         if (var11 != null) {
            if (var9 != null) {
               if (var8 != null) {
                  if (var6 != null) {
                     Object var21;
                     if (var5 == null) {
                        var21 = new HashMap();
                     } else {
                        var21 = var5;
                     }

                     SentrySpan var22 = new SentrySpan(var11, var10, var9, var8, var7, var6, var14, var13, (Map)var21, var12);
                     var22.setUnknown(var4);
                     var1.endObject();
                     return var22;
                  } else {
                     throw this.missingRequiredFieldException("op", var2);
                  }
               } else {
                  throw this.missingRequiredFieldException("span_id", var2);
               }
            } else {
               throw this.missingRequiredFieldException("trace_id", var2);
            }
         } else {
            throw this.missingRequiredFieldException("start_timestamp", var2);
         }
      }
   }

   public static final class JsonKeys {
      public static final String DATA = "data";
      public static final String DESCRIPTION = "description";
      public static final String OP = "op";
      public static final String PARENT_SPAN_ID = "parent_span_id";
      public static final String SPAN_ID = "span_id";
      public static final String START_TIMESTAMP = "start_timestamp";
      public static final String STATUS = "status";
      public static final String TAGS = "tags";
      public static final String TIMESTAMP = "timestamp";
      public static final String TRACE_ID = "trace_id";
   }
}
