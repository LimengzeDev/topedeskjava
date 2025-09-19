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
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class App implements JsonUnknown, JsonSerializable {
   public static final String TYPE = "app";
   private String appBuild;
   private String appIdentifier;
   private String appName;
   private Date appStartTime;
   private String appVersion;
   private String buildType;
   private String deviceAppHash;
   private Map<String, String> permissions;
   private Map<String, Object> unknown;

   public App() {
   }

   App(App var1) {
      this.appBuild = var1.appBuild;
      this.appIdentifier = var1.appIdentifier;
      this.appName = var1.appName;
      this.appStartTime = var1.appStartTime;
      this.appVersion = var1.appVersion;
      this.buildType = var1.buildType;
      this.deviceAppHash = var1.deviceAppHash;
      this.permissions = CollectionUtils.newConcurrentHashMap(var1.permissions);
      this.unknown = CollectionUtils.newConcurrentHashMap(var1.unknown);
   }

   public String getAppBuild() {
      return this.appBuild;
   }

   public String getAppIdentifier() {
      return this.appIdentifier;
   }

   public String getAppName() {
      return this.appName;
   }

   public Date getAppStartTime() {
      Date var1 = this.appStartTime;
      if (var1 != null) {
         var1 = (Date)var1.clone();
      } else {
         var1 = null;
      }

      return var1;
   }

   public String getAppVersion() {
      return this.appVersion;
   }

   public String getBuildType() {
      return this.buildType;
   }

   public String getDeviceAppHash() {
      return this.deviceAppHash;
   }

   public Map<String, String> getPermissions() {
      return this.permissions;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.appIdentifier != null) {
         var1.name("app_identifier").value(this.appIdentifier);
      }

      if (this.appStartTime != null) {
         var1.name("app_start_time").value(var2, this.appStartTime);
      }

      if (this.deviceAppHash != null) {
         var1.name("device_app_hash").value(this.deviceAppHash);
      }

      if (this.buildType != null) {
         var1.name("build_type").value(this.buildType);
      }

      if (this.appName != null) {
         var1.name("app_name").value(this.appName);
      }

      if (this.appVersion != null) {
         var1.name("app_version").value(this.appVersion);
      }

      if (this.appBuild != null) {
         var1.name("app_build").value(this.appBuild);
      }

      Map var3 = this.permissions;
      if (var3 != null && !var3.isEmpty()) {
         var1.name("permissions").value(var2, this.permissions);
      }

      var3 = this.unknown;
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

   public void setAppBuild(String var1) {
      this.appBuild = var1;
   }

   public void setAppIdentifier(String var1) {
      this.appIdentifier = var1;
   }

   public void setAppName(String var1) {
      this.appName = var1;
   }

   public void setAppStartTime(Date var1) {
      this.appStartTime = var1;
   }

   public void setAppVersion(String var1) {
      this.appVersion = var1;
   }

   public void setBuildType(String var1) {
      this.buildType = var1;
   }

   public void setDeviceAppHash(String var1) {
      this.deviceAppHash = var1;
   }

   public void setPermissions(Map<String, String> var1) {
      this.permissions = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public static final class Deserializer implements JsonDeserializer<App> {
      public App deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         App var6 = new App();
         ConcurrentHashMap var5 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var7 = var1.nextName();
            var7.hashCode();
            switch (var7) {
               case "device_app_hash":
                  var6.deviceAppHash = var1.nextStringOrNull();
                  break;
               case "app_version":
                  var6.appVersion = var1.nextStringOrNull();
                  break;
               case "build_type":
                  var6.buildType = var1.nextStringOrNull();
                  break;
               case "app_identifier":
                  var6.appIdentifier = var1.nextStringOrNull();
                  break;
               case "app_start_time":
                  var6.appStartTime = var1.nextDateOrNull(var2);
                  break;
               case "permissions":
                  var6.permissions = CollectionUtils.newConcurrentHashMap((Map)var1.nextObjectOrNull());
                  break;
               case "app_name":
                  var6.appName = var1.nextStringOrNull();
                  break;
               case "app_build":
                  var6.appBuild = var1.nextStringOrNull();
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
      public static final String APP_BUILD = "app_build";
      public static final String APP_IDENTIFIER = "app_identifier";
      public static final String APP_NAME = "app_name";
      public static final String APP_PERMISSIONS = "permissions";
      public static final String APP_START_TIME = "app_start_time";
      public static final String APP_VERSION = "app_version";
      public static final String BUILD_TYPE = "build_type";
      public static final String DEVICE_APP_HASH = "device_app_hash";
   }
}
