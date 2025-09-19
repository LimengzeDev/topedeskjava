package io.netty.channel;

import io.netty.buffer.ByteBufAllocator;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;
import io.netty.util.AttributeMap;
import io.netty.util.concurrent.EventExecutor;

public interface ChannelHandlerContext extends AttributeMap, ChannelInboundInvoker, ChannelOutboundInvoker {
   ByteBufAllocator alloc();

   @Deprecated
   <T> Attribute<T> attr(AttributeKey<T> var1);

   Channel channel();

   EventExecutor executor();

   ChannelHandlerContext fireChannelActive();

   ChannelHandlerContext fireChannelInactive();

   ChannelHandlerContext fireChannelRead(Object var1);

   ChannelHandlerContext fireChannelReadComplete();

   ChannelHandlerContext fireChannelRegistered();

   ChannelHandlerContext fireChannelUnregistered();

   ChannelHandlerContext fireChannelWritabilityChanged();

   ChannelHandlerContext fireExceptionCaught(Throwable var1);

   ChannelHandlerContext fireUserEventTriggered(Object var1);

   ChannelHandlerContext flush();

   ChannelHandler handler();

   @Deprecated
   <T> boolean hasAttr(AttributeKey<T> var1);

   boolean isRemoved();

   String name();

   ChannelPipeline pipeline();

   ChannelHandlerContext read();
}
