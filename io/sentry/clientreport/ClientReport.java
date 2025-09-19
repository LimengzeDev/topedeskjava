package io.sentry.clientreport;

import io.sentry.DateUtils;
import io.sentry.ILogger;
import io.sentry.JsonDeserializer;
import io.sentry.JsonObjectReader;
import io.sentry.JsonObjectWriter;
import io.sentry.JsonSerializable;
import io.sentry.JsonUnknown;
import io.sentry.SentryLevel;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class ClientReport implements JsonUnknown, JsonSerializable {
   private final List<DiscardedEvent> discardedEvents;
   private final Date timestamp;
   private Map<String, Object> unknown;

   public ClientReport(Date var1, List<DiscardedEvent> var2) {
      this.timestamp = var1;
      this.discardedEvents = var2;
   }

   public List<DiscardedEvent> getDiscardedEvents() {
      return this.discardedEvents;
   }

   public Date getTimestamp() {
      return this.timestamp;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      var1.name("timestamp").value(DateUtils.getTimestamp(this.timestamp));
      var1.name("discarded_events").value(var2, this.discardedEvents);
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

   public static final class Deserializer implements JsonDeserializer<ClientReport> {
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

      public ClientReport deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         ArrayList var6 = new ArrayList();
         var1.beginObject();
         Date var4 = null;
         HashMap var3 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var7 = var1.nextName();
            var7.hashCode();
            if (!var7.equals("discarded_events")) {
               if (!var7.equals("timestamp")) {
                  HashMap var5 = var3;
                  if (var3 == null) {
                     var5 = new HashMap();
                  }

                  var1.nextUnknown(var2, var5, var7);
                  var3 = var5;
               } else {
                  var4 = var1.nextDateOrNull(var2);
               }
            } else {
               var6.addAll(var1.nextList(var2, new DiscardedEvent.Deserializer()));
            }
         }

         var1.endObject();
         if (var4 != null) {
            if (!var6.isEmpty()) {
               ClientReport var8 = new ClientReport(var4, var6);
               var8.setUnknown(var3);
               return var8;
            } else {
               throw this.missingRequiredFieldException("discarded_events", var2);
            }
         } else {
            throw this.missingRequiredFieldException("timestamp", var2);
         }
      }
   }

   public static final class JsonKeys {
      public static final String DISCARDED_EVENTS = "discarded_events";
      public static final String TIMESTAMP = "timestamp";
   }
}
