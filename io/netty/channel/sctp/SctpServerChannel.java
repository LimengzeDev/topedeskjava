package io.netty.channel.sctp;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ServerChannel;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.Set;

public interface SctpServerChannel extends ServerChannel {
   Set<InetSocketAddress> allLocalAddresses();

   ChannelFuture bindAddress(InetAddress var1);

   ChannelFuture bindAddress(InetAddress var1, ChannelPromise var2);

   SctpServerChannelConfig config();

   InetSocketAddress localAddress();

   ChannelFuture unbindAddress(InetAddress var1);

   ChannelFuture unbindAddress(InetAddress var1, ChannelPromise var2);
}
