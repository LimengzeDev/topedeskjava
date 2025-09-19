package io.netty.buffer;

final class PoolChunk<T> implements PoolChunkMetric {
   static final boolean $assertionsDisabled = false;
   private static final int INTEGER_SIZE_MINUS_ONE = 31;
   final PoolArena<T> arena;
   private final int chunkSize;
   private final byte[] depthMap;
   private int freeBytes;
   private final int log2ChunkSize;
   private final int maxOrder;
   private final int maxSubpageAllocs;
   final T memory;
   private final byte[] memoryMap;
   PoolChunk<T> next;
   final int offset;
   private final int pageShifts;
   private final int pageSize;
   PoolChunkList<T> parent;
   PoolChunk<T> prev;
   private final int subpageOverflowMask;
   private final PoolSubpage<T>[] subpages;
   final boolean unpooled;
   private final byte unusable;

   PoolChunk(PoolArena<T> var1, T var2, int var3, int var4) {
      this.unpooled = true;
      this.arena = var1;
      this.memory = var2;
      this.offset = var4;
      this.memoryMap = null;
      this.depthMap = null;
      this.subpages = null;
      this.subpageOverflowMask = 0;
      this.pageSize = 0;
      this.pageShifts = 0;
      this.maxOrder = 0;
      this.unusable = (byte)(1 + 0);
      this.chunkSize = var3;
      this.log2ChunkSize = log2(var3);
      this.maxSubpageAllocs = 0;
   }

   PoolChunk(PoolArena<T> var1, T var2, int var3, int var4, int var5, int var6, int var7) {
      this.unpooled = false;
      this.arena = var1;
      this.memory = var2;
      this.pageSize = var3;
      this.pageShifts = var5;
      this.maxOrder = var4;
      this.chunkSize = var6;
      this.offset = var7;
      this.unusable = (byte)(var4 + 1);
      this.log2ChunkSize = log2(var6);
      this.subpageOverflowMask = ~(var3 - 1);
      this.freeBytes = var6;
      var3 = 1 << var4;
      this.maxSubpageAllocs = var3;
      byte[] var9 = new byte[var3 << 1];
      this.memoryMap = var9;
      this.depthMap = new byte[var9.length];
      var3 = 0;

      for(var5 = 1; var3 <= var4; ++var3) {
         for(var6 = 0; var6 < 1 << var3; ++var6) {
            var9 = this.memoryMap;
            byte var8 = (byte)var3;
            var9[var5] = var8;
            this.depthMap[var5] = var8;
            ++var5;
         }
      }

      this.subpages = this.newSubpageArray(this.maxSubpageAllocs);
   }

   private int allocateNode(int var1) {
      int var2 = 1;
      int var6 = -(1 << var1);
      int var4 = this.value(1);
      byte var3 = (byte)var4;
      if (var4 > var1) {
         return -1;
      } else {
         while(var3 < var1 || (var2 & var6) == 0) {
            var4 = var2 << 1;
            byte var5 = this.value(var4);
            var2 = var4;
            var3 = var5;
            if (var5 > var1) {
               var2 = var4 ^ 1;
               var3 = this.value(var2);
            }
         }

         this.value(var2);
         this.setValue(var2, this.unusable);
         this.updateParentsAlloc(var2);
         return var2;
      }
   }

   private long allocateRun(int var1) {
      var1 = this.allocateNode(this.maxOrder - (log2(var1) - this.pageShifts));
      if (var1 < 0) {
         return (long)var1;
      } else {
         this.freeBytes -= this.runLength(var1);
         return (long)var1;
      }
   }

   private long allocateSubpage(int var1) {
      PoolSubpage var8 = this.arena.findSubpagePoolHead(var1);
      synchronized(var8){}

      Throwable var10000;
      boolean var10001;
      label422: {
         int var4;
         try {
            var4 = this.allocateNode(this.maxOrder);
         } catch (Throwable var65) {
            var10000 = var65;
            var10001 = false;
            break label422;
         }

         long var5;
         if (var4 < 0) {
            var5 = (long)var4;

            label406:
            try {
               return var5;
            } catch (Throwable var60) {
               var10000 = var60;
               var10001 = false;
               break label406;
            }
         } else {
            label426: {
               int var2;
               int var3;
               PoolSubpage[] var9;
               try {
                  var9 = this.subpages;
                  var2 = this.pageSize;
                  this.freeBytes -= var2;
                  var3 = this.subpageIdx(var4);
               } catch (Throwable var64) {
                  var10000 = var64;
                  var10001 = false;
                  break label426;
               }

               PoolSubpage var7 = var9[var3];
               if (var7 == null) {
                  try {
                     var7 = new PoolSubpage(var8, this, var4, this.runOffset(var4), var2, var1);
                  } catch (Throwable var63) {
                     var10000 = var63;
                     var10001 = false;
                     break label426;
                  }

                  var9[var3] = var7;
               } else {
                  try {
                     var7.init(var8, var1);
                  } catch (Throwable var62) {
                     var10000 = var62;
                     var10001 = false;
                     break label426;
                  }
               }

               label409:
               try {
                  var5 = var7.allocate();
                  return var5;
               } catch (Throwable var61) {
                  var10000 = var61;
                  var10001 = false;
                  break label409;
               }
            }
         }
      }

      while(true) {
         Throwable var66 = var10000;

         try {
            throw var66;
         } catch (Throwable var59) {
            var10000 = var59;
            var10001 = false;
            continue;
         }
      }
   }

