package io.netty.handler.codec.socks;

public enum SocksResponseType {
   private static final SocksResponseType[] $VALUES;
   AUTH,
   CMD,
   INIT,
   UNKNOWN;

   static {
      SocksResponseType var3 = new SocksResponseType("INIT", 0);
      INIT = var3;
      SocksResponseType var0 = new SocksResponseType("AUTH", 1);
      AUTH = var0;
      SocksResponseType var2 = new SocksResponseType("CMD", 2);
      CMD = var2;
      SocksResponseType var1 = new SocksResponseType("UNKNOWN", 3);
      UNKNOWN = var1;
      $VALUES = new SocksResponseType[]{var3, var0, var2, var1};
   }
}
