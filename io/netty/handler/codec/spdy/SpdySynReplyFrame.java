package io.netty.handler.codec.spdy;

public interface SpdySynReplyFrame extends SpdyHeadersFrame {
   SpdySynReplyFrame setInvalid();

   SpdySynReplyFrame setLast(boolean var1);

   SpdySynReplyFrame setStreamId(int var1);
}
