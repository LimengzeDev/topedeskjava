package io.netty.buffer;

import io.netty.util.internal.StringUtil;
import java.util.List;

public final class PooledByteBufAllocatorMetric implements ByteBufAllocatorMetric {
   private final PooledByteBufAllocator allocator;

   PooledByteBufAllocatorMetric(PooledByteBufAllocator var1) {
      this.allocator = var1;
   }

   public int chunkSize() {
      return this.allocator.chunkSize();
   }

   public List<PoolArenaMetric> directArenas() {
      return this.allocator.directArenas();
   }

   public List<PoolArenaMetric> heapArenas() {
      return this.allocator.heapArenas();
   }

   public int normalCacheSize() {
      return this.allocator.normalCacheSize();
   }

   public int numDirectArenas() {
      return this.allocator.numDirectArenas();
   }

   public int numHeapArenas() {
      return this.allocator.numHeapArenas();
   }

   public int numThreadLocalCaches() {
      return this.allocator.numThreadLocalCaches();
   }

   public int smallCacheSize() {
      return this.allocator.smallCacheSize();
   }

   public int tinyCacheSize() {
      return this.allocator.tinyCacheSize();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(256);
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append("(usedHeapMemory: ");
      var1.append(this.usedHeapMemory());
      var1.append("; usedDirectMemory: ");
      var1.append(this.usedDirectMemory());
      var1.append("; numHeapArenas: ");
      var1.append(this.numHeapArenas());
      var1.append("; numDirectArenas: ");
      var1.append(this.numDirectArenas());
      var1.append("; tinyCacheSize: ");
      var1.append(this.tinyCacheSize());
      var1.append("; smallCacheSize: ");
      var1.append(this.smallCacheSize());
      var1.append("; normalCacheSize: ");
      var1.append(this.normalCacheSize());
      var1.append("; numThreadLocalCaches: ");
      var1.append(this.numThreadLocalCaches());
      var1.append("; chunkSize: ");
      var1.append(this.chunkSize());
      var1.append(')');
      return var1.toString();
   }

   public long usedDirectMemory() {
      return this.allocator.usedDirectMemory();
   }

   public long usedHeapMemory() {
      return this.allocator.usedHeapMemory();
   }
}
