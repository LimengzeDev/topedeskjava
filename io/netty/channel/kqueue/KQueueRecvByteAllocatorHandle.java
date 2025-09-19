package io.netty.channel.kqueue;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelConfig;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.util.UncheckedBooleanSupplier;
import io.netty.util.internal.ObjectUtil;

final class KQueueRecvByteAllocatorHandle implements RecvByteBufAllocator.ExtendedHandle {
   private final UncheckedBooleanSupplier defaultMaybeMoreDataSupplier = new UncheckedBooleanSupplier(this) {
      final KQueueRecvByteAllocatorHandle this$0;

      {
         this.this$0 = var1;
      }

      public boolean get() {
         return this.this$0.maybeMoreDataToRead();
      }
   };
   private final RecvByteBufAllocator.ExtendedHandle delegate;
   private long numberBytesPending;
   private boolean overrideGuess;
   private boolean readEOF;

   KQueueRecvByteAllocatorHandle(RecvByteBufAllocator.ExtendedHandle var1) {
      this.delegate = (RecvByteBufAllocator.ExtendedHandle)ObjectUtil.checkNotNull(var1, "handle");
   }

   private int guess0() {
      return (int)Math.min(this.numberBytesPending, 2147483647L);
   }

   public ByteBuf allocate(ByteBufAllocator var1) {
      ByteBuf var2;
      if (this.overrideGuess) {
         var2 = var1.ioBuffer(this.guess0());
      } else {
         var2 = this.delegate.allocate(var1);
      }

      return var2;
   }

   public int attemptedBytesRead() {
      return this.delegate.attemptedBytesRead();
   }

   public void attemptedBytesRead(int var1) {
      this.delegate.attemptedBytesRead(var1);
   }

   public boolean continueReading() {
      return this.delegate.continueReading(this.defaultMaybeMoreDataSupplier);
   }

   public boolean continueReading(UncheckedBooleanSupplier var1) {
      return this.delegate.continueReading(var1);
   }

   public int guess() {
      int var1;
      if (this.overrideGuess) {
         var1 = this.guess0();
      } else {
         var1 = this.delegate.guess();
      }

      return var1;
   }

   public void incMessagesRead(int var1) {
      this.delegate.incMessagesRead(var1);
   }

   public int lastBytesRead() {
      return this.delegate.lastBytesRead();
   }

   public void lastBytesRead(int var1) {
      long var2 = 0L;
      if (var1 >= 0) {
         var2 = Math.max(0L, this.numberBytesPending - (long)var1);
      }

      this.numberBytesPending = var2;
      this.delegate.lastBytesRead(var1);
   }

   boolean maybeMoreDataToRead() {
      boolean var1;
      if (this.numberBytesPending == 0L && !this.readEOF) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   void numberBytesPending(long var1) {
      this.numberBytesPending = var1;
   }

   public void readComplete() {
      this.delegate.readComplete();
   }

   void readEOF() {
      this.readEOF = true;
   }

   public void reset(ChannelConfig var1) {
      this.overrideGuess = ((KQueueChannelConfig)var1).getRcvAllocTransportProvidesGuess();
      this.delegate.reset(var1);
   }
}
