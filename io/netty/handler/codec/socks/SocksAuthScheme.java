package io.netty.handler.codec.socks;

public enum SocksAuthScheme {
   private static final SocksAuthScheme[] $VALUES;
   AUTH_GSSAPI,
   AUTH_PASSWORD,
   NO_AUTH,
   UNKNOWN;

   private final byte b;

   static {
      SocksAuthScheme var2 = new SocksAuthScheme("NO_AUTH", 0, (byte)0);
      NO_AUTH = var2;
      SocksAuthScheme var1 = new SocksAuthScheme("AUTH_GSSAPI", 1, (byte)1);
      AUTH_GSSAPI = var1;
      SocksAuthScheme var3 = new SocksAuthScheme("AUTH_PASSWORD", 2, (byte)2);
      AUTH_PASSWORD = var3;
      SocksAuthScheme var0 = new SocksAuthScheme("UNKNOWN", 3, (byte)-1);
      UNKNOWN = var0;
      $VALUES = new SocksAuthScheme[]{var2, var1, var3, var0};
   }

   private SocksAuthScheme(byte var3) {
      this.b = var3;
   }

   @Deprecated
   public static SocksAuthScheme fromByte(byte var0) {
      return valueOf(var0);
   }

   public static SocksAuthScheme valueOf(byte var0) {
      SocksAuthScheme[] var4 = values();
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         SocksAuthScheme var3 = var4[var1];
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
