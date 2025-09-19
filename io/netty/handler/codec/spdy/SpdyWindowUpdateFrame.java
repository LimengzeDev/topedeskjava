package io.netty.handler.codec.spdy;

public interface SpdyWindowUpdateFrame extends SpdyFrame {
   int deltaWindowSize();

   SpdyWindowUpdateFrame setDeltaWindowSize(int var1);

   SpdyWindowUpdateFrame setStreamId(int var1);

   int streamId();
}
