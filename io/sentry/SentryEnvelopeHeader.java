package io.sentry;

import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class SentryEnvelopeHeader implements JsonSerializable, JsonUnknown {
   private final SentryId eventId;
   private final SdkVersion sdkVersion;
   private final TraceContext traceContext;
   private Map<String, Object> unknown;

   public SentryEnvelopeHeader() {
      this(new SentryId());
   }

   public SentryEnvelopeHeader(SentryId var1) {
      this(var1, (SdkVersion)null);
   }

   public SentryEnvelopeHeader(SentryId var1, SdkVersion var2) {
      this(var1, var2, (TraceContext)null);
   }

   public SentryEnvelopeHeader(SentryId var1, SdkVersion var2, TraceContext var3) {
      this.eventId = var1;
      this.sdkVersion = var2;
      this.traceContext = var3;
   }

   public SentryId getEventId() {
      return this.eventId;
   }

   public SdkVersion getSdkVersion() {
      return this.sdkVersion;
   }

   public TraceContext getTraceContext() {
      return this.traceContext;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.eventId != null) {
         var1.name("event_id").value(var2, this.eventId);
      }

      if (this.sdkVersion != null) {
         var1.name("sdk").value(var2, this.sdkVersion);
      }

      if (this.traceContext != null) {
         var1.name("trace").value(var2, this.traceContext);
      }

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

   public static final class Deserializer implements JsonDeserializer<SentryEnvelopeHeader> {
      public SentryEnvelopeHeader deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         SentryId var7 = null;
         SdkVersion var6 = null;
         TraceContext var5 = null;
         Object var4 = var5;

         while(var1.peek() == JsonToken.NAME) {
            String var9 = var1.nextName();
            var9.hashCode();
            switch (var9) {
               case "sdk":
                  var6 = (SdkVersion)var1.nextOrNull(var2, new SdkVersion.Deserializer());
                  break;
               case "trace":
                  var5 = (TraceContext)var1.nextOrNull(var2, new TraceContext.Deserializer());
                  break;
               case "event_id":
                  var7 = (SentryId)var1.nextOrNull(var2, new SentryId.Deserializer());
                  break;
               default:
                  Object var8 = var4;
                  if (var4 == null) {
                     var8 = new HashMap();
                  }

                  var1.nextUnknown(var2, (Map)var8, var9);
                  var4 = var8;
            }
         }

         SentryEnvelopeHeader var10 = new SentryEnvelopeHeader(var7, var6, var5);
         var10.setUnknown((Map)var4);
         var1.endObject();
         return var10;
      }
   }

   public static final class JsonKeys {
      public static final String EVENT_ID = "event_id";
      public static final String SDK = "sdk";
      public static final String TRACE = "trace";
   }
}
