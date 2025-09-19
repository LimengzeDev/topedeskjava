package io.netty.channel;

import io.netty.buffer.ByteBufAllocator;
import io.netty.util.AttributeMap;
import java.net.SocketAddress;

public interface Channel extends AttributeMap, ChannelOutboundInvoker, Comparable<Channel> {
   ByteBufAllocator alloc();

   long bytesBeforeUnwritable();

   long bytesBeforeWritable();

   ChannelFuture closeFuture();

   ChannelConfig config();

   EventLoop eventLoop();

   Channel flush();

   ChannelId id();

   boolean isActive();

   boolean isOpen();

   boolean isRegistered();

   boolean isWritable();

   SocketAddress localAddress();

   ChannelMetadata metadata();

   Channel parent();

   ChannelPipeline pipeline();

   Channel read();

   SocketAddress remoteAddress();

   Unsafe unsafe();

   public interface Unsafe {
      void beginRead();

      void bind(SocketAddress var1, ChannelPromise var2);

      void close(ChannelPromise var1);

      void closeForcibly();

      void connect(SocketAddress var1, SocketAddress var2, ChannelPromise var3);

      void deregister(ChannelPromise var1);

      void disconnect(ChannelPromise var1);

      void flush();

      SocketAddress localAddress();

      ChannelOutboundBuffer outboundBuffer();

      RecvByteBufAllocator.Handle recvBufAllocHandle();

      void register(EventLoop var1, ChannelPromise var2);

      SocketAddress remoteAddress();

      ChannelPromise voidPromise();

      void write(Object var1, ChannelPromise var2);
   }
}
