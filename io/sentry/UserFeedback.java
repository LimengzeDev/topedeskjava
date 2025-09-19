package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class UserFeedback implements JsonUnknown, JsonSerializable {
   private String comments;
   private String email;
   private final SentryId eventId;
   private String name;
   private Map<String, Object> unknown;

   public UserFeedback(SentryId var1) {
      this(var1, (String)null, (String)null, (String)null);
   }

   public UserFeedback(SentryId var1, String var2, String var3, String var4) {
      this.eventId = var1;
      this.name = var2;
      this.email = var3;
      this.comments = var4;
   }

   public String getComments() {
      return this.comments;
   }

   public String getEmail() {
      return this.email;
   }

   public SentryId getEventId() {
      return this.eventId;
   }

   public String getName() {
      return this.name;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      var1.name("event_id");
      this.eventId.serialize(var1, var2);
      if (this.name != null) {
         var1.name("name").value(this.name);
      }

      if (this.email != null) {
         var1.name("email").value(this.email);
      }

      if (this.comments != null) {
         var1.name("comments").value(this.comments);
      }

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

   public void setComments(String var1) {
      this.comments = var1;
   }

   public void setEmail(String var1) {
      this.email = var1;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("UserFeedback{eventId=");
      var1.append(this.eventId);
      var1.append(", name='");
      var1.append(this.name);
      var1.append('\'');
      var1.append(", email='");
      var1.append(this.email);
      var1.append('\'');
      var1.append(", comments='");
      var1.append(this.comments);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }

   public static final class Deserializer implements JsonDeserializer<UserFeedback> {
      public UserFeedback deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         SentryId var8 = null;
         String var7 = null;
         String var6 = null;
         String var4 = var6;
         Object var5 = var6;

         while(var1.peek() == JsonToken.NAME) {
            String var10 = var1.nextName();
            var10.hashCode();
            switch (var10) {
               case "comments":
                  var4 = var1.nextStringOrNull();
                  break;
               case "name":
                  var7 = var1.nextStringOrNull();
                  break;
               case "email":
                  var6 = var1.nextStringOrNull();
                  break;
               case "event_id":
                  var8 = (new SentryId.Deserializer()).deserialize(var1, var2);
                  break;
               default:
                  Object var9 = var5;
                  if (var5 == null) {
                     var9 = new HashMap();
                  }

                  var1.nextUnknown(var2, (Map)var9, var10);
                  var5 = var9;
            }
         }

         var1.endObject();
         if (var8 != null) {
            UserFeedback var12 = new UserFeedback(var8, var7, var6, var4);
            var12.setUnknown((Map)var5);
            return var12;
         } else {
            IllegalStateException var11 = new IllegalStateException("Missing required field \"event_id\"");
            var2.log(SentryLevel.ERROR, "Missing required field \"event_id\"", (Throwable)var11);
            throw var11;
         }
      }
   }

   public static final class JsonKeys {
      public static final String COMMENTS = "comments";
      public static final String EMAIL = "email";
      public static final String EVENT_ID = "event_id";
      public static final String NAME = "name";
   }
}
