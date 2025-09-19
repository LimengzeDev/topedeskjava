package io.sentry;

import io.sentry.vendor.gson.stream.JsonToken;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

public final class ProfilingTraceData implements JsonUnknown, JsonSerializable {
   private static final String DEFAULT_ENVIRONMENT = "production";
   public static final String TRUNCATION_REASON_BACKGROUNDED = "backgrounded";
   public static final String TRUNCATION_REASON_NORMAL = "normal";
   public static final String TRUNCATION_REASON_TIMEOUT = "timeout";
   private int androidApiLevel;
   private String buildId;
   private String cpuArchitecture;
   private List<Integer> deviceCpuFrequencies;
   private Callable<List<Integer>> deviceCpuFrequenciesReader;
   private boolean deviceIsEmulator;
   private String deviceLocale;
   private String deviceManufacturer;
   private String deviceModel;
   private String deviceOsBuildNumber;
   private String deviceOsName;
   private String deviceOsVersion;
   private String devicePhysicalMemoryBytes;
   private String durationNs;
   private String environment;
   private String platform;
   private String profileId;
   private String sampledProfile;
   private File traceFile;
   private String traceId;
   private String transactionId;
   private String transactionName;
   private List<ProfilingTransactionData> transactions;
   private String truncationReason;
   private Map<String, Object> unknown;
   private String versionCode;
   private String versionName;

   private ProfilingTraceData() {
      this(new File("dummy"), NoOpTransaction.getInstance());
   }

   // $FF: synthetic method
   ProfilingTraceData(Object var1) {
      this();
   }

   public ProfilingTraceData(File var1, ITransaction var2) {
      this(var1, new ArrayList(), var2, "0", 0, "", ProfilingTraceData$$ExternalSyntheticLambda0.INSTANCE, (String)null, (String)null, (String)null, (Boolean)null, (String)null, (String)null, (String)null, (String)null, (String)null, "normal");
   }

   public ProfilingTraceData(File var1, List<ProfilingTransactionData> var2, ITransaction var3, String var4, int var5, String var6, Callable<List<Integer>> var7, String var8, String var9, String var10, Boolean var11, String var12, String var13, String var14, String var15, String var16, String var17) {
      this.deviceCpuFrequencies = new ArrayList();
      this.sampledProfile = null;
      this.traceFile = var1;
      this.cpuArchitecture = var6;
      this.deviceCpuFrequenciesReader = var7;
      this.androidApiLevel = var5;
      this.deviceLocale = Locale.getDefault().toString();
      var6 = "";
      if (var8 == null) {
         var8 = "";
      }

      this.deviceManufacturer = var8;
      if (var9 == null) {
         var9 = "";
      }

      this.deviceModel = var9;
      String var19;
      if (var10 != null) {
         var19 = var10;
      } else {
         var19 = "";
      }

      this.deviceOsVersion = var19;
      boolean var18;
      if (var11 != null) {
         var18 = var11;
      } else {
         var18 = false;
      }

      this.deviceIsEmulator = var18;
      if (var12 != null) {
         var19 = var12;
      } else {
         var19 = "0";
      }

      this.devicePhysicalMemoryBytes = var19;
      this.deviceOsBuildNumber = "";
      this.deviceOsName = "android";
      this.platform = "android";
      if (var13 == null) {
         var13 = "";
      }

      this.buildId = var13;
      this.transactions = var2;
      this.transactionName = var3.getName();
      this.durationNs = var4;
      if (var14 != null) {
         var19 = var14;
      } else {
         var19 = "";
      }

      this.versionName = var19;
      var19 = var6;
      if (var15 != null) {
         var19 = var15;
      }

      this.versionCode = var19;
      this.transactionId = var3.getEventId().toString();
      this.traceId = var3.getSpanContext().getTraceId().toString();
      this.profileId = UUID.randomUUID().toString();
      if (var16 != null) {
         var19 = var16;
      } else {
         var19 = "production";
      }

      this.environment = var19;
      this.truncationReason = var17;
      if (!this.isTruncationReasonValid()) {
         this.truncationReason = "normal";
      }

   }

