package io.netty.channel.sctp;

import com.sun.nio.sctp.SctpStandardSocketOptions;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelConfig;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;

public interface SctpChannelConfig extends ChannelConfig {
   SctpStandardSocketOptions.InitMaxStreams getInitMaxStreams();

   int getReceiveBufferSize();

   int getSendBufferSize();

   boolean isSctpNoDelay();

   SctpChannelConfig setAllocator(ByteBufAllocator var1);

   SctpChannelConfig setAutoClose(boolean var1);

   SctpChannelConfig setAutoRead(boolean var1);

   SctpChannelConfig setConnectTimeoutMillis(int var1);

   SctpChannelConfig setInitMaxStreams(SctpStandardSocketOptions.InitMaxStreams var1);

   @Deprecated
   SctpChannelConfig setMaxMessagesPerRead(int var1);

   SctpChannelConfig setMessageSizeEstimator(MessageSizeEstimator var1);

   SctpChannelConfig setReceiveBufferSize(int var1);

   SctpChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator var1);

   SctpChannelConfig setSctpNoDelay(boolean var1);

   SctpChannelConfig setSendBufferSize(int var1);

   SctpChannelConfig setWriteBufferHighWaterMark(int var1);

   SctpChannelConfig setWriteBufferLowWaterMark(int var1);

   SctpChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark var1);

   SctpChannelConfig setWriteSpinCount(int var1);
}
