package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class TraceContext implements JsonUnknown, JsonSerializable {
   private final String environment;
   private final String publicKey;
   private final String release;
   private final String sampleRate;
   private final SentryId traceId;
   private final String transaction;
   private Map<String, Object> unknown;
   private final String userId;
   private final String userSegment;

   TraceContext(SentryId var1, String var2) {
      this(var1, var2, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null);
   }

   TraceContext(SentryId var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8) {
      this.traceId = var1;
      this.publicKey = var2;
      this.release = var3;
      this.environment = var4;
      this.userId = var5;
      this.userSegment = var6;
      this.transaction = var7;
      this.sampleRate = var8;
   }

   private static String getUserId(SentryOptions var0, User var1) {
      return var0.isSendDefaultPii() && var1 != null ? var1.getId() : null;
   }

   public String getEnvironment() {
      return this.environment;
   }

   public String getPublicKey() {
      return this.publicKey;
   }

   public String getRelease() {
      return this.release;
   }

   public String getSampleRate() {
      return this.sampleRate;
   }

   public SentryId getTraceId() {
      return this.traceId;
   }

   public String getTransaction() {
      return this.transaction;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public String getUserId() {
      return this.userId;
   }

   public String getUserSegment() {
      return this.userSegment;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      var1.name("trace_id").value(var2, this.traceId);
      var1.name("public_key").value(this.publicKey);
      if (this.release != null) {
         var1.name("release").value(this.release);
      }

      if (this.environment != null) {
         var1.name("environment").value(this.environment);
      }

      if (this.userId != null) {
         var1.name("user_id").value(this.userId);
      }

      if (this.userSegment != null) {
         var1.name("user_segment").value(this.userSegment);
      }

      if (this.transaction != null) {
         var1.name("transaction").value(this.transaction);
      }

      if (this.sampleRate != null) {
         var1.name("sample_rate").value(this.sampleRate);
      }

      Map var3 = this.unknown;
      if (var3 != null) {
         Iterator var5 = var3.keySet().iterator();

         while(var5.hasNext()) {
            String var4 = (String)var5.next();
            Object var6 = this.unknown.get(var4);
            var1.name(var4);
            var1.value(var2, var6);
         }
      }

      var1.endObject();
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public static final class Deserializer implements JsonDeserializer<TraceContext> {
      private Exception missingRequiredFieldException(String var1, ILogger var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Missing required field \"");
         var3.append(var1);
         var3.append("\"");
         var1 = var3.toString();
         IllegalStateException var4 = new IllegalStateException(var1);
         var2.log(SentryLevel.ERROR, var1, (Throwable)var4);
         return var4;
      }

      public TraceContext deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         TraceContextUser var14 = null;
         String var15 = null;
         SentryId var13 = null;
         Object var6 = var13;
         Object var8 = var13;
         Object var9 = var13;
         Object var10 = var13;
         Object var5 = var13;
         Object var11 = var13;
         Object var12 = var13;
         String var4 = var15;

         while(var1.peek() == JsonToken.NAME) {
            var15 = var1.nextName();
            var15.hashCode();
            switch (var15) {
               case "user_segment":
                  var6 = var1.nextStringOrNull();
                  break;
               case "user_id":
                  var4 = var1.nextStringOrNull();
                  break;
               case "environment":
                  var8 = var1.nextStringOrNull();
                  break;
               case "user":
                  var14 = (TraceContextUser)var1.nextOrNull(var2, new TraceContextUser.Deserializer());
                  break;
               case "sample_rate":
                  var10 = var1.nextStringOrNull();
                  break;
               case "release":
                  var11 = var1.nextStringOrNull();
                  break;
               case "trace_id":
                  var13 = (new SentryId.Deserializer()).deserialize(var1, var2);
                  break;
               case "public_key":
                  var12 = var1.nextString();
                  break;
               case "transaction":
                  var9 = var1.nextStringOrNull();
                  break;
               default:
                  Object var7 = var5;
                  if (var5 == null) {
                     var7 = new ConcurrentHashMap();
                  }

                  var1.nextUnknown(var2, (Map)var7, var15);
                  var5 = var7;
            }
         }

         if (var13 != null) {
            if (var12 == null) {
               throw this.missingRequiredFieldException("public_key", var2);
            } else {
               Object var17;
               String var19;
               label82: {
                  var19 = var4;
                  if (var14 != null) {
                     String var16 = var4;
                     if (var4 == null) {
                        var16 = var14.getId();
                     }

                     var19 = var16;
                     if (var6 == null) {
                        var4 = var14.getSegment();
                        var19 = var16;
                        var17 = var4;
                        break label82;
                     }
                  }

                  var17 = var6;
               }

               TraceContext var18 = new TraceContext(var13, (String)var12, (String)var11, (String)var8, var19, (String)var17, (String)var9, (String)var10);
               var18.setUnknown((Map)var5);
               var1.endObject();
               return var18;
            }
         } else {
            throw this.missingRequiredFieldException("trace_id", var2);
         }
      }
   }

   public static final class JsonKeys {
      public static final String ENVIRONMENT = "environment";
      public static final String PUBLIC_KEY = "public_key";
      public static final String RELEASE = "release";
      public static final String SAMPLE_RATE = "sample_rate";
      public static final String TRACE_ID = "trace_id";
      public static final String TRANSACTION = "transaction";
      public static final String USER = "user";
      public static final String USER_ID = "user_id";
      public static final String USER_SEGMENT = "user_segment";
   }

   @Deprecated
   private static final class TraceContextUser implements JsonUnknown {
      private String id;
      private String segment;
      private Map<String, Object> unknown;

      private TraceContextUser(String var1, String var2) {
         this.id = var1;
         this.segment = var2;
      }

      // $FF: synthetic method
      TraceContextUser(String var1, String var2, Object var3) {
         this(var1, var2);
      }

      public String getId() {
         return this.id;
      }

      public String getSegment() {
         return this.segment;
      }

      public Map<String, Object> getUnknown() {
         return this.unknown;
      }

      public void setUnknown(Map<String, Object> var1) {
         this.unknown = var1;
      }

      public static final class Deserializer implements JsonDeserializer<TraceContextUser> {
         public TraceContextUser deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
            var1.beginObject();
            String var5 = null;
            String var4 = null;
            Object var3 = var4;

            while(var1.peek() == JsonToken.NAME) {
               String var7 = var1.nextName();
               var7.hashCode();
               if (!var7.equals("id")) {
                  if (!var7.equals("segment")) {
                     Object var6 = var3;
                     if (var3 == null) {
                        var6 = new ConcurrentHashMap();
                     }

                     var1.nextUnknown(var2, (Map)var6, var7);
                     var3 = var6;
                  } else {
                     var4 = var1.nextStringOrNull();
                  }
               } else {
                  var5 = var1.nextStringOrNull();
               }
            }

            TraceContextUser var8 = new TraceContextUser(var5, var4);
            var8.setUnknown((Map)var3);
            var1.endObject();
            return var8;
         }
      }

      public static final class JsonKeys {
         public static final String ID = "id";
         public static final String SEGMENT = "segment";
      }
   }
}
