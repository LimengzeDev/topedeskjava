package com.sensorsdata.analytics.android.sdk.network;

public enum HttpMethod {
   private static final HttpMethod[] $VALUES;
   GET,
   POST;

   static {
      HttpMethod var0 = new HttpMethod("POST", 0);
      POST = var0;
      HttpMethod var1 = new HttpMethod("GET", 1);
      GET = var1;
      $VALUES = new HttpMethod[]{var0, var1};
   }
}
