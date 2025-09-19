package io.netty.channel;

public interface ChannelInboundInvoker {
   ChannelInboundInvoker fireChannelActive();

   ChannelInboundInvoker fireChannelInactive();

   ChannelInboundInvoker fireChannelRead(Object var1);

   ChannelInboundInvoker fireChannelReadComplete();

   ChannelInboundInvoker fireChannelRegistered();

   ChannelInboundInvoker fireChannelUnregistered();

   ChannelInboundInvoker fireChannelWritabilityChanged();

   ChannelInboundInvoker fireExceptionCaught(Throwable var1);

   ChannelInboundInvoker fireUserEventTriggered(Object var1);
}
