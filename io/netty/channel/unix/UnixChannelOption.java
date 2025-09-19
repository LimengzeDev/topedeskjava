package io.netty.channel.unix;

import io.netty.channel.ChannelOption;

public class UnixChannelOption<T> extends ChannelOption<T> {
   public static final ChannelOption<DomainSocketReadMode> DOMAIN_SOCKET_READ_MODE;
   public static final ChannelOption<Boolean> SO_REUSEPORT;

   static {
      Class var0 = UnixChannelOption.class;
      SO_REUSEPORT = valueOf(var0, "SO_REUSEPORT");
      DOMAIN_SOCKET_READ_MODE = ChannelOption.valueOf(var0, "DOMAIN_SOCKET_READ_MODE");
   }

   protected UnixChannelOption() {
      super((String)null);
   }
}
