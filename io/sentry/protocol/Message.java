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
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class Message implements JsonUnknown, JsonSerializable {
   private String formatted;
   private String message;
   private List<String> params;
   private Map<String, Object> unknown;

   public String getFormatted() {
      return this.formatted;
   }

   public String getMessage() {
      return this.message;
   }

   public List<String> getParams() {
      return this.params;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.formatted != null) {
         var1.name("formatted").value(this.formatted);
      }

      if (this.message != null) {
         var1.name("message").value(this.message);
      }

      List var3 = this.params;
      if (var3 != null && !var3.isEmpty()) {
         var1.name("params").value(var2, this.params);
      }

      Map var6 = this.unknown;
      if (var6 != null) {
         Iterator var5 = var6.keySet().iterator();

         while(var5.hasNext()) {
            String var4 = (String)var5.next();
            Object var7 = this.unknown.get(var4);
            var1.name(var4);
            var1.value(var2, var7);
         }
      }

      var1.endObject();
   }

   public void setFormatted(String var1) {
      this.formatted = var1;
   }

   public void setMessage(String var1) {
      this.message = var1;
   }

   public void setParams(List<String> var1) {
      this.params = CollectionUtils.newArrayList(var1);
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public static final class Deserializer implements JsonDeserializer<Message> {
      public Message deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         Message var6 = new Message();
         ConcurrentHashMap var4 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var7 = var1.nextName();
            var7.hashCode();
            switch (var7) {
               case "params":
                  List var5 = (List)var1.nextObjectOrNull();
                  if (var5 != null) {
                     var6.params = var5;
                  }
                  break;
               case "message":
                  var6.message = var1.nextStringOrNull();
                  break;
               case "formatted":
                  var6.formatted = var1.nextStringOrNull();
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
      public static final String FORMATTED = "formatted";
      public static final String MESSAGE = "message";
      public static final String PARAMS = "params";
   }
}
