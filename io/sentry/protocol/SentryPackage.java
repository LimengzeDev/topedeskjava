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
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class SentryPackage implements JsonUnknown, JsonSerializable {
   private String name;
   private Map<String, Object> unknown;
   private String version;

   public SentryPackage(String var1, String var2) {
      this.name = (String)Objects.requireNonNull(var1, "name is required.");
      this.version = (String)Objects.requireNonNull(var2, "version is required.");
   }

   public String getName() {
      return this.name;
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
      Map var3 = this.unknown;
      if (var3 != null) {
         Iterator var5 = var3.keySet().iterator();

         while(var5.hasNext()) {
            String var4 = (String)var5.next();
            Object var6 = this.unknown.get(var4);
            var1.name(var4).value(var2, var6);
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

   public static final class Deserializer implements JsonDeserializer<SentryPackage> {
      public SentryPackage deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         String var5 = null;
         String var4 = null;
         HashMap var3 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var7 = var1.nextName();
            var7.hashCode();
            if (!var7.equals("name")) {
               if (!var7.equals("version")) {
                  HashMap var6 = var3;
                  if (var3 == null) {
                     var6 = new HashMap();
                  }

                  var1.nextUnknown(var2, var6, var7);
                  var3 = var6;
               } else {
                  var4 = var1.nextString();
               }
            } else {
               var5 = var1.nextString();
            }
         }

         var1.endObject();
         IllegalStateException var8;
         if (var5 != null) {
            if (var4 != null) {
               SentryPackage var9 = new SentryPackage(var5, var4);
               var9.setUnknown(var3);
               return var9;
            } else {
               var8 = new IllegalStateException("Missing required field \"version\"");
               var2.log(SentryLevel.ERROR, "Missing required field \"version\"", (Throwable)var8);
               throw var8;
            }
         } else {
            var8 = new IllegalStateException("Missing required field \"name\"");
            var2.log(SentryLevel.ERROR, "Missing required field \"name\"", (Throwable)var8);
            throw var8;
         }
      }
   }

   public static final class JsonKeys {
      public static final String NAME = "name";
      public static final String VERSION = "version";
   }
}
