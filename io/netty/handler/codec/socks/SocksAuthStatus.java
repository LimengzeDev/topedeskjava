package io.netty.handler.codec.socks;

public enum SocksAuthStatus {
   private static final SocksAuthStatus[] $VALUES;
   FAILURE,
   SUCCESS;

   private final byte b;

   static {
      SocksAuthStatus var1 = new SocksAuthStatus("SUCCESS", 0, (byte)0);
      SUCCESS = var1;
      SocksAuthStatus var0 = new SocksAuthStatus("FAILURE", 1, (byte)-1);
      FAILURE = var0;
      $VALUES = new SocksAuthStatus[]{var1, var0};
   }

   private SocksAuthStatus(byte var3) {
      this.b = var3;
   }

   @Deprecated
   public static SocksAuthStatus fromByte(byte var0) {
      return valueOf(var0);
   }

   public static SocksAuthStatus valueOf(byte var0) {
      SocksAuthStatus[] var3 = values();
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         SocksAuthStatus var4 = var3[var1];
         if (var4.b == var0) {
            return var4;
         }
      }

      return FAILURE;
   }

   public byte byteValue() {
      return this.b;
   }
}
