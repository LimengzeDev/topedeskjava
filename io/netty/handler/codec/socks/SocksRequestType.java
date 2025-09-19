package io.netty.handler.codec.socks;

public enum SocksRequestType {
   private static final SocksRequestType[] $VALUES;
   AUTH,
   CMD,
   INIT,
   UNKNOWN;

   static {
      SocksRequestType var3 = new SocksRequestType("INIT", 0);
      INIT = var3;
      SocksRequestType var1 = new SocksRequestType("AUTH", 1);
      AUTH = var1;
      SocksRequestType var2 = new SocksRequestType("CMD", 2);
      CMD = var2;
      SocksRequestType var0 = new SocksRequestType("UNKNOWN", 3);
      UNKNOWN = var0;
      $VALUES = new SocksRequestType[]{var3, var1, var2, var0};
   }
}