   private static int bitmapIdx(long var0) {
      return (int)(var0 >>> 32);
   }

   private byte depth(int var1) {
      return this.depthMap[var1];
   }

   private void initBufWithSubpage(PooledByteBuf<T> var1, long var2, int var4, int var5) {
      int var6 = memoryMapIdx(var2);
      PoolSubpage var7 = this.subpages[this.subpageIdx(var6)];
      var1.init(this, var2, this.runOffset(var6) + (var4 & 1073741823) * var7.elemSize + this.offset, var5, var7.elemSize, this.arena.parent.threadCache());
   }

   private static int log2(int var0) {
      return 31 - Integer.numberOfLeadingZeros(var0);
   }

   private static int memoryMapIdx(long var0) {
      return (int)var0;
   }

   private PoolSubpage<T>[] newSubpageArray(int var1) {
      return new PoolSubpage[var1];
   }

   private int runLength(int var1) {
      return 1 << this.log2ChunkSize - this.depth(var1);
   }

   private int runOffset(int var1) {
      return (1 << this.depth(var1) ^ var1) * this.runLength(var1);
   }

   private void setValue(int var1, byte var2) {
      this.memoryMap[var1] = var2;
   }

   private int subpageIdx(int var1) {
      return var1 ^ this.maxSubpageAllocs;
   }

   private void updateParentsAlloc(int var1) {
      while(var1 > 1) {
         int var4 = var1 >>> 1;
         byte var2 = this.value(var1);
         byte var3 = this.value(var1 ^ 1);
         if (var2 >= var3) {
            var2 = var3;
         }

         this.setValue(var4, var2);
         var1 = var4;
      }

   }

   private void updateParentsFree(int var1) {
      int var5;
      for(int var4 = this.depth(var1) + 1; var1 > 1; var1 = var5) {
         var5 = var1 >>> 1;
         byte var2 = this.value(var1);
         byte var3 = this.value(var1 ^ 1);
         --var4;
         if (var2 == var4 && var3 == var4) {
            this.setValue(var5, (byte)(var4 - 1));
         } else {
            if (var2 >= var3) {
               var2 = var3;
            }

            this.setValue(var5, var2);
         }
      }

   }

   private int usage(int var1) {
      if (var1 == 0) {
         return 100;
      } else {
         var1 = (int)((long)var1 * 100L / (long)this.chunkSize);
         return var1 == 0 ? 99 : 100 - var1;
      }
   }

   private byte value(int var1) {
      return this.memoryMap[var1];
   }

   long allocate(int var1) {
      return (this.subpageOverflowMask & var1) != 0 ? this.allocateRun(var1) : this.allocateSubpage(var1);
   }

   public int chunkSize() {
      return this.chunkSize;
   }

   void destroy() {
      this.arena.destroyChunk(this);
   }

   void free(long var1) {
      Throwable var10000;
      boolean var10001;
      label152: {
         int var4 = memoryMapIdx(var1);
         int var3 = bitmapIdx(var1);
         if (var3 != 0) {
            PoolSubpage var6 = this.subpages[this.subpageIdx(var4)];
            PoolSubpage var5 = this.arena.findSubpagePoolHead(var6.elemSize);
            synchronized(var5){}

            try {
               if (var6.free(var5, var3 & 1073741823)) {
                  return;
               }
            } catch (Throwable var18) {
               var10000 = var18;
               var10001 = false;
               break label152;
            }

            try {
               ;
            } catch (Throwable var17) {
               var10000 = var17;
               var10001 = false;
               break label152;
            }
         }

         this.freeBytes += this.runLength(var4);
         this.setValue(var4, this.depth(var4));
         this.updateParentsFree(var4);
         return;
      }

      while(true) {
         Throwable var19 = var10000;

         try {
            throw var19;
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            continue;
         }
      }
   }

   public int freeBytes() {
      // $FF: Couldn't be decompiled
   }

   void initBuf(PooledByteBuf<T> var1, long var2, int var4) {
      int var5 = memoryMapIdx(var2);
      int var6 = bitmapIdx(var2);
      if (var6 == 0) {
         this.value(var5);
         var1.init(this, var2, this.runOffset(var5) + this.offset, var4, this.runLength(var5), this.arena.parent.threadCache());
      } else {
         this.initBufWithSubpage(var1, var2, var6, var4);
      }

   }

   void initBufWithSubpage(PooledByteBuf<T> var1, long var2, int var4) {
      this.initBufWithSubpage(var1, var2, bitmapIdx(var2), var4);
   }

   public String toString() {
      // $FF: Couldn't be decompiled
   }

   public int usage() {
      // $FF: Couldn't be decompiled
   }
}
