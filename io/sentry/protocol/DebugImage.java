package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer;
import io.sentry.JsonObjectReader;
import io.sentry.JsonObjectWriter;
import io.sentry.JsonSerializable;
import io.sentry.JsonUnknown;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class DebugImage implements JsonUnknown, JsonSerializable {
   public static final String PROGUARD = "proguard";
   private String arch;
   private String codeFile;
   private String codeId;
   private String debugFile;
   private String debugId;
   private String imageAddr;
   private Long imageSize;
   private String type;
   private Map<String, Object> unknown;
   private String uuid;

   public String getArch() {
      return this.arch;
   }

   public String getCodeFile() {
      return this.codeFile;
   }

   public String getCodeId() {
      return this.codeId;
   }

   public String getDebugFile() {
      return this.debugFile;
   }

   public String getDebugId() {
      return this.debugId;
   }

   public String getImageAddr() {
      return this.imageAddr;
   }

   public Long getImageSize() {
      return this.imageSize;
   }

   public String getType() {
      return this.type;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public String getUuid() {
      return this.uuid;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.uuid != null) {
         var1.name("uuid").value(this.uuid);
      }

      if (this.type != null) {
         var1.name("type").value(this.type);
      }

      if (this.debugId != null) {
         var1.name("debug_id").value(this.debugId);
      }

      if (this.debugFile != null) {
         var1.name("debug_file").value(this.debugFile);
      }

      if (this.codeId != null) {
         var1.name("code_id").value(this.codeId);
      }

      if (this.codeFile != null) {
         var1.name("code_file").value(this.codeFile);
      }

      if (this.imageAddr != null) {
         var1.name("image_addr").value(this.imageAddr);
      }

      if (this.imageSize != null) {
         var1.name("image_size").value(this.imageSize);
      }

      if (this.arch != null) {
         var1.name("arch").value(this.arch);
      }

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

   public void setArch(String var1) {
      this.arch = var1;
   }

   public void setCodeFile(String var1) {
      this.codeFile = var1;
   }

   public void setCodeId(String var1) {
      this.codeId = var1;
   }

   public void setDebugFile(String var1) {
      this.debugFile = var1;
   }

   public void setDebugId(String var1) {
      this.debugId = var1;
   }

   public void setImageAddr(String var1) {
      this.imageAddr = var1;
   }

   public void setImageSize(long var1) {
      this.imageSize = var1;
   }

   public void setImageSize(Long var1) {
      this.imageSize = var1;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }

   public static final class Deserializer implements JsonDeserializer<DebugImage> {
      public DebugImage deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         DebugImage var6 = new DebugImage();
         var1.beginObject();
         HashMap var5 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var7 = var1.nextName();
            var7.hashCode();
            switch (var7) {
               case "debug_file":
                  var6.debugFile = var1.nextStringOrNull();
                  break;
               case "image_addr":
                  var6.imageAddr = var1.nextStringOrNull();
                  break;
               case "image_size":
                  var6.imageSize = var1.nextLongOrNull();
                  break;
               case "code_file":
                  var6.codeFile = var1.nextStringOrNull();
                  break;
               case "arch":
                  var6.arch = var1.nextStringOrNull();
                  break;
               case "type":
                  var6.type = var1.nextStringOrNull();
                  break;
               case "uuid":
                  var6.uuid = var1.nextStringOrNull();
                  break;
               case "debug_id":
                  var6.debugId = var1.nextStringOrNull();
                  break;
               case "code_id":
                  var6.codeId = var1.nextStringOrNull();
                  break;
               default:
                  HashMap var4 = var5;
                  if (var5 == null) {
                     var4 = new HashMap();
                  }

                  var1.nextUnknown(var2, var4, var7);
                  var5 = var4;
            }
         }

         var1.endObject();
         var6.setUnknown(var5);
         return var6;
      }
   }

   public static final class JsonKeys {
      public static final String ARCH = "arch";
      public static final String CODE_FILE = "code_file";
      public static final String CODE_ID = "code_id";
      public static final String DEBUG_FILE = "debug_file";
      public static final String DEBUG_ID = "debug_id";
      public static final String IMAGE_ADDR = "image_addr";
      public static final String IMAGE_SIZE = "image_size";
      public static final String TYPE = "type";
      public static final String UUID = "uuid";
   }
}
