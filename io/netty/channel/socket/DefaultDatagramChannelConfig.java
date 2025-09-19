package io.netty.channel.socket;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelOption;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.FixedRecvByteBufAllocator;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Map;
import java.util.Objects;

public class DefaultDatagramChannelConfig extends DefaultChannelConfig implements DatagramChannelConfig {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(DefaultDatagramChannelConfig.class);
   private volatile boolean activeOnOpen;
   private final DatagramSocket javaSocket;

   public DefaultDatagramChannelConfig(DatagramChannel var1, DatagramSocket var2) {
      super(var1, new FixedRecvByteBufAllocator(2048));
      Objects.requireNonNull(var2, "javaSocket");
      this.javaSocket = var2;
   }

   private void setActiveOnOpen(boolean var1) {
      if (!this.channel.isRegistered()) {
         this.activeOnOpen = var1;
      } else {
         throw new IllegalStateException("Can only changed before channel was registered");
      }
   }

   public InetAddress getInterface() {
      DatagramSocket var1 = this.javaSocket;
      if (var1 instanceof MulticastSocket) {
         try {
            InetAddress var3 = ((MulticastSocket)var1).getInterface();
            return var3;
         } catch (SocketException var2) {
            throw new ChannelException(var2);
         }
      } else {
         throw new UnsupportedOperationException();
      }
   }

   public NetworkInterface getNetworkInterface() {
      DatagramSocket var1 = this.javaSocket;
      if (var1 instanceof MulticastSocket) {
         try {
            NetworkInterface var3 = ((MulticastSocket)var1).getNetworkInterface();
            return var3;
         } catch (SocketException var2) {
            throw new ChannelException(var2);
         }
      } else {
         throw new UnsupportedOperationException();
      }
   }

   public <T> T getOption(ChannelOption<T> var1) {
      if (var1 == ChannelOption.SO_BROADCAST) {
         return this.isBroadcast();
      } else if (var1 == ChannelOption.SO_RCVBUF) {
         return this.getReceiveBufferSize();
      } else if (var1 == ChannelOption.SO_SNDBUF) {
         return this.getSendBufferSize();
      } else if (var1 == ChannelOption.SO_REUSEADDR) {
         return this.isReuseAddress();
      } else if (var1 == ChannelOption.IP_MULTICAST_LOOP_DISABLED) {
         return this.isLoopbackModeDisabled();
      } else if (var1 == ChannelOption.IP_MULTICAST_ADDR) {
         return this.getInterface();
      } else if (var1 == ChannelOption.IP_MULTICAST_IF) {
         return this.getNetworkInterface();
      } else if (var1 == ChannelOption.IP_MULTICAST_TTL) {
         return this.getTimeToLive();
      } else if (var1 == ChannelOption.IP_TOS) {
         return this.getTrafficClass();
      } else {
         return var1 == ChannelOption.DATAGRAM_CHANNEL_ACTIVE_ON_REGISTRATION ? this.activeOnOpen : super.getOption(var1);
      }
   }

   public Map<ChannelOption<?>, Object> getOptions() {
      return this.getOptions(super.getOptions(), new ChannelOption[]{ChannelOption.SO_BROADCAST, ChannelOption.SO_RCVBUF, ChannelOption.SO_SNDBUF, ChannelOption.SO_REUSEADDR, ChannelOption.IP_MULTICAST_LOOP_DISABLED, ChannelOption.IP_MULTICAST_ADDR, ChannelOption.IP_MULTICAST_IF, ChannelOption.IP_MULTICAST_TTL, ChannelOption.IP_TOS, ChannelOption.DATAGRAM_CHANNEL_ACTIVE_ON_REGISTRATION});
   }

   public int getReceiveBufferSize() {
      try {
         int var1 = this.javaSocket.getReceiveBufferSize();
         return var1;
      } catch (SocketException var3) {
         throw new ChannelException(var3);
      }
   }

   public int getSendBufferSize() {
      try {
         int var1 = this.javaSocket.getSendBufferSize();
         return var1;
      } catch (SocketException var3) {
         throw new ChannelException(var3);
      }
   }

