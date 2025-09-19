package io.netty.handler.codec.spdy;

public interface SpdySynStreamFrame extends SpdyHeadersFrame {
   int associatedStreamId();

   boolean isUnidirectional();

   byte priority();

   SpdySynStreamFrame setAssociatedStreamId(int var1);

   SpdySynStreamFrame setInvalid();

   SpdySynStreamFrame setLast(boolean var1);

   SpdySynStreamFrame setPriority(byte var1);

   SpdySynStreamFrame setStreamId(int var1);

   SpdySynStreamFrame setUnidirectional(boolean var1);
}
