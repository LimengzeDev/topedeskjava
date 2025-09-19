package io.netty.handler.codec.socks;

public enum SocksMessageType {
   private static final SocksMessageType[] $VALUES;
   REQUEST,
   RESPONSE,
   UNKNOWN;

   static {
      SocksMessageType var1 = new SocksMessageType("REQUEST", 0);
      REQUEST = var1;
      SocksMessageType var0 = new SocksMessageType("RESPONSE", 1);
      RESPONSE = var0;
      SocksMessageType var2 = new SocksMessageType("UNKNOWN", 2);
      UNKNOWN = var2;
      $VALUES = new SocksMessageType[]{var1, var0, var2};
   }
}
