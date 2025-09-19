package io.netty.channel.kqueue;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelOption;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;
import io.netty.channel.socket.ServerSocketChannelConfig;
import io.netty.util.NetUtil;
import java.io.IOException;
import java.util.Map;

public class KQueueServerChannelConfig extends KQueueChannelConfig implements ServerSocketChannelConfig {
   private volatile int backlog;
   protected final AbstractKQueueChannel channel;

   KQueueServerChannelConfig(AbstractKQueueChannel var1) {
      super(var1);
      this.backlog = NetUtil.SOMAXCONN;
      this.channel = var1;
   }

   public int getBacklog() {
      return this.backlog;
   }

   public <T> T getOption(ChannelOption<T> var1) {
      if (var1 == ChannelOption.SO_RCVBUF) {
         return this.getReceiveBufferSize();
      } else if (var1 == ChannelOption.SO_REUSEADDR) {
         return this.isReuseAddress();
      } else {
         return var1 == ChannelOption.SO_BACKLOG ? this.getBacklog() : super.getOption(var1);
      }
   }

   public Map<ChannelOption<?>, Object> getOptions() {
      return this.getOptions(super.getOptions(), new ChannelOption[]{ChannelOption.SO_RCVBUF, ChannelOption.SO_REUSEADDR, ChannelOption.SO_BACKLOG});
   }

   public int getReceiveBufferSize() {
      try {
         int var1 = this.channel.socket.getReceiveBufferSize();
         return var1;
      } catch (IOException var3) {
         throw new ChannelException(var3);
      }
   }

   public boolean isReuseAddress() {
      try {
         boolean var1 = this.channel.socket.isReuseAddress();
         return var1;
      } catch (IOException var3) {
         throw new ChannelException(var3);
      }
   }

   public KQueueServerChannelConfig setAllocator(ByteBufAllocator var1) {
      super.setAllocator(var1);
      return this;
   }

   public KQueueServerChannelConfig setAutoRead(boolean var1) {
      super.setAutoRead(var1);
      return this;
   }

   public KQueueServerChannelConfig setBacklog(int var1) {
      if (var1 >= 0) {
         this.backlog = var1;
         return this;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("backlog: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public KQueueServerChannelConfig setConnectTimeoutMillis(int var1) {
      super.setConnectTimeoutMillis(var1);
      return this;
   }

   @Deprecated
   public KQueueServerChannelConfig setMaxMessagesPerRead(int var1) {
      super.setMaxMessagesPerRead(var1);
      return this;
   }

   public KQueueServerChannelConfig setMessageSizeEstimator(MessageSizeEstimator var1) {
      super.setMessageSizeEstimator(var1);
      return this;
   }

   public <T> boolean setOption(ChannelOption<T> var1, T var2) {
      this.validate(var1, var2);
      if (var1 == ChannelOption.SO_RCVBUF) {
         this.setReceiveBufferSize((Integer)var2);
      } else if (var1 == ChannelOption.SO_REUSEADDR) {
         this.setReuseAddress((Boolean)var2);
      } else {
         if (var1 != ChannelOption.SO_BACKLOG) {
            return super.setOption(var1, var2);
         }

         this.setBacklog((Integer)var2);
      }

      return true;
   }

   public KQueueServerChannelConfig setPerformancePreferences(int var1, int var2, int var3) {
      return this;
   }

   public KQueueServerChannelConfig setRcvAllocTransportProvidesGuess(boolean var1) {
      super.setRcvAllocTransportProvidesGuess(var1);
      return this;
   }

   public KQueueServerChannelConfig setReceiveBufferSize(int var1) {
      try {
         this.channel.socket.setReceiveBufferSize(var1);
         return this;
      } catch (IOException var3) {
         throw new ChannelException(var3);
      }
   }

   public KQueueServerChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator var1) {
      super.setRecvByteBufAllocator(var1);
      return this;
   }

   public KQueueServerChannelConfig setReuseAddress(boolean var1) {
      try {
         this.channel.socket.setReuseAddress(var1);
         return this;
      } catch (IOException var3) {
         throw new ChannelException(var3);
      }
   }

   @Deprecated
   public KQueueServerChannelConfig setWriteBufferHighWaterMark(int var1) {
      super.setWriteBufferHighWaterMark(var1);
      return this;
   }

   @Deprecated
   public KQueueServerChannelConfig setWriteBufferLowWaterMark(int var1) {
      super.setWriteBufferLowWaterMark(var1);
      return this;
   }

   public KQueueServerChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark var1) {
      super.setWriteBufferWaterMark(var1);
      return this;
   }

   public KQueueServerChannelConfig setWriteSpinCount(int var1) {
      super.setWriteSpinCount(var1);
      return this;
   }
}
