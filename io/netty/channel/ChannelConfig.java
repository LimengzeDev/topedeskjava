package io.netty.channel;

import io.netty.buffer.ByteBufAllocator;
import java.util.Map;

public interface ChannelConfig {
   ByteBufAllocator getAllocator();

   int getConnectTimeoutMillis();

   @Deprecated
   int getMaxMessagesPerRead();

   MessageSizeEstimator getMessageSizeEstimator();

   <T> T getOption(ChannelOption<T> var1);

   Map<ChannelOption<?>, Object> getOptions();

   <T extends RecvByteBufAllocator> T getRecvByteBufAllocator();

   int getWriteBufferHighWaterMark();

   int getWriteBufferLowWaterMark();

   WriteBufferWaterMark getWriteBufferWaterMark();

   int getWriteSpinCount();

   @Deprecated
   boolean isAutoClose();

   boolean isAutoRead();

   ChannelConfig setAllocator(ByteBufAllocator var1);

   @Deprecated
   ChannelConfig setAutoClose(boolean var1);

   ChannelConfig setAutoRead(boolean var1);

   ChannelConfig setConnectTimeoutMillis(int var1);

   @Deprecated
   ChannelConfig setMaxMessagesPerRead(int var1);

   ChannelConfig setMessageSizeEstimator(MessageSizeEstimator var1);

   <T> boolean setOption(ChannelOption<T> var1, T var2);

   boolean setOptions(Map<ChannelOption<?>, ?> var1);

   ChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator var1);

   ChannelConfig setWriteBufferHighWaterMark(int var1);

   ChannelConfig setWriteBufferLowWaterMark(int var1);

   ChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark var1);

   ChannelConfig setWriteSpinCount(int var1);
}
