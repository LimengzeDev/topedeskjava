package io.netty.handler.codec.memcache.binary;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.memcache.FullMemcacheMessage;

public interface FullBinaryMemcacheRequest extends BinaryMemcacheRequest, FullMemcacheMessage {
   FullBinaryMemcacheRequest copy();

   FullBinaryMemcacheRequest duplicate();

   FullBinaryMemcacheRequest replace(ByteBuf var1);

   FullBinaryMemcacheRequest retain();

   FullBinaryMemcacheRequest retain(int var1);

   FullBinaryMemcacheRequest retainedDuplicate();

   FullBinaryMemcacheRequest touch();

   FullBinaryMemcacheRequest touch(Object var1);
}
