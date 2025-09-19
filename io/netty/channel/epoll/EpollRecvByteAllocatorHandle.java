package io.netty.channel.epoll;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelConfig;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.util.UncheckedBooleanSupplier;
import io.netty.util.internal.ObjectUtil;

class EpollRecvByteAllocatorHandle implements RecvByteBufAllocator.ExtendedHandle {
   private final UncheckedBooleanSupplier defaultMaybeMoreDataSupplier = new UncheckedBooleanSupplier(this) {
      final EpollRecvByteAllocatorHandle this$0;

      {
         this.this$0 = var1;
      }

      public boolean get() {
         return this.this$0.maybeMoreDataToRead();
      }
   };
   private final RecvByteBufAllocator.ExtendedHandle delegate;
   private boolean isEdgeTriggered;
   private boolean receivedRdHup;

   EpollRecvByteAllocatorHandle(RecvByteBufAllocator.ExtendedHandle var1) {
      this.delegate = (RecvByteBufAllocator.ExtendedHandle)ObjectUtil.checkNotNull(var1, "handle");
   }

   public final ByteBuf allocate(ByteBufAllocator var1) {
      return this.delegate.allocate(var1);
   }

   public final int attemptedBytesRead() {
      return this.delegate.attemptedBytesRead();
   }

   public final void attemptedBytesRead(int var1) {
      this.delegate.attemptedBytesRead(var1);
   }

   public final boolean continueReading() {
      return this.delegate.continueReading(this.defaultMaybeMoreDataSupplier);
   }

   public final boolean continueReading(UncheckedBooleanSupplier var1) {
      return this.delegate.continueReading(var1);
   }

   final void edgeTriggered(boolean var1) {
      this.isEdgeTriggered = var1;
   }

   public final int guess() {
      return this.delegate.guess();
   }

   public final void incMessagesRead(int var1) {
      this.delegate.incMessagesRead(var1);
   }

   final boolean isEdgeTriggered() {
      return this.isEdgeTriggered;
   }

   final boolean isReceivedRdHup() {
      return this.receivedRdHup;
   }

   public final int lastBytesRead() {
      return this.delegate.lastBytesRead();
   }

   public final void lastBytesRead(int var1) {
      this.delegate.lastBytesRead(var1);
   }

   boolean maybeMoreDataToRead() {
      boolean var1;
      if ((!this.isEdgeTriggered || this.lastBytesRead() <= 0) && (this.isEdgeTriggered || this.lastBytesRead() != this.attemptedBytesRead()) && !this.receivedRdHup) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public final void readComplete() {
      this.delegate.readComplete();
   }

   final void receivedRdHup() {
      this.receivedRdHup = true;
   }

   public final void reset(ChannelConfig var1) {
      this.delegate.reset(var1);
   }
}
