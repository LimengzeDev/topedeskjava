package io.sentry.clientreport;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer;
import io.sentry.JsonObjectReader;
import io.sentry.JsonObjectWriter;
import io.sentry.JsonSerializable;
import io.sentry.JsonUnknown;
import io.sentry.SentryLevel;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class DiscardedEvent implements JsonUnknown, JsonSerializable {
   private final String category;
   private final Long quantity;
   private final String reason;
   private Map<String, Object> unknown;

   public DiscardedEvent(String var1, String var2, Long var3) {
      this.reason = var1;
      this.category = var2;
      this.quantity = var3;
   }

   public String getCategory() {
      return this.category;
   }

   public Long getQuantity() {
      return this.quantity;
   }

   public String getReason() {
      return this.reason;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      var1.name("reason").value(this.reason);
      var1.name("category").value(this.category);
      var1.name("quantity").value(this.quantity);
      Map var3 = this.unknown;
      if (var3 != null) {
         Iterator var4 = var3.keySet().iterator();

         while(var4.hasNext()) {
            String var5 = (String)var4.next();
            Object var6 = this.unknown.get(var5);
            var1.name(var5).value(var2, var6);
         }
      }

      var1.endObject();
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DiscardedEvent{reason='");
      var1.append(this.reason);
      var1.append('\'');
      var1.append(", category='");
      var1.append(this.category);
      var1.append('\'');
      var1.append(", quantity=");
      var1.append(this.quantity);
      var1.append('}');
      return var1.toString();
   }

   public static final class Deserializer implements JsonDeserializer<DiscardedEvent> {
      private Exception missingRequiredFieldException(String var1, ILogger var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Missing required field \"");
         var3.append(var1);
         var3.append("\"");
         String var5 = var3.toString();
         IllegalStateException var4 = new IllegalStateException(var5);
         var2.log(SentryLevel.ERROR, var5, (Throwable)var4);
         return var4;
      }

      public DiscardedEvent deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         String var7 = null;
         String var6 = null;
         Long var5 = null;
         Object var4 = var5;

         while(var1.peek() == JsonToken.NAME) {
            String var9 = var1.nextName();
            var9.hashCode();
            switch (var9) {
               case "quantity":
                  var5 = var1.nextLongOrNull();
                  break;
               case "reason":
                  var7 = var1.nextStringOrNull();
                  break;
               case "category":
                  var6 = var1.nextStringOrNull();
                  break;
               default:
                  Object var8 = var4;
                  if (var4 == null) {
                     var8 = new HashMap();
                  }

                  var1.nextUnknown(var2, (Map)var8, var9);
                  var4 = var8;
            }
         }

         var1.endObject();
         if (var7 != null) {
            if (var6 != null) {
               if (var5 != null) {
                  DiscardedEvent var10 = new DiscardedEvent(var7, var6, var5);
                  var10.setUnknown((Map)var4);
                  return var10;
               } else {
                  throw this.missingRequiredFieldException("quantity", var2);
               }
            } else {
               throw this.missingRequiredFieldException("category", var2);
            }
         } else {
            throw this.missingRequiredFieldException("reason", var2);
         }
      }
   }

   public static final class JsonKeys {
      public static final String CATEGORY = "category";
      public static final String QUANTITY = "quantity";
      public static final String REASON = "reason";
   }
}
