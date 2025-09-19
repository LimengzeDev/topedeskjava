package io.netty.util;

public interface ReferenceCounted {
   int refCnt();

   boolean release();

   boolean release(int var1);

   ReferenceCounted retain();

   ReferenceCounted retain(int var1);

   ReferenceCounted touch();

   ReferenceCounted touch(Object var1);
}
