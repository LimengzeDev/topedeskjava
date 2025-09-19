package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer;
import io.sentry.JsonObjectReader;
import io.sentry.JsonObjectWriter;
import io.sentry.JsonSerializable;
import io.sentry.JsonUnknown;
import io.sentry.SentryLevel;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class SdkVersion implements JsonUnknown, JsonSerializable {
   private List<String> integrations;
   private String name;
   private List<SentryPackage> packages;
   private Map<String, Object> unknown;
   private String version;

   public SdkVersion(String var1, String var2) {
      this.name = (String)Objects.requireNonNull(var1, "name is required.");
      this.version = (String)Objects.requireNonNull(var2, "version is required.");
   }

   public static SdkVersion updateSdkVersion(SdkVersion var0, String var1, String var2) {
      Objects.requireNonNull(var1, "name is required.");
      Objects.requireNonNull(var2, "version is required.");
      if (var0 == null) {
         var0 = new SdkVersion(var1, var2);
      } else {
         var0.setName(var1);
         var0.setVersion(var2);
      }

      return var0;
   }

   public void addIntegration(String var1) {
      Objects.requireNonNull(var1, "integration is required.");
      if (this.integrations == null) {
         this.integrations = new ArrayList();
      }

      this.integrations.add(var1);
   }

   public void addPackage(String var1, String var2) {
      Objects.requireNonNull(var1, "name is required.");
      Objects.requireNonNull(var2, "version is required.");
      SentryPackage var3 = new SentryPackage(var1, var2);
      if (this.packages == null) {
         this.packages = new ArrayList();
      }

      this.packages.add(var3);
   }

   public List<String> getIntegrations() {
      return this.integrations;
   }

   public String getName() {
      return this.name;
   }

   public List<SentryPackage> getPackages() {
      return this.packages;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public String getVersion() {
      return this.version;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      var1.name("name").value(this.name);
      var1.name("version").value(this.version);
      List var3 = this.packages;
      if (var3 != null && !var3.isEmpty()) {
         var1.name("packages").value(var2, this.packages);
      }

      var3 = this.integrations;
      if (var3 != null && !var3.isEmpty()) {
         var1.name("integrations").value(var2, this.integrations);
      }

      Map var6 = this.unknown;
      if (var6 != null) {
         Iterator var7 = var6.keySet().iterator();

         while(var7.hasNext()) {
            String var5 = (String)var7.next();
            Object var4 = this.unknown.get(var5);
            var1.name(var5).value(var2, var4);
         }
      }

      var1.endObject();
   }

   public void setName(String var1) {
      this.name = (String)Objects.requireNonNull(var1, "name is required.");
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public void setVersion(String var1) {
      this.version = (String)Objects.requireNonNull(var1, "version is required.");
   }

   public static final class Deserializer implements JsonDeserializer<SdkVersion> {
      public SdkVersion deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         ArrayList var9 = new ArrayList();
         ArrayList var8 = new ArrayList();
         var1.beginObject();
         String var6 = null;
         String var5 = null;
         HashMap var4 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var10 = var1.nextName();
            var10.hashCode();
            List var7;
            switch (var10) {
               case "name":
                  var6 = var1.nextString();
                  break;
               case "version":
                  var5 = var1.nextString();
                  break;
               case "packages":
                  var7 = var1.nextList(var2, new SentryPackage.Deserializer());
                  if (var7 != null) {
                     var9.addAll(var7);
                  }
                  break;
               case "integrations":
                  var7 = (List)var1.nextObjectOrNull();
                  if (var7 != null) {
                     var8.addAll(var7);
                  }
                  break;
               default:
                  HashMap var13 = var4;
                  if (var4 == null) {
                     var13 = new HashMap();
                  }

                  var1.nextUnknown(var2, var13, var10);
                  var4 = var13;
            }
         }

         var1.endObject();
         IllegalStateException var11;
         if (var6 != null) {
            if (var5 != null) {
               SdkVersion var12 = new SdkVersion(var6, var5);
               var12.packages = var9;
               var12.integrations = var8;
               var12.setUnknown(var4);
               return var12;
            } else {
               var11 = new IllegalStateException("Missing required field \"version\"");
               var2.log(SentryLevel.ERROR, "Missing required field \"version\"", (Throwable)var11);
               throw var11;
            }
         } else {
            var11 = new IllegalStateException("Missing required field \"name\"");
            var2.log(SentryLevel.ERROR, "Missing required field \"name\"", (Throwable)var11);
            throw var11;
         }
      }
   }

   public static final class JsonKeys {
      public static final String INTEGRATIONS = "integrations";
      public static final String NAME = "name";
      public static final String PACKAGES = "packages";
      public static final String VERSION = "version";
   }
}
