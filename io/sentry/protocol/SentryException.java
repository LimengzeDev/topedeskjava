package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer;
import io.sentry.JsonObjectReader;
import io.sentry.JsonObjectWriter;
import io.sentry.JsonSerializable;
import io.sentry.JsonUnknown;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class SentryException implements JsonUnknown, JsonSerializable {
   private Mechanism mechanism;
   private String module;
   private SentryStackTrace stacktrace;
   private Long threadId;
   private String type;
   private Map<String, Object> unknown;
   private String value;

   public Mechanism getMechanism() {
      return this.mechanism;
   }

   public String getModule() {
      return this.module;
   }

   public SentryStackTrace getStacktrace() {
      return this.stacktrace;
   }

   public Long getThreadId() {
      return this.threadId;
   }

   public String getType() {
      return this.type;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public String getValue() {
      return this.value;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.type != null) {
         var1.name("type").value(this.type);
      }

      if (this.value != null) {
         var1.name("value").value(this.value);
      }

      if (this.module != null) {
         var1.name("module").value(this.module);
      }

      if (this.threadId != null) {
         var1.name("thread_id").value(this.threadId);
      }

      if (this.stacktrace != null) {
         var1.name("stacktrace").value(var2, this.stacktrace);
      }

      if (this.mechanism != null) {
         var1.name("mechanism").value(var2, this.mechanism);
      }

      Map var3 = this.unknown;
      if (var3 != null) {
         Iterator var4 = var3.keySet().iterator();

         while(var4.hasNext()) {
            String var6 = (String)var4.next();
            Object var5 = this.unknown.get(var6);
            var1.name(var6).value(var2, var5);
         }
      }

      var1.endObject();
   }

   public void setMechanism(Mechanism var1) {
      this.mechanism = var1;
   }

   public void setModule(String var1) {
      this.module = var1;
   }

   public void setStacktrace(SentryStackTrace var1) {
      this.stacktrace = var1;
   }

   public void setThreadId(Long var1) {
      this.threadId = var1;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public void setValue(String var1) {
      this.value = var1;
   }

   public static final class Deserializer implements JsonDeserializer<SentryException> {
      public SentryException deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         SentryException var6 = new SentryException();
         var1.beginObject();
         HashMap var5 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var7 = var1.nextName();
            var7.hashCode();
            switch (var7) {
               case "thread_id":
                  var6.threadId = var1.nextLongOrNull();
                  break;
               case "module":
                  var6.module = var1.nextStringOrNull();
                  break;
               case "type":
                  var6.type = var1.nextStringOrNull();
                  break;
               case "value":
                  var6.value = var1.nextStringOrNull();
                  break;
               case "mechanism":
                  var6.mechanism = (Mechanism)var1.nextOrNull(var2, new Mechanism.Deserializer());
                  break;
               case "stacktrace":
                  var6.stacktrace = (SentryStackTrace)var1.nextOrNull(var2, new SentryStackTrace.Deserializer());
                  break;
               default:
                  HashMap var4 = var5;
                  if (var5 == null) {
                     var4 = new HashMap();
                  }

                  var1.nextUnknown(var2, var4, var7);
                  var5 = var4;
            }
         }

         var1.endObject();
         var6.setUnknown(var5);
         return var6;
      }
   }

   public static final class JsonKeys {
      public static final String MECHANISM = "mechanism";
      public static final String MODULE = "module";
      public static final String STACKTRACE = "stacktrace";
      public static final String THREAD_ID = "thread_id";
      public static final String TYPE = "type";
      public static final String VALUE = "value";
   }
}
