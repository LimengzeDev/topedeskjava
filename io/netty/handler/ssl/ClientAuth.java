package io.netty.handler.ssl;

public enum ClientAuth {
   private static final ClientAuth[] $VALUES;
   NONE,
   OPTIONAL,
   REQUIRE;

   static {
      ClientAuth var2 = new ClientAuth("NONE", 0);
      NONE = var2;
      ClientAuth var0 = new ClientAuth("OPTIONAL", 1);
      OPTIONAL = var0;
      ClientAuth var1 = new ClientAuth("REQUIRE", 2);
      REQUIRE = var1;
      $VALUES = new ClientAuth[]{var2, var0, var1};
   }
}
