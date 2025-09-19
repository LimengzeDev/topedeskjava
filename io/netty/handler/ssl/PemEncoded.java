package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;

interface PemEncoded extends ByteBufHolder {
   PemEncoded copy();

   PemEncoded duplicate();

   boolean isSensitive();

   PemEncoded replace(ByteBuf var1);

   PemEncoded retain();

   PemEncoded retain(int var1);

   PemEncoded retainedDuplicate();

   PemEncoded touch();

   PemEncoded touch(Object var1);
}
