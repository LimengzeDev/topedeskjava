package io.netty.channel;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;

public final class DefaultMessageSizeEstimator implements MessageSizeEstimator {
   public static final MessageSizeEstimator DEFAULT = new DefaultMessageSizeEstimator(8);
   private final MessageSizeEstimator.Handle handle;

   public DefaultMessageSizeEstimator(int var1) {
      if (var1 >= 0) {
         this.handle = new HandleImpl(var1);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("unknownSize: ");
         var2.append(var1);
         var2.append(" (expected: >= 0)");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public MessageSizeEstimator.Handle newHandle() {
      return this.handle;
   }

   private static final class HandleImpl implements MessageSizeEstimator.Handle {
      private final int unknownSize;

      private HandleImpl(int var1) {
         this.unknownSize = var1;
      }

      // $FF: synthetic method
      HandleImpl(int var1, Object var2) {
         this(var1);
      }

      public int size(Object var1) {
         if (var1 instanceof ByteBuf) {
            return ((ByteBuf)var1).readableBytes();
         } else if (var1 instanceof ByteBufHolder) {
            return ((ByteBufHolder)var1).content().readableBytes();
         } else {
            return var1 instanceof FileRegion ? 0 : this.unknownSize;
         }
      }
   }
}
