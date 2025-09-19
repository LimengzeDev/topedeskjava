package io.netty.buffer;

import io.netty.util.internal.LongCounter;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import java.nio.ByteBuffer;

public final class UnpooledByteBufAllocator extends AbstractByteBufAllocator implements ByteBufAllocatorMetricProvider {
   public static final UnpooledByteBufAllocator DEFAULT = new UnpooledByteBufAllocator(PlatformDependent.directBufferPreferred());
   private final boolean disableLeakDetector;
   private final UnpooledByteBufAllocatorMetric metric;
   private final boolean noCleaner;

   public UnpooledByteBufAllocator(boolean var1) {
      this(var1, false);
   }

   public UnpooledByteBufAllocator(boolean var1, boolean var2) {
      this(var1, var2, PlatformDependent.useDirectBufferNoCleaner());
   }

   public UnpooledByteBufAllocator(boolean var1, boolean var2, boolean var3) {
      super(var1);
      this.metric = new UnpooledByteBufAllocatorMetric();
      this.disableLeakDetector = var2;
      if (var3 && PlatformDependent.hasUnsafe() && PlatformDependent.hasDirectBufferNoCleanerConstructor()) {
         var1 = true;
      } else {
         var1 = false;
      }

      this.noCleaner = var1;
   }

   public CompositeByteBuf compositeDirectBuffer(int var1) {
      CompositeByteBuf var2 = new CompositeByteBuf(this, true, var1);
      if (!this.disableLeakDetector) {
         var2 = toLeakAwareBuffer(var2);
      }

      return var2;
   }

   public CompositeByteBuf compositeHeapBuffer(int var1) {
      CompositeByteBuf var2 = new CompositeByteBuf(this, false, var1);
      if (!this.disableLeakDetector) {
         var2 = toLeakAwareBuffer(var2);
      }

      return var2;
   }

   void decrementDirect(int var1) {
      this.metric.directCounter.add((long)(-var1));
   }

   void decrementHeap(int var1) {
      this.metric.heapCounter.add((long)(-var1));
   }

   void incrementDirect(int var1) {
      this.metric.directCounter.add((long)var1);
   }

   void incrementHeap(int var1) {
      this.metric.heapCounter.add((long)var1);
   }

   public boolean isDirectBufferPooled() {
      return false;
   }

   public ByteBufAllocatorMetric metric() {
      return this.metric;
   }

   protected ByteBuf newDirectBuffer(int var1, int var2) {
      Object var3;
      if (PlatformDependent.hasUnsafe()) {
         if (this.noCleaner) {
            var3 = new InstrumentedUnpooledUnsafeNoCleanerDirectByteBuf(this, var1, var2);
         } else {
            var3 = new InstrumentedUnpooledUnsafeDirectByteBuf(this, var1, var2);
         }
      } else {
         var3 = new InstrumentedUnpooledDirectByteBuf(this, var1, var2);
      }

      if (!this.disableLeakDetector) {
         var3 = toLeakAwareBuffer((ByteBuf)var3);
      }

      return (ByteBuf)var3;
   }

   protected ByteBuf newHeapBuffer(int var1, int var2) {
      Object var3;
      if (PlatformDependent.hasUnsafe()) {
         var3 = new InstrumentedUnpooledUnsafeHeapByteBuf(this, var1, var2);
      } else {
         var3 = new InstrumentedUnpooledHeapByteBuf(this, var1, var2);
      }

      return (ByteBuf)var3;
   }

   private static final class InstrumentedUnpooledDirectByteBuf extends UnpooledDirectByteBuf {
      InstrumentedUnpooledDirectByteBuf(UnpooledByteBufAllocator var1, int var2, int var3) {
         super(var1, var2, var3);
      }

      protected ByteBuffer allocateDirect(int var1) {
         ByteBuffer var2 = super.allocateDirect(var1);
         ((UnpooledByteBufAllocator)this.alloc()).incrementDirect(var2.capacity());
         return var2;
      }

      protected void freeDirect(ByteBuffer var1) {
         int var2 = var1.capacity();
         super.freeDirect(var1);
         ((UnpooledByteBufAllocator)this.alloc()).decrementDirect(var2);
      }
   }

