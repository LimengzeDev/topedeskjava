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

public final class SentryStackTrace implements JsonUnknown, JsonSerializable {
   private List<SentryStackFrame> frames;
   private Map<String, String> registers;
   private Boolean snapshot;
   private Map<String, Object> unknown;

   public SentryStackTrace() {
   }

   public SentryStackTrace(List<SentryStackFrame> var1) {
      this.frames = var1;
   }

   public List<SentryStackFrame> getFrames() {
      return this.frames;
   }

   public Map<String, String> getRegisters() {
      return this.registers;
   }

   public Boolean getSnapshot() {
      return this.snapshot;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.frames != null) {
         var1.name("frames").value(var2, this.frames);
      }

      if (this.registers != null) {
         var1.name("registers").value(var2, this.registers);
      }

      if (this.snapshot != null) {
         var1.name("snapshot").value(this.snapshot);
      }

      Map var3 = this.unknown;
      if (var3 != null) {
         Iterator var6 = var3.keySet().iterator();

         while(var6.hasNext()) {
            String var4 = (String)var6.next();
            Object var5 = this.unknown.get(var4);
            var1.name(var4);
            var1.value(var2, var5);
         }
      }

      var1.endObject();
   }

   public void setFrames(List<SentryStackFrame> var1) {
      this.frames = var1;
   }

   public void setRegisters(Map<String, String> var1) {
      this.registers = var1;
   }

   public void setSnapshot(Boolean var1) {
      this.snapshot = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public static final class Deserializer implements JsonDeserializer<SentryStackTrace> {
      public SentryStackTrace deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         SentryStackTrace var6 = new SentryStackTrace();
         var1.beginObject();
         ConcurrentHashMap var4 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var7 = var1.nextName();
            var7.hashCode();
            switch (var7) {
               case "frames":
                  var6.frames = var1.nextList(var2, new SentryStackFrame.Deserializer());
                  break;
               case "registers":
                  var6.registers = CollectionUtils.newConcurrentHashMap((Map)var1.nextObjectOrNull());
                  break;
               case "snapshot":
                  var6.snapshot = var1.nextBooleanOrNull();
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
      public static final String FRAMES = "frames";
      public static final String REGISTERS = "registers";
      public static final String SNAPSHOT = "snapshot";
   }
}
