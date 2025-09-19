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
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class Mechanism implements JsonUnknown, JsonSerializable {
   private Map<String, Object> data;
   private String description;
   private Boolean handled;
   private String helpLink;
   private Map<String, Object> meta;
   private Boolean synthetic;
   private final transient Thread thread;
   private String type;
   private Map<String, Object> unknown;

   public Mechanism() {
      this((Thread)null);
   }

   public Mechanism(Thread var1) {
      this.thread = var1;
   }

   public Map<String, Object> getData() {
      return this.data;
   }

   public String getDescription() {
      return this.description;
   }

   public String getHelpLink() {
      return this.helpLink;
   }

   public Map<String, Object> getMeta() {
      return this.meta;
   }

   public Boolean getSynthetic() {
      return this.synthetic;
   }

   Thread getThread() {
      return this.thread;
   }

   public String getType() {
      return this.type;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public Boolean isHandled() {
      return this.handled;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.type != null) {
         var1.name("type").value(this.type);
      }

      if (this.description != null) {
         var1.name("description").value(this.description);
      }

      if (this.helpLink != null) {
         var1.name("help_link").value(this.helpLink);
      }

      if (this.handled != null) {
         var1.name("handled").value(this.handled);
      }

      if (this.meta != null) {
         var1.name("meta").value(var2, this.meta);
      }

      if (this.data != null) {
         var1.name("data").value(var2, this.data);
      }

      if (this.synthetic != null) {
         var1.name("synthetic").value(this.synthetic);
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

   public void setData(Map<String, Object> var1) {
      this.data = CollectionUtils.newHashMap(var1);
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public void setHandled(Boolean var1) {
      this.handled = var1;
   }

   public void setHelpLink(String var1) {
      this.helpLink = var1;
   }

   public void setMeta(Map<String, Object> var1) {
      this.meta = CollectionUtils.newHashMap(var1);
   }

   public void setSynthetic(Boolean var1) {
      this.synthetic = var1;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public static final class Deserializer implements JsonDeserializer<Mechanism> {
      public Mechanism deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         Mechanism var6 = new Mechanism();
         var1.beginObject();
         HashMap var4 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var7 = var1.nextName();
            var7.hashCode();
            switch (var7) {
               case "description":
                  var6.description = var1.nextStringOrNull();
                  break;
               case "data":
                  var6.data = CollectionUtils.newConcurrentHashMap((Map)var1.nextObjectOrNull());
                  break;
               case "meta":
                  var6.meta = CollectionUtils.newConcurrentHashMap((Map)var1.nextObjectOrNull());
                  break;
               case "type":
                  var6.type = var1.nextStringOrNull();
                  break;
               case "handled":
                  var6.handled = var1.nextBooleanOrNull();
                  break;
               case "synthetic":
                  var6.synthetic = var1.nextBooleanOrNull();
                  break;
               case "help_link":
                  var6.helpLink = var1.nextStringOrNull();
                  break;
               default:
                  HashMap var5 = var4;
                  if (var4 == null) {
                     var5 = new HashMap();
                  }

                  var1.nextUnknown(var2, var5, var7);
                  var4 = var5;
            }
         }

         var1.endObject();
         var6.setUnknown(var4);
         return var6;
      }
   }

   public static final class JsonKeys {
      public static final String DATA = "data";
      public static final String DESCRIPTION = "description";
      public static final String HANDLED = "handled";
      public static final String HELP_LINK = "help_link";
      public static final String META = "meta";
      public static final String SYNTHETIC = "synthetic";
      public static final String TYPE = "type";
   }
}