   private static final class InstrumentedUnpooledHeapByteBuf extends UnpooledHeapByteBuf {
      InstrumentedUnpooledHeapByteBuf(UnpooledByteBufAllocator var1, int var2, int var3) {
         super(var1, var2, var3);
      }

      byte[] allocateArray(int var1) {
         byte[] var2 = super.allocateArray(var1);
         ((UnpooledByteBufAllocator)this.alloc()).incrementHeap(var2.length);
         return var2;
      }

      void freeArray(byte[] var1) {
         int var2 = var1.length;
         super.freeArray(var1);
         ((UnpooledByteBufAllocator)this.alloc()).decrementHeap(var2);
      }
   }

   private static final class InstrumentedUnpooledUnsafeDirectByteBuf extends UnpooledUnsafeDirectByteBuf {
      InstrumentedUnpooledUnsafeDirectByteBuf(UnpooledByteBufAllocator var1, int var2, int var3) {
         super(var1, var2, var3);
      }

      protected ByteBuffer allocateDirect(int var1) {
         ByteBuffer var2 = super.allocateDirect(var1);
         ((UnpooledByteBufAllocator)this.alloc()).incrementDirect(var2.capacity());
         return var2;
      }

      protected void freeDirect(ByteBuffer var1) {
         int var2 = var1.capacity();
         super.freeDirect(var1);
         ((UnpooledByteBufAllocator)this.alloc()).decrementDirect(var2);
      }
   }

   private static final class InstrumentedUnpooledUnsafeHeapByteBuf extends UnpooledUnsafeHeapByteBuf {
      InstrumentedUnpooledUnsafeHeapByteBuf(UnpooledByteBufAllocator var1, int var2, int var3) {
         super(var1, var2, var3);
      }

      byte[] allocateArray(int var1) {
         byte[] var2 = super.allocateArray(var1);
         ((UnpooledByteBufAllocator)this.alloc()).incrementHeap(var2.length);
         return var2;
      }

      void freeArray(byte[] var1) {
         int var2 = var1.length;
         super.freeArray(var1);
         ((UnpooledByteBufAllocator)this.alloc()).decrementHeap(var2);
      }
   }

   private static final class InstrumentedUnpooledUnsafeNoCleanerDirectByteBuf extends UnpooledUnsafeNoCleanerDirectByteBuf {
      InstrumentedUnpooledUnsafeNoCleanerDirectByteBuf(UnpooledByteBufAllocator var1, int var2, int var3) {
         super(var1, var2, var3);
      }

      protected ByteBuffer allocateDirect(int var1) {
         ByteBuffer var2 = super.allocateDirect(var1);
         ((UnpooledByteBufAllocator)this.alloc()).incrementDirect(var2.capacity());
         return var2;
      }

      protected void freeDirect(ByteBuffer var1) {
         int var2 = var1.capacity();
         super.freeDirect(var1);
         ((UnpooledByteBufAllocator)this.alloc()).decrementDirect(var2);
      }

      ByteBuffer reallocateDirect(ByteBuffer var1, int var2) {
         int var3 = var1.capacity();
         var1 = super.reallocateDirect(var1, var2);
         ((UnpooledByteBufAllocator)this.alloc()).incrementDirect(var1.capacity() - var3);
         return var1;
      }
   }

   private static final class UnpooledByteBufAllocatorMetric implements ByteBufAllocatorMetric {
      final LongCounter directCounter;
      final LongCounter heapCounter;

      private UnpooledByteBufAllocatorMetric() {
         this.directCounter = PlatformDependent.newLongCounter();
         this.heapCounter = PlatformDependent.newLongCounter();
      }

      // $FF: synthetic method
      UnpooledByteBufAllocatorMetric(Object var1) {
         this();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(StringUtil.simpleClassName((Object)this));
         var1.append("(usedHeapMemory: ");
         var1.append(this.usedHeapMemory());
         var1.append("; usedDirectMemory: ");
         var1.append(this.usedDirectMemory());
         var1.append(')');
         return var1.toString();
      }

      public long usedDirectMemory() {
         return this.directCounter.value();
      }

      public long usedHeapMemory() {
         return this.heapCounter.value();
      }
   }
}
