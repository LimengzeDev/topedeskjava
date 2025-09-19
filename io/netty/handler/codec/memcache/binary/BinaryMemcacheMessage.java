package io.netty.handler.codec.memcache.binary;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.memcache.MemcacheMessage;

public interface BinaryMemcacheMessage extends MemcacheMessage {
   long cas();

   byte dataType();

   ByteBuf extras();

   byte extrasLength();

   ByteBuf key();

   short keyLength();

   byte magic();

   int opaque();

   byte opcode();

   BinaryMemcacheMessage retain();

   BinaryMemcacheMessage retain(int var1);

   BinaryMemcacheMessage setCas(long var1);

   BinaryMemcacheMessage setDataType(byte var1);

   BinaryMemcacheMessage setExtras(ByteBuf var1);

   BinaryMemcacheMessage setKey(ByteBuf var1);

   BinaryMemcacheMessage setMagic(byte var1);

   BinaryMemcacheMessage setOpaque(int var1);

   BinaryMemcacheMessage setOpcode(byte var1);

   BinaryMemcacheMessage setTotalBodyLength(int var1);

   int totalBodyLength();

   BinaryMemcacheMessage touch();

   BinaryMemcacheMessage touch(Object var1);
}
