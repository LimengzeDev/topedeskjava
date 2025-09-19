package io.netty.buffer;

import io.netty.util.internal.LongCounter;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

abstract class PoolArena<T> implements PoolArenaMetric {
   static final boolean $assertionsDisabled = false;
   static final boolean HAS_UNSAFE = PlatformDependent.hasUnsafe();
   static final int numTinySubpagePools = 32;
   private final LongCounter activeBytesHuge = PlatformDependent.newLongCounter();
   private final LongCounter allocationsHuge = PlatformDependent.newLongCounter();
   private long allocationsNormal;
   private final LongCounter allocationsSmall = PlatformDependent.newLongCounter();
   private final LongCounter allocationsTiny = PlatformDependent.newLongCounter();
   private final List<PoolChunkListMetric> chunkListMetrics;
   final int chunkSize;
   private final LongCounter deallocationsHuge = PlatformDependent.newLongCounter();
   private long deallocationsNormal;
   private long deallocationsSmall;
   private long deallocationsTiny;
   final int directMemoryCacheAlignment;
   final int directMemoryCacheAlignmentMask;
   private final int maxOrder;
   final int numSmallSubpagePools;
   final AtomicInteger numThreadCaches = new AtomicInteger();
   final int pageShifts;
   final int pageSize;
   final PooledByteBufAllocator parent;
   private final PoolChunkList<T> q000;
   private final PoolChunkList<T> q025;
   private final PoolChunkList<T> q050;
   private final PoolChunkList<T> q075;
   private final PoolChunkList<T> q100;
   private final PoolChunkList<T> qInit;
   private final PoolSubpage<T>[] smallSubpagePools;
   final int subpageOverflowMask;
   private final PoolSubpage<T>[] tinySubpagePools;

   protected PoolArena(PooledByteBufAllocator var1, int var2, int var3, int var4, int var5, int var6) {
      this.parent = var1;
      this.pageSize = var2;
      this.maxOrder = var3;
      this.pageShifts = var4;
      this.chunkSize = var5;
      this.directMemoryCacheAlignment = var6;
      this.directMemoryCacheAlignmentMask = var6 - 1;
      this.subpageOverflowMask = ~(var2 - 1);
      this.tinySubpagePools = this.newSubpagePoolArray(32);
      byte var15 = 0;
      var3 = 0;

      while(true) {
         PoolSubpage[] var13 = this.tinySubpagePools;
         if (var3 >= var13.length) {
            var3 = var4 - 9;
            this.numSmallSubpagePools = var3;
            this.smallSubpagePools = this.newSubpagePoolArray(var3);
            var3 = var15;

            while(true) {
               var13 = this.smallSubpagePools;
               if (var3 >= var13.length) {
                  PoolChunkList var12 = new PoolChunkList(this, (PoolChunkList)null, 100, Integer.MAX_VALUE, var5);
                  this.q100 = var12;
                  PoolChunkList var11 = new PoolChunkList(this, var12, 75, 100, var5);
                  this.q075 = var11;
                  PoolChunkList var8 = new PoolChunkList(this, var11, 50, 100, var5);
                  this.q050 = var8;
                  PoolChunkList var10 = new PoolChunkList(this, var8, 25, 75, var5);
                  this.q025 = var10;
                  PoolChunkList var14 = new PoolChunkList(this, var10, 1, 50, var5);
                  this.q000 = var14;
                  PoolChunkList var9 = new PoolChunkList(this, var14, Integer.MIN_VALUE, 25, var5);
                  this.qInit = var9;
                  var12.prevList(var11);
                  var11.prevList(var8);
                  var8.prevList(var10);
                  var10.prevList(var14);
                  var14.prevList((PoolChunkList)null);
                  var9.prevList(var9);
                  ArrayList var7 = new ArrayList(6);
                  var7.add(var9);
                  var7.add(var14);
                  var7.add(var10);
                  var7.add(var8);
                  var7.add(var11);
                  var7.add(var12);
                  this.chunkListMetrics = Collections.unmodifiableList(var7);
                  return;
               }

               var13[var3] = this.newSubpagePoolHead(var2);
               ++var3;
            }
         }

         var13[var3] = this.newSubpagePoolHead(var2);
         ++var3;
      }
   }

