package io.netty.handler.codec.spdy;

public interface SpdyHeadersFrame extends SpdyStreamFrame {
   SpdyHeaders headers();

   boolean isInvalid();

   boolean isTruncated();

   SpdyHeadersFrame setInvalid();

   SpdyHeadersFrame setLast(boolean var1);

   SpdyHeadersFrame setStreamId(int var1);

   SpdyHeadersFrame setTruncated();
}
