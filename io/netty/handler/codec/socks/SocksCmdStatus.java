package io.netty.handler.codec.socks;

public enum SocksCmdStatus {
   private static final SocksCmdStatus[] $VALUES;
   ADDRESS_NOT_SUPPORTED,
   COMMAND_NOT_SUPPORTED,
   FAILURE,
   FORBIDDEN,
   HOST_UNREACHABLE,
   NETWORK_UNREACHABLE,
   REFUSED,
   SUCCESS,
   TTL_EXPIRED,
   UNASSIGNED;

   private final byte b;

   static {
      SocksCmdStatus var3 = new SocksCmdStatus("SUCCESS", 0, (byte)0);
      SUCCESS = var3;
      SocksCmdStatus var2 = new SocksCmdStatus("FAILURE", 1, (byte)1);
      FAILURE = var2;
      SocksCmdStatus var4 = new SocksCmdStatus("FORBIDDEN", 2, (byte)2);
      FORBIDDEN = var4;
      SocksCmdStatus var5 = new SocksCmdStatus("NETWORK_UNREACHABLE", 3, (byte)3);
      NETWORK_UNREACHABLE = var5;
      SocksCmdStatus var6 = new SocksCmdStatus("HOST_UNREACHABLE", 4, (byte)4);
      HOST_UNREACHABLE = var6;
      SocksCmdStatus var7 = new SocksCmdStatus("REFUSED", 5, (byte)5);
      REFUSED = var7;
      SocksCmdStatus var8 = new SocksCmdStatus("TTL_EXPIRED", 6, (byte)6);
      TTL_EXPIRED = var8;
      SocksCmdStatus var1 = new SocksCmdStatus("COMMAND_NOT_SUPPORTED", 7, (byte)7);
      COMMAND_NOT_SUPPORTED = var1;
      SocksCmdStatus var9 = new SocksCmdStatus("ADDRESS_NOT_SUPPORTED", 8, (byte)8);
      ADDRESS_NOT_SUPPORTED = var9;
      SocksCmdStatus var0 = new SocksCmdStatus("UNASSIGNED", 9, (byte)-1);
      UNASSIGNED = var0;
      $VALUES = new SocksCmdStatus[]{var3, var2, var4, var5, var6, var7, var8, var1, var9, var0};
   }

   private SocksCmdStatus(byte var3) {
      this.b = var3;
   }

   @Deprecated
   public static SocksCmdStatus fromByte(byte var0) {
      return valueOf(var0);
   }

   public static SocksCmdStatus valueOf(byte var0) {
      SocksCmdStatus[] var4 = values();
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         SocksCmdStatus var3 = var4[var1];
         if (var3.b == var0) {
            return var3;
         }
      }

      return UNASSIGNED;
   }

   public byte byteValue() {
      return this.b;
   }
}
