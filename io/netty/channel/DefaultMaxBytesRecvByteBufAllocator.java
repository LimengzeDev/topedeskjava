package io.netty.channel;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.util.UncheckedBooleanSupplier;
import java.util.AbstractMap;
import java.util.Map;

public class DefaultMaxBytesRecvByteBufAllocator implements MaxBytesRecvByteBufAllocator {
   private volatile int maxBytesPerIndividualRead;
   private volatile int maxBytesPerRead;

   public DefaultMaxBytesRecvByteBufAllocator() {
      this(65536, 65536);
   }

   public DefaultMaxBytesRecvByteBufAllocator(int var1, int var2) {
      checkMaxBytesPerReadPair(var1, var2);
      this.maxBytesPerRead = var1;
      this.maxBytesPerIndividualRead = var2;
   }

   private static void checkMaxBytesPerReadPair(int var0, int var1) {
      StringBuilder var2;
      if (var0 > 0) {
         if (var1 > 0) {
            if (var0 < var1) {
               var2 = new StringBuilder();
               var2.append("maxBytesPerRead cannot be less than maxBytesPerIndividualRead (");
               var2.append(var1);
               var2.append("): ");
               var2.append(var0);
               throw new IllegalArgumentException(var2.toString());
            }
         } else {
            var2 = new StringBuilder();
            var2.append("maxBytesPerIndividualRead: ");
            var2.append(var1);
            var2.append(" (expected: > 0)");
            throw new IllegalArgumentException(var2.toString());
         }
      } else {
         var2 = new StringBuilder();
         var2.append("maxBytesPerRead: ");
         var2.append(var0);
         var2.append(" (expected: > 0)");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public int maxBytesPerIndividualRead() {
      return this.maxBytesPerIndividualRead;
   }

   public DefaultMaxBytesRecvByteBufAllocator maxBytesPerIndividualRead(int var1) {
      StringBuilder var3;
      if (var1 > 0) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label181: {
            int var2;
            try {
               var2 = this.maxBytesPerRead();
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label181;
            }

            if (var1 <= var2) {
               label175:
               try {
                  this.maxBytesPerIndividualRead = var1;
                  return this;
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label175;
               }
            } else {
               label177:
               try {
                  var3 = new StringBuilder();
                  var3.append("maxBytesPerIndividualRead cannot be greater than maxBytesPerRead (");
                  var3.append(var2);
                  var3.append("): ");
                  var3.append(var1);
                  IllegalArgumentException var4 = new IllegalArgumentException(var3.toString());
                  throw var4;
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label177;
               }
            }
         }

         while(true) {
            Throwable var25 = var10000;

            try {
               throw var25;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               continue;
            }
         }
      } else {
         var3 = new StringBuilder();
         var3.append("maxBytesPerIndividualRead: ");
         var3.append(var1);
         var3.append(" (expected: > 0)");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public int maxBytesPerRead() {
      return this.maxBytesPerRead;
   }

   public DefaultMaxBytesRecvByteBufAllocator maxBytesPerRead(int var1) {
      StringBuilder var3;
      if (var1 > 0) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label181: {
            int var2;
            try {
               var2 = this.maxBytesPerIndividualRead();
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label181;
            }

            if (var1 >= var2) {
               label175:
               try {
                  this.maxBytesPerRead = var1;
                  return this;
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label175;
               }
            } else {
               label177:
               try {
                  var3 = new StringBuilder();
                  var3.append("maxBytesPerRead cannot be less than maxBytesPerIndividualRead (");
                  var3.append(var2);
                  var3.append("): ");
                  var3.append(var1);
                  IllegalArgumentException var4 = new IllegalArgumentException(var3.toString());
                  throw var4;
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label177;
               }
            }
         }

         while(true) {
            Throwable var25 = var10000;

            try {
               throw var25;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               continue;
            }
         }
      } else {
         var3 = new StringBuilder();
         var3.append("maxBytesPerRead: ");
         var3.append(var1);
         var3.append(" (expected: > 0)");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public DefaultMaxBytesRecvByteBufAllocator maxBytesPerReadPair(int param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   public Map.Entry<Integer, Integer> maxBytesPerReadPair() {
      synchronized(this){}

      AbstractMap.SimpleEntry var1;
      try {
         var1 = new AbstractMap.SimpleEntry(this.maxBytesPerRead, this.maxBytesPerIndividualRead);
      } finally {
         ;
      }

      return var1;
   }

   public RecvByteBufAllocator.Handle newHandle() {
      return new HandleImpl(this);
   }

   private final class HandleImpl implements RecvByteBufAllocator.ExtendedHandle {
      private int attemptBytesRead;
      private int bytesToRead;
      private final UncheckedBooleanSupplier defaultMaybeMoreSupplier;
      private int individualReadMax;
      private int lastBytesRead;
      final DefaultMaxBytesRecvByteBufAllocator this$0;

      private HandleImpl(DefaultMaxBytesRecvByteBufAllocator var1) {
         this.this$0 = var1;
         this.defaultMaybeMoreSupplier = new UncheckedBooleanSupplier(this) {
            final HandleImpl this$1;

            {
               this.this$1 = var1;
            }

            public boolean get() {
               boolean var1;
               if (this.this$1.attemptBytesRead == this.this$1.lastBytesRead) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }
         };
      }

      // $FF: synthetic method
      HandleImpl(DefaultMaxBytesRecvByteBufAllocator var1, Object var2) {
         this(var1);
      }

      public ByteBuf allocate(ByteBufAllocator var1) {
         return var1.ioBuffer(this.guess());
      }

      public int attemptedBytesRead() {
         return this.attemptBytesRead;
      }

      public void attemptedBytesRead(int var1) {
         this.attemptBytesRead = var1;
      }

      public boolean continueReading() {
         return this.continueReading(this.defaultMaybeMoreSupplier);
      }

      public boolean continueReading(UncheckedBooleanSupplier var1) {
         boolean var2;
         if (this.bytesToRead > 0 && var1.get()) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public int guess() {
         return Math.min(this.individualReadMax, this.bytesToRead);
      }

      public void incMessagesRead(int var1) {
      }

      public int lastBytesRead() {
         return this.lastBytesRead;
      }

      public void lastBytesRead(int var1) {
         this.lastBytesRead = var1;
         this.bytesToRead -= var1;
      }

      public void readComplete() {
      }

      public void reset(ChannelConfig var1) {
         this.bytesToRead = this.this$0.maxBytesPerRead();
         this.individualReadMax = this.this$0.maxBytesPerIndividualRead();
      }
   }
}
