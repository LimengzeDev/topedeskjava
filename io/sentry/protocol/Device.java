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
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

public final class Device implements JsonUnknown, JsonSerializable {
   public static final String TYPE = "device";
   private String[] archs;
   private Float batteryLevel;
   private Float batteryTemperature;
   private Date bootTime;
   private String brand;
   private Boolean charging;
   private String connectionType;
   private Long externalFreeStorage;
   private Long externalStorageSize;
   private String family;
   private Long freeMemory;
   private Long freeStorage;
   private String id;
   @Deprecated
   private String language;
   private String locale;
   private Boolean lowMemory;
   private String manufacturer;
   private Long memorySize;
   private String model;
   private String modelId;
   private String name;
   private Boolean online;
   private DeviceOrientation orientation;
   private Float screenDensity;
   private Integer screenDpi;
   private Integer screenHeightPixels;
   private Integer screenWidthPixels;
   private Boolean simulator;
   private Long storageSize;
   private TimeZone timezone;
   private Map<String, Object> unknown;
   private Long usableMemory;

   public Device() {
   }

   Device(Device var1) {
      this.name = var1.name;
      this.manufacturer = var1.manufacturer;
      this.brand = var1.brand;
      this.family = var1.family;
      this.model = var1.model;
      this.modelId = var1.modelId;
      this.charging = var1.charging;
      this.online = var1.online;
      this.orientation = var1.orientation;
      this.simulator = var1.simulator;
      this.memorySize = var1.memorySize;
      this.freeMemory = var1.freeMemory;
      this.usableMemory = var1.usableMemory;
      this.lowMemory = var1.lowMemory;
      this.storageSize = var1.storageSize;
      this.freeStorage = var1.freeStorage;
      this.externalStorageSize = var1.externalStorageSize;
      this.externalFreeStorage = var1.externalFreeStorage;
      this.screenWidthPixels = var1.screenWidthPixels;
      this.screenHeightPixels = var1.screenHeightPixels;
      this.screenDensity = var1.screenDensity;
      this.screenDpi = var1.screenDpi;
      this.bootTime = var1.bootTime;
      this.id = var1.id;
      this.language = var1.language;
      this.connectionType = var1.connectionType;
      this.batteryTemperature = var1.batteryTemperature;
      this.batteryLevel = var1.batteryLevel;
      String[] var2 = var1.archs;
      Object var3 = null;
      if (var2 != null) {
         var2 = (String[])var2.clone();
      } else {
         var2 = null;
      }

      this.archs = var2;
      this.locale = var1.locale;
      TimeZone var4 = var1.timezone;
      TimeZone var5 = (TimeZone)var3;
      if (var4 != null) {
         var5 = (TimeZone)var4.clone();
      }

      this.timezone = var5;
      this.unknown = CollectionUtils.newConcurrentHashMap(var1.unknown);
   }

   public String[] getArchs() {
      return this.archs;
   }

   public Float getBatteryLevel() {
      return this.batteryLevel;
   }

   public Float getBatteryTemperature() {
      return this.batteryTemperature;
   }

   public Date getBootTime() {
      Date var1 = this.bootTime;
      if (var1 != null) {
         var1 = (Date)var1.clone();
      } else {
         var1 = null;
      }

      return var1;
   }

   public String getBrand() {
      return this.brand;
   }

   public String getConnectionType() {
      return this.connectionType;
   }

   public Long getExternalFreeStorage() {
      return this.externalFreeStorage;
   }

   public Long getExternalStorageSize() {
      return this.externalStorageSize;
   }

   public String getFamily() {
      return this.family;
   }

   public Long getFreeMemory() {
      return this.freeMemory;
   }

   public Long getFreeStorage() {
      return this.freeStorage;
   }

   public String getId() {
      return this.id;
   }

   public String getLanguage() {
      return this.language;
   }

   public String getLocale() {
      return this.locale;
   }

   public String getManufacturer() {
      return this.manufacturer;
   }

   public Long getMemorySize() {
      return this.memorySize;
   }

   public String getModel() {
      return this.model;
   }

   public String getModelId() {
      return this.modelId;
   }

   public String getName() {
      return this.name;
   }