   private boolean isTruncationReasonValid() {
      boolean var1;
      if (!this.truncationReason.equals("normal") && !this.truncationReason.equals("timeout") && !this.truncationReason.equals("backgrounded")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   // $FF: synthetic method
   static List lambda$new$0() throws Exception {
      return new ArrayList();
   }

   public int getAndroidApiLevel() {
      return this.androidApiLevel;
   }

   public String getBuildId() {
      return this.buildId;
   }

   public String getCpuArchitecture() {
      return this.cpuArchitecture;
   }

   public List<Integer> getDeviceCpuFrequencies() {
      return this.deviceCpuFrequencies;
   }

   public String getDeviceLocale() {
      return this.deviceLocale;
   }

   public String getDeviceManufacturer() {
      return this.deviceManufacturer;
   }

   public String getDeviceModel() {
      return this.deviceModel;
   }

   public String getDeviceOsBuildNumber() {
      return this.deviceOsBuildNumber;
   }

   public String getDeviceOsName() {
      return this.deviceOsName;
   }

   public String getDeviceOsVersion() {
      return this.deviceOsVersion;
   }

   public String getDevicePhysicalMemoryBytes() {
      return this.devicePhysicalMemoryBytes;
   }

   public String getDurationNs() {
      return this.durationNs;
   }

   public String getEnvironment() {
      return this.environment;
   }

   public String getPlatform() {
      return this.platform;
   }

   public String getProfileId() {
      return this.profileId;
   }

   public String getSampledProfile() {
      return this.sampledProfile;
   }

   public File getTraceFile() {
      return this.traceFile;
   }

   public String getTraceId() {
      return this.traceId;
   }

   public String getTransactionId() {
      return this.transactionId;
   }

   public String getTransactionName() {
      return this.transactionName;
   }

   public List<ProfilingTransactionData> getTransactions() {
      return this.transactions;
   }

   public String getTruncationReason() {
      return this.truncationReason;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public String getVersionCode() {
      return this.versionCode;
   }

   public String getVersionName() {
      return this.versionName;
   }

   public boolean isDeviceIsEmulator() {
      return this.deviceIsEmulator;
   }

   public void readDeviceCpuFrequencies() {
      // $FF: Couldn't be decompiled
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      var1.name("android_api_level").value(var2, this.androidApiLevel);
      var1.name("device_locale").value(var2, this.deviceLocale);
      var1.name("device_manufacturer").value(this.deviceManufacturer);
      var1.name("device_model").value(this.deviceModel);
      var1.name("device_os_build_number").value(this.deviceOsBuildNumber);
      var1.name("device_os_name").value(this.deviceOsName);
      var1.name("device_os_version").value(this.deviceOsVersion);
      var1.name("device_is_emulator").value(this.deviceIsEmulator);
      var1.name("architecture").value(var2, this.cpuArchitecture);
      var1.name("device_cpu_frequencies").value(var2, this.deviceCpuFrequencies);
      var1.name("device_physical_memory_bytes").value(this.devicePhysicalMemoryBytes);
      var1.name("platform").value(this.platform);
      var1.name("build_id").value(this.buildId);
      var1.name("transaction_name").value(this.transactionName);
      var1.name("duration_ns").value(this.durationNs);
      var1.name("version_name").value(this.versionName);
      var1.name("version_code").value(this.versionCode);
      if (!this.transactions.isEmpty()) {
         var1.name("transactions").value(var2, this.transactions);
      }

      var1.name("transaction_id").value(this.transactionId);
      var1.name("trace_id").value(this.traceId);
      var1.name("profile_id").value(this.profileId);
      var1.name("environment").value(this.environment);
      var1.name("truncation_reason").value(this.truncationReason);
      if (this.sampledProfile != null) {
         var1.name("sampled_profile").value(this.sampledProfile);
      }

      Map var3 = this.unknown;
      if (var3 != null) {
         Iterator var6 = var3.keySet().iterator();

         while(var6.hasNext()) {
            String var4 = (String)var6.next();
            Object var5 = this.unknown.get(var4);
            var1.name(var4);
            var1.value(var2, var5);
         }
      }

      var1.endObject();
   }

   public void setAndroidApiLevel(int var1) {
      this.androidApiLevel = var1;
   }

   public void setBuildId(String var1) {
      this.buildId = var1;
   }

   public void setCpuArchitecture(String var1) {
      this.cpuArchitecture = var1;
   }

   public void setDeviceCpuFrequencies(List<Integer> var1) {
      this.deviceCpuFrequencies = var1;
   }

   public void setDeviceIsEmulator(boolean var1) {
      this.deviceIsEmulator = var1;
   }

   public void setDeviceLocale(String var1) {
      this.deviceLocale = var1;
   }

   public void setDeviceManufacturer(String var1) {
      this.deviceManufacturer = var1;
   }

   public void setDeviceModel(String var1) {
      this.deviceModel = var1;
   }

   public void setDeviceOsBuildNumber(String var1) {
      this.deviceOsBuildNumber = var1;
   }

   public void setDeviceOsVersion(String var1) {
      this.deviceOsVersion = var1;
   }

   public void setDevicePhysicalMemoryBytes(String var1) {
      this.devicePhysicalMemoryBytes = var1;
   }

   public void setDurationNs(String var1) {
      this.durationNs = var1;
   }

   public void setEnvironment(String var1) {
      this.environment = var1;
   }

   public void setProfileId(String var1) {
      this.profileId = var1;
   }

   public void setSampledProfile(String var1) {
      this.sampledProfile = var1;
   }

   public void setTraceId(String var1) {
      this.traceId = var1;
   }

   public void setTransactionId(String var1) {
      this.transactionId = var1;
   }

   public void setTransactionName(String var1) {
      this.transactionName = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public void setVersionCode(String var1) {
      this.versionCode = var1;
   }

   public void setVersionName(String var1) {
      this.versionName = var1;
   }

   public static final class Deserializer implements JsonDeserializer<ProfilingTraceData> {
      public ProfilingTraceData deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         ConcurrentHashMap var4 = null;
         ProfilingTraceData var6 = new ProfilingTraceData();

         while(var1.peek() == JsonToken.NAME) {
            String var7 = var1.nextName();
            var7.hashCode();
            List var5;
            String var8;
            switch (var7) {
               case "device_manufacturer":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.deviceManufacturer = var8;
                  }
                  break;
               case "android_api_level":
                  Integer var10 = var1.nextIntegerOrNull();
                  if (var10 != null) {
                     var6.androidApiLevel = var10;
                  }
                  break;
               case "build_id":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.buildId = var8;
                  }
                  break;
               case "device_locale":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.deviceLocale = var8;
                  }
                  break;
               case "profile_id":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.profileId = var8;
                  }
                  break;
               case "device_os_build_number":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.deviceOsBuildNumber = var8;
                  }
                  break;
               case "device_model":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.deviceModel = var8;
                  }
                  break;
               case "device_is_emulator":
                  Boolean var9 = var1.nextBooleanOrNull();
                  if (var9 != null) {
                     var6.deviceIsEmulator = var9;
                  }
                  break;
               case "duration_ns":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.durationNs = var8;
                  }
                  break;
               case "device_physical_memory_bytes":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.devicePhysicalMemoryBytes = var8;
                  }
                  break;
               case "device_cpu_frequencies":
                  var5 = (List)var1.nextObjectOrNull();
                  if (var5 != null) {
                     var6.deviceCpuFrequencies = var5;
                  }
                  break;
               case "version_code":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.versionCode = var8;
                  }
                  break;
               case "version_name":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.versionName = var8;
                  }
                  break;
               case "environment":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.environment = var8;
                  }
                  break;
               case "transaction_name":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.transactionName = var8;
                  }
                  break;
               case "device_os_name":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.deviceOsName = var8;
                  }
                  break;
               case "architecture":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.cpuArchitecture = var8;
                  }
                  break;
               case "transaction_id":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.transactionId = var8;
                  }
                  break;
               case "device_os_version":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.deviceOsVersion = var8;
                  }
                  break;
               case "truncation_reason":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.truncationReason = var8;
                  }
                  break;
               case "trace_id":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.traceId = var8;
                  }
                  break;
               case "platform":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.platform = var8;
                  }
                  break;
               case "sampled_profile":
                  var8 = var1.nextStringOrNull();
                  if (var8 != null) {
                     var6.sampledProfile = var8;
                  }
                  break;
               case "transactions":
                  var5 = var1.nextList(var2, new ProfilingTransactionData.Deserializer());
                  if (var5 != null) {
                     var6.transactions.addAll(var5);
                  }
                  break;
               default:
                  ConcurrentHashMap var11 = var4;
                  if (var4 == null) {
                     var11 = new ConcurrentHashMap();
                  }

                  var1.nextUnknown(var2, var11, var7);
                  var4 = var11;
            }
         }

         var6.setUnknown(var4);
         var1.endObject();
         return var6;
      }
   }

   public static final class JsonKeys {
      public static final String ANDROID_API_LEVEL = "android_api_level";
      public static final String ARCHITECTURE = "architecture";
      public static final String BUILD_ID = "build_id";
      public static final String DEVICE_CPU_FREQUENCIES = "device_cpu_frequencies";
      public static final String DEVICE_IS_EMULATOR = "device_is_emulator";
      public static final String DEVICE_LOCALE = "device_locale";
      public static final String DEVICE_MANUFACTURER = "device_manufacturer";
      public static final String DEVICE_MODEL = "device_model";
      public static final String DEVICE_OS_BUILD_NUMBER = "device_os_build_number";
      public static final String DEVICE_OS_NAME = "device_os_name";
      public static final String DEVICE_OS_VERSION = "device_os_version";
      public static final String DEVICE_PHYSICAL_MEMORY_BYTES = "device_physical_memory_bytes";
      public static final String DURATION_NS = "duration_ns";
      public static final String ENVIRONMENT = "environment";
      public static final String PLATFORM = "platform";
      public static final String PROFILE_ID = "profile_id";
      public static final String SAMPLED_PROFILE = "sampled_profile";
      public static final String TRACE_ID = "trace_id";
      public static final String TRANSACTION_ID = "transaction_id";
      public static final String TRANSACTION_LIST = "transactions";
      public static final String TRANSACTION_NAME = "transaction_name";
      public static final String TRUNCATION_REASON = "truncation_reason";
      public static final String VERSION_CODE = "version_code";
      public static final String VERSION_NAME = "version_name";
   }
}
