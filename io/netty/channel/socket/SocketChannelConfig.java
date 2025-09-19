package io.netty.channel.socket;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelConfig;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;

public interface SocketChannelConfig extends ChannelConfig {
   int getReceiveBufferSize();

   int getSendBufferSize();

   int getSoLinger();

   int getTrafficClass();

   boolean isAllowHalfClosure();

   boolean isKeepAlive();

   boolean isReuseAddress();

   boolean isTcpNoDelay();

   SocketChannelConfig setAllocator(ByteBufAllocator var1);

   SocketChannelConfig setAllowHalfClosure(boolean var1);

   SocketChannelConfig setAutoClose(boolean var1);

   SocketChannelConfig setAutoRead(boolean var1);

   SocketChannelConfig setConnectTimeoutMillis(int var1);

   SocketChannelConfig setKeepAlive(boolean var1);

   @Deprecated
   SocketChannelConfig setMaxMessagesPerRead(int var1);

   SocketChannelConfig setMessageSizeEstimator(MessageSizeEstimator var1);

   SocketChannelConfig setPerformancePreferences(int var1, int var2, int var3);

   SocketChannelConfig setReceiveBufferSize(int var1);

   SocketChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator var1);

   SocketChannelConfig setReuseAddress(boolean var1);

   SocketChannelConfig setSendBufferSize(int var1);

   SocketChannelConfig setSoLinger(int var1);

   SocketChannelConfig setTcpNoDelay(boolean var1);

   SocketChannelConfig setTrafficClass(int var1);

   SocketChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark var1);

   SocketChannelConfig setWriteSpinCount(int var1);
}
