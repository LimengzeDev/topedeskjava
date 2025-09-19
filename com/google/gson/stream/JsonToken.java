package com.google.gson.stream;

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
      JsonToken var8 = new JsonToken("BEGIN_ARRAY", 0);
      BEGIN_ARRAY = var8;
      JsonToken var0 = new JsonToken("END_ARRAY", 1);
      END_ARRAY = var0;
      JsonToken var1 = new JsonToken("BEGIN_OBJECT", 2);
      BEGIN_OBJECT = var1;
      JsonToken var2 = new JsonToken("END_OBJECT", 3);
      END_OBJECT = var2;
      JsonToken var5 = new JsonToken("NAME", 4);
      NAME = var5;
      JsonToken var3 = new JsonToken("STRING", 5);
      STRING = var3;
      JsonToken var7 = new JsonToken("NUMBER", 6);
      NUMBER = var7;
      JsonToken var9 = new JsonToken("BOOLEAN", 7);
      BOOLEAN = var9;
      JsonToken var6 = new JsonToken("NULL", 8);
      NULL = var6;
      JsonToken var4 = new JsonToken("END_DOCUMENT", 9);
      END_DOCUMENT = var4;
      $VALUES = new JsonToken[]{var8, var0, var1, var2, var5, var3, var7, var9, var6, var4};
   }
}
