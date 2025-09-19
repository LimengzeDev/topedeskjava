package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.io.Closeable;

public interface Http2FrameReader extends Closeable {
   void close();

   Configuration configuration();

   void readFrame(ChannelHandlerContext var1, ByteBuf var2, Http2FrameListener var3) throws Http2Exception;

   public interface Configuration {
      Http2FrameSizePolicy frameSizePolicy();

      Http2HeadersDecoder.Configuration headersConfiguration();
   }
}