   public int getTimeToLive() {
      DatagramSocket var2 = this.javaSocket;
      if (var2 instanceof MulticastSocket) {
         try {
            int var1 = ((MulticastSocket)var2).getTimeToLive();
            return var1;
         } catch (IOException var3) {
            throw new ChannelException(var3);
         }
      } else {
         throw new UnsupportedOperationException();
      }
   }

   public int getTrafficClass() {
      try {
         int var1 = this.javaSocket.getTrafficClass();
         return var1;
      } catch (SocketException var3) {
         throw new ChannelException(var3);
      }
   }

   public boolean isBroadcast() {
      try {
         boolean var1 = this.javaSocket.getBroadcast();
         return var1;
      } catch (SocketException var3) {
         throw new ChannelException(var3);
      }
   }

   public boolean isLoopbackModeDisabled() {
      DatagramSocket var2 = this.javaSocket;
      if (var2 instanceof MulticastSocket) {
         try {
            boolean var1 = ((MulticastSocket)var2).getLoopbackMode();
            return var1;
         } catch (SocketException var3) {
            throw new ChannelException(var3);
         }
      } else {
         throw new UnsupportedOperationException();
      }
   }

   public boolean isReuseAddress() {
      try {
         boolean var1 = this.javaSocket.getReuseAddress();
         return var1;
      } catch (SocketException var3) {
         throw new ChannelException(var3);
      }
   }

   protected final DatagramSocket javaSocket() {
      return this.javaSocket;
   }

   public DatagramChannelConfig setAllocator(ByteBufAllocator var1) {
      super.setAllocator(var1);
      return this;
   }

   public DatagramChannelConfig setAutoClose(boolean var1) {
      super.setAutoClose(var1);
      return this;
   }

   public DatagramChannelConfig setAutoRead(boolean var1) {
      super.setAutoRead(var1);
      return this;
   }

