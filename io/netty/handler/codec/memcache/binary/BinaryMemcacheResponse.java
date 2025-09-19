package io.netty.handler.codec.memcache.binary;

public interface BinaryMemcacheResponse extends BinaryMemcacheMessage {
   BinaryMemcacheResponse retain();

   BinaryMemcacheResponse retain(int var1);

   BinaryMemcacheResponse setStatus(short var1);

   short status();

   BinaryMemcacheResponse touch();

   BinaryMemcacheResponse touch(Object var1);
}
