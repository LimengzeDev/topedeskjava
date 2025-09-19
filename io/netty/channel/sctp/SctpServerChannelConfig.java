package io.netty.channel.sctp;

import com.sun.nio.sctp.SctpStandardSocketOptions;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelConfig;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;

public interface SctpServerChannelConfig extends ChannelConfig {
   int getBacklog();

   SctpStandardSocketOptions.InitMaxStreams getInitMaxStreams();

   int getReceiveBufferSize();

   int getSendBufferSize();

   SctpServerChannelConfig setAllocator(ByteBufAllocator var1);

   SctpServerChannelConfig setAutoClose(boolean var1);

   SctpServerChannelConfig setAutoRead(boolean var1);

   SctpServerChannelConfig setBacklog(int var1);

   SctpServerChannelConfig setConnectTimeoutMillis(int var1);

   SctpServerChannelConfig setInitMaxStreams(SctpStandardSocketOptions.InitMaxStreams var1);

   @Deprecated
   SctpServerChannelConfig setMaxMessagesPerRead(int var1);

   SctpServerChannelConfig setMessageSizeEstimator(MessageSizeEstimator var1);

   SctpServerChannelConfig setReceiveBufferSize(int var1);

   SctpServerChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator var1);

   SctpServerChannelConfig setSendBufferSize(int var1);

   SctpServerChannelConfig setWriteBufferHighWaterMark(int var1);

   SctpServerChannelConfig setWriteBufferLowWaterMark(int var1);

   SctpServerChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark var1);

   SctpServerChannelConfig setWriteSpinCount(int var1);
}
