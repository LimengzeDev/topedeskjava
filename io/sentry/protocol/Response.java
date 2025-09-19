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

public final class Response implements JsonUnknown, JsonSerializable {
   public static final String TYPE = "response";
   private Long bodySize;
   private String cookies;
   private Map<String, String> headers;
   private Integer statusCode;
   private Map<String, Object> unknown;

   public Response() {
   }

   public Response(Response var1) {
      this.cookies = var1.cookies;
      this.headers = CollectionUtils.newConcurrentHashMap(var1.headers);
      this.unknown = CollectionUtils.newConcurrentHashMap(var1.unknown);
      this.statusCode = var1.statusCode;
      this.bodySize = var1.bodySize;
   }

   public Long getBodySize() {
      return this.bodySize;
   }

   public String getCookies() {
      return this.cookies;
   }

   public Map<String, String> getHeaders() {
      return this.headers;
   }

   public Integer getStatusCode() {
      return this.statusCode;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.cookies != null) {
         var1.name("cookies").value(this.cookies);
      }

      if (this.headers != null) {
         var1.name("headers").value(var2, this.headers);
      }

      if (this.statusCode != null) {
         var1.name("status_code").value(var2, this.statusCode);
      }

      if (this.bodySize != null) {
         var1.name("body_size").value(var2, this.bodySize);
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

   public void setBodySize(Long var1) {
      this.bodySize = var1;
   }

   public void setCookies(String var1) {
      this.cookies = var1;
   }

   public void setHeaders(Map<String, String> var1) {
      this.headers = CollectionUtils.newConcurrentHashMap(var1);
   }

   public void setStatusCode(Integer var1) {
      this.statusCode = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public static final class Deserializer implements JsonDeserializer<Response> {
      public Response deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         Response var6 = new Response();
         ConcurrentHashMap var4 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var7 = var1.nextName();
            var7.hashCode();
            switch (var7) {
               case "status_code":
                  var6.statusCode = var1.nextIntegerOrNull();
                  break;
               case "headers":
                  Map var5 = (Map)var1.nextObjectOrNull();
                  if (var5 != null) {
                     var6.headers = CollectionUtils.newConcurrentHashMap(var5);
                  }
                  break;
               case "cookies":
                  var6.cookies = var1.nextStringOrNull();
                  break;
               case "body_size":
                  var6.bodySize = var1.nextLongOrNull();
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

   public static final class JsonKeys {
      public static final String BODY_SIZE = "body_size";
      public static final String COOKIES = "cookies";
      public static final String HEADERS = "headers";
      public static final String STATUS_CODE = "status_code";
   }
}
