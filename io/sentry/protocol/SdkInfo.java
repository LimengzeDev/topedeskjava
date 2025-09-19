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

public final class SdkInfo implements JsonUnknown, JsonSerializable {
   private String sdkName;
   private Map<String, Object> unknown;
   private Integer versionMajor;
   private Integer versionMinor;
   private Integer versionPatchlevel;

   public String getSdkName() {
      return this.sdkName;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public Integer getVersionMajor() {
      return this.versionMajor;
   }

   public Integer getVersionMinor() {
      return this.versionMinor;
   }

   public Integer getVersionPatchlevel() {
      return this.versionPatchlevel;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.sdkName != null) {
         var1.name("sdk_name").value(this.sdkName);
      }

      if (this.versionMajor != null) {
         var1.name("version_major").value(this.versionMajor);
      }

      if (this.versionMinor != null) {
         var1.name("version_minor").value(this.versionMinor);
      }

      if (this.versionPatchlevel != null) {
         var1.name("version_patchlevel").value(this.versionPatchlevel);
      }

      Map var3 = this.unknown;
      if (var3 != null) {
         Iterator var6 = var3.keySet().iterator();

         while(var6.hasNext()) {
            String var4 = (String)var6.next();
            Object var5 = this.unknown.get(var4);
            var1.name(var4).value(var2, var5);
         }
      }

      var1.endObject();
   }

   public void setSdkName(String var1) {
      this.sdkName = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public void setVersionMajor(Integer var1) {
      this.versionMajor = var1;
   }

   public void setVersionMinor(Integer var1) {
      this.versionMinor = var1;
   }

   public void setVersionPatchlevel(Integer var1) {
      this.versionPatchlevel = var1;
   }

   public static final class Deserializer implements JsonDeserializer<SdkInfo> {
      public SdkInfo deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         SdkInfo var6 = new SdkInfo();
         var1.beginObject();
         HashMap var4 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var7 = var1.nextName();
            var7.hashCode();
            switch (var7) {
               case "sdk_name":
                  var6.sdkName = var1.nextStringOrNull();
                  break;
               case "version_patchlevel":
                  var6.versionPatchlevel = var1.nextIntegerOrNull();
                  break;
               case "version_major":
                  var6.versionMajor = var1.nextIntegerOrNull();
                  break;
               case "version_minor":
                  var6.versionMinor = var1.nextIntegerOrNull();
                  break;
               default:
                  HashMap var5 = var4;
                  if (var4 == null) {
                     var5 = new HashMap();
                  }

                  var1.nextUnknown(var2, var5, var7);
                  var4 = var5;
            }
         }

         var1.endObject();
         var6.setUnknown(var4);
         return var6;
      }
   }

   public static final class JsonKeys {
      public static final String SDK_NAME = "sdk_name";
      public static final String VERSION_MAJOR = "version_major";
      public static final String VERSION_MINOR = "version_minor";
      public static final String VERSION_PATCHLEVEL = "version_patchlevel";
   }
}
