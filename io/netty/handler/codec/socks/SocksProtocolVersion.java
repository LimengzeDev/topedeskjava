package io.netty.handler.codec.socks;

public enum SocksProtocolVersion {
   private static final SocksProtocolVersion[] $VALUES;
   SOCKS4a,
   SOCKS5,
   UNKNOWN;

   private final byte b;

   static {
      SocksProtocolVersion var1 = new SocksProtocolVersion("SOCKS4a", 0, (byte)4);
      SOCKS4a = var1;
      SocksProtocolVersion var0 = new SocksProtocolVersion("SOCKS5", 1, (byte)5);
      SOCKS5 = var0;
      SocksProtocolVersion var2 = new SocksProtocolVersion("UNKNOWN", 2, (byte)-1);
      UNKNOWN = var2;
      $VALUES = new SocksProtocolVersion[]{var1, var0, var2};
   }

   private SocksProtocolVersion(byte var3) {
      this.b = var3;
   }

   @Deprecated
   public static SocksProtocolVersion fromByte(byte var0) {
      return valueOf(var0);
   }

   public static SocksProtocolVersion valueOf(byte var0) {
      SocksProtocolVersion[] var3 = values();
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         SocksProtocolVersion var4 = var3[var1];
         if (var4.b == var0) {
            return var4;
         }
      }

      return UNKNOWN;
   }

   public byte byteValue() {
      return this.b;
   }
}
