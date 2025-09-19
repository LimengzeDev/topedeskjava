package io.netty.handler.stream;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;

public interface ChunkedInput<B> {
   void close() throws Exception;

   boolean isEndOfInput() throws Exception;

   long length();

   long progress();

   B readChunk(ByteBufAllocator var1) throws Exception;

   @Deprecated
   B readChunk(ChannelHandlerContext var1) throws Exception;
}
