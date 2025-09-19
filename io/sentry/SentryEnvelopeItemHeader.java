package io.sentry;

import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

public final class SentryEnvelopeItemHeader implements JsonSerializable, JsonUnknown {
   private final String attachmentType;
   private final String contentType;
   private final String fileName;
   private final Callable<Integer> getLength;
   private final int length;
   private final SentryItemType type;
   private Map<String, Object> unknown;

   public SentryEnvelopeItemHeader(SentryItemType var1, int var2, String var3, String var4, String var5) {
      this.type = (SentryItemType)Objects.requireNonNull(var1, "type is required");
      this.contentType = var3;
      this.length = var2;
      this.fileName = var4;
      this.getLength = null;
      this.attachmentType = var5;
   }

   SentryEnvelopeItemHeader(SentryItemType var1, Callable<Integer> var2, String var3, String var4) {
      this(var1, var2, var3, var4, (String)null);
   }

   SentryEnvelopeItemHeader(SentryItemType var1, Callable<Integer> var2, String var3, String var4, String var5) {
      this.type = (SentryItemType)Objects.requireNonNull(var1, "type is required");
      this.contentType = var3;
      this.length = -1;
      this.fileName = var4;
      this.getLength = var2;
      this.attachmentType = var5;
   }

   public String getAttachmentType() {
      return this.attachmentType;
   }

   public String getContentType() {
      return this.contentType;
   }

   public String getFileName() {
      return this.fileName;
   }

   public int getLength() {
      Callable var2 = this.getLength;
      if (var2 != null) {
         try {
            int var1 = (Integer)var2.call();
            return var1;
         } finally {
            ;
         }
      } else {
         return this.length;
      }
   }

   public SentryItemType getType() {
      return this.type;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.contentType != null) {
         var1.name("content_type").value(this.contentType);
      }

      if (this.fileName != null) {
         var1.name("filename").value(this.fileName);
      }

      var1.name("type").value(var2, this.type);
      if (this.attachmentType != null) {
         var1.name("attachment_type").value(this.attachmentType);
      }

      var1.name("length").value((long)this.getLength());
      Map var3 = this.unknown;
      if (var3 != null) {
         Iterator var5 = var3.keySet().iterator();

         while(var5.hasNext()) {
            String var6 = (String)var5.next();
            Object var4 = this.unknown.get(var6);
            var1.name(var6);
            var1.value(var2, var4);
         }
      }

      var1.endObject();
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public static final class Deserializer implements JsonDeserializer<SentryEnvelopeItemHeader> {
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

      public SentryEnvelopeItemHeader deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         HashMap var8 = null;
         SentryItemType var9 = null;
         String var7 = null;
         String var5 = var7;
         String var6 = var7;
         int var4 = 0;

         while(var1.peek() == JsonToken.NAME) {
            String var11 = var1.nextName();
            var11.hashCode();
            switch (var11) {
               case "length":
                  var4 = var1.nextInt();
                  break;
               case "filename":
                  var5 = var1.nextStringOrNull();
                  break;
               case "attachment_type":
                  var6 = var1.nextStringOrNull();
                  break;
               case "type":
                  var9 = (SentryItemType)var1.nextOrNull(var2, new SentryItemType.Deserializer());
                  break;
               case "content_type":
                  var7 = var1.nextStringOrNull();
                  break;
               default:
                  HashMap var10 = var8;
                  if (var8 == null) {
                     var10 = new HashMap();
                  }

                  var1.nextUnknown(var2, var10, var11);
                  var8 = var10;
            }
         }

         if (var9 != null) {
            SentryEnvelopeItemHeader var12 = new SentryEnvelopeItemHeader(var9, var4, var7, var5, var6);
            var12.setUnknown(var8);
            var1.endObject();
            return var12;
         } else {
            throw this.missingRequiredFieldException("type", var2);
         }
      }
   }

   public static final class JsonKeys {
      public static final String ATTACHMENT_TYPE = "attachment_type";
      public static final String CONTENT_TYPE = "content_type";
      public static final String FILENAME = "filename";
      public static final String LENGTH = "length";
      public static final String TYPE = "type";
   }
}
