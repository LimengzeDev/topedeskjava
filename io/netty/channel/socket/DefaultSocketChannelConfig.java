package io.netty.channel.socket;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelOption;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;
import io.netty.util.internal.PlatformDependent;
import java.net.Socket;
import java.net.SocketException;
import java.util.Map;
import java.util.Objects;

public class DefaultSocketChannelConfig extends DefaultChannelConfig implements SocketChannelConfig {
   private volatile boolean allowHalfClosure;
   protected final Socket javaSocket;

   public DefaultSocketChannelConfig(SocketChannel var1, Socket var2) {
      super(var1);
      Objects.requireNonNull(var2, "javaSocket");
      this.javaSocket = var2;
      if (PlatformDependent.canEnableTcpNoDelayByDefault()) {
         try {
            this.setTcpNoDelay(true);
         } catch (Exception var3) {
         }
      }

   }

   public <T> T getOption(ChannelOption<T> var1) {
      if (var1 == ChannelOption.SO_RCVBUF) {
         return this.getReceiveBufferSize();
      } else if (var1 == ChannelOption.SO_SNDBUF) {
         return this.getSendBufferSize();
      } else if (var1 == ChannelOption.TCP_NODELAY) {
         return this.isTcpNoDelay();
      } else if (var1 == ChannelOption.SO_KEEPALIVE) {
         return this.isKeepAlive();
      } else if (var1 == ChannelOption.SO_REUSEADDR) {
         return this.isReuseAddress();
      } else if (var1 == ChannelOption.SO_LINGER) {
         return this.getSoLinger();
      } else if (var1 == ChannelOption.IP_TOS) {
         return this.getTrafficClass();
      } else {
         return var1 == ChannelOption.ALLOW_HALF_CLOSURE ? this.isAllowHalfClosure() : super.getOption(var1);
      }
   }

