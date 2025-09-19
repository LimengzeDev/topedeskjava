package io.netty.channel.epoll;

import io.netty.channel.RecvByteBufAllocator;

final class EpollRecvByteAllocatorStreamingHandle extends EpollRecvByteAllocatorHandle {
   public EpollRecvByteAllocatorStreamingHandle(RecvByteBufAllocator.ExtendedHandle var1) {
      super(var1);
   }

   boolean maybeMoreDataToRead() {
      boolean var1;
      if (this.lastBytesRead() != this.attemptedBytesRead() && !this.isReceivedRdHup()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }
}
