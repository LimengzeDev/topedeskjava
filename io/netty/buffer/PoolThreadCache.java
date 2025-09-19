package io.netty.buffer;

import io.netty.util.Recycler;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteBuffer;
import java.util.Queue;

final class PoolThreadCache {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(PoolThreadCache.class);
   private int allocations;
   final PoolArena<ByteBuffer> directArena;
   private final int freeSweepAllocationThreshold;
   final PoolArena<byte[]> heapArena;
   private final MemoryRegionCache<ByteBuffer>[] normalDirectCaches;
   private final MemoryRegionCache<byte[]>[] normalHeapCaches;
   private final int numShiftsNormalDirect;
   private final int numShiftsNormalHeap;
   private final MemoryRegionCache<ByteBuffer>[] smallSubPageDirectCaches;
   private final MemoryRegionCache<byte[]>[] smallSubPageHeapCaches;
   private final MemoryRegionCache<ByteBuffer>[] tinySubPageDirectCaches;
   private final MemoryRegionCache<byte[]>[] tinySubPageHeapCaches;

   PoolThreadCache(PoolArena<byte[]> var1, PoolArena<ByteBuffer> var2, int var3, int var4, int var5, int var6, int var7) {
      StringBuilder var8;
      if (var6 >= 0) {
         this.freeSweepAllocationThreshold = var7;
         this.heapArena = var1;
         this.directArena = var2;
         if (var2 != null) {
            this.tinySubPageDirectCaches = createSubPageCaches(var3, 32, PoolArena.SizeClass.Tiny);
            this.smallSubPageDirectCaches = createSubPageCaches(var4, var2.numSmallSubpagePools, PoolArena.SizeClass.Small);
            this.numShiftsNormalDirect = log2(var2.pageSize);
            this.normalDirectCaches = createNormalCaches(var5, var6, var2);
            var2.numThreadCaches.getAndIncrement();
         } else {
            this.tinySubPageDirectCaches = null;
            this.smallSubPageDirectCaches = null;
            this.normalDirectCaches = null;
            this.numShiftsNormalDirect = -1;
         }

         if (var1 != null) {
            this.tinySubPageHeapCaches = createSubPageCaches(var3, 32, PoolArena.SizeClass.Tiny);
            this.smallSubPageHeapCaches = createSubPageCaches(var4, var1.numSmallSubpagePools, PoolArena.SizeClass.Small);
            this.numShiftsNormalHeap = log2(var1.pageSize);
            this.normalHeapCaches = createNormalCaches(var5, var6, var1);
            var1.numThreadCaches.getAndIncrement();
         } else {
            this.tinySubPageHeapCaches = null;
            this.smallSubPageHeapCaches = null;
            this.normalHeapCaches = null;
            this.numShiftsNormalHeap = -1;
         }

         if ((this.tinySubPageDirectCaches != null || this.smallSubPageDirectCaches != null || this.normalDirectCaches != null || this.tinySubPageHeapCaches != null || this.smallSubPageHeapCaches != null || this.normalHeapCaches != null) && var7 < 1) {
            var8 = new StringBuilder();
            var8.append("freeSweepAllocationThreshold: ");
            var8.append(var7);
            var8.append(" (expected: > 0)");
            throw new IllegalArgumentException(var8.toString());
         }
      } else {
         var8 = new StringBuilder();
         var8.append("maxCachedBufferCapacity: ");
         var8.append(var6);
         var8.append(" (expected: >= 0)");
         throw new IllegalArgumentException(var8.toString());
      }
   }

   private boolean allocate(MemoryRegionCache<?> var1, PooledByteBuf var2, int var3) {
      if (var1 == null) {
         return false;
      } else {
         boolean var4 = var1.allocate(var2, var3);
         var3 = this.allocations + 1;
         this.allocations = var3;
         if (var3 >= this.freeSweepAllocationThreshold) {
            this.allocations = 0;
            this.trim();
         }

         return var4;
      }
   }

   private MemoryRegionCache<?> cache(PoolArena<?> var1, int var2, PoolArena.SizeClass var3) {
      int var4 = null.$SwitchMap$io$netty$buffer$PoolArena$SizeClass[var3.ordinal()];
      if (var4 != 1) {
         if (var4 != 2) {
            if (var4 == 3) {
               return this.cacheForTiny(var1, var2);
            } else {
               throw new Error();
            }
         } else {
            return this.cacheForSmall(var1, var2);
         }
      } else {
         return this.cacheForNormal(var1, var2);
      }
   }

