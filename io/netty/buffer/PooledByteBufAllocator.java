package io.netty.buffer;

import io.netty.util.NettyRuntime;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.concurrent.FastThreadLocalThread;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PooledByteBufAllocator extends AbstractByteBufAllocator implements ByteBufAllocatorMetricProvider {
   static final boolean $assertionsDisabled = false;
   public static final PooledByteBufAllocator DEFAULT;
   private static final int DEFAULT_CACHE_TRIM_INTERVAL;
   private static final int DEFAULT_DIRECT_MEMORY_CACHE_ALIGNMENT;
   private static final int DEFAULT_MAX_CACHED_BUFFER_CAPACITY;
   private static final int DEFAULT_MAX_ORDER;
   private static final int DEFAULT_NORMAL_CACHE_SIZE;
   private static final int DEFAULT_NUM_DIRECT_ARENA;
   private static final int DEFAULT_NUM_HEAP_ARENA;
   private static final int DEFAULT_PAGE_SIZE;
   private static final int DEFAULT_SMALL_CACHE_SIZE;
   private static final int DEFAULT_TINY_CACHE_SIZE;
   private static final boolean DEFAULT_USE_CACHE_FOR_ALL_THREADS;
   private static final int MAX_CHUNK_SIZE = 1073741824;
   private static final int MIN_PAGE_SIZE = 4096;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(PooledByteBufAllocator.class);
   private final int chunkSize;
   private final List<PoolArenaMetric> directArenaMetrics;
   private final PoolArena<ByteBuffer>[] directArenas;
   private final List<PoolArenaMetric> heapArenaMetrics;
   private final PoolArena<byte[]>[] heapArenas;
   private final PooledByteBufAllocatorMetric metric;
   private final int normalCacheSize;
   private final int smallCacheSize;
   private final PoolThreadLocalCache threadCache;
   private final int tinyCacheSize;

   static {
      int var0 = SystemPropertyUtil.getInt("io.netty.allocator.pageSize", 8192);
      Object var17 = null;

      try {
         validateAndCalculatePageShifts(var0);
      } finally {
         ;
      }

      Object var16 = null;
      DEFAULT_PAGE_SIZE = var0;
      boolean var1 = true;
      int var2 = SystemPropertyUtil.getInt("io.netty.allocator.maxOrder", 11);

      try {
         validateAndCalculateChunkSize(var0, var2);
      } finally {
         ;
      }

      var0 = var2;
      DEFAULT_MAX_ORDER = var2;
      Runtime var18 = Runtime.getRuntime();
      var2 = NettyRuntime.availableProcessors();
      int var25 = DEFAULT_PAGE_SIZE;
      long var11 = (long)(var2 * 2);
      long var9 = var18.maxMemory();
      long var13 = (long)(var25 << var0);
      int var3 = Math.max(0, SystemPropertyUtil.getInt("io.netty.allocator.numHeapArenas", (int)Math.min(var11, var9 / var13 / 2L / 3L)));
      DEFAULT_NUM_HEAP_ARENA = var3;
      int var5 = Math.max(0, SystemPropertyUtil.getInt("io.netty.allocator.numDirectArenas", (int)Math.min(var11, PlatformDependent.maxDirectMemory() / var13 / 2L / 3L)));
      DEFAULT_NUM_DIRECT_ARENA = var5;
      int var8 = SystemPropertyUtil.getInt("io.netty.allocator.tinyCacheSize", 512);
      DEFAULT_TINY_CACHE_SIZE = var8;
      int var7 = SystemPropertyUtil.getInt("io.netty.allocator.smallCacheSize", 256);
      DEFAULT_SMALL_CACHE_SIZE = var7;
      int var4 = SystemPropertyUtil.getInt("io.netty.allocator.normalCacheSize", 64);
      DEFAULT_NORMAL_CACHE_SIZE = var4;
      var2 = SystemPropertyUtil.getInt("io.netty.allocator.maxCachedBufferCapacity", 32768);
      DEFAULT_MAX_CACHED_BUFFER_CAPACITY = var2;
      int var6 = SystemPropertyUtil.getInt("io.netty.allocator.cacheTrimInterval", 8192);
      DEFAULT_CACHE_TRIM_INTERVAL = var6;
      boolean var15 = SystemPropertyUtil.getBoolean("io.netty.allocator.useCacheForAllThreads", true);
      DEFAULT_USE_CACHE_FOR_ALL_THREADS = var15;
      DEFAULT_DIRECT_MEMORY_CACHE_ALIGNMENT = SystemPropertyUtil.getInt("io.netty.allocator.directMemoryCacheAlignment", 0);
      InternalLogger var26 = logger;
      if (var26.isDebugEnabled()) {
         var26.debug("-Dio.netty.allocator.numHeapArenas: {}", (Object)var3);
         var26.debug("-Dio.netty.allocator.numDirectArenas: {}", (Object)var5);
         if (var16 == null) {
            var26.debug("-Dio.netty.allocator.pageSize: {}", (Object)var25);
         } else {
            var26.debug("-Dio.netty.allocator.pageSize: {}", var25, var16);
         }

         if (var17 == null) {
            var26.debug("-Dio.netty.allocator.maxOrder: {}", (Object)var0);
         } else {
            var26.debug("-Dio.netty.allocator.maxOrder: {}", var0, var17);
         }

         var26.debug("-Dio.netty.allocator.chunkSize: {}", (Object)(var25 << var0));
         var26.debug("-Dio.netty.allocator.tinyCacheSize: {}", (Object)var8);
         var26.debug("-Dio.netty.allocator.smallCacheSize: {}", (Object)var7);
         var26.debug("-Dio.netty.allocator.normalCacheSize: {}", (Object)var4);
         var26.debug("-Dio.netty.allocator.maxCachedBufferCapacity: {}", (Object)var2);
         var26.debug("-Dio.netty.allocator.cacheTrimInterval: {}", (Object)var6);
         var26.debug("-Dio.netty.allocator.useCacheForAllThreads: {}", (Object)var15);
      }

      DEFAULT = new PooledByteBufAllocator(PlatformDependent.directBufferPreferred());
   }

   public PooledByteBufAllocator() {
      this(false);
   }

   public PooledByteBufAllocator(int var1, int var2, int var3, int var4) {
      this(false, var1, var2, var3, var4);
   }

   public PooledByteBufAllocator(boolean var1) {
      this(var1, DEFAULT_NUM_HEAP_ARENA, DEFAULT_NUM_DIRECT_ARENA, DEFAULT_PAGE_SIZE, DEFAULT_MAX_ORDER);
   }

   @Deprecated
   public PooledByteBufAllocator(boolean var1, int var2, int var3, int var4, int var5) {
      this(var1, var2, var3, var4, var5, DEFAULT_TINY_CACHE_SIZE, DEFAULT_SMALL_CACHE_SIZE, DEFAULT_NORMAL_CACHE_SIZE);
   }

   @Deprecated
   public PooledByteBufAllocator(boolean var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, DEFAULT_USE_CACHE_FOR_ALL_THREADS, DEFAULT_DIRECT_MEMORY_CACHE_ALIGNMENT);
   }

   public PooledByteBufAllocator(boolean var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, DEFAULT_DIRECT_MEMORY_CACHE_ALIGNMENT);
   }

   public PooledByteBufAllocator(boolean var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, int var10) {
      super(var1);
      this.threadCache = new PoolThreadLocalCache(this, var9);
      this.tinyCacheSize = var6;
      this.smallCacheSize = var7;
      this.normalCacheSize = var8;
      this.chunkSize = validateAndCalculateChunkSize(var4, var5);
      StringBuilder var11;
      if (var2 < 0) {
         var11 = new StringBuilder();
         var11.append("nHeapArena: ");
         var11.append(var2);
         var11.append(" (expected: >= 0)");
         throw new IllegalArgumentException(var11.toString());
      } else if (var3 >= 0) {
         if (var10 < 0) {
            var11 = new StringBuilder();
            var11.append("directMemoryCacheAlignment: ");
            var11.append(var10);
            var11.append(" (expected: >= 0)");
            throw new IllegalArgumentException(var11.toString());
         } else if (var10 > 0 && !isDirectMemoryCacheAlignmentSupported()) {
            throw new IllegalArgumentException("directMemoryCacheAlignment is not supported");
         } else if ((-var10 & var10) != var10) {
            var11 = new StringBuilder();
            var11.append("directMemoryCacheAlignment: ");
            var11.append(var10);
            var11.append(" (expected: power of two)");
            throw new IllegalArgumentException(var11.toString());
         } else {
            var7 = validateAndCalculatePageShifts(var4);
            byte var13 = 0;
            PoolArena[] var14;
            if (var2 > 0) {
               var14 = newArenaArray(var2);
               this.heapArenas = var14;
               ArrayList var15 = new ArrayList(var14.length);

               for(var2 = 0; var2 < this.heapArenas.length; ++var2) {
                  PoolArena.HeapArena var12 = new PoolArena.HeapArena(this, var4, var5, var7, this.chunkSize, var10);
                  this.heapArenas[var2] = var12;
                  var15.add(var12);
               }

               this.heapArenaMetrics = Collections.unmodifiableList(var15);
            } else {
               this.heapArenas = null;
               this.heapArenaMetrics = Collections.emptyList();
            }

            if (var3 > 0) {
               var14 = newArenaArray(var3);
               this.directArenas = var14;
               ArrayList var16 = new ArrayList(var14.length);

               for(var2 = var13; var2 < this.directArenas.length; ++var2) {
                  PoolArena.DirectArena var17 = new PoolArena.DirectArena(this, var4, var5, var7, this.chunkSize, var10);
                  this.directArenas[var2] = var17;
                  var16.add(var17);
               }

               this.directArenaMetrics = Collections.unmodifiableList(var16);
            } else {
               this.directArenas = null;
               this.directArenaMetrics = Collections.emptyList();
            }

            this.metric = new PooledByteBufAllocatorMetric(this);
         }
      } else {
         var11 = new StringBuilder();
         var11.append("nDirectArea: ");
         var11.append(var3);
         var11.append(" (expected: >= 0)");
         throw new IllegalArgumentException(var11.toString());
      }
   }

   public static int defaultMaxOrder() {
      return DEFAULT_MAX_ORDER;
   }

   public static int defaultNormalCacheSize() {
      return DEFAULT_NORMAL_CACHE_SIZE;
   }

   public static int defaultNumDirectArena() {
      return DEFAULT_NUM_DIRECT_ARENA;
   }

   public static int defaultNumHeapArena() {
      return DEFAULT_NUM_HEAP_ARENA;
   }

   public static int defaultPageSize() {
      return DEFAULT_PAGE_SIZE;
   }

   public static boolean defaultPreferDirect() {
      return PlatformDependent.directBufferPreferred();
   }

   public static int defaultSmallCacheSize() {
      return DEFAULT_SMALL_CACHE_SIZE;
   }

   public static int defaultTinyCacheSize() {
      return DEFAULT_TINY_CACHE_SIZE;
   }

   public static boolean defaultUseCacheForAllThreads() {
      return DEFAULT_USE_CACHE_FOR_ALL_THREADS;
   }

   public static boolean isDirectMemoryCacheAlignmentSupported() {
      return PlatformDependent.hasUnsafe();
   }

   private static <T> PoolArena<T>[] newArenaArray(int var0) {
      return new PoolArena[var0];
   }

   private static long usedMemory(PoolArena<?>... var0) {
      if (var0 == null) {
         return -1L;
      } else {
         int var2 = var0.length;
         int var1 = 0;

         long var3;
         for(var3 = 0L; var1 < var2; ++var1) {
            var3 += var0[var1].numActiveBytes();
            if (var3 < 0L) {
               return Long.MAX_VALUE;
            }
         }

         return var3;
      }
   }

   private static int validateAndCalculateChunkSize(int var0, int var1) {
      if (var1 <= 14) {
         int var3 = var0;

         for(int var2 = var1; var2 > 0; --var2) {
            if (var3 > 536870912) {
               throw new IllegalArgumentException(String.format("pageSize (%d) << maxOrder (%d) must not exceed %d", var0, var1, 1073741824));
            }

            var3 <<= 1;
         }

         return var3;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("maxOrder: ");
         var4.append(var1);
         var4.append(" (expected: 0-14)");
         throw new IllegalArgumentException(var4.toString());
      }
   }

   private static int validateAndCalculatePageShifts(int var0) {
      StringBuilder var1;
      if (var0 >= 4096) {
         if ((var0 - 1 & var0) == 0) {
            return 31 - Integer.numberOfLeadingZeros(var0);
         } else {
            var1 = new StringBuilder();
            var1.append("pageSize: ");
            var1.append(var0);
            var1.append(" (expected: power of 2)");
            throw new IllegalArgumentException(var1.toString());
         }
      } else {
         var1 = new StringBuilder();
         var1.append("pageSize: ");
         var1.append(var0);
         var1.append(" (expected: ");
         var1.append(4096);
         var1.append(")");
         throw new IllegalArgumentException(var1.toString());
      }
   }

   @Deprecated
   public final int chunkSize() {
      return this.chunkSize;
   }

   @Deprecated
   public List<PoolArenaMetric> directArenas() {
      return this.directArenaMetrics;
   }

   public String dumpStats() {
      PoolArena[] var4 = this.heapArenas;
      byte var2 = 0;
      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.length;
      }

      StringBuilder var6 = new StringBuilder(512);
      var6.append(var1);
      var6.append(" heap arena(s):");
      var6.append(StringUtil.NEWLINE);
      int var3;
      PoolArena[] var5;
      if (var1 > 0) {
         var5 = this.heapArenas;
         var3 = var5.length;

         for(var1 = 0; var1 < var3; ++var1) {
            var6.append(var5[var1]);
         }
      }

      var5 = this.directArenas;
      if (var5 == null) {
         var1 = 0;
      } else {
         var1 = var5.length;
      }

      var6.append(var1);
      var6.append(" direct arena(s):");
      var6.append(StringUtil.NEWLINE);
      if (var1 > 0) {
         var5 = this.directArenas;
         var3 = var5.length;

         for(var1 = var2; var1 < var3; ++var1) {
            var6.append(var5[var1]);
         }
      }

      return var6.toString();
   }

   @Deprecated
   public void freeThreadLocalCache() {
      this.threadCache.remove();
   }

   @Deprecated
   public boolean hasThreadLocalCache() {
      return this.threadCache.isSet();
   }

   @Deprecated
   public List<PoolArenaMetric> heapArenas() {
      return this.heapArenaMetrics;
   }

   public boolean isDirectBufferPooled() {
      boolean var1;
      if (this.directArenas != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public PooledByteBufAllocatorMetric metric() {
      return this.metric;
   }

   protected ByteBuf newDirectBuffer(int var1, int var2) {
      PoolThreadCache var4 = (PoolThreadCache)this.threadCache.get();
      PoolArena var3 = var4.directArena;
      Object var5;
      if (var3 != null) {
         var5 = var3.allocate(var4, var1, var2);
      } else if (PlatformDependent.hasUnsafe()) {
         var5 = UnsafeByteBufUtil.newUnsafeDirectByteBuf(this, var1, var2);
      } else {
         var5 = new UnpooledDirectByteBuf(this, var1, var2);
      }

      return toLeakAwareBuffer((ByteBuf)var5);
   }

   protected ByteBuf newHeapBuffer(int var1, int var2) {
      PoolThreadCache var4 = (PoolThreadCache)this.threadCache.get();
      PoolArena var3 = var4.heapArena;
      Object var5;
      if (var3 != null) {
         var5 = var3.allocate(var4, var1, var2);
      } else if (PlatformDependent.hasUnsafe()) {
         var5 = new UnpooledUnsafeHeapByteBuf(this, var1, var2);
      } else {
         var5 = new UnpooledHeapByteBuf(this, var1, var2);
      }

      return toLeakAwareBuffer((ByteBuf)var5);
   }

   @Deprecated
   public int normalCacheSize() {
      return this.normalCacheSize;
   }

   @Deprecated
   public int numDirectArenas() {
      return this.directArenaMetrics.size();
   }

   @Deprecated
   public int numHeapArenas() {
      return this.heapArenaMetrics.size();
   }

   @Deprecated
   public int numThreadLocalCaches() {
      PoolArena[] var4 = this.heapArenas;
      if (var4 == null) {
         var4 = this.directArenas;
      }

      int var2 = 0;
      if (var4 == null) {
         return 0;
      } else {
         int var3 = var4.length;

         int var1;
         for(var1 = 0; var2 < var3; ++var2) {
            var1 += var4[var2].numThreadCaches.get();
         }

         return var1;
      }
   }

   @Deprecated
   public int smallCacheSize() {
      return this.smallCacheSize;
   }

   final PoolThreadCache threadCache() {
      return (PoolThreadCache)this.threadCache.get();
   }

   @Deprecated
   public int tinyCacheSize() {
      return this.tinyCacheSize;
   }

   final long usedDirectMemory() {
      return usedMemory(this.directArenas);
   }

   final long usedHeapMemory() {
      return usedMemory(this.heapArenas);
   }

   final class PoolThreadLocalCache extends FastThreadLocal<PoolThreadCache> {
      final PooledByteBufAllocator this$0;
      private final boolean useCacheForAllThreads;

      PoolThreadLocalCache(PooledByteBufAllocator var1, boolean var2) {
         this.this$0 = var1;
         this.useCacheForAllThreads = var2;
      }

      private <T> PoolArena<T> leastUsedArena(PoolArena<T>[] var1) {
         if (var1 != null && var1.length != 0) {
            PoolArena var3 = var1[0];

            PoolArena var4;
            for(int var2 = 1; var2 < var1.length; var3 = var4) {
               PoolArena var5 = var1[var2];
               var4 = var3;
               if (var5.numThreadCaches.get() < var3.numThreadCaches.get()) {
                  var4 = var5;
               }

               ++var2;
            }

            return var3;
         } else {
            return null;
         }
      }

      protected PoolThreadCache initialValue() {
         synchronized(this){}

         Throwable var10000;
         label151: {
            PoolThreadCache var16;
            PoolArena var1;
            boolean var10001;
            PoolArena var2;
            label153: {
               try {
                  var1 = this.leastUsedArena(this.this$0.heapArenas);
                  var2 = this.leastUsedArena(this.this$0.directArenas);
                  Thread var3 = Thread.currentThread();
                  if (!this.useCacheForAllThreads && !(var3 instanceof FastThreadLocalThread)) {
                     break label153;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label151;
               }

               try {
                  var16 = new PoolThreadCache(var1, var2, this.this$0.tinyCacheSize, this.this$0.smallCacheSize, this.this$0.normalCacheSize, PooledByteBufAllocator.DEFAULT_MAX_CACHED_BUFFER_CAPACITY, PooledByteBufAllocator.DEFAULT_CACHE_TRIM_INTERVAL);
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label151;
               }

               return var16;
            }

            try {
               var16 = new PoolThreadCache(var1, var2, 0, 0, 0, 0, 0);
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label151;
            }

            return var16;
         }

         Throwable var17 = var10000;
         throw var17;
      }

      protected void onRemoval(PoolThreadCache var1) {
         var1.free();
      }
   }
}
