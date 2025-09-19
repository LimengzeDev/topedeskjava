package com.alibaba.sdk.android.httpdns;

public enum NetType {
   private static final NetType[] $VALUES;
   both,
   none,
   v4,
   v6;

   static {
      NetType var0 = new NetType("none", 0);
      none = var0;
      NetType var1 = new NetType("v4", 1);
      v4 = var1;
      NetType var2 = new NetType("v6", 2);
      v6 = var2;
      NetType var3 = new NetType("both", 3);
      both = var3;
      $VALUES = new NetType[]{var0, var1, var2, var3};
   }
}
