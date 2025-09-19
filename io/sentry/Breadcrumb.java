package io.sentry;

import io.sentry.util.CollectionUtils;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class Breadcrumb implements JsonUnknown, JsonSerializable {
   private String category;
   private Map<String, Object> data;
   private SentryLevel level;
   private String message;
   private final Date timestamp;
   private String type;
   private Map<String, Object> unknown;

   public Breadcrumb() {
      this(DateUtils.getCurrentDateTime());
   }

   Breadcrumb(Breadcrumb var1) {
      this.data = new ConcurrentHashMap();
      this.timestamp = var1.timestamp;
      this.message = var1.message;
      this.type = var1.type;
      this.category = var1.category;
      Map var2 = CollectionUtils.newConcurrentHashMap(var1.data);
      if (var2 != null) {
         this.data = var2;
      }

      this.unknown = CollectionUtils.newConcurrentHashMap(var1.unknown);
      this.level = var1.level;
   }

   public Breadcrumb(String var1) {
      this();
      this.message = var1;
   }

   public Breadcrumb(Date var1) {
      this.data = new ConcurrentHashMap();
      this.timestamp = var1;
   }

   public static Breadcrumb debug(String var0) {
      Breadcrumb var1 = new Breadcrumb();
      var1.setType("debug");
      var1.setMessage(var0);
      var1.setLevel(SentryLevel.DEBUG);
      return var1;
   }

   public static Breadcrumb error(String var0) {
      Breadcrumb var1 = new Breadcrumb();
      var1.setType("error");
      var1.setMessage(var0);
      var1.setLevel(SentryLevel.ERROR);
      return var1;
   }

   public static Breadcrumb http(String var0, String var1) {
      Breadcrumb var2 = new Breadcrumb();
      var2.setType("http");
      var2.setCategory("http");
      var2.setData("url", var0);
      var2.setData("method", var1.toUpperCase(Locale.ROOT));
      return var2;
   }

   public static Breadcrumb http(String var0, String var1, Integer var2) {
      Breadcrumb var3 = http(var0, var1);
      if (var2 != null) {
         var3.setData("status_code", var2);
      }

      return var3;
   }

   public static Breadcrumb info(String var0) {
      Breadcrumb var1 = new Breadcrumb();
      var1.setType("info");
      var1.setMessage(var0);
      var1.setLevel(SentryLevel.INFO);
      return var1;
   }

   public static Breadcrumb navigation(String var0, String var1) {
      Breadcrumb var2 = new Breadcrumb();
      var2.setCategory("navigation");
      var2.setType("navigation");
      var2.setData("from", var0);
      var2.setData("to", var1);
      return var2;
   }

   public static Breadcrumb query(String var0) {
      Breadcrumb var1 = new Breadcrumb();
      var1.setType("query");
      var1.setMessage(var0);
      return var1;
   }

   public static Breadcrumb transaction(String var0) {
      Breadcrumb var1 = new Breadcrumb();
      var1.setType("default");
      var1.setCategory("sentry.transaction");
      var1.setMessage(var0);
      return var1;
   }

   public static Breadcrumb ui(String var0, String var1) {
      Breadcrumb var2 = new Breadcrumb();
      var2.setType("default");
      StringBuilder var3 = new StringBuilder();
      var3.append("ui.");
      var3.append(var0);
      var2.setCategory(var3.toString());
      var2.setMessage(var1);
      return var2;
   }

   public static Breadcrumb user(String var0, String var1) {
      Breadcrumb var2 = new Breadcrumb();
      var2.setType("user");
      var2.setCategory(var0);
      var2.setMessage(var1);
      return var2;
   }

   public static Breadcrumb userInteraction(String var0, String var1, String var2) {
      return userInteraction(var0, var1, var2, Collections.emptyMap());
   }

   public static Breadcrumb userInteraction(String var0, String var1, String var2, Map<String, Object> var3) {
      Breadcrumb var4 = new Breadcrumb();
      var4.setType("user");
      StringBuilder var5 = new StringBuilder();
      var5.append("ui.");
      var5.append(var0);
      var4.setCategory(var5.toString());
      if (var1 != null) {
         var4.setData("view.id", var1);
      }

      if (var2 != null) {
         var4.setData("view.class", var2);
      }

      Iterator var6 = var3.entrySet().iterator();

      while(var6.hasNext()) {
         Map.Entry var7 = (Map.Entry)var6.next();
         var4.getData().put((String)var7.getKey(), var7.getValue());
      }

      var4.setLevel(SentryLevel.INFO);
      return var4;
   }

   public String getCategory() {
      return this.category;
   }

   public Object getData(String var1) {
      return this.data.get(var1);
   }

   public Map<String, Object> getData() {
      return this.data;
   }

   public SentryLevel getLevel() {
      return this.level;
   }

   public String getMessage() {
      return this.message;
   }

   public Date getTimestamp() {
      return (Date)this.timestamp.clone();
   }

   public String getType() {
      return this.type;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public void removeData(String var1) {
      this.data.remove(var1);
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      var1.name("timestamp").value(var2, this.timestamp);
      if (this.message != null) {
         var1.name("message").value(this.message);
      }

      if (this.type != null) {
         var1.name("type").value(this.type);
      }

      var1.name("data").value(var2, this.data);
      if (this.category != null) {
         var1.name("category").value(this.category);
      }

      if (this.level != null) {
         var1.name("level").value(var2, this.level);
      }

      Map var3 = this.unknown;
      if (var3 != null) {
         Iterator var5 = var3.keySet().iterator();

         while(var5.hasNext()) {
            String var6 = (String)var5.next();
            Object var4 = this.unknown.get(var6);
            var1.name(var6);
            var1.value(var2, var4);
         }
      }

      var1.endObject();
   }

   public void setCategory(String var1) {
      this.category = var1;
   }

   public void setData(String var1, Object var2) {
      this.data.put(var1, var2);
   }

   public void setLevel(SentryLevel var1) {
      this.level = var1;
   }

   public void setMessage(String var1) {
      this.message = var1;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public static final class Deserializer implements JsonDeserializer<Breadcrumb> {
      public Breadcrumb deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         Date var10 = DateUtils.getCurrentDateTime();
         Object var9 = new ConcurrentHashMap();
         String var8 = null;
         String var7 = null;
         String var6 = null;
         Object var4 = var6;
         Object var5 = var6;

         while(true) {
            Object var12 = var4;
            if (var1.peek() != JsonToken.NAME) {
               Breadcrumb var14 = new Breadcrumb(var10);
               var14.message = var8;
               var14.type = var7;
               var14.data = (Map)var9;
               var14.category = var6;
               var14.level = (SentryLevel)var4;
               var14.setUnknown((Map)var5);
               var1.endObject();
               return var14;
            }

            String var15 = var1.nextName();
            var15.hashCode();
            switch (var15) {
               case "data":
                  Map var17 = CollectionUtils.newConcurrentHashMap((Map)var1.nextObjectOrNull());
                  var4 = var12;
                  if (var17 != null) {
                     var9 = var17;
                     var4 = var12;
                  }
                  break;
               case "type":
                  var7 = var1.nextStringOrNull();
                  var4 = var12;
                  break;
               case "category":
                  var6 = var1.nextStringOrNull();
                  var4 = var12;
                  break;
               case "timestamp":
                  Date var11 = var1.nextDateOrNull(var2);
                  var4 = var12;
                  if (var11 != null) {
                     var10 = var11;
                     var4 = var12;
                  }
                  break;
               case "level":
                  try {
                     SentryLevel.Deserializer var16 = new SentryLevel.Deserializer();
                     var4 = var16.deserialize(var1, var2);
                  } catch (Exception var13) {
                     var2.log(SentryLevel.ERROR, var13, "Error when deserializing SentryLevel");
                     var4 = var12;
                  }
                  break;
               case "message":
                  var8 = var1.nextStringOrNull();
                  var4 = var12;
                  break;
               default:
                  Object var18 = var5;
                  if (var5 == null) {
                     var18 = new ConcurrentHashMap();
                  }

                  var1.nextUnknown(var2, (Map)var18, var15);
                  var4 = var12;
                  var5 = var18;
            }
         }
      }
   }

   public static final class JsonKeys {
      public static final String CATEGORY = "category";
      public static final String DATA = "data";
      public static final String LEVEL = "level";
      public static final String MESSAGE = "message";
      public static final String TIMESTAMP = "timestamp";
      public static final String TYPE = "type";
   }
}
