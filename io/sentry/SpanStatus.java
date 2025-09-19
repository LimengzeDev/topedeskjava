package io.sentry;

import java.io.IOException;
import java.util.Locale;

public enum SpanStatus implements JsonSerializable {
   private static final SpanStatus[] $VALUES;
   ABORTED,
   ALREADY_EXISTS,
   CANCELLED,
   DATA_LOSS,
   DEADLINE_EXCEEDED,
   FAILED_PRECONDITION,
   INTERNAL_ERROR,
   INVALID_ARGUMENT,
   NOT_FOUND,
   OK,
   OUT_OF_RANGE,
   PERMISSION_DENIED,
   RESOURCE_EXHAUSTED,
   UNAUTHENTICATED,
   UNAVAILABLE,
   UNIMPLEMENTED,
   UNKNOWN,
   UNKNOWN_ERROR;

   private final int maxHttpStatusCode;
   private final int minHttpStatusCode;

   static {
      SpanStatus var2 = new SpanStatus("OK", 0, 200, 299);
      OK = var2;
      SpanStatus var9 = new SpanStatus("CANCELLED", 1, 499);
      CANCELLED = var9;
      SpanStatus var1 = new SpanStatus("INTERNAL_ERROR", 2, 500);
      INTERNAL_ERROR = var1;
      SpanStatus var17 = new SpanStatus("UNKNOWN", 3, 500);
      UNKNOWN = var17;
      SpanStatus var10 = new SpanStatus("UNKNOWN_ERROR", 4, 500);
      UNKNOWN_ERROR = var10;
      SpanStatus var12 = new SpanStatus("INVALID_ARGUMENT", 5, 400);
      INVALID_ARGUMENT = var12;
      SpanStatus var4 = new SpanStatus("DEADLINE_EXCEEDED", 6, 504);
      DEADLINE_EXCEEDED = var4;
      SpanStatus var7 = new SpanStatus("NOT_FOUND", 7, 404);
      NOT_FOUND = var7;
      SpanStatus var16 = new SpanStatus("ALREADY_EXISTS", 8, 409);
      ALREADY_EXISTS = var16;
      SpanStatus var5 = new SpanStatus("PERMISSION_DENIED", 9, 403);
      PERMISSION_DENIED = var5;
      SpanStatus var13 = new SpanStatus("RESOURCE_EXHAUSTED", 10, 429);
      RESOURCE_EXHAUSTED = var13;
      SpanStatus var3 = new SpanStatus("FAILED_PRECONDITION", 11, 400);
      FAILED_PRECONDITION = var3;
      SpanStatus var11 = new SpanStatus("ABORTED", 12, 409);
      ABORTED = var11;
      SpanStatus var14 = new SpanStatus("OUT_OF_RANGE", 13, 400);
      OUT_OF_RANGE = var14;
      SpanStatus var15 = new SpanStatus("UNIMPLEMENTED", 14, 501);
      UNIMPLEMENTED = var15;
      SpanStatus var6 = new SpanStatus("UNAVAILABLE", 15, 503);
      UNAVAILABLE = var6;
      SpanStatus var0 = new SpanStatus("DATA_LOSS", 16, 500);
      DATA_LOSS = var0;
      SpanStatus var8 = new SpanStatus("UNAUTHENTICATED", 17, 401);
      UNAUTHENTICATED = var8;
      $VALUES = new SpanStatus[]{var2, var9, var1, var17, var10, var12, var4, var7, var16, var5, var13, var3, var11, var14, var15, var6, var0, var8};
   }

   private SpanStatus(int var3) {
      this.minHttpStatusCode = var3;
      this.maxHttpStatusCode = var3;
   }

   private SpanStatus(int var3, int var4) {
      this.minHttpStatusCode = var3;
      this.maxHttpStatusCode = var4;
   }

   public static SpanStatus fromHttpStatusCode(int var0) {
      SpanStatus[] var3 = values();
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         SpanStatus var4 = var3[var1];
         if (var4.matches(var0)) {
            return var4;
         }
      }

      return null;
   }

   public static SpanStatus fromHttpStatusCode(Integer var0, SpanStatus var1) {
      SpanStatus var2;
      if (var0 != null) {
         var2 = fromHttpStatusCode(var0);
      } else {
         var2 = var1;
      }

      if (var2 != null) {
         var1 = var2;
      }

      return var1;
   }

   private boolean matches(int var1) {
      boolean var2;
      if (var1 >= this.minHttpStatusCode && var1 <= this.maxHttpStatusCode) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.value(this.name().toLowerCase(Locale.ROOT));
   }

   public static final class Deserializer implements JsonDeserializer<SpanStatus> {
      public SpanStatus deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         return SpanStatus.valueOf(var1.nextString().toUpperCase(Locale.ROOT));
      }
   }
}
