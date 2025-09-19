package io.netty.channel.epoll;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelOption;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;
import io.netty.channel.unix.Limits;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;

public class EpollChannelConfig extends DefaultChannelConfig {
   final AbstractEpollChannel channel;
   private volatile long maxBytesPerGatheringWrite;

   EpollChannelConfig(AbstractEpollChannel var1) {
      super(var1);
      this.maxBytesPerGatheringWrite = Limits.SSIZE_MAX;
      this.channel = var1;
   }

   private void checkChannelNotRegistered() {
      if (this.channel.isRegistered()) {
         throw new IllegalStateException("EpollMode can only be changed before channel is registered");
      }
   }

   protected final void autoReadCleared() {
      this.channel.clearEpollIn();
   }

   public EpollMode getEpollMode() {
      EpollMode var1;
      if (this.channel.isFlagSet(Native.EPOLLET)) {
         var1 = EpollMode.EDGE_TRIGGERED;
      } else {
         var1 = EpollMode.LEVEL_TRIGGERED;
      }

      return var1;
   }

   final long getMaxBytesPerGatheringWrite() {
      return this.maxBytesPerGatheringWrite;
   }

   public <T> T getOption(ChannelOption<T> var1) {
      return var1 == EpollChannelOption.EPOLL_MODE ? this.getEpollMode() : super.getOption(var1);
   }

   public Map<ChannelOption<?>, Object> getOptions() {
      return this.getOptions(super.getOptions(), new ChannelOption[]{EpollChannelOption.EPOLL_MODE});
   }

   public EpollChannelConfig setAllocator(ByteBufAllocator var1) {
      super.setAllocator(var1);
      return this;
   }

   public EpollChannelConfig setAutoRead(boolean var1) {
      super.setAutoRead(var1);
      return this;
   }

   public EpollChannelConfig setConnectTimeoutMillis(int var1) {
      super.setConnectTimeoutMillis(var1);
      return this;
   }

   public EpollChannelConfig setEpollMode(EpollMode var1) {
      Objects.requireNonNull(var1, "mode");

      IOException var10000;
      label42: {
         boolean var10001;
         int var2;
         try {
            var2 = null.$SwitchMap$io$netty$channel$epoll$EpollMode[var1.ordinal()];
         } catch (IOException var7) {
            var10000 = var7;
            var10001 = false;
            break label42;
         }

         if (var2 != 1) {
            if (var2 != 2) {
               try {
                  Error var8 = new Error();
                  throw var8;
               } catch (IOException var3) {
                  var10000 = var3;
                  var10001 = false;
                  break label42;
               }
            }

            try {
               this.checkChannelNotRegistered();
               this.channel.clearFlag(Native.EPOLLET);
            } catch (IOException var6) {
               var10000 = var6;
               var10001 = false;
               break label42;
            }
         } else {
            try {
               this.checkChannelNotRegistered();
               this.channel.setFlag(Native.EPOLLET);
            } catch (IOException var5) {
               var10000 = var5;
               var10001 = false;
               break label42;
            }
         }

         try {
            return this;
         } catch (IOException var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      IOException var9 = var10000;
      throw new ChannelException(var9);
   }

   final void setMaxBytesPerGatheringWrite(long var1) {
      this.maxBytesPerGatheringWrite = var1;
   }

   @Deprecated
   public EpollChannelConfig setMaxMessagesPerRead(int var1) {
      super.setMaxMessagesPerRead(var1);
      return this;
   }

   public EpollChannelConfig setMessageSizeEstimator(MessageSizeEstimator var1) {
      super.setMessageSizeEstimator(var1);
      return this;
   }

   public <T> boolean setOption(ChannelOption<T> var1, T var2) {
      this.validate(var1, var2);
      if (var1 == EpollChannelOption.EPOLL_MODE) {
         this.setEpollMode((EpollMode)var2);
         return true;
      } else {
         return super.setOption(var1, var2);
      }
   }

   public EpollChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator var1) {
      if (var1.newHandle() instanceof RecvByteBufAllocator.ExtendedHandle) {
         super.setRecvByteBufAllocator(var1);
         return this;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("allocator.newHandle() must return an object of type: ");
         var2.append(RecvByteBufAllocator.ExtendedHandle.class);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   @Deprecated
   public EpollChannelConfig setWriteBufferHighWaterMark(int var1) {
      super.setWriteBufferHighWaterMark(var1);
      return this;
   }

   @Deprecated
   public EpollChannelConfig setWriteBufferLowWaterMark(int var1) {
      super.setWriteBufferLowWaterMark(var1);
      return this;
   }

   public EpollChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark var1) {
      super.setWriteBufferWaterMark(var1);
      return this;
   }

   public EpollChannelConfig setWriteSpinCount(int var1) {
      super.setWriteSpinCount(var1);
      return this;
   }
}
