package io.netty.channel;

import java.net.SocketAddress;

public interface ChannelOutboundInvoker {
   ChannelFuture bind(SocketAddress var1);

   ChannelFuture bind(SocketAddress var1, ChannelPromise var2);

   ChannelFuture close();

   ChannelFuture close(ChannelPromise var1);

   ChannelFuture connect(SocketAddress var1);

   ChannelFuture connect(SocketAddress var1, ChannelPromise var2);

   ChannelFuture connect(SocketAddress var1, SocketAddress var2);

   ChannelFuture connect(SocketAddress var1, SocketAddress var2, ChannelPromise var3);

   ChannelFuture deregister();

   ChannelFuture deregister(ChannelPromise var1);

   ChannelFuture disconnect();

   ChannelFuture disconnect(ChannelPromise var1);

   ChannelOutboundInvoker flush();

   ChannelFuture newFailedFuture(Throwable var1);

   ChannelProgressivePromise newProgressivePromise();

   ChannelPromise newPromise();

   ChannelFuture newSucceededFuture();

   ChannelOutboundInvoker read();

   ChannelPromise voidPromise();

   ChannelFuture write(Object var1);

   ChannelFuture write(Object var1, ChannelPromise var2);

   ChannelFuture writeAndFlush(Object var1);

   ChannelFuture writeAndFlush(Object var1, ChannelPromise var2);
}
