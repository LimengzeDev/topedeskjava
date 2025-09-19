package io.netty.handler.codec.spdy;

public interface SpdyRstStreamFrame extends SpdyStreamFrame {
   SpdyRstStreamFrame setLast(boolean var1);

   SpdyRstStreamFrame setStatus(SpdyStreamStatus var1);

   SpdyRstStreamFrame setStreamId(int var1);

   SpdyStreamStatus status();
}
