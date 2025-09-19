package com.alivc.conan.log;

public enum AlivcLogUploadStrategy {
   AlivcLogUploadStrategyAll,
   AlivcLogUploadStrategyWifi;

   private static final AlivcLogUploadStrategy[] b;
   private int a;

   static {
      AlivcLogUploadStrategy var0 = new AlivcLogUploadStrategy("AlivcLogUploadStrategyAll", 0, 0);
      AlivcLogUploadStrategyAll = var0;
      AlivcLogUploadStrategy var1 = new AlivcLogUploadStrategy("AlivcLogUploadStrategyWifi", 1, 1);
      AlivcLogUploadStrategyWifi = var1;
      b = new AlivcLogUploadStrategy[]{var0, var1};
   }

   private AlivcLogUploadStrategy(int var3) {
      this.a = var3;
   }

   public int getStrategy() {
      return this.a;
   }
}
