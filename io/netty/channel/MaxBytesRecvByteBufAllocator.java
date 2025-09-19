package io.netty.channel;

import java.util.Map;

public interface MaxBytesRecvByteBufAllocator extends RecvByteBufAllocator {
   int maxBytesPerIndividualRead();

   MaxBytesRecvByteBufAllocator maxBytesPerIndividualRead(int var1);

   int maxBytesPerRead();

   MaxBytesRecvByteBufAllocator maxBytesPerRead(int var1);

   MaxBytesRecvByteBufAllocator maxBytesPerReadPair(int var1, int var2);

   Map.Entry<Integer, Integer> maxBytesPerReadPair();
}
