package io.netty.channel;

import java.util.ArrayList;

public class AdaptiveRecvByteBufAllocator extends DefaultMaxMessagesRecvByteBufAllocator {
   @Deprecated
   public static final AdaptiveRecvByteBufAllocator DEFAULT;
   static final int DEFAULT_INITIAL = 1024;
   static final int DEFAULT_MAXIMUM = 65536;
   static final int DEFAULT_MINIMUM = 64;
   private static final int INDEX_DECREMENT = 1;
   private static final int INDEX_INCREMENT = 4;
   private static final int[] SIZE_TABLE;
   private final int initial;
   private final int maxIndex;
   private final int minIndex;

   static {
      ArrayList var2 = new ArrayList();
      int var0 = 16;

      while(true) {
         int var1 = 512;
         if (var0 >= 512) {
            while(var1 > 0) {
               var2.add(var1);
               var1 <<= 1;
            }

            SIZE_TABLE = new int[var2.size()];
            var0 = 0;

            while(true) {
               int[] var3 = SIZE_TABLE;
               if (var0 >= var3.length) {
                  DEFAULT = new AdaptiveRecvByteBufAllocator();
                  return;
               }

               var3[var0] = (Integer)var2.get(var0);
               ++var0;
            }
         }

         var2.add(var0);
         var0 += 16;
      }
   }

   public AdaptiveRecvByteBufAllocator() {
      this(64, 1024, 65536);
   }

   public AdaptiveRecvByteBufAllocator(int var1, int var2, int var3) {
      StringBuilder var5;
      if (var1 > 0) {
         if (var2 >= var1) {
            if (var3 >= var2) {
               int var4 = getSizeTableIndex(var1);
               int[] var6 = SIZE_TABLE;
               if (var6[var4] < var1) {
                  this.minIndex = var4 + 1;
               } else {
                  this.minIndex = var4;
               }

               var1 = getSizeTableIndex(var3);
               if (var6[var1] > var3) {
                  this.maxIndex = var1 - 1;
               } else {
                  this.maxIndex = var1;
               }

               this.initial = var2;
            } else {
               var5 = new StringBuilder();
               var5.append("maximum: ");
               var5.append(var3);
               throw new IllegalArgumentException(var5.toString());
            }
         } else {
            var5 = new StringBuilder();
            var5.append("initial: ");
            var5.append(var2);
            throw new IllegalArgumentException(var5.toString());
         }
      } else {
         var5 = new StringBuilder();
         var5.append("minimum: ");
         var5.append(var1);
         throw new IllegalArgumentException(var5.toString());
      }
   }

   private static int getSizeTableIndex(int var0) {
      int var2 = SIZE_TABLE.length - 1;
      int var1 = 0;

      while(var2 >= var1) {
         if (var2 == var1) {
            return var2;
         }

         int var4 = var1 + var2 >>> 1;
         int[] var6 = SIZE_TABLE;
         int var5 = var6[var4];
         int var3 = var4 + 1;
         if (var0 > var6[var3]) {
            var1 = var3;
         } else {
            if (var0 >= var5) {
               if (var0 == var5) {
                  return var4;
               }

               return var3;
            }

            var2 = var4 - 1;
         }
      }

      return var1;
   }

   public RecvByteBufAllocator.Handle newHandle() {
      return new HandleImpl(this, this.minIndex, this.maxIndex, this.initial);
   }

   public AdaptiveRecvByteBufAllocator respectMaybeMoreData(boolean var1) {
      super.respectMaybeMoreData(var1);
      return this;
   }

   private final class HandleImpl extends DefaultMaxMessagesRecvByteBufAllocator.MaxMessageHandle {
      private boolean decreaseNow;
      private int index;
      private final int maxIndex;
      private final int minIndex;
      private int nextReceiveBufferSize;
      final AdaptiveRecvByteBufAllocator this$0;

      public HandleImpl(AdaptiveRecvByteBufAllocator var1, int var2, int var3, int var4) {
         super();
         this.this$0 = var1;
         this.minIndex = var2;
         this.maxIndex = var3;
         this.index = AdaptiveRecvByteBufAllocator.getSizeTableIndex(var4);
         this.nextReceiveBufferSize = AdaptiveRecvByteBufAllocator.SIZE_TABLE[this.index];
      }

      private void record(int var1) {
         if (var1 <= AdaptiveRecvByteBufAllocator.SIZE_TABLE[Math.max(0, this.index - 1 - 1)]) {
            if (this.decreaseNow) {
               this.index = Math.max(this.index - 1, this.minIndex);
               this.nextReceiveBufferSize = AdaptiveRecvByteBufAllocator.SIZE_TABLE[this.index];
               this.decreaseNow = false;
            } else {
               this.decreaseNow = true;
            }
         } else if (var1 >= this.nextReceiveBufferSize) {
            this.index = Math.min(this.index + 4, this.maxIndex);
            this.nextReceiveBufferSize = AdaptiveRecvByteBufAllocator.SIZE_TABLE[this.index];
            this.decreaseNow = false;
         }

      }

      public int guess() {
         return this.nextReceiveBufferSize;
      }

      public void lastBytesRead(int var1) {
         if (var1 == this.attemptedBytesRead()) {
            this.record(var1);
         }

         super.lastBytesRead(var1);
      }

      public void readComplete() {
         this.record(this.totalBytesRead());
      }
   }
}
