package io.netty.channel.rxtx;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelOption;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.PreferHeapByteBufAllocator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;
import java.util.Map;

@Deprecated
final class DefaultRxtxChannelConfig extends DefaultChannelConfig implements RxtxChannelConfig {
   private volatile int baudrate = 115200;
   private volatile RxtxChannelConfig.Databits databits;
   private volatile boolean dtr;
   private volatile RxtxChannelConfig.Paritybit paritybit;
   private volatile int readTimeout;
   private volatile boolean rts;
   private volatile RxtxChannelConfig.Stopbits stopbits;
   private volatile int waitTime;

   DefaultRxtxChannelConfig(RxtxChannel var1) {
      super(var1);
      this.stopbits = RxtxChannelConfig.Stopbits.STOPBITS_1;
      this.databits = RxtxChannelConfig.Databits.DATABITS_8;
      this.paritybit = RxtxChannelConfig.Paritybit.NONE;
      this.readTimeout = 1000;
      this.setAllocator(new PreferHeapByteBufAllocator(this.getAllocator()));
   }

   public int getBaudrate() {
      return this.baudrate;
   }

   public RxtxChannelConfig.Databits getDatabits() {
      return this.databits;
   }

   public <T> T getOption(ChannelOption<T> var1) {
      if (var1 == RxtxChannelOption.BAUD_RATE) {
         return this.getBaudrate();
      } else if (var1 == RxtxChannelOption.DTR) {
         return this.isDtr();
      } else if (var1 == RxtxChannelOption.RTS) {
         return this.isRts();
      } else if (var1 == RxtxChannelOption.STOP_BITS) {
         return this.getStopbits();
      } else if (var1 == RxtxChannelOption.DATA_BITS) {
         return this.getDatabits();
      } else if (var1 == RxtxChannelOption.PARITY_BIT) {
         return this.getParitybit();
      } else if (var1 == RxtxChannelOption.WAIT_TIME) {
         return this.getWaitTimeMillis();
      } else {
         return var1 == RxtxChannelOption.READ_TIMEOUT ? this.getReadTimeout() : super.getOption(var1);
      }
   }

   public Map<ChannelOption<?>, Object> getOptions() {
      return this.getOptions(super.getOptions(), new ChannelOption[]{RxtxChannelOption.BAUD_RATE, RxtxChannelOption.DTR, RxtxChannelOption.RTS, RxtxChannelOption.STOP_BITS, RxtxChannelOption.DATA_BITS, RxtxChannelOption.PARITY_BIT, RxtxChannelOption.WAIT_TIME});
   }

   public RxtxChannelConfig.Paritybit getParitybit() {
      return this.paritybit;
   }

   public int getReadTimeout() {
      return this.readTimeout;
   }

   public RxtxChannelConfig.Stopbits getStopbits() {
      return this.stopbits;
   }

   public int getWaitTimeMillis() {
      return this.waitTime;
   }

   public boolean isDtr() {
      return this.dtr;
   }

   public boolean isRts() {
      return this.rts;
   }

   public RxtxChannelConfig setAllocator(ByteBufAllocator var1) {
      super.setAllocator(var1);
      return this;
   }

   public RxtxChannelConfig setAutoClose(boolean var1) {
      super.setAutoClose(var1);
      return this;
   }

   public RxtxChannelConfig setAutoRead(boolean var1) {
      super.setAutoRead(var1);
      return this;
   }

   public RxtxChannelConfig setBaudrate(int var1) {
      this.baudrate = var1;
      return this;
   }

   public RxtxChannelConfig setConnectTimeoutMillis(int var1) {
      super.setConnectTimeoutMillis(var1);
      return this;
   }

   public RxtxChannelConfig setDatabits(RxtxChannelConfig.Databits var1) {
      this.databits = var1;
      return this;
   }

   public RxtxChannelConfig setDtr(boolean var1) {
      this.dtr = var1;
      return this;
   }

   @Deprecated
   public RxtxChannelConfig setMaxMessagesPerRead(int var1) {
      super.setMaxMessagesPerRead(var1);
      return this;
   }

   public RxtxChannelConfig setMessageSizeEstimator(MessageSizeEstimator var1) {
      super.setMessageSizeEstimator(var1);
      return this;
   }

   public <T> boolean setOption(ChannelOption<T> var1, T var2) {
      this.validate(var1, var2);
      if (var1 == RxtxChannelOption.BAUD_RATE) {
         this.setBaudrate((Integer)var2);
      } else if (var1 == RxtxChannelOption.DTR) {
         this.setDtr((Boolean)var2);
      } else if (var1 == RxtxChannelOption.RTS) {
         this.setRts((Boolean)var2);
      } else if (var1 == RxtxChannelOption.STOP_BITS) {
         this.setStopbits((RxtxChannelConfig.Stopbits)var2);
      } else if (var1 == RxtxChannelOption.DATA_BITS) {
         this.setDatabits((RxtxChannelConfig.Databits)var2);
      } else if (var1 == RxtxChannelOption.PARITY_BIT) {
         this.setParitybit((RxtxChannelConfig.Paritybit)var2);
      } else if (var1 == RxtxChannelOption.WAIT_TIME) {
         this.setWaitTimeMillis((Integer)var2);
      } else {
         if (var1 != RxtxChannelOption.READ_TIMEOUT) {
            return super.setOption(var1, var2);
         }

         this.setReadTimeout((Integer)var2);
      }

      return true;
   }

   public RxtxChannelConfig setParitybit(RxtxChannelConfig.Paritybit var1) {
      this.paritybit = var1;
      return this;
   }

   public RxtxChannelConfig setReadTimeout(int var1) {
      if (var1 >= 0) {
         this.readTimeout = var1;
         return this;
      } else {
         throw new IllegalArgumentException("readTime must be >= 0");
      }
   }

   public RxtxChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator var1) {
      super.setRecvByteBufAllocator(var1);
      return this;
   }

   public RxtxChannelConfig setRts(boolean var1) {
      this.rts = var1;
      return this;
   }

   public RxtxChannelConfig setStopbits(RxtxChannelConfig.Stopbits var1) {
      this.stopbits = var1;
      return this;
   }

   public RxtxChannelConfig setWaitTimeMillis(int var1) {
      if (var1 >= 0) {
         this.waitTime = var1;
         return this;
      } else {
         throw new IllegalArgumentException("Wait time must be >= 0");
      }
   }

   public RxtxChannelConfig setWriteBufferHighWaterMark(int var1) {
      super.setWriteBufferHighWaterMark(var1);
      return this;
   }

   public RxtxChannelConfig setWriteBufferLowWaterMark(int var1) {
      super.setWriteBufferLowWaterMark(var1);
      return this;
   }

   public RxtxChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark var1) {
      super.setWriteBufferWaterMark(var1);
      return this;
   }

   public RxtxChannelConfig setWriteSpinCount(int var1) {
      super.setWriteSpinCount(var1);
      return this;
   }
}
