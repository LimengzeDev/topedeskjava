package io.sentry;

import java.io.IOException;
import java.util.Locale;

public enum SentryLevel implements JsonSerializable {
   private static final SentryLevel[] $VALUES;
   DEBUG,
   ERROR,
   FATAL,
   INFO,
   WARNING;

   static {
      SentryLevel var1 = new SentryLevel("DEBUG", 0);
      DEBUG = var1;
      SentryLevel var3 = new SentryLevel("INFO", 1);
      INFO = var3;
      SentryLevel var2 = new SentryLevel("WARNING", 2);
      WARNING = var2;
      SentryLevel var4 = new SentryLevel("ERROR", 3);
      ERROR = var4;
      SentryLevel var0 = new SentryLevel("FATAL", 4);
      FATAL = var0;
      $VALUES = new SentryLevel[]{var1, var3, var2, var4, var0};
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.value(this.name().toLowerCase(Locale.ROOT));
   }

   static final class Deserializer implements JsonDeserializer<SentryLevel> {
      public SentryLevel deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         return SentryLevel.valueOf(var1.nextString().toUpperCase(Locale.ROOT));
      }
   }
}