   private static <T> MemoryRegionCache<T> cache(MemoryRegionCache<T>[] var0, int var1) {
      return var0 != null && var1 <= var0.length - 1 ? var0[var1] : null;
   }

   private MemoryRegionCache<?> cacheForNormal(PoolArena<?> var1, int var2) {
      if (var1.isDirect()) {
         var2 = log2(var2 >> this.numShiftsNormalDirect);
         return cache(this.normalDirectCaches, var2);
      } else {
         var2 = log2(var2 >> this.numShiftsNormalHeap);
         return cache(this.normalHeapCaches, var2);
      }
   }

   private MemoryRegionCache<?> cacheForSmall(PoolArena<?> var1, int var2) {
      var2 = PoolArena.smallIdx(var2);
      return var1.isDirect() ? cache(this.smallSubPageDirectCaches, var2) : cache(this.smallSubPageHeapCaches, var2);
   }

   private MemoryRegionCache<?> cacheForTiny(PoolArena<?> var1, int var2) {
      var2 = PoolArena.tinyIdx(var2);
      return var1.isDirect() ? cache(this.tinySubPageDirectCaches, var2) : cache(this.tinySubPageHeapCaches, var2);
   }

   private static <T> MemoryRegionCache<T>[] createNormalCaches(int var0, int var1, PoolArena<T> var2) {
      if (var0 > 0 && var1 > 0) {
         int var3 = Math.max(1, log2(Math.min(var2.chunkSize, var1) / var2.pageSize) + 1);
         MemoryRegionCache[] var4 = new MemoryRegionCache[var3];

         for(var1 = 0; var1 < var3; ++var1) {
            var4[var1] = new NormalMemoryRegionCache(var0);
         }

         return var4;
      } else {
         return null;
      }
   }

   private static <T> MemoryRegionCache<T>[] createSubPageCaches(int var0, int var1, PoolArena.SizeClass var2) {
      if (var0 > 0 && var1 > 0) {
         MemoryRegionCache[] var4 = new MemoryRegionCache[var1];

         for(int var3 = 0; var3 < var1; ++var3) {
            var4[var3] = new SubPageMemoryRegionCache(var0, var2);
         }

         return var4;
      } else {
         return null;
      }
   }

   private static int free(MemoryRegionCache<?> var0) {
      return var0 == null ? 0 : var0.free();
   }

   private static int free(MemoryRegionCache<?>[] var0) {
      int var1 = 0;
      if (var0 == null) {
         return 0;
      } else {
         int var3 = var0.length;

         int var2;
         for(var2 = 0; var1 < var3; ++var1) {
            var2 += free(var0[var1]);
         }

         return var2;
      }
   }

   private static int log2(int var0) {
      byte var2 = 0;
      int var1 = var0;

      for(var0 = var2; var1 > 1; ++var0) {
         var1 >>= 1;
      }

      return var0;
   }

   private static void trim(MemoryRegionCache<?> var0) {
      if (var0 != null) {
         var0.trim();
      }
   }

