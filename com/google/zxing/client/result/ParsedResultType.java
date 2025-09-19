package com.google.zxing.client.result;

public enum ParsedResultType {
   private static final ParsedResultType[] $VALUES;
   ADDRESSBOOK,
   CALENDAR,
   EMAIL_ADDRESS,
   GEO,
   ISBN,
   PRODUCT,
   SMS,
   TEL,
   TEXT,
   URI,
   VIN,
   WIFI;

   static {
      ParsedResultType var3 = new ParsedResultType("ADDRESSBOOK", 0);
      ADDRESSBOOK = var3;
      ParsedResultType var11 = new ParsedResultType("EMAIL_ADDRESS", 1);
      EMAIL_ADDRESS = var11;
      ParsedResultType var9 = new ParsedResultType("PRODUCT", 2);
      PRODUCT = var9;
      ParsedResultType var6 = new ParsedResultType("URI", 3);
      URI = var6;
      ParsedResultType var4 = new ParsedResultType("TEXT", 4);
      TEXT = var4;
      ParsedResultType var5 = new ParsedResultType("GEO", 5);
      GEO = var5;
      ParsedResultType var7 = new ParsedResultType("TEL", 6);
      TEL = var7;
      ParsedResultType var2 = new ParsedResultType("SMS", 7);
      SMS = var2;
      ParsedResultType var10 = new ParsedResultType("CALENDAR", 8);
      CALENDAR = var10;
      ParsedResultType var1 = new ParsedResultType("WIFI", 9);
      WIFI = var1;
      ParsedResultType var8 = new ParsedResultType("ISBN", 10);
      ISBN = var8;
      ParsedResultType var0 = new ParsedResultType("VIN", 11);
      VIN = var0;
      $VALUES = new ParsedResultType[]{var3, var11, var9, var6, var4, var5, var7, var2, var10, var1, var8, var0};
   }
}