   public DeviceOrientation getOrientation() {
      return this.orientation;
   }

   public Float getScreenDensity() {
      return this.screenDensity;
   }

   public Integer getScreenDpi() {
      return this.screenDpi;
   }

   public Integer getScreenHeightPixels() {
      return this.screenHeightPixels;
   }

   public Integer getScreenWidthPixels() {
      return this.screenWidthPixels;
   }

   public Long getStorageSize() {
      return this.storageSize;
   }

   public TimeZone getTimezone() {
      return this.timezone;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public Long getUsableMemory() {
      return this.usableMemory;
   }

   public Boolean isCharging() {
      return this.charging;
   }

   public Boolean isLowMemory() {
      return this.lowMemory;
   }

   public Boolean isOnline() {
      return this.online;
   }

   public Boolean isSimulator() {
      return this.simulator;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.name != null) {
         var1.name("name").value(this.name);
      }

      if (this.manufacturer != null) {
         var1.name("manufacturer").value(this.manufacturer);
      }

      if (this.brand != null) {
         var1.name("brand").value(this.brand);
      }

      if (this.family != null) {
         var1.name("family").value(this.family);
      }

      if (this.model != null) {
         var1.name("model").value(this.model);
      }

      if (this.modelId != null) {
         var1.name("model_id").value(this.modelId);
      }

      if (this.archs != null) {
         var1.name("archs").value(var2, this.archs);
      }

      if (this.batteryLevel != null) {
         var1.name("battery_level").value(this.batteryLevel);
      }

      if (this.charging != null) {
         var1.name("charging").value(this.charging);
      }

      if (this.online != null) {
         var1.name("online").value(this.online);
      }

      if (this.orientation != null) {
         var1.name("orientation").value(var2, this.orientation);
      }

      if (this.simulator != null) {
         var1.name("simulator").value(this.simulator);
      }

      if (this.memorySize != null) {
         var1.name("memory_size").value(this.memorySize);
      }

      if (this.freeMemory != null) {
         var1.name("free_memory").value(this.freeMemory);
      }

      if (this.usableMemory != null) {
         var1.name("usable_memory").value(this.usableMemory);
      }

      if (this.lowMemory != null) {
         var1.name("low_memory").value(this.lowMemory);
      }

      if (this.storageSize != null) {
         var1.name("storage_size").value(this.storageSize);
      }

      if (this.freeStorage != null) {
         var1.name("free_storage").value(this.freeStorage);
      }

      if (this.externalStorageSize != null) {
         var1.name("external_storage_size").value(this.externalStorageSize);
      }

      if (this.externalFreeStorage != null) {
         var1.name("external_free_storage").value(this.externalFreeStorage);
      }

      if (this.screenWidthPixels != null) {
         var1.name("screen_width_pixels").value(this.screenWidthPixels);
      }

      if (this.screenHeightPixels != null) {
         var1.name("screen_height_pixels").value(this.screenHeightPixels);
      }

      if (this.screenDensity != null) {
         var1.name("screen_density").value(this.screenDensity);
      }

      if (this.screenDpi != null) {
         var1.name("screen_dpi").value(this.screenDpi);
      }

      if (this.bootTime != null) {
         var1.name("boot_time").value(var2, this.bootTime);
      }

      if (this.timezone != null) {
         var1.name("timezone").value(var2, this.timezone);
      }

      if (this.id != null) {
         var1.name("id").value(this.id);
      }

      if (this.language != null) {
         var1.name("language").value(this.language);
      }

      if (this.connectionType != null) {
         var1.name("connection_type").value(this.connectionType);
      }

      if (this.batteryTemperature != null) {
         var1.name("battery_temperature").value(this.batteryTemperature);
      }

      if (this.locale != null) {
         var1.name("locale").value(this.locale);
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

   public void setArchs(String[] var1) {
      this.archs = var1;
   }

   public void setBatteryLevel(Float var1) {
      this.batteryLevel = var1;
   }

   public void setBatteryTemperature(Float var1) {
      this.batteryTemperature = var1;
   }

   public void setBootTime(Date var1) {
      this.bootTime = var1;
   }

   public void setBrand(String var1) {
      this.brand = var1;
   }

   public void setCharging(Boolean var1) {
      this.charging = var1;
   }

   public void setConnectionType(String var1) {
      this.connectionType = var1;
   }

   public void setExternalFreeStorage(Long var1) {
      this.externalFreeStorage = var1;
   }

   public void setExternalStorageSize(Long var1) {
      this.externalStorageSize = var1;
   }

   public void setFamily(String var1) {
      this.family = var1;
   }

   public void setFreeMemory(Long var1) {
      this.freeMemory = var1;
   }

   public void setFreeStorage(Long var1) {
      this.freeStorage = var1;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public void setLanguage(String var1) {
      this.language = var1;
   }

   public void setLocale(String var1) {
      this.locale = var1;
   }

   public void setLowMemory(Boolean var1) {
      this.lowMemory = var1;
   }

   public void setManufacturer(String var1) {
      this.manufacturer = var1;
   }

   public void setMemorySize(Long var1) {
      this.memorySize = var1;
   }

   public void setModel(String var1) {
      this.model = var1;
   }

   public void setModelId(String var1) {
      this.modelId = var1;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void setOnline(Boolean var1) {
      this.online = var1;
   }

   public void setOrientation(DeviceOrientation var1) {
      this.orientation = var1;
   }

   public void setScreenDensity(Float var1) {
      this.screenDensity = var1;
   }

   public void setScreenDpi(Integer var1) {
      this.screenDpi = var1;
   }

   public void setScreenHeightPixels(Integer var1) {
      this.screenHeightPixels = var1;
   }

   public void setScreenWidthPixels(Integer var1) {
      this.screenWidthPixels = var1;
   }

   public void setSimulator(Boolean var1) {
      this.simulator = var1;
   }

   public void setStorageSize(Long var1) {
      this.storageSize = var1;
   }

   public void setTimezone(TimeZone var1) {
      this.timezone = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public void setUsableMemory(Long var1) {
      this.usableMemory = var1;
   }

   public static final class Deserializer implements JsonDeserializer<Device> {
      public Device deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         Device var6 = new Device();
         ConcurrentHashMap var4 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var7 = var1.nextName();
            var7.hashCode();
            switch (var7) {
               case "timezone":
                  var6.timezone = var1.nextTimeZoneOrNull(var2);
                  break;
               case "boot_time":
                  if (var1.peek() == JsonToken.STRING) {
                     var6.bootTime = var1.nextDateOrNull(var2);
                  }
                  break;
               case "simulator":
                  var6.simulator = var1.nextBooleanOrNull();
                  break;
               case "manufacturer":
                  var6.manufacturer = var1.nextStringOrNull();
                  break;
               case "language":
                  var6.language = var1.nextStringOrNull();
                  break;
               case "orientation":
                  var6.orientation = (DeviceOrientation)var1.nextOrNull(var2, new DeviceOrientation.Deserializer());
                  break;
               case "battery_temperature":
                  var6.batteryTemperature = var1.nextFloatOrNull();
                  break;
               case "family":
                  var6.family = var1.nextStringOrNull();
                  break;
               case "locale":
                  var6.locale = var1.nextStringOrNull();
                  break;
               case "online":
                  var6.online = var1.nextBooleanOrNull();
                  break;
               case "battery_level":
                  var6.batteryLevel = var1.nextFloatOrNull();
                  break;
               case "model_id":
                  var6.modelId = var1.nextStringOrNull();
                  break;
               case "screen_density":
                  var6.screenDensity = var1.nextFloatOrNull();
                  break;
               case "screen_dpi":
                  var6.screenDpi = var1.nextIntegerOrNull();
                  break;
               case "free_memory":
                  var6.freeMemory = var1.nextLongOrNull();
                  break;
               case "id":
                  var6.id = var1.nextStringOrNull();
                  break;
               case "name":
                  var6.name = var1.nextStringOrNull();
                  break;
               case "low_memory":
                  var6.lowMemory = var1.nextBooleanOrNull();
                  break;
               case "archs":
                  List var5 = (List)var1.nextObjectOrNull();
                  if (var5 != null) {
                     String[] var9 = new String[var5.size()];
                     var5.toArray(var9);
                     var6.archs = (String[])var9;
                  }
                  break;
               case "brand":
                  var6.brand = var1.nextStringOrNull();
                  break;
               case "model":
                  var6.model = var1.nextStringOrNull();
                  break;
               case "connection_type":
                  var6.connectionType = var1.nextStringOrNull();
                  break;
               case "screen_width_pixels":
                  var6.screenWidthPixels = var1.nextIntegerOrNull();
                  break;
               case "external_storage_size":
                  var6.externalStorageSize = var1.nextLongOrNull();
                  break;
               case "storage_size":
                  var6.storageSize = var1.nextLongOrNull();
                  break;
               case "usable_memory":
                  var6.usableMemory = var1.nextLongOrNull();
                  break;
               case "memory_size":
                  var6.memorySize = var1.nextLongOrNull();
                  break;
               case "charging":
                  var6.charging = var1.nextBooleanOrNull();
                  break;
               case "external_free_storage":
                  var6.externalFreeStorage = var1.nextLongOrNull();
                  break;
               case "free_storage":
                  var6.freeStorage = var1.nextLongOrNull();
                  break;
               case "screen_height_pixels":
                  var6.screenHeightPixels = var1.nextIntegerOrNull();
                  break;
               default:
                  ConcurrentHashMap var8 = var4;
                  if (var4 == null) {
                     var8 = new ConcurrentHashMap();
                  }

                  var1.nextUnknown(var2, var8, var7);
                  var4 = var8;
            }
         }

         var6.setUnknown(var4);
         var1.endObject();
         return var6;
      }
   }

   public static enum DeviceOrientation implements JsonSerializable {
      private static final DeviceOrientation[] $VALUES;
      LANDSCAPE,
      PORTRAIT;

      static {
         DeviceOrientation var1 = new DeviceOrientation("PORTRAIT", 0);
         PORTRAIT = var1;
         DeviceOrientation var0 = new DeviceOrientation("LANDSCAPE", 1);
         LANDSCAPE = var0;
         $VALUES = new DeviceOrientation[]{var1, var0};
      }

      public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
         var1.value(this.toString().toLowerCase(Locale.ROOT));
      }

      public static final class Deserializer implements JsonDeserializer<DeviceOrientation> {
         public DeviceOrientation deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
            return Device.DeviceOrientation.valueOf(var1.nextString().toUpperCase(Locale.ROOT));
         }
      }
   }

   public static final class JsonKeys {
      public static final String ARCHS = "archs";
      public static final String BATTERY_LEVEL = "battery_level";
      public static final String BATTERY_TEMPERATURE = "battery_temperature";
      public static final String BOOT_TIME = "boot_time";
      public static final String BRAND = "brand";
      public static final String CHARGING = "charging";
      public static final String CONNECTION_TYPE = "connection_type";
      public static final String EXTERNAL_FREE_STORAGE = "external_free_storage";
      public static final String EXTERNAL_STORAGE_SIZE = "external_storage_size";
      public static final String FAMILY = "family";
      public static final String FREE_MEMORY = "free_memory";
      public static final String FREE_STORAGE = "free_storage";
      public static final String ID = "id";
      public static final String LANGUAGE = "language";
      public static final String LOCALE = "locale";
      public static final String LOW_MEMORY = "low_memory";
      public static final String MANUFACTURER = "manufacturer";
      public static final String MEMORY_SIZE = "memory_size";
      public static final String MODEL = "model";
      public static final String MODEL_ID = "model_id";
      public static final String NAME = "name";
      public static final String ONLINE = "online";
      public static final String ORIENTATION = "orientation";
      public static final String SCREEN_DENSITY = "screen_density";
      public static final String SCREEN_DPI = "screen_dpi";
      public static final String SCREEN_HEIGHT_PIXELS = "screen_height_pixels";
      public static final String SCREEN_WIDTH_PIXELS = "screen_width_pixels";
      public static final String SIMULATOR = "simulator";
      public static final String STORAGE_SIZE = "storage_size";
      public static final String TIMEZONE = "timezone";
      public static final String USABLE_MEMORY = "usable_memory";
   }
}
