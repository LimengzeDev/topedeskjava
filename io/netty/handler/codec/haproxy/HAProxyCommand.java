package io.netty.handler.codec.haproxy;

public enum HAProxyCommand {
   private static final HAProxyCommand[] $VALUES;
   private static final byte COMMAND_MASK = 15;
   LOCAL,
   PROXY;

   private final byte byteValue;

   static {
      HAProxyCommand var0 = new HAProxyCommand("LOCAL", 0, (byte)0);
      LOCAL = var0;
      HAProxyCommand var1 = new HAProxyCommand("PROXY", 1, (byte)1);
      PROXY = var1;
      $VALUES = new HAProxyCommand[]{var0, var1};
   }

   private HAProxyCommand(byte var3) {
      this.byteValue = var3;
   }

   public static HAProxyCommand valueOf(byte var0) {
      var0 &= 15;
      byte var1 = (byte)var0;
      if (var1 != 0) {
         if (var1 == 1) {
            return PROXY;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("unknown command: ");
            var2.append(var0);
            throw new IllegalArgumentException(var2.toString());
         }
      } else {
         return LOCAL;
      }
   }

   public byte byteValue() {
      return this.byteValue;
   }
}
