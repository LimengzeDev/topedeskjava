package io.sentry.vendor.gson.stream;

public enum JsonToken {
   private static final JsonToken[] $VALUES;
   BEGIN_ARRAY,
   BEGIN_OBJECT,
   BOOLEAN,
   END_ARRAY,
   END_DOCUMENT,
   END_OBJECT,
   NAME,
   NULL,
   NUMBER,
   STRING;

   static {
      JsonToken var0 = new JsonToken("BEGIN_ARRAY", 0);
      BEGIN_ARRAY = var0;
      JsonToken var1 = new JsonToken("END_ARRAY", 1);
      END_ARRAY = var1;
      JsonToken var5 = new JsonToken("BEGIN_OBJECT", 2);
      BEGIN_OBJECT = var5;
      JsonToken var7 = new JsonToken("END_OBJECT", 3);
      END_OBJECT = var7;
      JsonToken var4 = new JsonToken("NAME", 4);
      NAME = var4;
      JsonToken var9 = new JsonToken("STRING", 5);
      STRING = var9;
      JsonToken var8 = new JsonToken("NUMBER", 6);
      NUMBER = var8;
      JsonToken var2 = new JsonToken("BOOLEAN", 7);
      BOOLEAN = var2;
      JsonToken var3 = new JsonToken("NULL", 8);
      NULL = var3;
      JsonToken var6 = new JsonToken("END_DOCUMENT", 9);
      END_DOCUMENT = var6;
      $VALUES = new JsonToken[]{var0, var1, var5, var7, var4, var9, var8, var2, var3, var6};
   }
}
