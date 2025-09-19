package io.netty.handler.codec.socksx;

public enum SocksVersion {
   private static final SocksVersion[] $VALUES;
   SOCKS4a,
   SOCKS5,
   UNKNOWN;

   private final byte b;

   static {
      SocksVersion var0 = new SocksVersion("SOCKS4a", 0, (byte)4);
      SOCKS4a = var0;
      SocksVersion var2 = new SocksVersion("SOCKS5", 1, (byte)5);
      SOCKS5 = var2;
      SocksVersion var1 = new SocksVersion("UNKNOWN", 2, (byte)-1);
      UNKNOWN = var1;
      $VALUES = new SocksVersion[]{var0, var2, var1};
   }

   private SocksVersion(byte var3) {
      this.b = var3;
   }

   public static SocksVersion valueOf(byte var0) {
      SocksVersion var1 = SOCKS4a;
      if (var0 == var1.byteValue()) {
         return var1;
      } else {
         var1 = SOCKS5;
         return var0 == var1.byteValue() ? var1 : UNKNOWN;
      }
   }

   public byte byteValue() {
      return this.b;
   }
}
