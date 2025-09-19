package io.netty.channel.epoll;

import io.netty.channel.ChannelOption;
import io.netty.channel.unix.UnixChannelOption;
import java.net.InetAddress;
import java.util.Map;

public final class EpollChannelOption<T> extends UnixChannelOption<T> {
   public static final ChannelOption<EpollMode> EPOLL_MODE;
   public static final ChannelOption<Boolean> IP_FREEBIND;
   public static final ChannelOption<Boolean> IP_TRANSPARENT;
   public static final ChannelOption<Boolean> TCP_CORK;
   public static final ChannelOption<Integer> TCP_DEFER_ACCEPT;
   public static final ChannelOption<Integer> TCP_FASTOPEN;
   public static final ChannelOption<Boolean> TCP_FASTOPEN_CONNECT;
   public static final ChannelOption<Integer> TCP_KEEPCNT;
   public static final ChannelOption<Integer> TCP_KEEPIDLE;
   public static final ChannelOption<Integer> TCP_KEEPINTVL;
   public static final ChannelOption<Map<InetAddress, byte[]>> TCP_MD5SIG;
   public static final ChannelOption<Long> TCP_NOTSENT_LOWAT;
   public static final ChannelOption<Boolean> TCP_QUICKACK;
   public static final ChannelOption<Integer> TCP_USER_TIMEOUT;

   static {
      Class var0 = EpollChannelOption.class;
      TCP_CORK = valueOf(var0, "TCP_CORK");
      TCP_NOTSENT_LOWAT = valueOf(var0, "TCP_NOTSENT_LOWAT");
      TCP_KEEPIDLE = valueOf(var0, "TCP_KEEPIDLE");
      TCP_KEEPINTVL = valueOf(var0, "TCP_KEEPINTVL");
      TCP_KEEPCNT = valueOf(var0, "TCP_KEEPCNT");
      TCP_USER_TIMEOUT = valueOf(var0, "TCP_USER_TIMEOUT");
      IP_FREEBIND = valueOf("IP_FREEBIND");
      IP_TRANSPARENT = valueOf("IP_TRANSPARENT");
      TCP_FASTOPEN = valueOf(var0, "TCP_FASTOPEN");
      TCP_FASTOPEN_CONNECT = valueOf(var0, "TCP_FASTOPEN_CONNECT");
      TCP_DEFER_ACCEPT = ChannelOption.valueOf(var0, "TCP_DEFER_ACCEPT");
      TCP_QUICKACK = valueOf(var0, "TCP_QUICKACK");
      EPOLL_MODE = ChannelOption.valueOf(var0, "EPOLL_MODE");
      TCP_MD5SIG = valueOf("TCP_MD5SIG");
   }

   private EpollChannelOption() {
   }
}
