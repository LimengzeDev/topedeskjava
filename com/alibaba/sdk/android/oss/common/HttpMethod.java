package com.alibaba.sdk.android.oss.common;

public enum HttpMethod {
   private static final HttpMethod[] $VALUES;
   DELETE,
   GET,
   HEAD,
   OPTIONS,
   POST,
   PUT;

   static {
      HttpMethod var3 = new HttpMethod("DELETE", 0);
      DELETE = var3;
      HttpMethod var1 = new HttpMethod("GET", 1);
      GET = var1;
      HttpMethod var2 = new HttpMethod("HEAD", 2);
      HEAD = var2;
      HttpMethod var5 = new HttpMethod("POST", 3);
      POST = var5;
      HttpMethod var4 = new HttpMethod("PUT", 4);
      PUT = var4;
      HttpMethod var0 = new HttpMethod("OPTIONS", 5);
      OPTIONS = var0;
      $VALUES = new HttpMethod[]{var3, var1, var2, var5, var4, var0};
   }
}
