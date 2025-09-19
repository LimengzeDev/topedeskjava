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

public final class OperatingSystem implements JsonUnknown, JsonSerializable {
   public static final String TYPE = "os";
   private String build;
   private String kernelVersion;
   private String name;
   private String rawDescription;
   private Boolean rooted;
   private Map<String, Object> unknown;
   private String version;

   public OperatingSystem() {
   }

   OperatingSystem(OperatingSystem var1) {
      this.name = var1.name;
      this.version = var1.version;
      this.rawDescription = var1.rawDescription;
      this.build = var1.build;
      this.kernelVersion = var1.kernelVersion;
      this.rooted = var1.rooted;
      this.unknown = CollectionUtils.newConcurrentHashMap(var1.unknown);
   }

   public String getBuild() {
      return this.build;
   }

   public String getKernelVersion() {
      return this.kernelVersion;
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

   public Boolean isRooted() {
      return this.rooted;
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

      if (this.build != null) {
         var1.name("build").value(this.build);
      }

      if (this.kernelVersion != null) {
         var1.name("kernel_version").value(this.kernelVersion);
      }

      if (this.rooted != null) {
         var1.name("rooted").value(this.rooted);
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

   public void setBuild(String var1) {
      this.build = var1;
   }

   public void setKernelVersion(String var1) {
      this.kernelVersion = var1;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void setRawDescription(String var1) {
      this.rawDescription = var1;
   }

   public void setRooted(Boolean var1) {
      this.rooted = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public void setVersion(String var1) {
      this.version = var1;
   }

   public static final class Deserializer implements JsonDeserializer<OperatingSystem> {
      public OperatingSystem deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         OperatingSystem var6 = new OperatingSystem();
         ConcurrentHashMap var5 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var7 = var1.nextName();
            var7.hashCode();
            switch (var7) {
               case "rooted":
                  var6.rooted = var1.nextBooleanOrNull();
                  break;
               case "raw_description":
                  var6.rawDescription = var1.nextStringOrNull();
                  break;
               case "name":
                  var6.name = var1.nextStringOrNull();
                  break;
               case "build":
                  var6.build = var1.nextStringOrNull();
                  break;
               case "version":
                  var6.version = var1.nextStringOrNull();
                  break;
               case "kernel_version":
                  var6.kernelVersion = var1.nextStringOrNull();
                  break;
               default:
                  ConcurrentHashMap var4 = var5;
                  if (var5 == null) {
                     var4 = new ConcurrentHashMap();
                  }

                  var1.nextUnknown(var2, var4, var7);
                  var5 = var4;
            }
         }

         var6.setUnknown(var5);
         var1.endObject();
         return var6;
      }
   }

   public static final class JsonKeys {
      public static final String BUILD = "build";
      public static final String KERNEL_VERSION = "kernel_version";
      public static final String NAME = "name";
      public static final String RAW_DESCRIPTION = "raw_description";
      public static final String ROOTED = "rooted";
      public static final String VERSION = "version";
   }
}