   public DatagramChannelConfig setBroadcast(boolean var1) {
      SocketException var10000;
      label25: {
         boolean var10001;
         if (var1) {
            try {
               if (!this.javaSocket.getLocalAddress().isAnyLocalAddress() && !PlatformDependent.isWindows() && !PlatformDependent.maybeSuperUser()) {
                  InternalLogger var3 = logger;
                  StringBuilder var2 = new StringBuilder();
                  var2.append("A non-root user can't receive a broadcast packet if the socket is not bound to a wildcard address; setting the SO_BROADCAST flag anyway as requested on the socket which is bound to ");
                  var2.append(this.javaSocket.getLocalSocketAddress());
                  var2.append('.');
                  var3.warn(var2.toString());
               }
            } catch (SocketException var5) {
               var10000 = var5;
               var10001 = false;
               break label25;
            }
         }

         try {
            this.javaSocket.setBroadcast(var1);
            return this;
         } catch (SocketException var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      SocketException var6 = var10000;
      throw new ChannelException(var6);
   }

   public DatagramChannelConfig setConnectTimeoutMillis(int var1) {
      super.setConnectTimeoutMillis(var1);
      return this;
   }

   public DatagramChannelConfig setInterface(InetAddress var1) {
      DatagramSocket var2 = this.javaSocket;
      if (var2 instanceof MulticastSocket) {
         try {
            ((MulticastSocket)var2).setInterface(var1);
            return this;
         } catch (SocketException var3) {
            throw new ChannelException(var3);
         }
      } else {
         throw new UnsupportedOperationException();
      }
   }

   public DatagramChannelConfig setLoopbackModeDisabled(boolean var1) {
      DatagramSocket var2 = this.javaSocket;
      if (var2 instanceof MulticastSocket) {
         try {
            ((MulticastSocket)var2).setLoopbackMode(var1);
            return this;
         } catch (SocketException var3) {
            throw new ChannelException(var3);
         }
      } else {
         throw new UnsupportedOperationException();
      }
   }

   @Deprecated
   public DatagramChannelConfig setMaxMessagesPerRead(int var1) {
      super.setMaxMessagesPerRead(var1);
      return this;
   }

   public DatagramChannelConfig setMessageSizeEstimator(MessageSizeEstimator var1) {
      super.setMessageSizeEstimator(var1);
      return this;
   }

   public DatagramChannelConfig setNetworkInterface(NetworkInterface var1) {
      DatagramSocket var2 = this.javaSocket;
      if (var2 instanceof MulticastSocket) {
         try {
            ((MulticastSocket)var2).setNetworkInterface(var1);
            return this;
         } catch (SocketException var3) {
            throw new ChannelException(var3);
         }
      } else {
         throw new UnsupportedOperationException();
      }
   }

   public <T> boolean setOption(ChannelOption<T> var1, T var2) {
      this.validate(var1, var2);
      if (var1 == ChannelOption.SO_BROADCAST) {
         this.setBroadcast((Boolean)var2);
      } else if (var1 == ChannelOption.SO_RCVBUF) {
         this.setReceiveBufferSize((Integer)var2);
      } else if (var1 == ChannelOption.SO_SNDBUF) {
         this.setSendBufferSize((Integer)var2);
      } else if (var1 == ChannelOption.SO_REUSEADDR) {
         this.setReuseAddress((Boolean)var2);
      } else if (var1 == ChannelOption.IP_MULTICAST_LOOP_DISABLED) {
         this.setLoopbackModeDisabled((Boolean)var2);
      } else if (var1 == ChannelOption.IP_MULTICAST_ADDR) {
         this.setInterface((InetAddress)var2);
      } else if (var1 == ChannelOption.IP_MULTICAST_IF) {
         this.setNetworkInterface((NetworkInterface)var2);
      } else if (var1 == ChannelOption.IP_MULTICAST_TTL) {
         this.setTimeToLive((Integer)var2);
      } else if (var1 == ChannelOption.IP_TOS) {
         this.setTrafficClass((Integer)var2);
      } else {
         if (var1 != ChannelOption.DATAGRAM_CHANNEL_ACTIVE_ON_REGISTRATION) {
            return super.setOption(var1, var2);
         }

         this.setActiveOnOpen((Boolean)var2);
      }

      return true;
   }

   public DatagramChannelConfig setReceiveBufferSize(int var1) {
      try {
         this.javaSocket.setReceiveBufferSize(var1);
         return this;
      } catch (SocketException var3) {
         throw new ChannelException(var3);
      }
   }

   public DatagramChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator var1) {
      super.setRecvByteBufAllocator(var1);
      return this;
   }

   public DatagramChannelConfig setReuseAddress(boolean var1) {
      try {
         this.javaSocket.setReuseAddress(var1);
         return this;
      } catch (SocketException var3) {
         throw new ChannelException(var3);
      }
   }

   public DatagramChannelConfig setSendBufferSize(int var1) {
      try {
         this.javaSocket.setSendBufferSize(var1);
         return this;
      } catch (SocketException var3) {
         throw new ChannelException(var3);
      }
   }

   public DatagramChannelConfig setTimeToLive(int var1) {
      DatagramSocket var2 = this.javaSocket;
      if (var2 instanceof MulticastSocket) {
         try {
            ((MulticastSocket)var2).setTimeToLive(var1);
            return this;
         } catch (IOException var3) {
            throw new ChannelException(var3);
         }
      } else {
         throw new UnsupportedOperationException();
      }
   }

   public DatagramChannelConfig setTrafficClass(int var1) {
      try {
         this.javaSocket.setTrafficClass(var1);
         return this;
      } catch (SocketException var3) {
         throw new ChannelException(var3);
      }
   }

   public DatagramChannelConfig setWriteBufferHighWaterMark(int var1) {
      super.setWriteBufferHighWaterMark(var1);
      return this;
   }

   public DatagramChannelConfig setWriteBufferLowWaterMark(int var1) {
      super.setWriteBufferLowWaterMark(var1);
      return this;
   }

   public DatagramChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark var1) {
      super.setWriteBufferWaterMark(var1);
      return this;
   }

   public DatagramChannelConfig setWriteSpinCount(int var1) {
      super.setWriteSpinCount(var1);
      return this;
   }
}
