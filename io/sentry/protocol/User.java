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

public final class User implements JsonUnknown, JsonSerializable {
   private Map<String, String> data;
   private String email;
   private String id;
   private String ipAddress;
   private String segment;
   private Map<String, Object> unknown;
   private String username;

   public User() {
   }

   public User(User var1) {
      this.email = var1.email;
      this.username = var1.username;
      this.id = var1.id;
      this.ipAddress = var1.ipAddress;
      this.segment = var1.segment;
      this.data = CollectionUtils.newConcurrentHashMap(var1.data);
      this.unknown = CollectionUtils.newConcurrentHashMap(var1.unknown);
   }

   public Map<String, String> getData() {
      return this.data;
   }

   public String getEmail() {
      return this.email;
   }

   public String getId() {
      return this.id;
   }

   public String getIpAddress() {
      return this.ipAddress;
   }

   @Deprecated
   public Map<String, String> getOthers() {
      return this.getData();
   }

   public String getSegment() {
      return this.segment;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public String getUsername() {
      return this.username;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.email != null) {
         var1.name("email").value(this.email);
      }

      if (this.id != null) {
         var1.name("id").value(this.id);
      }

      if (this.username != null) {
         var1.name("username").value(this.username);
      }

      if (this.segment != null) {
         var1.name("segment").value(this.segment);
      }

      if (this.ipAddress != null) {
         var1.name("ip_address").value(this.ipAddress);
      }

      if (this.data != null) {
         var1.name("data").value(var2, this.data);
      }

      Map var3 = this.unknown;
      if (var3 != null) {
         Iterator var6 = var3.keySet().iterator();

         while(var6.hasNext()) {
            String var5 = (String)var6.next();
            Object var4 = this.unknown.get(var5);
            var1.name(var5);
            var1.value(var2, var4);
         }
      }

      var1.endObject();
   }

   public void setData(Map<String, String> var1) {
      this.data = CollectionUtils.newConcurrentHashMap(var1);
   }

   public void setEmail(String var1) {
      this.email = var1;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public void setIpAddress(String var1) {
      this.ipAddress = var1;
   }

   @Deprecated
   public void setOthers(Map<String, String> var1) {
      this.setData(var1);
   }

   public void setSegment(String var1) {
      this.segment = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public void setUsername(String var1) {
      this.username = var1;
   }

   public static final class Deserializer implements JsonDeserializer<User> {
      public User deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         User var6 = new User();
         ConcurrentHashMap var5 = null;

         while(true) {
            while(var1.peek() == JsonToken.NAME) {
               String var7 = var1.nextName();
               var7.hashCode();
               switch (var7) {
                  case "username":
                     var6.username = var1.nextStringOrNull();
                     break;
                  case "id":
                     var6.id = var1.nextStringOrNull();
                     break;
                  case "data":
                     var6.data = CollectionUtils.newConcurrentHashMap((Map)var1.nextObjectOrNull());
                     break;
                  case "email":
                     var6.email = var1.nextStringOrNull();
                     break;
                  case "other":
                     if (var6.data == null || var6.data.isEmpty()) {
                        var6.data = CollectionUtils.newConcurrentHashMap((Map)var1.nextObjectOrNull());
                     }
                     break;
                  case "ip_address":
                     var6.ipAddress = var1.nextStringOrNull();
                     break;
                  case "segment":
                     var6.segment = var1.nextStringOrNull();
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
   }

   public static final class JsonKeys {
      public static final String DATA = "data";
      public static final String EMAIL = "email";
      public static final String ID = "id";
      public static final String IP_ADDRESS = "ip_address";
      public static final String OTHER = "other";
      public static final String SEGMENT = "segment";
      public static final String USERNAME = "username";
   }
}
