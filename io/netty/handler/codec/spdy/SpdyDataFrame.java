package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;

public interface SpdyDataFrame extends ByteBufHolder, SpdyStreamFrame {
   ByteBuf content();

   SpdyDataFrame copy();

   SpdyDataFrame duplicate();

   SpdyDataFrame replace(ByteBuf var1);

   SpdyDataFrame retain();

   SpdyDataFrame retain(int var1);

   SpdyDataFrame retainedDuplicate();

   SpdyDataFrame setLast(boolean var1);

   SpdyDataFrame setStreamId(int var1);

   SpdyDataFrame touch();

   SpdyDataFrame touch(Object var1);
}
