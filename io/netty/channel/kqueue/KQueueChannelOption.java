package io.netty.channel.kqueue;

import io.netty.channel.ChannelOption;
import io.netty.channel.unix.UnixChannelOption;

public final class KQueueChannelOption<T> extends UnixChannelOption<T> {
   public static final ChannelOption<Boolean> RCV_ALLOC_TRANSPORT_PROVIDES_GUESS;
   public static final ChannelOption<AcceptFilter> SO_ACCEPTFILTER;
   public static final ChannelOption<Integer> SO_SNDLOWAT;
   public static final ChannelOption<Boolean> TCP_NOPUSH;

   static {
      Class var0 = KQueueChannelOption.class;
      SO_SNDLOWAT = valueOf(var0, "SO_SNDLOWAT");
      TCP_NOPUSH = valueOf(var0, "TCP_NOPUSH");
      SO_ACCEPTFILTER = valueOf(var0, "SO_ACCEPTFILTER");
      RCV_ALLOC_TRANSPORT_PROVIDES_GUESS = valueOf(var0, "RCV_ALLOC_TRANSPORT_PROVIDES_GUESS");
   }

   private KQueueChannelOption() {
   }
}
