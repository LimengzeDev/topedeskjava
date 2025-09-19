package io.netty.handler.codec.memcache.binary;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.memcache.FullMemcacheMessage;

public interface FullBinaryMemcacheResponse extends BinaryMemcacheResponse, FullMemcacheMessage {
   FullBinaryMemcacheResponse copy();

   FullBinaryMemcacheResponse duplicate();

   FullBinaryMemcacheResponse replace(ByteBuf var1);

   FullBinaryMemcacheResponse retain();

   FullBinaryMemcacheResponse retain(int var1);

   FullBinaryMemcacheResponse retainedDuplicate();

   FullBinaryMemcacheResponse touch();

   FullBinaryMemcacheResponse touch(Object var1);
}
