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

public final class SentryThread implements JsonUnknown, JsonSerializable {
   private Boolean crashed;
   private Boolean current;
   private Boolean daemon;
   private Long id;
   private String name;
   private Integer priority;
   private SentryStackTrace stacktrace;
   private String state;
   private Map<String, Object> unknown;

   public Long getId() {
      return this.id;
   }

   public String getName() {
      return this.name;
   }

   public Integer getPriority() {
      return this.priority;
   }

   public SentryStackTrace getStacktrace() {
      return this.stacktrace;
   }

   public String getState() {
      return this.state;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public Boolean isCrashed() {
      return this.crashed;
   }

   public Boolean isCurrent() {
      return this.current;
   }

   public Boolean isDaemon() {
      return this.daemon;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.id != null) {
         var1.name("id").value(this.id);
      }

      if (this.priority != null) {
         var1.name("priority").value(this.priority);
      }

      if (this.name != null) {
         var1.name("name").value(this.name);
      }

      if (this.state != null) {
         var1.name("state").value(this.state);
      }

      if (this.crashed != null) {
         var1.name("crashed").value(this.crashed);
      }

      if (this.current != null) {
         var1.name("current").value(this.current);
      }

      if (this.daemon != null) {
         var1.name("daemon").value(this.daemon);
      }

      if (this.stacktrace != null) {
         var1.name("stacktrace").value(var2, this.stacktrace);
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

   public void setCrashed(Boolean var1) {
      this.crashed = var1;
   }

   public void setCurrent(Boolean var1) {
      this.current = var1;
   }

   public void setDaemon(Boolean var1) {
      this.daemon = var1;
   }

   public void setId(Long var1) {
      this.id = var1;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void setPriority(Integer var1) {
      this.priority = var1;
   }

   public void setStacktrace(SentryStackTrace var1) {
      this.stacktrace = var1;
   }

   public void setState(String var1) {
      this.state = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public static final class Deserializer implements JsonDeserializer<SentryThread> {
      public SentryThread deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         SentryThread var6 = new SentryThread();
         var1.beginObject();
         ConcurrentHashMap var4 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var7 = var1.nextName();
            var7.hashCode();
            switch (var7) {
               case "daemon":
                  var6.daemon = var1.nextBooleanOrNull();
                  break;
               case "priority":
                  var6.priority = var1.nextIntegerOrNull();
                  break;
               case "id":
                  var6.id = var1.nextLongOrNull();
                  break;
               case "name":
                  var6.name = var1.nextStringOrNull();
                  break;
               case "state":
                  var6.state = var1.nextStringOrNull();
                  break;
               case "crashed":
                  var6.crashed = var1.nextBooleanOrNull();
                  break;
               case "current":
                  var6.current = var1.nextBooleanOrNull();
                  break;
               case "stacktrace":
                  var6.stacktrace = (SentryStackTrace)var1.nextOrNull(var2, new SentryStackTrace.Deserializer());
                  break;
               default:
                  ConcurrentHashMap var5 = var4;
                  if (var4 == null) {
                     var5 = new ConcurrentHashMap();
                  }

                  var1.nextUnknown(var2, var5, var7);
                  var4 = var5;
            }
         }

         var6.setUnknown(var4);
         var1.endObject();
         return var6;
      }
   }

   public static final class JsonKeys {
      public static final String CRASHED = "crashed";
      public static final String CURRENT = "current";
      public static final String DAEMON = "daemon";
      public static final String ID = "id";
      public static final String NAME = "name";
      public static final String PRIORITY = "priority";
      public static final String STACKTRACE = "stacktrace";
      public static final String STATE = "state";
   }
}
