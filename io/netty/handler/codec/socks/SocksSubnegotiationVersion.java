package io.netty.handler.codec.socks;

public enum SocksSubnegotiationVersion {
   private static final SocksSubnegotiationVersion[] $VALUES;
   AUTH_PASSWORD,
   UNKNOWN;

   private final byte b;

   static {
      SocksSubnegotiationVersion var0 = new SocksSubnegotiationVersion("AUTH_PASSWORD", 0, (byte)1);
      AUTH_PASSWORD = var0;
      SocksSubnegotiationVersion var1 = new SocksSubnegotiationVersion("UNKNOWN", 1, (byte)-1);
      UNKNOWN = var1;
      $VALUES = new SocksSubnegotiationVersion[]{var0, var1};
   }

   private SocksSubnegotiationVersion(byte var3) {
      this.b = var3;
   }

   @Deprecated
   public static SocksSubnegotiationVersion fromByte(byte var0) {
      return valueOf(var0);
   }

   public static SocksSubnegotiationVersion valueOf(byte var0) {
      SocksSubnegotiationVersion[] var3 = values();
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         SocksSubnegotiationVersion var4 = var3[var1];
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
