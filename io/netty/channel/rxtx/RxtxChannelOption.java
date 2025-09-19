package io.netty.channel.rxtx;

import io.netty.channel.ChannelOption;

@Deprecated
public final class RxtxChannelOption<T> extends ChannelOption<T> {
   public static final ChannelOption<Integer> BAUD_RATE;
   public static final ChannelOption<RxtxChannelConfig.Databits> DATA_BITS;
   public static final ChannelOption<Boolean> DTR;
   public static final ChannelOption<RxtxChannelConfig.Paritybit> PARITY_BIT;
   public static final ChannelOption<Integer> READ_TIMEOUT;
   public static final ChannelOption<Boolean> RTS;
   public static final ChannelOption<RxtxChannelConfig.Stopbits> STOP_BITS;
   public static final ChannelOption<Integer> WAIT_TIME;

   static {
      Class var0 = RxtxChannelOption.class;
      BAUD_RATE = valueOf(var0, "BAUD_RATE");
      DTR = valueOf(var0, "DTR");
      RTS = valueOf(var0, "RTS");
      STOP_BITS = valueOf(var0, "STOP_BITS");
      DATA_BITS = valueOf(var0, "DATA_BITS");
      PARITY_BIT = valueOf(var0, "PARITY_BIT");
      WAIT_TIME = valueOf(var0, "WAIT_TIME");
      READ_TIMEOUT = valueOf(var0, "READ_TIMEOUT");
   }

   private RxtxChannelOption() {
      super((String)null);
   }
}
