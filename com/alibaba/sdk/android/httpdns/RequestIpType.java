package com.alibaba.sdk.android.httpdns;

public enum RequestIpType {
   private static final RequestIpType[] $VALUES;
   auto,
   both,
   v4,
   v6;

   static {
      RequestIpType var2 = new RequestIpType("v4", 0);
      v4 = var2;
      RequestIpType var0 = new RequestIpType("v6", 1);
      v6 = var0;
      RequestIpType var3 = new RequestIpType("both", 2);
      both = var3;
      RequestIpType var1 = new RequestIpType("auto", 3);
      auto = var1;
      $VALUES = new RequestIpType[]{var2, var0, var3, var1};
   }
}