   public Map<ChannelOption<?>, Object> getOptions() {
      return this.getOptions(super.getOptions(), new ChannelOption[]{ChannelOption.SO_RCVBUF, ChannelOption.SO_SNDBUF, ChannelOption.TCP_NODELAY, ChannelOption.SO_KEEPALIVE, ChannelOption.SO_REUSEADDR, ChannelOption.SO_LINGER, ChannelOption.IP_TOS, ChannelOption.ALLOW_HALF_CLOSURE});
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

   public int getSoLinger() {
      try {
         int var1 = this.javaSocket.getSoLinger();
         return var1;
      } catch (SocketException var3) {
         throw new ChannelException(var3);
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

   public boolean isAllowHalfClosure() {
      return this.allowHalfClosure;
   }

   public boolean isKeepAlive() {
      try {
         boolean var1 = this.javaSocket.getKeepAlive();
         return var1;
      } catch (SocketException var3) {
         throw new ChannelException(var3);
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

   public boolean isTcpNoDelay() {
      try {
         boolean var1 = this.javaSocket.getTcpNoDelay();
         return var1;
      } catch (SocketException var3) {
         throw new ChannelException(var3);
      }
   }

   public SocketChannelConfig setAllocator(ByteBufAllocator var1) {
      super.setAllocator(var1);
      return this;
   }

   public SocketChannelConfig setAllowHalfClosure(boolean var1) {
      this.allowHalfClosure = var1;
      return this;
   }

   public SocketChannelConfig setAutoClose(boolean var1) {
      super.setAutoClose(var1);
      return this;
   }

   public SocketChannelConfig setAutoRead(boolean var1) {
      super.setAutoRead(var1);
      return this;
   }

   public SocketChannelConfig setConnectTimeoutMillis(int var1) {
      super.setConnectTimeoutMillis(var1);
      return this;
   }

   public SocketChannelConfig setKeepAlive(boolean var1) {
      try {
         this.javaSocket.setKeepAlive(var1);
         return this;
      } catch (SocketException var3) {
         throw new ChannelException(var3);
      }
   }

   @Deprecated
   public SocketChannelConfig setMaxMessagesPerRead(int var1) {
      super.setMaxMessagesPerRead(var1);
      return this;
   }

   public SocketChannelConfig setMessageSizeEstimator(MessageSizeEstimator var1) {
      super.setMessageSizeEstimator(var1);
      return this;
   }

   public <T> boolean setOption(ChannelOption<T> var1, T var2) {
      this.validate(var1, var2);
      if (var1 == ChannelOption.SO_RCVBUF) {
         this.setReceiveBufferSize((Integer)var2);
      } else if (var1 == ChannelOption.SO_SNDBUF) {
         this.setSendBufferSize((Integer)var2);
      } else if (var1 == ChannelOption.TCP_NODELAY) {
         this.setTcpNoDelay((Boolean)var2);
      } else if (var1 == ChannelOption.SO_KEEPALIVE) {
         this.setKeepAlive((Boolean)var2);
      } else if (var1 == ChannelOption.SO_REUSEADDR) {
         this.setReuseAddress((Boolean)var2);
      } else if (var1 == ChannelOption.SO_LINGER) {
         this.setSoLinger((Integer)var2);
      } else if (var1 == ChannelOption.IP_TOS) {
         this.setTrafficClass((Integer)var2);
      } else {
         if (var1 != ChannelOption.ALLOW_HALF_CLOSURE) {
            return super.setOption(var1, var2);
         }

         this.setAllowHalfClosure((Boolean)var2);
      }

      return true;
   }

   public SocketChannelConfig setPerformancePreferences(int var1, int var2, int var3) {
      this.javaSocket.setPerformancePreferences(var1, var2, var3);
      return this;
   }

   public SocketChannelConfig setReceiveBufferSize(int var1) {
      try {
         this.javaSocket.setReceiveBufferSize(var1);
         return this;
      } catch (SocketException var3) {
         throw new ChannelException(var3);
      }
   }

   public SocketChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator var1) {
      super.setRecvByteBufAllocator(var1);
      return this;
   }

   public SocketChannelConfig setReuseAddress(boolean var1) {
      try {
         this.javaSocket.setReuseAddress(var1);
         return this;
      } catch (SocketException var3) {
         throw new ChannelException(var3);
      }
   }

   public SocketChannelConfig setSendBufferSize(int var1) {
      try {
         this.javaSocket.setSendBufferSize(var1);
         return this;
      } catch (SocketException var3) {
         throw new ChannelException(var3);
      }
   }

   public SocketChannelConfig setSoLinger(int var1) {
      SocketException var10000;
      label22: {
         boolean var10001;
         if (var1 < 0) {
            try {
               this.javaSocket.setSoLinger(false, 0);
            } catch (SocketException var5) {
               var10000 = var5;
               var10001 = false;
               break label22;
            }
         } else {
            try {
               this.javaSocket.setSoLinger(true, var1);
            } catch (SocketException var4) {
               var10000 = var4;
               var10001 = false;
               break label22;
            }
         }

         try {
            return this;
         } catch (SocketException var3) {
            var10000 = var3;
            var10001 = false;
         }
      }

      SocketException var2 = var10000;
      throw new ChannelException(var2);
   }

   public SocketChannelConfig setTcpNoDelay(boolean var1) {
      try {
         this.javaSocket.setTcpNoDelay(var1);
         return this;
      } catch (SocketException var3) {
         throw new ChannelException(var3);
      }
   }

   public SocketChannelConfig setTrafficClass(int var1) {
      try {
         this.javaSocket.setTrafficClass(var1);
         return this;
      } catch (SocketException var3) {
         throw new ChannelException(var3);
      }
   }

   public SocketChannelConfig setWriteBufferHighWaterMark(int var1) {
      super.setWriteBufferHighWaterMark(var1);
      return this;
   }

   public SocketChannelConfig setWriteBufferLowWaterMark(int var1) {
      super.setWriteBufferLowWaterMark(var1);
      return this;
   }

   public SocketChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark var1) {
      super.setWriteBufferWaterMark(var1);
      return this;
   }

   public SocketChannelConfig setWriteSpinCount(int var1) {
      super.setWriteSpinCount(var1);
      return this;
   }
}
