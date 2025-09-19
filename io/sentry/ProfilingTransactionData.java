package io.sentry;

import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public final class ProfilingTransactionData implements JsonUnknown, JsonSerializable {
   private String id;
   private String name;
   private Long relativeEndCpuMs;
   private Long relativeEndNs;
   private Long relativeStartCpuMs;
   private Long relativeStartNs;
   private String traceId;
   private Map<String, Object> unknown;

   public ProfilingTransactionData() {
      NoOpTransaction var2 = NoOpTransaction.getInstance();
      Long var1 = 0L;
      this(var2, var1, var1);
   }

   public ProfilingTransactionData(ITransaction var1, Long var2, Long var3) {
      this.id = var1.getEventId().toString();
      this.traceId = var1.getSpanContext().getTraceId().toString();
      this.name = var1.getName();
      this.relativeStartNs = var2;
      this.relativeStartCpuMs = var3;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ProfilingTransactionData var3 = (ProfilingTransactionData)var1;
         if (!this.id.equals(var3.id) || !this.traceId.equals(var3.traceId) || !this.name.equals(var3.name) || !this.relativeStartNs.equals(var3.relativeStartNs) || !this.relativeStartCpuMs.equals(var3.relativeStartCpuMs) || !Objects.equals(this.relativeEndCpuMs, var3.relativeEndCpuMs) || !Objects.equals(this.relativeEndNs, var3.relativeEndNs) || !Objects.equals(this.unknown, var3.unknown)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public String getId() {
      return this.id;
   }

   public String getName() {
      return this.name;
   }

   public Long getRelativeEndCpuMs() {
      return this.relativeEndCpuMs;
   }

   public Long getRelativeEndNs() {
      return this.relativeEndNs;
   }

   public Long getRelativeStartCpuMs() {
      return this.relativeStartCpuMs;
   }

   public Long getRelativeStartNs() {
      return this.relativeStartNs;
   }

   public String getTraceId() {
      return this.traceId;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.id, this.traceId, this.name, this.relativeStartNs, this.relativeEndNs, this.relativeStartCpuMs, this.relativeEndCpuMs, this.unknown});
   }

   public void notifyFinish(Long var1, Long var2, Long var3, Long var4) {
      if (this.relativeEndNs == null) {
         this.relativeEndNs = var1 - var2;
         this.relativeStartNs = this.relativeStartNs - var2;
         this.relativeEndCpuMs = var3 - var4;
         this.relativeStartCpuMs = this.relativeStartCpuMs - var4;
      }

   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      var1.name("id").value(var2, this.id);
      var1.name("trace_id").value(var2, this.traceId);
      var1.name("name").value(var2, this.name);
      var1.name("relative_start_ns").value(var2, this.relativeStartNs);
      var1.name("relative_end_ns").value(var2, this.relativeEndNs);
      var1.name("relative_cpu_start_ms").value(var2, this.relativeStartCpuMs);
      var1.name("relative_cpu_end_ms").value(var2, this.relativeEndCpuMs);
      Map var3 = this.unknown;
      if (var3 != null) {
         Iterator var4 = var3.keySet().iterator();

         while(var4.hasNext()) {
            String var5 = (String)var4.next();
            Object var6 = this.unknown.get(var5);
            var1.name(var5);
            var1.value(var2, var6);
         }
      }

      var1.endObject();
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void setRelativeEndNs(Long var1) {
      this.relativeEndNs = var1;
   }

   public void setRelativeStartNs(Long var1) {
      this.relativeStartNs = var1;
   }

   public void setTraceId(String var1) {
      this.traceId = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public static final class Deserializer implements JsonDeserializer<ProfilingTransactionData> {
      public ProfilingTransactionData deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         ProfilingTransactionData var6 = new ProfilingTransactionData();
         ConcurrentHashMap var4 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var7 = var1.nextName();
            var7.hashCode();
            Long var5;
            String var8;
            switch (var7) {
               case "relative_start_ns":
                  var5 = var1.nextLongOrNull();
                  if (var5 != null) {
                     var6.relativeStartNs = var5;
                  }
                  break;
               case "relative_end_ns":
                  var5 = var1.nextLongOrNull();
                  if (var5 != null) {
                     var6.relativeEndNs = var5;
                  }
                  break;
               case "id":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.id = var8;
                  }
                  break;
               case "name":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.name = var8;
                  }
                  break;
               case "trace_id":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.traceId = var8;
                  }
                  break;
               case "relative_cpu_end_ms":
                  var5 = var1.nextLongOrNull();
                  if (var5 != null) {
                     var6.relativeEndCpuMs = var5;
                  }
                  break;
               case "relative_cpu_start_ms":
                  var5 = var1.nextLongOrNull();
                  if (var5 != null) {
                     var6.relativeStartCpuMs = var5;
                  }
                  break;
               default:
                  ConcurrentHashMap var9 = var4;
                  if (var4 == null) {
                     var9 = new ConcurrentHashMap();
                  }

                  var1.nextUnknown(var2, var9, var7);
                  var4 = var9;
            }
         }

         var6.setUnknown(var4);
         var1.endObject();
         return var6;
      }
   }

   public static final class JsonKeys {
      public static final String END_CPU_MS = "relative_cpu_end_ms";
      public static final String END_NS = "relative_end_ns";
      public static final String ID = "id";
      public static final String NAME = "name";
      public static final String START_CPU_MS = "relative_cpu_start_ms";
      public static final String START_NS = "relative_start_ns";
      public static final String TRACE_ID = "trace_id";
   }
}
