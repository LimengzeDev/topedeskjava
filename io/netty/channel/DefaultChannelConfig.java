package io.netty.channel;

import androidx.concurrent.futures.AbstractResolvableFuture.SafeAtomicHelper..ExternalSyntheticBackportWithForwarding0;
import io.netty.buffer.ByteBufAllocator;
import io.netty.util.internal.ObjectUtil;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public class DefaultChannelConfig implements ChannelConfig {
   private static final AtomicIntegerFieldUpdater<DefaultChannelConfig> AUTOREAD_UPDATER;
   private static final int DEFAULT_CONNECT_TIMEOUT = 30000;
   private static final MessageSizeEstimator DEFAULT_MSG_SIZE_ESTIMATOR;
   private static final AtomicReferenceFieldUpdater<DefaultChannelConfig, WriteBufferWaterMark> WATERMARK_UPDATER;
   private volatile ByteBufAllocator allocator;
   private volatile boolean autoClose;
   private volatile int autoRead;
   protected final Channel channel;
   private volatile int connectTimeoutMillis;
   private volatile MessageSizeEstimator msgSizeEstimator;
   private volatile boolean pinEventExecutor;
   private volatile RecvByteBufAllocator rcvBufAllocator;
   private volatile WriteBufferWaterMark writeBufferWaterMark;
   private volatile int writeSpinCount;

   static {
      Class var0 = DefaultChannelConfig.class;
      DEFAULT_MSG_SIZE_ESTIMATOR = DefaultMessageSizeEstimator.DEFAULT;
      AUTOREAD_UPDATER = AtomicIntegerFieldUpdater.newUpdater(var0, "autoRead");
      WATERMARK_UPDATER = AtomicReferenceFieldUpdater.newUpdater(var0, WriteBufferWaterMark.class, "writeBufferWaterMark");
   }

   public DefaultChannelConfig(Channel var1) {
      this(var1, new AdaptiveRecvByteBufAllocator());
   }

   protected DefaultChannelConfig(Channel var1, RecvByteBufAllocator var2) {
      this.allocator = ByteBufAllocator.DEFAULT;
      this.msgSizeEstimator = DEFAULT_MSG_SIZE_ESTIMATOR;
      this.connectTimeoutMillis = 30000;
      this.writeSpinCount = 16;
      this.autoRead = 1;
      this.autoClose = true;
      this.writeBufferWaterMark = WriteBufferWaterMark.DEFAULT;
      this.pinEventExecutor = true;
      this.setRecvByteBufAllocator(var2, var1.metadata());
      this.channel = var1;
   }

   private boolean getPinEventExecutorPerGroup() {
      return this.pinEventExecutor;
   }

   private ChannelConfig setPinEventExecutorPerGroup(boolean var1) {
      this.pinEventExecutor = var1;
      return this;
   }

   private void setRecvByteBufAllocator(RecvByteBufAllocator var1, ChannelMetadata var2) {
      if (var1 instanceof MaxMessagesRecvByteBufAllocator) {
         ((MaxMessagesRecvByteBufAllocator)var1).maxMessagesPerRead(var2.defaultMaxMessagesPerRead());
      } else {
         Objects.requireNonNull(var1, "allocator");
      }

      this.setRecvByteBufAllocator(var1);
   }

   protected void autoReadCleared() {
   }

   public ByteBufAllocator getAllocator() {
      return this.allocator;
   }

   public int getConnectTimeoutMillis() {
      return this.connectTimeoutMillis;
   }

   @Deprecated
   public int getMaxMessagesPerRead() {
      try {
         int var1 = ((MaxMessagesRecvByteBufAllocator)this.getRecvByteBufAllocator()).maxMessagesPerRead();
         return var1;
      } catch (ClassCastException var3) {
         throw new IllegalStateException("getRecvByteBufAllocator() must return an object of type MaxMessagesRecvByteBufAllocator", var3);
      }
   }

   public MessageSizeEstimator getMessageSizeEstimator() {
      return this.msgSizeEstimator;
   }

   public <T> T getOption(ChannelOption<T> var1) {
      Objects.requireNonNull(var1, "option");
      if (var1 == ChannelOption.CONNECT_TIMEOUT_MILLIS) {
         return this.getConnectTimeoutMillis();
      } else if (var1 == ChannelOption.MAX_MESSAGES_PER_READ) {
         return this.getMaxMessagesPerRead();
      } else if (var1 == ChannelOption.WRITE_SPIN_COUNT) {
         return this.getWriteSpinCount();
      } else if (var1 == ChannelOption.ALLOCATOR) {
         return this.getAllocator();
      } else if (var1 == ChannelOption.RCVBUF_ALLOCATOR) {
         return this.getRecvByteBufAllocator();
      } else if (var1 == ChannelOption.AUTO_READ) {
         return this.isAutoRead();
      } else if (var1 == ChannelOption.AUTO_CLOSE) {
         return this.isAutoClose();
      } else if (var1 == ChannelOption.WRITE_BUFFER_HIGH_WATER_MARK) {
         return this.getWriteBufferHighWaterMark();
      } else if (var1 == ChannelOption.WRITE_BUFFER_LOW_WATER_MARK) {
         return this.getWriteBufferLowWaterMark();
      } else if (var1 == ChannelOption.WRITE_BUFFER_WATER_MARK) {
         return this.getWriteBufferWaterMark();
      } else if (var1 == ChannelOption.MESSAGE_SIZE_ESTIMATOR) {
         return this.getMessageSizeEstimator();
      } else {
         return var1 == ChannelOption.SINGLE_EVENTEXECUTOR_PER_GROUP ? this.getPinEventExecutorPerGroup() : null;
      }
   }

   public Map<ChannelOption<?>, Object> getOptions() {
      return this.getOptions((Map)null, ChannelOption.CONNECT_TIMEOUT_MILLIS, ChannelOption.MAX_MESSAGES_PER_READ, ChannelOption.WRITE_SPIN_COUNT, ChannelOption.ALLOCATOR, ChannelOption.AUTO_READ, ChannelOption.AUTO_CLOSE, ChannelOption.RCVBUF_ALLOCATOR, ChannelOption.WRITE_BUFFER_HIGH_WATER_MARK, ChannelOption.WRITE_BUFFER_LOW_WATER_MARK, ChannelOption.WRITE_BUFFER_WATER_MARK, ChannelOption.MESSAGE_SIZE_ESTIMATOR, ChannelOption.SINGLE_EVENTEXECUTOR_PER_GROUP);
   }

   protected Map<ChannelOption<?>, Object> getOptions(Map<ChannelOption<?>, Object> var1, ChannelOption<?>... var2) {
      Object var5 = var1;
      if (var1 == null) {
         var5 = new IdentityHashMap();
      }

      int var4 = var2.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         ChannelOption var6 = var2[var3];
         ((Map)var5).put(var6, this.getOption(var6));
      }

      return (Map)var5;
   }

   public <T extends RecvByteBufAllocator> T getRecvByteBufAllocator() {
      return this.rcvBufAllocator;
   }

   public int getWriteBufferHighWaterMark() {
      return this.writeBufferWaterMark.high();
   }

   public int getWriteBufferLowWaterMark() {
      return this.writeBufferWaterMark.low();
   }

   public WriteBufferWaterMark getWriteBufferWaterMark() {
      return this.writeBufferWaterMark;
   }

   public int getWriteSpinCount() {
      return this.writeSpinCount;
   }

   public boolean isAutoClose() {
      return this.autoClose;
   }

   public boolean isAutoRead() {
      int var1 = this.autoRead;
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   public ChannelConfig setAllocator(ByteBufAllocator var1) {
      Objects.requireNonNull(var1, "allocator");
      this.allocator = var1;
      return this;
   }

   public ChannelConfig setAutoClose(boolean var1) {
      this.autoClose = var1;
      return this;
   }

   public ChannelConfig setAutoRead(boolean var1) {
      int var3 = AUTOREAD_UPDATER.getAndSet(this, var1);
      boolean var2 = true;
      if (var3 != 1) {
         var2 = false;
      }

      if (var1 != 0 && !var2) {
         this.channel.read();
      } else if (var1 == 0 && var2) {
         this.autoReadCleared();
      }

      return this;
   }

   public ChannelConfig setConnectTimeoutMillis(int var1) {
      if (var1 >= 0) {
         this.connectTimeoutMillis = var1;
         return this;
      } else {
         throw new IllegalArgumentException(String.format("connectTimeoutMillis: %d (expected: >= 0)", var1));
      }
   }

   @Deprecated
   public ChannelConfig setMaxMessagesPerRead(int var1) {
      try {
         ((MaxMessagesRecvByteBufAllocator)this.getRecvByteBufAllocator()).maxMessagesPerRead(var1);
         return this;
      } catch (ClassCastException var3) {
         throw new IllegalStateException("getRecvByteBufAllocator() must return an object of type MaxMessagesRecvByteBufAllocator", var3);
      }
   }

   public ChannelConfig setMessageSizeEstimator(MessageSizeEstimator var1) {
      Objects.requireNonNull(var1, "estimator");
      this.msgSizeEstimator = var1;
      return this;
   }

   public <T> boolean setOption(ChannelOption<T> var1, T var2) {
      this.validate(var1, var2);
      if (var1 == ChannelOption.CONNECT_TIMEOUT_MILLIS) {
         this.setConnectTimeoutMillis((Integer)var2);
      } else if (var1 == ChannelOption.MAX_MESSAGES_PER_READ) {
         this.setMaxMessagesPerRead((Integer)var2);
      } else if (var1 == ChannelOption.WRITE_SPIN_COUNT) {
         this.setWriteSpinCount((Integer)var2);
      } else if (var1 == ChannelOption.ALLOCATOR) {
         this.setAllocator((ByteBufAllocator)var2);
      } else if (var1 == ChannelOption.RCVBUF_ALLOCATOR) {
         this.setRecvByteBufAllocator((RecvByteBufAllocator)var2);
      } else if (var1 == ChannelOption.AUTO_READ) {
         this.setAutoRead((Boolean)var2);
      } else if (var1 == ChannelOption.AUTO_CLOSE) {
         this.setAutoClose((Boolean)var2);
      } else if (var1 == ChannelOption.WRITE_BUFFER_HIGH_WATER_MARK) {
         this.setWriteBufferHighWaterMark((Integer)var2);
      } else if (var1 == ChannelOption.WRITE_BUFFER_LOW_WATER_MARK) {
         this.setWriteBufferLowWaterMark((Integer)var2);
      } else if (var1 == ChannelOption.WRITE_BUFFER_WATER_MARK) {
         this.setWriteBufferWaterMark((WriteBufferWaterMark)var2);
      } else if (var1 == ChannelOption.MESSAGE_SIZE_ESTIMATOR) {
         this.setMessageSizeEstimator((MessageSizeEstimator)var2);
      } else {
         if (var1 != ChannelOption.SINGLE_EVENTEXECUTOR_PER_GROUP) {
            return false;
         }

         this.setPinEventExecutorPerGroup((Boolean)var2);
      }

      return true;
   }

   public boolean setOptions(Map<ChannelOption<?>, ?> var1) {
      Objects.requireNonNull(var1, "options");
      boolean var2 = true;
      Iterator var4 = var1.entrySet().iterator();

      while(var4.hasNext()) {
         Map.Entry var3 = (Map.Entry)var4.next();
         if (!this.setOption((ChannelOption)var3.getKey(), var3.getValue())) {
            var2 = false;
         }
      }

      return var2;
   }

   public ChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator var1) {
      this.rcvBufAllocator = (RecvByteBufAllocator)ObjectUtil.checkNotNull(var1, "allocator");
      return this;
   }

   public ChannelConfig setWriteBufferHighWaterMark(int var1) {
      if (var1 >= 0) {
         WriteBufferWaterMark var2;
         do {
            var2 = this.writeBufferWaterMark;
            if (var1 < var2.low()) {
               StringBuilder var3 = new StringBuilder();
               var3.append("writeBufferHighWaterMark cannot be less than writeBufferLowWaterMark (");
               var3.append(var2.low());
               var3.append("): ");
               var3.append(var1);
               throw new IllegalArgumentException(var3.toString());
            }
         } while(!ExternalSyntheticBackportWithForwarding0.m(WATERMARK_UPDATER, this, var2, new WriteBufferWaterMark(var2.low(), var1, false)));

         return this;
      } else {
         throw new IllegalArgumentException("writeBufferHighWaterMark must be >= 0");
      }
   }

   public ChannelConfig setWriteBufferLowWaterMark(int var1) {
      if (var1 >= 0) {
         WriteBufferWaterMark var2;
         do {
            var2 = this.writeBufferWaterMark;
            if (var1 > var2.high()) {
               StringBuilder var3 = new StringBuilder();
               var3.append("writeBufferLowWaterMark cannot be greater than writeBufferHighWaterMark (");
               var3.append(var2.high());
               var3.append("): ");
               var3.append(var1);
               throw new IllegalArgumentException(var3.toString());
            }
         } while(!ExternalSyntheticBackportWithForwarding0.m(WATERMARK_UPDATER, this, var2, new WriteBufferWaterMark(var1, var2.high(), false)));

         return this;
      } else {
         throw new IllegalArgumentException("writeBufferLowWaterMark must be >= 0");
      }
   }

   public ChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark var1) {
      this.writeBufferWaterMark = (WriteBufferWaterMark)ObjectUtil.checkNotNull(var1, "writeBufferWaterMark");
      return this;
   }

   public ChannelConfig setWriteSpinCount(int var1) {
      if (var1 > 0) {
         int var2 = var1;
         if (var1 == Integer.MAX_VALUE) {
            var2 = var1 - 1;
         }

         this.writeSpinCount = var2;
         return this;
      } else {
         throw new IllegalArgumentException("writeSpinCount must be a positive integer.");
      }
   }

   protected <T> void validate(ChannelOption<T> var1, T var2) {
      Objects.requireNonNull(var1, "option");
      var1.validate(var2);
   }
}
