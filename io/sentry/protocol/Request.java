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

public final class Request implements JsonUnknown, JsonSerializable {
   private Long bodySize;
   private String cookies;
   private Object data;
   private Map<String, String> env;
   private String fragment;
   private Map<String, String> headers;
   private String method;
   private Map<String, String> other;
   private String queryString;
   private Map<String, Object> unknown;
   private String url;

   public Request() {
   }

   public Request(Request var1) {
      this.url = var1.url;
      this.cookies = var1.cookies;
      this.method = var1.method;
      this.queryString = var1.queryString;
      this.headers = CollectionUtils.newConcurrentHashMap(var1.headers);
      this.env = CollectionUtils.newConcurrentHashMap(var1.env);
      this.other = CollectionUtils.newConcurrentHashMap(var1.other);
      this.unknown = CollectionUtils.newConcurrentHashMap(var1.unknown);
      this.data = var1.data;
      this.fragment = var1.fragment;
      this.bodySize = var1.bodySize;
   }

   public Long getBodySize() {
      return this.bodySize;
   }

   public String getCookies() {
      return this.cookies;
   }

   public Object getData() {
      return this.data;
   }

   public Map<String, String> getEnvs() {
      return this.env;
   }

   public String getFragment() {
      return this.fragment;
   }

   public Map<String, String> getHeaders() {
      return this.headers;
   }

   public String getMethod() {
      return this.method;
   }

   public Map<String, String> getOthers() {
      return this.other;
   }

   public String getQueryString() {
      return this.queryString;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public String getUrl() {
      return this.url;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.url != null) {
         var1.name("url").value(this.url);
      }

      if (this.method != null) {
         var1.name("method").value(this.method);
      }

      if (this.queryString != null) {
         var1.name("query_string").value(this.queryString);
      }

      if (this.data != null) {
         var1.name("data").value(var2, this.data);
      }

      if (this.cookies != null) {
         var1.name("cookies").value(this.cookies);
      }

      if (this.headers != null) {
         var1.name("headers").value(var2, this.headers);
      }

      if (this.env != null) {
         var1.name("env").value(var2, this.env);
      }

      if (this.other != null) {
         var1.name("other").value(var2, this.other);
      }

      if (this.fragment != null) {
         var1.name("fragment").value(var2, this.fragment);
      }

      if (this.bodySize != null) {
         var1.name("body_size").value(var2, this.bodySize);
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

   public void setBodySize(Long var1) {
      this.bodySize = var1;
   }

   public void setCookies(String var1) {
      this.cookies = var1;
   }

   public void setData(Object var1) {
      this.data = var1;
   }

   public void setEnvs(Map<String, String> var1) {
      this.env = CollectionUtils.newConcurrentHashMap(var1);
   }

   public void setFragment(String var1) {
      this.fragment = var1;
   }

   public void setHeaders(Map<String, String> var1) {
      this.headers = CollectionUtils.newConcurrentHashMap(var1);
   }

   public void setMethod(String var1) {
      this.method = var1;
   }

   public void setOthers(Map<String, String> var1) {
      this.other = CollectionUtils.newConcurrentHashMap(var1);
   }

   public void setQueryString(String var1) {
      this.queryString = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public void setUrl(String var1) {
      this.url = var1;
   }

   public static final class Deserializer implements JsonDeserializer<Request> {
      public Request deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         Request var6 = new Request();
         ConcurrentHashMap var4 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var7 = var1.nextName();
            var7.hashCode();
            Map var5;
            switch (var7) {
               case "fragment":
                  var6.fragment = var1.nextStringOrNull();
                  break;
               case "method":
                  var6.method = var1.nextStringOrNull();
                  break;
               case "env":
                  var5 = (Map)var1.nextObjectOrNull();
                  if (var5 != null) {
                     var6.env = CollectionUtils.newConcurrentHashMap(var5);
                  }
                  break;
               case "url":
                  var6.url = var1.nextStringOrNull();
                  break;
               case "data":
                  var6.data = var1.nextObjectOrNull();
                  break;
               case "other":
                  var5 = (Map)var1.nextObjectOrNull();
                  if (var5 != null) {
                     var6.other = CollectionUtils.newConcurrentHashMap(var5);
                  }
                  break;
               case "headers":
                  var5 = (Map)var1.nextObjectOrNull();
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
               case "query_string":
                  var6.queryString = var1.nextStringOrNull();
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
      public static final String DATA = "data";
      public static final String ENV = "env";
      public static final String FRAGMENT = "fragment";
      public static final String HEADERS = "headers";
      public static final String METHOD = "method";
      public static final String OTHER = "other";
      public static final String QUERY_STRING = "query_string";
      public static final String URL = "url";
   }
}
