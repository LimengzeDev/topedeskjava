package io.netty.channel;

import io.netty.util.concurrent.EventExecutorGroup;
import java.util.List;
import java.util.Map;

public interface ChannelPipeline extends ChannelInboundInvoker, ChannelOutboundInvoker, Iterable<Map.Entry<String, ChannelHandler>> {
   ChannelPipeline addAfter(EventExecutorGroup var1, String var2, String var3, ChannelHandler var4);

   ChannelPipeline addAfter(String var1, String var2, ChannelHandler var3);

   ChannelPipeline addBefore(EventExecutorGroup var1, String var2, String var3, ChannelHandler var4);

   ChannelPipeline addBefore(String var1, String var2, ChannelHandler var3);

   ChannelPipeline addFirst(EventExecutorGroup var1, String var2, ChannelHandler var3);

   ChannelPipeline addFirst(EventExecutorGroup var1, ChannelHandler... var2);

   ChannelPipeline addFirst(String var1, ChannelHandler var2);

   ChannelPipeline addFirst(ChannelHandler... var1);

   ChannelPipeline addLast(EventExecutorGroup var1, String var2, ChannelHandler var3);

   ChannelPipeline addLast(EventExecutorGroup var1, ChannelHandler... var2);

   ChannelPipeline addLast(String var1, ChannelHandler var2);

   ChannelPipeline addLast(ChannelHandler... var1);

   Channel channel();

   ChannelHandlerContext context(ChannelHandler var1);

   ChannelHandlerContext context(Class<? extends ChannelHandler> var1);

   ChannelHandlerContext context(String var1);

   ChannelPipeline fireChannelActive();

   ChannelPipeline fireChannelInactive();

   ChannelPipeline fireChannelRead(Object var1);

   ChannelPipeline fireChannelReadComplete();

   ChannelPipeline fireChannelRegistered();

   ChannelPipeline fireChannelUnregistered();

   ChannelPipeline fireChannelWritabilityChanged();

   ChannelPipeline fireExceptionCaught(Throwable var1);

   ChannelPipeline fireUserEventTriggered(Object var1);

   ChannelHandler first();

   ChannelHandlerContext firstContext();

   ChannelPipeline flush();

   <T extends ChannelHandler> T get(Class<T> var1);

   ChannelHandler get(String var1);

   ChannelHandler last();

   ChannelHandlerContext lastContext();

   List<String> names();

   <T extends ChannelHandler> T remove(Class<T> var1);

   ChannelHandler remove(String var1);

   ChannelPipeline remove(ChannelHandler var1);

   ChannelHandler removeFirst();

   ChannelHandler removeLast();

   <T extends ChannelHandler> T replace(Class<T> var1, String var2, ChannelHandler var3);

   ChannelHandler replace(String var1, String var2, ChannelHandler var3);

   ChannelPipeline replace(ChannelHandler var1, String var2, ChannelHandler var3);

   Map<String, ChannelHandler> toMap();
}
