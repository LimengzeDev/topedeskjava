package io.netty.handler.codec.spdy;

public interface SpdyStreamFrame extends SpdyFrame {
   boolean isLast();

   SpdyStreamFrame setLast(boolean var1);

   SpdyStreamFrame setStreamId(int var1);

   int streamId();
}
