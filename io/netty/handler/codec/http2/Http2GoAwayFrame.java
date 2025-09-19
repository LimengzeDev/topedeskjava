package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;

public interface Http2GoAwayFrame extends Http2Frame, ByteBufHolder {
   ByteBuf content();

   Http2GoAwayFrame copy();

   Http2GoAwayFrame duplicate();

   long errorCode();

   int extraStreamIds();

   int lastStreamId();

   Http2GoAwayFrame replace(ByteBuf var1);

   Http2GoAwayFrame retain();

   Http2GoAwayFrame retain(int var1);

   Http2GoAwayFrame retainedDuplicate();

   Http2GoAwayFrame setExtraStreamIds(int var1);

   Http2GoAwayFrame touch();

   Http2GoAwayFrame touch(Object var1);
}
