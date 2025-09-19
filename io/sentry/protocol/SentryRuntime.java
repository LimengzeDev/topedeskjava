package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer;
import io.sentry.JsonObjectReader;
import io.sentry.JsonObjectWriter;
import io.sentry.JsonSerializable;
import io.sentry.JsonUnknown;
import io.sentry.util.CollectionUtils;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class SentryRuntime implements JsonUnknown, JsonSerializable {
   public static final String TYPE = "runtime";
   private String name;
   private String rawDescription;
   private Map<String, Object> unknown;
   private String version;

   public SentryRuntime() {
   }

   SentryRuntime(SentryRuntime var1) {
      this.name = var1.name;
      this.version = var1.version;
      this.rawDescription = var1.rawDescription;
      this.unknown = CollectionUtils.newConcurrentHashMap(var1.unknown);
   }

   public String getName() {
      return this.name;
   }

   public String getRawDescription() {
      return this.rawDescription;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public String getVersion() {
      return this.version;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.name != null) {
         var1.name("name").value(this.name);
      }

      if (this.version != null) {
         var1.name("version").value(this.version);
      }

      if (this.rawDescription != null) {
         var1.name("raw_description").value(this.rawDescription);
      }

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

   public void setName(String var1) {
      this.name = var1;
   }

   public void setRawDescription(String var1) {
      this.rawDescription = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public void setVersion(String var1) {
      this.version = var1;
   }

   public static final class Deserializer implements JsonDeserializer<SentryRuntime> {
      public SentryRuntime deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         SentryRuntime var6 = new SentryRuntime();
         ConcurrentHashMap var4 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var7 = var1.nextName();
            var7.hashCode();
            switch (var7) {
               case "raw_description":
                  var6.rawDescription = var1.nextStringOrNull();
                  break;
               case "name":
                  var6.name = var1.nextStringOrNull();
                  break;
               case "version":
                  var6.version = var1.nextStringOrNull();
                  break;
               default:
                  ConcurrentHashMap var5 = var4;
                  if (var4 == null) {
                     var5 = new ConcurrentHashMap();
                  }

                  var1.nextUnknown(var2, var5, var7);
                  var4 = var5;
            }
         }

         var6.setUnknown(var4);
         var1.endObject();
         return var6;
      }
   }

   public static final class JsonKeys {
      public static final String NAME = "name";
      public static final String RAW_DESCRIPTION = "raw_description";
      public static final String VERSION = "version";
   }
}
