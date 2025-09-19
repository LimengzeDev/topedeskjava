package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.io.Closeable;
import java.util.List;

public interface Http2ConnectionDecoder extends Closeable {
   void close();

   Http2Connection connection();

   void decodeFrame(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Http2Exception;

   Http2LocalFlowController flowController();

   Http2FrameListener frameListener();

   void frameListener(Http2FrameListener var1);

   void lifecycleManager(Http2LifecycleManager var1);

   Http2Settings localSettings();

   boolean prefaceReceived();
}
