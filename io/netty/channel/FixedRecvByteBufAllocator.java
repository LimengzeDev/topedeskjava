package io.netty.channel;

public class FixedRecvByteBufAllocator extends DefaultMaxMessagesRecvByteBufAllocator {
   private final int bufferSize;

   public FixedRecvByteBufAllocator(int var1) {
      if (var1 > 0) {
         this.bufferSize = var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("bufferSize must greater than 0: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public RecvByteBufAllocator.Handle newHandle() {
      return new HandleImpl(this, this.bufferSize);
   }

   public FixedRecvByteBufAllocator respectMaybeMoreData(boolean var1) {
      super.respectMaybeMoreData(var1);
      return this;
   }

   private final class HandleImpl extends DefaultMaxMessagesRecvByteBufAllocator.MaxMessageHandle {
      private final int bufferSize;
      final FixedRecvByteBufAllocator this$0;

      public HandleImpl(FixedRecvByteBufAllocator var1, int var2) {
         super();
         this.this$0 = var1;
         this.bufferSize = var2;
      }

      public int guess() {
         return this.bufferSize;
      }
   }
}
