package io.netty.channel;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.util.UncheckedBooleanSupplier;

public abstract class DefaultMaxMessagesRecvByteBufAllocator implements MaxMessagesRecvByteBufAllocator {
   private volatile int maxMessagesPerRead;
   private volatile boolean respectMaybeMoreData;

   public DefaultMaxMessagesRecvByteBufAllocator() {
      this(1);
   }

   public DefaultMaxMessagesRecvByteBufAllocator(int var1) {
      this.respectMaybeMoreData = true;
      this.maxMessagesPerRead(var1);
   }

   public int maxMessagesPerRead() {
      return this.maxMessagesPerRead;
   }

   public MaxMessagesRecvByteBufAllocator maxMessagesPerRead(int var1) {
      if (var1 > 0) {
         this.maxMessagesPerRead = var1;
         return this;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("maxMessagesPerRead: ");
         var2.append(var1);
         var2.append(" (expected: > 0)");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public DefaultMaxMessagesRecvByteBufAllocator respectMaybeMoreData(boolean var1) {
      this.respectMaybeMoreData = var1;
      return this;
   }

   public final boolean respectMaybeMoreData() {
      return this.respectMaybeMoreData;
   }

   public abstract class MaxMessageHandle implements RecvByteBufAllocator.ExtendedHandle {
      private int attemptedBytesRead;
      private ChannelConfig config;
      private final UncheckedBooleanSupplier defaultMaybeMoreSupplier;
      private int lastBytesRead;
      private int maxMessagePerRead;
      private final boolean respectMaybeMoreData;
      final DefaultMaxMessagesRecvByteBufAllocator this$0;
      private int totalBytesRead;
      private int totalMessages;

      public MaxMessageHandle(DefaultMaxMessagesRecvByteBufAllocator var1) {
         this.this$0 = var1;
         this.respectMaybeMoreData = var1.respectMaybeMoreData;
         this.defaultMaybeMoreSupplier = new UncheckedBooleanSupplier(this) {
            final MaxMessageHandle this$1;

            {
               this.this$1 = var1;
            }

            public boolean get() {
               boolean var1;
               if (this.this$1.attemptedBytesRead == this.this$1.lastBytesRead) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }
         };
      }

      public ByteBuf allocate(ByteBufAllocator var1) {
         return var1.ioBuffer(this.guess());
      }

      public int attemptedBytesRead() {
         return this.attemptedBytesRead;
      }

      public void attemptedBytesRead(int var1) {
         this.attemptedBytesRead = var1;
      }

      public boolean continueReading() {
         return this.continueReading(this.defaultMaybeMoreSupplier);
      }

      public boolean continueReading(UncheckedBooleanSupplier var1) {
         boolean var2;
         if (this.config.isAutoRead() && (!this.respectMaybeMoreData || var1.get()) && this.totalMessages < this.maxMessagePerRead && this.totalBytesRead > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public final void incMessagesRead(int var1) {
         this.totalMessages += var1;
      }

      public final int lastBytesRead() {
         return this.lastBytesRead;
      }

      public void lastBytesRead(int var1) {
         this.lastBytesRead = var1;
         if (var1 > 0) {
            this.totalBytesRead += var1;
         }

      }

      public void readComplete() {
      }

      public void reset(ChannelConfig var1) {
         this.config = var1;
         this.maxMessagePerRead = this.this$0.maxMessagesPerRead();
         this.totalBytesRead = 0;
         this.totalMessages = 0;
      }

      protected final int totalBytesRead() {
         int var2 = this.totalBytesRead;
         int var1 = var2;
         if (var2 < 0) {
            var1 = Integer.MAX_VALUE;
         }

         return var1;
      }
   }
}
