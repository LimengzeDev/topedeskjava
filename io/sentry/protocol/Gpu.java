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

public final class Gpu implements JsonUnknown, JsonSerializable {
   public static final String TYPE = "gpu";
   private String apiType;
   private Integer id;
   private Integer memorySize;
   private Boolean multiThreadedRendering;
   private String name;
   private String npotSupport;
   private Map<String, Object> unknown;
   private Integer vendorId;
   private String vendorName;
   private String version;

   public Gpu() {
   }

   Gpu(Gpu var1) {
      this.name = var1.name;
      this.id = var1.id;
      this.vendorId = var1.vendorId;
      this.vendorName = var1.vendorName;
      this.memorySize = var1.memorySize;
      this.apiType = var1.apiType;
      this.multiThreadedRendering = var1.multiThreadedRendering;
      this.version = var1.version;
      this.npotSupport = var1.npotSupport;
      this.unknown = CollectionUtils.newConcurrentHashMap(var1.unknown);
   }

   public String getApiType() {
      return this.apiType;
   }

   public Integer getId() {
      return this.id;
   }

   public Integer getMemorySize() {
      return this.memorySize;
   }

   public String getName() {
      return this.name;
   }

   public String getNpotSupport() {
      return this.npotSupport;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public Integer getVendorId() {
      return this.vendorId;
   }

   public String getVendorName() {
      return this.vendorName;
   }

   public String getVersion() {
      return this.version;
   }

   public Boolean isMultiThreadedRendering() {
      return this.multiThreadedRendering;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.name != null) {
         var1.name("name").value(this.name);
      }

      if (this.id != null) {
         var1.name("id").value(this.id);
      }

      if (this.vendorId != null) {
         var1.name("vendor_id").value(this.vendorId);
      }

      if (this.vendorName != null) {
         var1.name("vendor_name").value(this.vendorName);
      }

      if (this.memorySize != null) {
         var1.name("memory_size").value(this.memorySize);
      }

      if (this.apiType != null) {
         var1.name("api_type").value(this.apiType);
      }

      if (this.multiThreadedRendering != null) {
         var1.name("multi_threaded_rendering").value(this.multiThreadedRendering);
      }

      if (this.version != null) {
         var1.name("version").value(this.version);
      }

      if (this.npotSupport != null) {
         var1.name("npot_support").value(this.npotSupport);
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

   public void setApiType(String var1) {
      this.apiType = var1;
   }

   public void setId(Integer var1) {
      this.id = var1;
   }

   public void setMemorySize(Integer var1) {
      this.memorySize = var1;
   }

   public void setMultiThreadedRendering(Boolean var1) {
      this.multiThreadedRendering = var1;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void setNpotSupport(String var1) {
      this.npotSupport = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public void setVendorId(Integer var1) {
      this.vendorId = var1;
   }

   public void setVendorName(String var1) {
      this.vendorName = var1;
   }

   public void setVersion(String var1) {
      this.version = var1;
   }

   public static final class Deserializer implements JsonDeserializer<Gpu> {
      public Gpu deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         Gpu var6 = new Gpu();
         ConcurrentHashMap var4 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var7 = var1.nextName();
            var7.hashCode();
            switch (var7) {
               case "npot_support":
                  var6.npotSupport = var1.nextStringOrNull();
                  break;
               case "vendor_id":
                  var6.vendorId = var1.nextIntegerOrNull();
                  break;
               case "multi_threaded_rendering":
                  var6.multiThreadedRendering = var1.nextBooleanOrNull();
                  break;
               case "id":
                  var6.id = var1.nextIntegerOrNull();
                  break;
               case "name":
                  var6.name = var1.nextStringOrNull();
                  break;
               case "vendor_name":
                  var6.vendorName = var1.nextStringOrNull();
                  break;
               case "version":
                  var6.version = var1.nextStringOrNull();
                  break;
               case "api_type":
                  var6.apiType = var1.nextStringOrNull();
                  break;
               case "memory_size":
                  var6.memorySize = var1.nextIntegerOrNull();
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
      public static final String API_TYPE = "api_type";
      public static final String ID = "id";
      public static final String MEMORY_SIZE = "memory_size";
      public static final String MULTI_THREADED_RENDERING = "multi_threaded_rendering";
      public static final String NAME = "name";
      public static final String NPOT_SUPPORT = "npot_support";
      public static final String VENDOR_ID = "vendor_id";
      public static final String VENDOR_NAME = "vendor_name";
      public static final String VERSION = "version";
   }
}