   private static void trim(MemoryRegionCache<?>[] var0) {
      if (var0 != null) {
         int var2 = var0.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            trim(var0[var1]);
         }

      }
   }

   boolean add(PoolArena<?> var1, PoolChunk var2, long var3, int var5, PoolArena.SizeClass var6) {
      MemoryRegionCache var7 = this.cache(var1, var5, var6);
      return var7 == null ? false : var7.add(var2, var3);
   }

   boolean allocateNormal(PoolArena<?> var1, PooledByteBuf<?> var2, int var3, int var4) {
      return this.allocate(this.cacheForNormal(var1, var4), var2, var3);
   }

   boolean allocateSmall(PoolArena<?> var1, PooledByteBuf<?> var2, int var3, int var4) {
      return this.allocate(this.cacheForSmall(var1, var4), var2, var3);
   }

   boolean allocateTiny(PoolArena<?> var1, PooledByteBuf<?> var2, int var3, int var4) {
      return this.allocate(this.cacheForTiny(var1, var4), var2, var3);
   }

   void free() {
      int var1 = free(this.tinySubPageDirectCaches) + free(this.smallSubPageDirectCaches) + free(this.normalDirectCaches) + free(this.tinySubPageHeapCaches) + free(this.smallSubPageHeapCaches) + free(this.normalHeapCaches);
      if (var1 > 0) {
         InternalLogger var2 = logger;
         if (var2.isDebugEnabled()) {
            var2.debug("Freed {} thread-local buffer(s) from thread: {}", var1, Thread.currentThread().getName());
         }
      }

      PoolArena var3 = this.directArena;
      if (var3 != null) {
         var3.numThreadCaches.getAndDecrement();
      }

      var3 = this.heapArena;
      if (var3 != null) {
         var3.numThreadCaches.getAndDecrement();
      }

   }

   void trim() {
      trim(this.tinySubPageDirectCaches);
      trim(this.smallSubPageDirectCaches);
      trim(this.normalDirectCaches);
      trim(this.tinySubPageHeapCaches);
      trim(this.smallSubPageHeapCaches);
      trim(this.normalHeapCaches);
   }

   private abstract static class MemoryRegionCache<T> {
      private static final Recycler<Entry> RECYCLER = new Recycler<Entry>() {
         protected Entry newObject(Recycler.Handle<Entry> var1) {
            return new Entry(var1);
         }
      };
      private int allocations;
      private final Queue<Entry<T>> queue;
      private final int size;
      private final PoolArena.SizeClass sizeClass;

      MemoryRegionCache(int var1, PoolArena.SizeClass var2) {
         var1 = MathUtil.safeFindNextPositivePowerOfTwo(var1);
         this.size = var1;
         this.queue = PlatformDependent.newFixedMpscQueue(var1);
         this.sizeClass = var2;
      }

      private int free(int var1) {
         int var2;
         for(var2 = 0; var2 < var1; ++var2) {
            Entry var3 = (Entry)this.queue.poll();
            if (var3 == null) {
               break;
            }

            this.freeEntry(var3);
         }

         return var2;
      }

      private void freeEntry(Entry var1) {
         PoolChunk var4 = var1.chunk;
         long var2 = var1.handle;
         var1.recycle();
         var4.arena.freeChunk(var4, var2, this.sizeClass);
      }

      private static Entry newEntry(PoolChunk<?> var0, long var1) {
         Entry var3 = (Entry)RECYCLER.get();
         var3.chunk = var0;
         var3.handle = var1;
         return var3;
      }

      public final boolean add(PoolChunk<T> var1, long var2) {
         Entry var5 = newEntry(var1, var2);
         boolean var4 = this.queue.offer(var5);
         if (!var4) {
            var5.recycle();
         }

         return var4;
      }

      public final boolean allocate(PooledByteBuf<T> var1, int var2) {
         Entry var3 = (Entry)this.queue.poll();
         if (var3 == null) {
            return false;
         } else {
            this.initBuf(var3.chunk, var3.handle, var1, var2);
            var3.recycle();
            ++this.allocations;
            return true;
         }
      }

      public final int free() {
         return this.free(Integer.MAX_VALUE);
      }

      protected abstract void initBuf(PoolChunk<T> var1, long var2, PooledByteBuf<T> var4, int var5);

      public final void trim() {
         int var1 = this.size - this.allocations;
         this.allocations = 0;
         if (var1 > 0) {
            this.free(var1);
         }

      }

      static final class Entry<T> {
         PoolChunk<T> chunk;
         long handle = -1L;
         final Recycler.Handle<Entry<?>> recyclerHandle;

         Entry(Recycler.Handle<Entry<?>> var1) {
            this.recyclerHandle = var1;
         }

         void recycle() {
            this.chunk = null;
            this.handle = -1L;
            this.recyclerHandle.recycle(this);
         }
      }
   }

   private static final class NormalMemoryRegionCache<T> extends MemoryRegionCache<T> {
      NormalMemoryRegionCache(int var1) {
         super(var1, PoolArena.SizeClass.Normal);
      }

      protected void initBuf(PoolChunk<T> var1, long var2, PooledByteBuf<T> var4, int var5) {
         var1.initBuf(var4, var2, var5);
      }
   }

   private static final class SubPageMemoryRegionCache<T> extends MemoryRegionCache<T> {
      SubPageMemoryRegionCache(int var1, PoolArena.SizeClass var2) {
         super(var1, var2);
      }

      protected void initBuf(PoolChunk<T> var1, long var2, PooledByteBuf<T> var4, int var5) {
         var1.initBufWithSubpage(var4, var2, var5);
      }
   }
}
