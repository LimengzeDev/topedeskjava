package io.sentry;

import io.sentry.vendor.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Writer;

public final class JsonObjectWriter extends JsonWriter {
   private final JsonObjectSerializer jsonObjectSerializer;

   public JsonObjectWriter(Writer var1, int var2) {
      super(var1);
      this.jsonObjectSerializer = new JsonObjectSerializer(var2);
   }

   public JsonObjectWriter name(String var1) throws IOException {
      super.name(var1);
      return this;
   }

   public JsonObjectWriter value(ILogger var1, Object var2) throws IOException {
      this.jsonObjectSerializer.serialize(this, var1, var2);
      return this;
   }
}
