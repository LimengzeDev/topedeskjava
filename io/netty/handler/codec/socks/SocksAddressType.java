package io.netty.handler.codec.socks;

public enum SocksAddressType {
   private static final SocksAddressType[] $VALUES;
   DOMAIN,
   IPv4,
   IPv6,
   UNKNOWN;

   private final byte b;

   static {
      SocksAddressType var1 = new SocksAddressType("IPv4", 0, (byte)1);
      IPv4 = var1;
      SocksAddressType var2 = new SocksAddressType("DOMAIN", 1, (byte)3);
      DOMAIN = var2;
      SocksAddressType var0 = new SocksAddressType("IPv6", 2, (byte)4);
      IPv6 = var0;
      SocksAddressType var3 = new SocksAddressType("UNKNOWN", 3, (byte)-1);
      UNKNOWN = var3;
      $VALUES = new SocksAddressType[]{var1, var2, var0, var3};
   }

   private SocksAddressType(byte var3) {
      this.b = var3;
   }

   @Deprecated
   public static SocksAddressType fromByte(byte var0) {
      return valueOf(var0);
   }

   public static SocksAddressType valueOf(byte var0) {
      SocksAddressType[] var4 = values();
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         SocksAddressType var3 = var4[var1];
         if (var3.b == var0) {
            return var3;
         }
      }

      return UNKNOWN;
   }

   public byte byteValue() {
      return this.b;
   }
}
