package io.netty.channel.socket;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelConfig;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;
import java.net.InetAddress;
import java.net.NetworkInterface;

public interface DatagramChannelConfig extends ChannelConfig {
   InetAddress getInterface();

   NetworkInterface getNetworkInterface();

   int getReceiveBufferSize();

   int getSendBufferSize();

   int getTimeToLive();

   int getTrafficClass();

   boolean isBroadcast();

   boolean isLoopbackModeDisabled();

   boolean isReuseAddress();

   DatagramChannelConfig setAllocator(ByteBufAllocator var1);

   DatagramChannelConfig setAutoClose(boolean var1);

   DatagramChannelConfig setAutoRead(boolean var1);

   DatagramChannelConfig setBroadcast(boolean var1);

   DatagramChannelConfig setConnectTimeoutMillis(int var1);

   DatagramChannelConfig setInterface(InetAddress var1);

   DatagramChannelConfig setLoopbackModeDisabled(boolean var1);

   @Deprecated
   DatagramChannelConfig setMaxMessagesPerRead(int var1);

   DatagramChannelConfig setMessageSizeEstimator(MessageSizeEstimator var1);

   DatagramChannelConfig setNetworkInterface(NetworkInterface var1);

   DatagramChannelConfig setReceiveBufferSize(int var1);

   DatagramChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator var1);

   DatagramChannelConfig setReuseAddress(boolean var1);

   DatagramChannelConfig setSendBufferSize(int var1);

   DatagramChannelConfig setTimeToLive(int var1);

   DatagramChannelConfig setTrafficClass(int var1);

   DatagramChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark var1);

   DatagramChannelConfig setWriteSpinCount(int var1);
}
