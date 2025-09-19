package io.sentry;

import io.sentry.vendor.gson.stream.JsonReader;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

public final class JsonObjectReader extends JsonReader {
   public JsonObjectReader(Reader var1) {
      super(var1);
   }

   public Boolean nextBooleanOrNull() throws IOException {
      if (this.peek() == JsonToken.NULL) {
         this.nextNull();
         return null;
      } else {
         return this.nextBoolean();
      }
   }

   public Date nextDateOrNull(ILogger var1) throws IOException {
      if (this.peek() == JsonToken.NULL) {
         this.nextNull();
         return null;
      } else {
         String var2 = this.nextString();

         try {
            Date var3 = DateUtils.getDateTime(var2);
            return var3;
         } catch (Exception var5) {
            var1.log(SentryLevel.DEBUG, "Error when deserializing UTC timestamp format, it might be millis timestamp format.", (Throwable)var5);

            try {
               Date var6 = DateUtils.getDateTimeWithMillisPrecision(var2);
               return var6;
            } catch (Exception var4) {
               var1.log(SentryLevel.ERROR, "Error when deserializing millis timestamp format.", (Throwable)var4);
               return null;
            }
         }
      }
   }

   public Double nextDoubleOrNull() throws IOException {
      if (this.peek() == JsonToken.NULL) {
         this.nextNull();
         return null;
      } else {
         return this.nextDouble();
      }
   }

   public Float nextFloat() throws IOException {
      return (float)this.nextDouble();
   }

   public Float nextFloatOrNull() throws IOException {
      if (this.peek() == JsonToken.NULL) {
         this.nextNull();
         return null;
      } else {
         return this.nextFloat();
      }
   }

   public Integer nextIntegerOrNull() throws IOException {
      if (this.peek() == JsonToken.NULL) {
         this.nextNull();
         return null;
      } else {
         return this.nextInt();
      }
   }

   public <T> List<T> nextList(ILogger var1, JsonDeserializer<T> var2) throws IOException {
      if (this.peek() == JsonToken.NULL) {
         this.nextNull();
         return null;
      } else {
         this.beginArray();
         ArrayList var3 = new ArrayList();

         do {
            try {
               var3.add(var2.deserialize(this, var1));
            } catch (Exception var5) {
               var1.log(SentryLevel.ERROR, "Failed to deserialize object in list.", (Throwable)var5);
            }
         } while(this.peek() == JsonToken.BEGIN_OBJECT);

         this.endArray();
         return var3;
      }
   }

   public Long nextLongOrNull() throws IOException {
      if (this.peek() == JsonToken.NULL) {
         this.nextNull();
         return null;
      } else {
         return this.nextLong();
      }
   }

   public <T> Map<String, T> nextMapOrNull(ILogger var1, JsonDeserializer<T> var2) throws IOException {
      if (this.peek() == JsonToken.NULL) {
         this.nextNull();
         return null;
      } else {
         this.beginObject();
         HashMap var3 = new HashMap();

         do {
            try {
               var3.put(this.nextName(), var2.deserialize(this, var1));
            } catch (Exception var5) {
               var1.log(SentryLevel.ERROR, "Failed to deserialize object in map.", (Throwable)var5);
            }
         } while(this.peek() == JsonToken.BEGIN_OBJECT || this.peek() == JsonToken.NAME);

         this.endObject();
         return var3;
      }
   }

   public Object nextObjectOrNull() throws IOException {
      return (new JsonObjectDeserializer()).deserialize(this);
   }

   public <T> T nextOrNull(ILogger var1, JsonDeserializer<T> var2) throws Exception {
      if (this.peek() == JsonToken.NULL) {
         this.nextNull();
         return null;
      } else {
         return var2.deserialize(this, var1);
      }
   }

   public String nextStringOrNull() throws IOException {
      if (this.peek() == JsonToken.NULL) {
         this.nextNull();
         return null;
      } else {
         return this.nextString();
      }
   }

   public TimeZone nextTimeZoneOrNull(ILogger var1) throws IOException {
      if (this.peek() == JsonToken.NULL) {
         this.nextNull();
         return null;
      } else {
         try {
            TimeZone var2 = TimeZone.getTimeZone(this.nextString());
            return var2;
         } catch (Exception var3) {
            var1.log(SentryLevel.ERROR, "Error when deserializing TimeZone", (Throwable)var3);
            return null;
         }
      }
   }

   public void nextUnknown(ILogger var1, Map<String, Object> var2, String var3) {
      try {
         var2.put(var3, this.nextObjectOrNull());
      } catch (Exception var4) {
         var1.log(SentryLevel.ERROR, var4, "Error deserializing unknown key: %s", var3);
      }

   }
}