   private void allocate(PoolThreadCache param1, PooledByteBuf<T> param2, int param3) {
      // $FF: Couldn't be decompiled
   }

   private void allocateHuge(PooledByteBuf<T> var1, int var2) {
      PoolChunk var3 = this.newUnpooledChunk(var2);
      this.activeBytesHuge.add((long)var3.chunkSize());
      var1.initUnpooled(var3, var2);
      this.allocationsHuge.increment();
   }

   private void allocateNormal(PooledByteBuf<T> var1, int var2, int var3) {
      if (!this.q050.allocate(var1, var2, var3) && !this.q025.allocate(var1, var2, var3) && !this.q000.allocate(var1, var2, var3) && !this.qInit.allocate(var1, var2, var3) && !this.q075.allocate(var1, var2, var3)) {
         PoolChunk var4 = this.newChunk(this.pageSize, this.maxOrder, this.pageShifts, this.chunkSize);
         var4.initBuf(var1, var4.allocate(var3), var2);
         this.qInit.add(var4);
      }

   }

   private static void appendPoolSubPages(StringBuilder var0, PoolSubpage<?>[] var1) {
      for(int var2 = 0; var2 < var1.length; ++var2) {
         PoolSubpage var5 = var1[var2];
         if (var5.next != var5) {
            var0.append(StringUtil.NEWLINE);
            var0.append(var2);
            var0.append(": ");
            PoolSubpage var3 = var5.next;

            PoolSubpage var4;
            do {
               var0.append(var3);
               var4 = var3.next;
               var3 = var4;
            } while(var4 != var5);
         }
      }

   }

