package io.netty.channel.unix;

import java.net.InetSocketAddress;

public final class DatagramSocketAddress extends InetSocketAddress {
   private static final long serialVersionUID = 3094819287843178401L;
   private final int receivedAmount;

   DatagramSocketAddress(String var1, int var2, int var3) {
      super(var1, var2);
      this.receivedAmount = var3;
   }

   public int receivedAmount() {
      return this.receivedAmount;
   }
}
