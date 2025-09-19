package com.alivc.conan;

public enum AlivcSDKEnvironment {
   ENV_DAILY,
   ENV_PRE,
   EN_ONLINE;

   private static final AlivcSDKEnvironment[] b;
   private int a;

   static {
      AlivcSDKEnvironment var1 = new AlivcSDKEnvironment("ENV_DAILY", 0, 1);
      ENV_DAILY = var1;
      AlivcSDKEnvironment var2 = new AlivcSDKEnvironment("ENV_PRE", 1, 2);
      ENV_PRE = var2;
      AlivcSDKEnvironment var0 = new AlivcSDKEnvironment("EN_ONLINE", 2, 3);
      EN_ONLINE = var0;
      b = new AlivcSDKEnvironment[]{var1, var2, var0};
   }

   private AlivcSDKEnvironment(int var3) {
      this.a = var3;
   }

   public int getSDKEnv() {
      return this.a;
   }
}
