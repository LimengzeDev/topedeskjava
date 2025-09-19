package com.alivc.conan.log;

public enum AlivcLogLevel {
   AlivcLogLevelDebug,
   AlivcLogLevelError,
   AlivcLogLevelFatal,
   AlivcLogLevelInfo,
   AlivcLogLevelWarn;

   private static final AlivcLogLevel[] b;
   private int a;

   static {
      AlivcLogLevel var3 = new AlivcLogLevel("AlivcLogLevelDebug", 0, 0);
      AlivcLogLevelDebug = var3;
      AlivcLogLevel var2 = new AlivcLogLevel("AlivcLogLevelInfo", 1, 1);
      AlivcLogLevelInfo = var2;
      AlivcLogLevel var0 = new AlivcLogLevel("AlivcLogLevelWarn", 2, 2);
      AlivcLogLevelWarn = var0;
      AlivcLogLevel var4 = new AlivcLogLevel("AlivcLogLevelError", 3, 3);
      AlivcLogLevelError = var4;
      AlivcLogLevel var1 = new AlivcLogLevel("AlivcLogLevelFatal", 4, 4);
      AlivcLogLevelFatal = var1;
      b = new AlivcLogLevel[]{var3, var2, var0, var4, var1};
   }

   private AlivcLogLevel(int var3) {
      this.a = var3;
   }

   public int getLevel() {
      return this.a;
   }
}
