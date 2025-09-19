package io.sentry;

import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.Message;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryThread;
import io.sentry.util.CollectionUtils;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class SentryEvent extends SentryBaseEvent implements JsonUnknown, JsonSerializable {
   private DebugMeta debugMeta;
   private SentryValues<SentryException> exception;
   private List<String> fingerprint;
   private SentryLevel level;
   private String logger;
   private Message message;
   private Map<String, String> modules;
   private SentryValues<SentryThread> threads;
   private Date timestamp;
   private String transaction;
   private Map<String, Object> unknown;

   public SentryEvent() {
      this(new SentryId(), DateUtils.getCurrentDateTime());
   }

   SentryEvent(SentryId var1, Date var2) {
      super(var1);
      this.timestamp = var2;
   }

   public SentryEvent(Throwable var1) {
      this();
      this.throwable = var1;
   }

   public SentryEvent(Date var1) {
      this(new SentryId(), var1);
   }

   public DebugMeta getDebugMeta() {
      return this.debugMeta;
   }

   public List<SentryException> getExceptions() {
      SentryValues var1 = this.exception;
      List var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = var1.getValues();
      }

      return var2;
   }

   public List<String> getFingerprints() {
      return this.fingerprint;
   }

   public SentryLevel getLevel() {
      return this.level;
   }

   public String getLogger() {
      return this.logger;
   }

   public Message getMessage() {
      return this.message;
   }

   public String getModule(String var1) {
      Map var2 = this.modules;
      return var2 != null ? (String)var2.get(var1) : null;
   }

   Map<String, String> getModules() {
      return this.modules;
   }

   public List<SentryThread> getThreads() {
      SentryValues var1 = this.threads;
      return var1 != null ? var1.getValues() : null;
   }

   public Date getTimestamp() {
      return (Date)this.timestamp.clone();
   }

   public String getTransaction() {
      return this.transaction;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public boolean isCrashed() {
      SentryValues var1 = this.exception;
      if (var1 != null) {
         Iterator var3 = var1.getValues().iterator();

         while(var3.hasNext()) {
            SentryException var2 = (SentryException)var3.next();
            if (var2.getMechanism() != null && var2.getMechanism().isHandled() != null && !var2.getMechanism().isHandled()) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean isErrored() {
      SentryValues var2 = this.exception;
      boolean var1;
      if (var2 != null && !var2.getValues().isEmpty()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void removeModule(String var1) {
      Map var2 = this.modules;
      if (var2 != null) {
         var2.remove(var1);
      }

   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      var1.name("timestamp").value(var2, this.timestamp);
      if (this.message != null) {
         var1.name("message").value(var2, this.message);
      }

      if (this.logger != null) {
         var1.name("logger").value(this.logger);
      }

      SentryValues var3 = this.threads;
      if (var3 != null && !var3.getValues().isEmpty()) {
         var1.name("threads");
         var1.beginObject();
         var1.name("values").value(var2, this.threads.getValues());
         var1.endObject();
      }

      var3 = this.exception;
      if (var3 != null && !var3.getValues().isEmpty()) {
         var1.name("exception");
         var1.beginObject();
         var1.name("values").value(var2, this.exception.getValues());
         var1.endObject();
      }

      if (this.level != null) {
         var1.name("level").value(var2, this.level);
      }

      if (this.transaction != null) {
         var1.name("transaction").value(this.transaction);
      }

      if (this.fingerprint != null) {
         var1.name("fingerprint").value(var2, this.fingerprint);
      }

      if (this.modules != null) {
         var1.name("modules").value(var2, this.modules);
      }

      if (this.debugMeta != null) {
         var1.name("debug_meta").value(var2, this.debugMeta);
      }

      (new SentryBaseEvent.Serializer()).serialize(this, var1, var2);
      Map var6 = this.unknown;
      if (var6 != null) {
         Iterator var7 = var6.keySet().iterator();

         while(var7.hasNext()) {
            String var5 = (String)var7.next();
            Object var4 = this.unknown.get(var5);
            var1.name(var5);
            var1.value(var2, var4);
         }
      }

      var1.endObject();
   }

   public void setDebugMeta(DebugMeta var1) {
      this.debugMeta = var1;
   }

   public void setExceptions(List<SentryException> var1) {
      this.exception = new SentryValues(var1);
   }

   public void setFingerprints(List<String> var1) {
      ArrayList var2;
      if (var1 != null) {
         var2 = new ArrayList(var1);
      } else {
         var2 = null;
      }

      this.fingerprint = var2;
   }

   public void setLevel(SentryLevel var1) {
      this.level = var1;
   }

   public void setLogger(String var1) {
      this.logger = var1;
   }

   public void setMessage(Message var1) {
      this.message = var1;
   }

   public void setModule(String var1, String var2) {
      if (this.modules == null) {
         this.modules = new HashMap();
      }

      this.modules.put(var1, var2);
   }

   public void setModules(Map<String, String> var1) {
      this.modules = CollectionUtils.newHashMap(var1);
   }

   public void setThreads(List<SentryThread> var1) {
      this.threads = new SentryValues(var1);
   }

   public void setTransaction(String var1) {
      this.transaction = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public static final class Deserializer implements JsonDeserializer<SentryEvent> {
      public SentryEvent deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         SentryEvent var7 = new SentryEvent();
         SentryBaseEvent.Deserializer var6 = new SentryBaseEvent.Deserializer();
         ConcurrentHashMap var4 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var8 = var1.nextName();
            var8.hashCode();
            switch (var8) {
               case "debug_meta":
                  var7.debugMeta = (DebugMeta)var1.nextOrNull(var2, new DebugMeta.Deserializer());
                  break;
               case "fingerprint":
                  List var9 = (List)var1.nextObjectOrNull();
                  if (var9 != null) {
                     var7.fingerprint = var9;
                  }
                  break;
               case "threads":
                  var1.beginObject();
                  var1.nextName();
                  var7.threads = new SentryValues(var1.nextList(var2, new SentryThread.Deserializer()));
                  var1.endObject();
                  break;
               case "logger":
                  var7.logger = var1.nextStringOrNull();
                  break;
               case "timestamp":
                  Date var5 = var1.nextDateOrNull(var2);
                  if (var5 != null) {
                     var7.timestamp = var5;
                  }
                  break;
               case "level":
                  var7.level = (SentryLevel)var1.nextOrNull(var2, new SentryLevel.Deserializer());
                  break;
               case "message":
                  var7.message = (Message)var1.nextOrNull(var2, new Message.Deserializer());
                  break;
               case "modules":
                  var7.modules = CollectionUtils.newConcurrentHashMap((Map)var1.nextObjectOrNull());
                  break;
               case "exception":
                  var1.beginObject();
                  var1.nextName();
                  var7.exception = new SentryValues(var1.nextList(var2, new SentryException.Deserializer()));
                  var1.endObject();
                  break;
               case "transaction":
                  var7.transaction = var1.nextStringOrNull();
                  break;
               default:
                  if (!var6.deserializeValue(var7, var8, var1, var2)) {
                     ConcurrentHashMap var10 = var4;
                     if (var4 == null) {
                        var10 = new ConcurrentHashMap();
                     }

                     var1.nextUnknown(var2, var10, var8);
                     var4 = var10;
                  }
            }
         }

         var7.setUnknown(var4);
         var1.endObject();
         return var7;
      }
   }

   public static final class JsonKeys {
      public static final String DEBUG_META = "debug_meta";
      public static final String EXCEPTION = "exception";
      public static final String FINGERPRINT = "fingerprint";
      public static final String LEVEL = "level";
      public static final String LOGGER = "logger";
      public static final String MESSAGE = "message";
      public static final String MODULES = "modules";
      public static final String THREADS = "threads";
      public static final String TIMESTAMP = "timestamp";
      public static final String TRANSACTION = "transaction";
   }
}
