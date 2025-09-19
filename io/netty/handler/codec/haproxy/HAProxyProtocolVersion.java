package io.netty.handler.codec.haproxy;

public enum HAProxyProtocolVersion {
   private static final HAProxyProtocolVersion[] $VALUES;
   V1,
   V2;

   private static final byte VERSION_MASK = -16;
   private final byte byteValue;

   static {
      HAProxyProtocolVersion var0 = new HAProxyProtocolVersion("V1", 0, (byte)16);
      V1 = var0;
      HAProxyProtocolVersion var1 = new HAProxyProtocolVersion("V2", 1, (byte)32);
      V2 = var1;
      $VALUES = new HAProxyProtocolVersion[]{var0, var1};
   }

   private HAProxyProtocolVersion(byte var3) {
      this.byteValue = var3;
   }

   public static HAProxyProtocolVersion valueOf(byte var0) {
      int var1 = var0 & -16;
      var0 = (byte)var1;
      if (var0 != 16) {
         if (var0 == 32) {
            return V2;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("unknown version: ");
            var2.append(var1);
            throw new IllegalArgumentException(var2.toString());
         }
      } else {
         return V1;
      }
   }

   public byte byteValue() {
      return this.byteValue;
   }
}
