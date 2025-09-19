package com.alivc.conan.log;

public enum AlivcLogMode {
   AlivcLogModeFileAndPrint,
   AlivcLogModeLocalFile,
   AlivcLogModeLocalPrint;

   private static final AlivcLogMode[] b;
   private int a;

   static {
      AlivcLogMode var0 = new AlivcLogMode("AlivcLogModeLocalPrint", 0, 1);
      AlivcLogModeLocalPrint = var0;
      AlivcLogMode var1 = new AlivcLogMode("AlivcLogModeLocalFile", 1, 2);
      AlivcLogModeLocalFile = var1;
      AlivcLogMode var2 = new AlivcLogMode("AlivcLogModeFileAndPrint", 2, 3);
      AlivcLogModeFileAndPrint = var2;
      b = new AlivcLogMode[]{var0, var1, var2};
   }

   private AlivcLogMode(int var3) {
      this.a = var3;
   }

   public int getMode() {
      return this.a;
   }
}
