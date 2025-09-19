package com.alibaba.sdk.android.httpdns;

public enum Region {
   private static final Region[] $VALUES;
   DE,
   DEFAULT,
   HK,
   SG,
   US;

   private final String region;

   static {
      Region var2 = new Region("DEFAULT", 0, "");
      DEFAULT = var2;
      Region var4 = new Region("HK", 1, "hk");
      HK = var4;
      Region var1 = new Region("SG", 2, "sg");
      SG = var1;
      Region var3 = new Region("DE", 3, "de");
      DE = var3;
      Region var0 = new Region("US", 4, "us");
      US = var0;
      $VALUES = new Region[]{var2, var4, var1, var3, var0};
   }

   private Region(String var3) {
      this.region = var3;
   }

   public String getRegion() {
      return this.region;
   }
}
