package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer;
import io.sentry.JsonObjectReader;
import io.sentry.JsonObjectWriter;
import io.sentry.JsonSerializable;
import io.sentry.JsonUnknown;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class TransactionInfo implements JsonSerializable, JsonUnknown {
   private final String source;
   private Map<String, Object> unknown;

   public TransactionInfo(String var1) {
      this.source = var1;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.source != null) {
         var1.name("source").value(var2, this.source);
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

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public static final class Deserializer implements JsonDeserializer<TransactionInfo> {
      public TransactionInfo deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         String var4 = null;
         ConcurrentHashMap var3 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var6 = var1.nextName();
            var6.hashCode();
            if (!var6.equals("source")) {
               ConcurrentHashMap var5 = var3;
               if (var3 == null) {
                  var5 = new ConcurrentHashMap();
               }

               var1.nextUnknown(var2, var5, var6);
               var3 = var5;
            } else {
               var4 = var1.nextStringOrNull();
            }
         }

         TransactionInfo var7 = new TransactionInfo(var4);
         var7.setUnknown(var3);
         var1.endObject();
         return var7;
      }
   }

   public static final class JsonKeys {
      public static final String SOURCE = "source";
   }
}