   private void destroyPoolChunkLists(PoolChunkList<T>... var1) {
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var1[var2].destroy(this);
      }

   }

   private static void destroyPoolSubPages(PoolSubpage<?>[] var0) {
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         var0[var1].destroy();
      }

   }

   private void incTinySmallAllocation(boolean var1) {
      if (var1) {
         this.allocationsTiny.increment();
      } else {
         this.allocationsSmall.increment();
      }

   }

   static boolean isTiny(int var0) {
      boolean var1;
      if ((var0 & -512) == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private PoolSubpage<T>[] newSubpagePoolArray(int var1) {
      return new PoolSubpage[var1];
   }

   private PoolSubpage<T> newSubpagePoolHead(int var1) {
      PoolSubpage var2 = new PoolSubpage(var1);
      var2.prev = var2;
      var2.next = var2;
      return var2;
   }

   private SizeClass sizeClass(int var1) {
      if (!this.isTinyOrSmall(var1)) {
         return PoolArena.SizeClass.Normal;
      } else {
         SizeClass var2;
         if (isTiny(var1)) {
            var2 = PoolArena.SizeClass.Tiny;
         } else {
            var2 = PoolArena.SizeClass.Small;
         }

         return var2;
      }
   }

   static int smallIdx(int var0) {
      int var1 = var0 >>> 10;

      for(var0 = 0; var1 != 0; ++var0) {
         var1 >>>= 1;
      }

      return var0;
   }

   private static List<PoolSubpageMetric> subPageMetricList(PoolSubpage<?>[] var0) {
      ArrayList var5 = new ArrayList();
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         PoolSubpage var6 = var0[var1];
         if (var6.next != var6) {
            PoolSubpage var3 = var6.next;

            PoolSubpage var4;
            do {
               var5.add(var3);
               var4 = var3.next;
               var3 = var4;
            } while(var4 != var6);
         }
      }

      return var5;
   }

   static int tinyIdx(int var0) {
      return var0 >>> 4;
   }

   int alignCapacity(int var1) {
      int var2 = this.directMemoryCacheAlignmentMask & var1;
      if (var2 != 0) {
         var1 = var1 + this.directMemoryCacheAlignment - var2;
      }

      return var1;
   }

   PooledByteBuf<T> allocate(PoolThreadCache var1, int var2, int var3) {
      PooledByteBuf var4 = this.newByteBuf(var3);
      this.allocate(var1, var4, var2);
      return var4;
   }

   public List<PoolChunkListMetric> chunkLists() {
      return this.chunkListMetrics;
   }

   protected abstract void destroyChunk(PoolChunk<T> var1);

   protected final void finalize() throws Throwable {
      try {
         super.finalize();
      } finally {
         destroyPoolSubPages(this.smallSubpagePools);
         destroyPoolSubPages(this.tinySubpagePools);
         this.destroyPoolChunkLists(this.qInit, this.q000, this.q025, this.q050, this.q075, this.q100);
      }

   }

   PoolSubpage<T> findSubpagePoolHead(int var1) {
      PoolSubpage[] var4;
      if (isTiny(var1)) {
         var1 >>>= 4;
         var4 = this.tinySubpagePools;
      } else {
         byte var3 = 0;
         int var2 = var1 >>> 10;

         for(var1 = var3; var2 != 0; ++var1) {
            var2 >>>= 1;
         }

         var4 = this.smallSubpagePools;
      }

      return var4[var1];
   }

   void free(PoolChunk<T> var1, long var2, int var4, PoolThreadCache var5) {
      if (var1.unpooled) {
         var4 = var1.chunkSize();
         this.destroyChunk(var1);
         this.activeBytesHuge.add((long)(-var4));
         this.deallocationsHuge.increment();
      } else {
         SizeClass var6 = this.sizeClass(var4);
         if (var5 != null && var5.add(this, var1, var2, var4, var6)) {
            return;
         }

         this.freeChunk(var1, var2, var6);
      }

   }

   void freeChunk(PoolChunk<T> var1, long var2, SizeClass var4) {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label658: {
         int var6;
         try {
            var6 = null.$SwitchMap$io$netty$buffer$PoolArena$SizeClass[var4.ordinal()];
         } catch (Throwable var78) {
            var10000 = var78;
            var10001 = false;
            break label658;
         }

         boolean var5 = true;
         if (var6 != 1) {
            if (var6 != 2) {
               if (var6 != 3) {
                  try {
                     Error var79 = new Error();
                     throw var79;
                  } catch (Throwable var72) {
                     var10000 = var72;
                     var10001 = false;
                     break label658;
                  }
               }

               try {
                  ++this.deallocationsTiny;
               } catch (Throwable var77) {
                  var10000 = var77;
                  var10001 = false;
                  break label658;
               }
            } else {
               try {
                  ++this.deallocationsSmall;
               } catch (Throwable var76) {
                  var10000 = var76;
                  var10001 = false;
                  break label658;
               }
            }
         } else {
            try {
               ++this.deallocationsNormal;
            } catch (Throwable var75) {
               var10000 = var75;
               var10001 = false;
               break label658;
            }
         }

         label636: {
            try {
               if (!var1.parent.free(var1, var2)) {
                  break label636;
               }
            } catch (Throwable var74) {
               var10000 = var74;
               var10001 = false;
               break label658;
            }

            var5 = false;
         }

         try {
            ;
         } catch (Throwable var73) {
            var10000 = var73;
            var10001 = false;
            break label658;
         }

         if (var5) {
            this.destroyChunk(var1);
         }

         return;
      }

      while(true) {
         Throwable var80 = var10000;

         try {
            throw var80;
         } catch (Throwable var71) {
            var10000 = var71;
            var10001 = false;
            continue;
         }
      }
   }

   abstract boolean isDirect();

   boolean isTinyOrSmall(int var1) {
      boolean var2;
      if ((var1 & this.subpageOverflowMask) == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected abstract void memoryCopy(T var1, int var2, T var3, int var4, int var5);

   protected abstract PooledByteBuf<T> newByteBuf(int var1);

   protected abstract PoolChunk<T> newChunk(int var1, int var2, int var3, int var4);

   protected abstract PoolChunk<T> newUnpooledChunk(int var1);

   int normalizeCapacity(int var1) {
      if (var1 >= 0) {
         if (var1 >= this.chunkSize) {
            if (this.directMemoryCacheAlignment != 0) {
               var1 = this.alignCapacity(var1);
            }

            return var1;
         } else if (!isTiny(var1)) {
            --var1;
            var1 |= var1 >>> 1;
            var1 |= var1 >>> 2;
            var1 |= var1 >>> 4;
            var1 |= var1 >>> 8;
            int var2 = (var1 | var1 >>> 16) + 1;
            var1 = var2;
            if (var2 < 0) {
               var1 = var2 >>> 1;
            }

            return var1;
         } else if (this.directMemoryCacheAlignment > 0) {
            return this.alignCapacity(var1);
         } else {
            return (var1 & 15) == 0 ? var1 : (var1 & -16) + 16;
         }
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("capacity: ");
         var3.append(var1);
         var3.append(" (expected: 0+)");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public long numActiveAllocations() {
      // $FF: Couldn't be decompiled
   }

   public long numActiveBytes() {
      long var2 = this.activeBytesHuge.value();
      synchronized(this){}
      int var1 = 0;

      Throwable var10000;
      boolean var10001;
      label249: {
         while(true) {
            Iterator var4;
            try {
               if (var1 >= this.chunkListMetrics.size()) {
                  break;
               }

               var4 = ((PoolChunkListMetric)this.chunkListMetrics.get(var1)).iterator();
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label249;
            }

            while(true) {
               try {
                  if (var4.hasNext()) {
                     var2 += (long)((PoolChunkMetric)var4.next()).chunkSize();
                     continue;
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label249;
               }

               ++var1;
               break;
            }
         }

         label241:
         try {
            return Math.max(0L, var2);
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label241;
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
   }

   public long numActiveHugeAllocations() {
      return Math.max(this.numHugeAllocations() - this.numHugeDeallocations(), 0L);
   }

   public long numActiveNormalAllocations() {
      // $FF: Couldn't be decompiled
   }

   public long numActiveSmallAllocations() {
      return Math.max(this.numSmallAllocations() - this.numSmallDeallocations(), 0L);
   }

   public long numActiveTinyAllocations() {
      return Math.max(this.numTinyAllocations() - this.numTinyDeallocations(), 0L);
   }

   public long numAllocations() {
      // $FF: Couldn't be decompiled
   }

   public int numChunkLists() {
      return this.chunkListMetrics.size();
   }

   public long numDeallocations() {
      // $FF: Couldn't be decompiled
   }

   public long numHugeAllocations() {
      return this.allocationsHuge.value();
   }

   public long numHugeDeallocations() {
      return this.deallocationsHuge.value();
   }

   public long numNormalAllocations() {
      synchronized(this){}

      long var1;
      try {
         var1 = this.allocationsNormal;
      } finally {
         ;
      }

      return var1;
   }

   public long numNormalDeallocations() {
      synchronized(this){}

      long var1;
      try {
         var1 = this.deallocationsNormal;
      } finally {
         ;
      }

      return var1;
   }

   public long numSmallAllocations() {
      return this.allocationsSmall.value();
   }

   public long numSmallDeallocations() {
      synchronized(this){}

      long var1;
      try {
         var1 = this.deallocationsSmall;
      } finally {
         ;
      }

      return var1;
   }

   public int numSmallSubpages() {
      return this.smallSubpagePools.length;
   }

   public int numThreadCaches() {
      return this.numThreadCaches.get();
   }

   public long numTinyAllocations() {
      return this.allocationsTiny.value();
   }

   public long numTinyDeallocations() {
      synchronized(this){}

      long var1;
      try {
         var1 = this.deallocationsTiny;
      } finally {
         ;
      }

      return var1;
   }

   public int numTinySubpages() {
      return this.tinySubpagePools.length;
   }

   void reallocate(PooledByteBuf<T> var1, int var2, boolean var3) {
      if (var2 >= 0 && var2 <= var1.maxCapacity()) {
         int var9 = var1.length;
         if (var9 != var2) {
            int var4;
            int var7;
            long var10;
            PoolChunk var12;
            label32: {
               var12 = var1.chunk;
               var10 = var1.handle;
               Object var13 = var1.memory;
               int var8 = var1.offset;
               var7 = var1.maxLength;
               int var6 = var1.readerIndex();
               int var5 = var1.writerIndex();
               this.allocate(this.parent.threadCache(), var1, var2);
               if (var2 > var9) {
                  this.memoryCopy(var13, var8, var1.memory, var1.offset, var9);
                  var4 = var5;
               } else {
                  var4 = var5;
                  if (var2 < var9) {
                     if (var6 >= var2) {
                        var4 = var2;
                        break label32;
                     }

                     if (var5 <= var2) {
                        var2 = var5;
                     }

                     this.memoryCopy(var13, var8 + var6, var1.memory, var1.offset + var6, var2 - var6);
                     var4 = var2;
                  }
               }

               var2 = var6;
            }

            var1.setIndex(var2, var4);
            if (var3) {
               this.free(var12, var10, var7, var1.cache);
            }

         }
      } else {
         StringBuilder var14 = new StringBuilder();
         var14.append("newCapacity: ");
         var14.append(var2);
         throw new IllegalArgumentException(var14.toString());
      }
   }

   public List<PoolSubpageMetric> smallSubpages() {
      return subPageMetricList(this.smallSubpagePools);
   }

   public List<PoolSubpageMetric> tinySubpages() {
      return subPageMetricList(this.tinySubpagePools);
   }

   public String toString() {
      synchronized(this){}

      String var4;
      try {
         StringBuilder var1 = new StringBuilder();
         var1.append("Chunk(s) at 0~25%:");
         var1.append(StringUtil.NEWLINE);
         var1.append(this.qInit);
         var1.append(StringUtil.NEWLINE);
         var1.append("Chunk(s) at 0~50%:");
         var1.append(StringUtil.NEWLINE);
         var1.append(this.q000);
         var1.append(StringUtil.NEWLINE);
         var1.append("Chunk(s) at 25~75%:");
         var1.append(StringUtil.NEWLINE);
         var1.append(this.q025);
         var1.append(StringUtil.NEWLINE);
         var1.append("Chunk(s) at 50~100%:");
         var1.append(StringUtil.NEWLINE);
         var1.append(this.q050);
         var1.append(StringUtil.NEWLINE);
         var1.append("Chunk(s) at 75~100%:");
         var1.append(StringUtil.NEWLINE);
         var1.append(this.q075);
         var1.append(StringUtil.NEWLINE);
         var1.append("Chunk(s) at 100%:");
         var1.append(StringUtil.NEWLINE);
         var1.append(this.q100);
         var1.append(StringUtil.NEWLINE);
         var1.append("tiny subpages:");
         appendPoolSubPages(var1, this.tinySubpagePools);
         var1.append(StringUtil.NEWLINE);
         var1.append("small subpages:");
         appendPoolSubPages(var1, this.smallSubpagePools);
         var1.append(StringUtil.NEWLINE);
         var4 = var1.toString();
      } finally {
         ;
      }

      return var4;
   }

   static final class DirectArena extends PoolArena<ByteBuffer> {
      DirectArena(PooledByteBufAllocator var1, int var2, int var3, int var4, int var5, int var6) {
         super(var1, var2, var3, var4, var5, var6);
      }

      private static ByteBuffer allocateDirect(int var0) {
         ByteBuffer var1;
         if (PlatformDependent.useDirectBufferNoCleaner()) {
            var1 = PlatformDependent.allocateDirectNoCleaner(var0);
         } else {
            var1 = ByteBuffer.allocateDirect(var0);
         }

         return var1;
      }

      private int offsetCacheLine(ByteBuffer var1) {
         int var2;
         if (HAS_UNSAFE) {
            var2 = (int)(PlatformDependent.directBufferAddress(var1) & (long)this.directMemoryCacheAlignmentMask);
         } else {
            var2 = 0;
         }

         return var2;
      }

      protected void destroyChunk(PoolChunk<ByteBuffer> var1) {
         if (PlatformDependent.useDirectBufferNoCleaner()) {
            PlatformDependent.freeDirectNoCleaner((ByteBuffer)var1.memory);
         } else {
            PlatformDependent.freeDirectBuffer((ByteBuffer)var1.memory);
         }

      }

      boolean isDirect() {
         return true;
      }

      protected void memoryCopy(ByteBuffer var1, int var2, ByteBuffer var3, int var4, int var5) {
         if (var5 != 0) {
            if (HAS_UNSAFE) {
               PlatformDependent.copyMemory(PlatformDependent.directBufferAddress(var1) + (long)var2, PlatformDependent.directBufferAddress(var3) + (long)var4, (long)var5);
            } else {
               var1 = var1.duplicate();
               var3 = var3.duplicate();
               var1.position(var2).limit(var2 + var5);
               var3.position(var4);
               var3.put(var1);
            }

         }
      }

      protected PooledByteBuf<ByteBuffer> newByteBuf(int var1) {
         return (PooledByteBuf)(HAS_UNSAFE ? PooledUnsafeDirectByteBuf.newInstance(var1) : PooledDirectByteBuf.newInstance(var1));
      }

      protected PoolChunk<ByteBuffer> newChunk(int var1, int var2, int var3, int var4) {
         if (this.directMemoryCacheAlignment == 0) {
            return new PoolChunk(this, allocateDirect(var4), var1, var2, var3, var4, 0);
         } else {
            ByteBuffer var5 = allocateDirect(this.directMemoryCacheAlignment + var4);
            return new PoolChunk(this, var5, var1, var2, var3, var4, this.offsetCacheLine(var5));
         }
      }

      protected PoolChunk<ByteBuffer> newUnpooledChunk(int var1) {
         if (this.directMemoryCacheAlignment == 0) {
            return new PoolChunk(this, allocateDirect(var1), var1, 0);
         } else {
            ByteBuffer var2 = allocateDirect(this.directMemoryCacheAlignment + var1);
            return new PoolChunk(this, var2, var1, this.offsetCacheLine(var2));
         }
      }
   }

   static final class HeapArena extends PoolArena<byte[]> {
      HeapArena(PooledByteBufAllocator var1, int var2, int var3, int var4, int var5, int var6) {
         super(var1, var2, var3, var4, var5, var6);
      }

      private static byte[] newByteArray(int var0) {
         return PlatformDependent.allocateUninitializedArray(var0);
      }

      protected void destroyChunk(PoolChunk<byte[]> var1) {
      }

      boolean isDirect() {
         return false;
      }

      protected void memoryCopy(byte[] var1, int var2, byte[] var3, int var4, int var5) {
         if (var5 != 0) {
            System.arraycopy(var1, var2, var3, var4, var5);
         }
      }

      protected PooledByteBuf<byte[]> newByteBuf(int var1) {
         Object var2;
         if (HAS_UNSAFE) {
            var2 = PooledUnsafeHeapByteBuf.newUnsafeInstance(var1);
         } else {
            var2 = PooledHeapByteBuf.newInstance(var1);
         }

         return (PooledByteBuf)var2;
      }

      protected PoolChunk<byte[]> newChunk(int var1, int var2, int var3, int var4) {
         return new PoolChunk(this, newByteArray(var4), var1, var2, var3, var4, 0);
      }

      protected PoolChunk<byte[]> newUnpooledChunk(int var1) {
         return new PoolChunk(this, newByteArray(var1), var1, 0);
      }
   }

   static enum SizeClass {
      private static final SizeClass[] $VALUES;
      Normal,
      Small,
      Tiny;

      static {
         SizeClass var2 = new SizeClass("Tiny", 0);
         Tiny = var2;
         SizeClass var0 = new SizeClass("Small", 1);
         Small = var0;
         SizeClass var1 = new SizeClass("Normal", 2);
         Normal = var1;
         $VALUES = new SizeClass[]{var2, var0, var1};
      }
   }
}
