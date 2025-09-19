package io.netty.handler.codec.socks;

public enum SocksCmdType {
   private static final SocksCmdType[] $VALUES;
   BIND,
   CONNECT,
   UDP,
   UNKNOWN;

   private final byte b;

   static {
      SocksCmdType var3 = new SocksCmdType("CONNECT", 0, (byte)1);
      CONNECT = var3;
      SocksCmdType var1 = new SocksCmdType("BIND", 1, (byte)2);
      BIND = var1;
      SocksCmdType var0 = new SocksCmdType("UDP", 2, (byte)3);
      UDP = var0;
      SocksCmdType var2 = new SocksCmdType("UNKNOWN", 3, (byte)-1);
      UNKNOWN = var2;
      $VALUES = new SocksCmdType[]{var3, var1, var0, var2};
   }

   private SocksCmdType(byte var3) {
      this.b = var3;
   }

   @Deprecated
   public static SocksCmdType fromByte(byte var0) {
      return valueOf(var0);
   }

   public static SocksCmdType valueOf(byte var0) {
      SocksCmdType[] var4 = values();
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         SocksCmdType var3 = var4[var1];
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
