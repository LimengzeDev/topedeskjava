package io.netty.buffer;

final class PoolSubpage<T> implements PoolSubpageMetric {
   static final boolean $assertionsDisabled = false;
   private final long[] bitmap;
   private int bitmapLength;
   final PoolChunk<T> chunk;
   boolean doNotDestroy;
   int elemSize;
   private int maxNumElems;
   private final int memoryMapIdx;
   PoolSubpage<T> next;
   private int nextAvail;
   private int numAvail;
   private final int pageSize;
   PoolSubpage<T> prev;
   private final int runOffset;

   PoolSubpage(int var1) {
      this.chunk = null;
      this.memoryMapIdx = -1;
      this.runOffset = -1;
      this.elemSize = -1;
      this.pageSize = var1;
      this.bitmap = null;
   }

   PoolSubpage(PoolSubpage<T> var1, PoolChunk<T> var2, int var3, int var4, int var5, int var6) {
      this.chunk = var2;
      this.memoryMapIdx = var3;
      this.runOffset = var4;
      this.pageSize = var5;
      this.bitmap = new long[var5 >>> 10];
      this.init(var1, var6);
   }

   private void addToPool(PoolSubpage<T> var1) {
      this.prev = var1;
      PoolSubpage var2 = var1.next;
      this.next = var2;
      var2.prev = this;
      var1.next = this;
   }

   private int findNextAvail() {
      long[] var5 = this.bitmap;
      int var2 = this.bitmapLength;

      for(int var1 = 0; var1 < var2; ++var1) {
         long var3 = var5[var1];
         if (~var3 != 0L) {
            return this.findNextAvail0(var1, var3);
         }
      }

      return -1;
   }

   private int findNextAvail0(int var1, long var2) {
      int var5 = this.maxNumElems;

      for(int var4 = 0; var4 < 64; ++var4) {
         if ((1L & var2) == 0L) {
            var1 = var1 << 6 | var4;
            if (var1 < var5) {
               return var1;
            }
            break;
         }

         var2 >>>= 1;
      }

      return -1;
   }

   private int getNextAvail() {
      int var1 = this.nextAvail;
      if (var1 >= 0) {
         this.nextAvail = -1;
         return var1;
      } else {
         return this.findNextAvail();
      }
   }

   private void removeFromPool() {
      PoolSubpage var1 = this.prev;
      var1.next = this.next;
      this.next.prev = var1;
      this.next = null;
      this.prev = null;
   }

   private void setNextAvail(int var1) {
      this.nextAvail = var1;
   }

   private long toHandle(int var1) {
      return (long)var1 << 32 | 4611686018427387904L | (long)this.memoryMapIdx;
   }

   long allocate() {
      if (this.elemSize == 0) {
         return this.toHandle(0);
      } else if (this.numAvail != 0 && this.doNotDestroy) {
         int var1 = this.getNextAvail();
         int var2 = var1 >>> 6;
         long[] var3 = this.bitmap;
         var3[var2] |= 1L << (var1 & 63);
         var2 = this.numAvail - 1;
         this.numAvail = var2;
         if (var2 == 0) {
            this.removeFromPool();
         }

         return this.toHandle(var1);
      } else {
         return -1L;
      }
   }

   void destroy() {
      PoolChunk var1 = this.chunk;
      if (var1 != null) {
         var1.destroy();
      }

   }

   public int elementSize() {
      // $FF: Couldn't be decompiled
   }

   boolean free(PoolSubpage<T> var1, int var2) {
      if (this.elemSize == 0) {
         return true;
      } else {
         int var3 = var2 >>> 6;
         long[] var4 = this.bitmap;
         var4[var3] ^= 1L << (var2 & 63);
         this.setNextAvail(var2);
         var3 = this.numAvail;
         var2 = var3 + 1;
         this.numAvail = var2;
         if (var3 == 0) {
            this.addToPool(var1);
            return true;
         } else if (var2 != this.maxNumElems) {
            return true;
         } else if (this.prev == this.next) {
            return true;
         } else {
            this.doNotDestroy = false;
            this.removeFromPool();
            return false;
         }
      }
   }

   void init(PoolSubpage<T> var1, int var2) {
      this.doNotDestroy = true;
      this.elemSize = var2;
      if (var2 != 0) {
         int var4 = this.pageSize / var2;
         this.numAvail = var4;
         this.maxNumElems = var4;
         byte var3 = 0;
         this.nextAvail = 0;
         int var5 = var4 >>> 6;
         this.bitmapLength = var5;
         var2 = var3;
         if ((var4 & 63) != 0) {
            this.bitmapLength = var5 + 1;
            var2 = var3;
         }

         while(var2 < this.bitmapLength) {
            this.bitmap[var2] = 0L;
            ++var2;
         }
      }

      this.addToPool(var1);
   }

   public int maxNumElements() {
      // $FF: Couldn't be decompiled
   }

   public int numAvailable() {
      // $FF: Couldn't be decompiled
   }

   public int pageSize() {
      return this.pageSize;
   }

   public String toString() {
      PoolArena var6 = this.chunk.arena;
      synchronized(var6){}

      int var1;
      boolean var2;
      int var3;
      int var4;
      label229: {
         Throwable var10000;
         boolean var10001;
         label224: {
            label223: {
               label230: {
                  try {
                     if (!this.doNotDestroy) {
                        break label230;
                     }
                  } catch (Throwable var26) {
                     var10000 = var26;
                     var10001 = false;
                     break label224;
                  }

                  var2 = true;

                  try {
                     var1 = this.maxNumElems;
                     var3 = this.numAvail;
                     var4 = this.elemSize;
                     break label223;
                  } catch (Throwable var25) {
                     var10000 = var25;
                     var10001 = false;
                     break label224;
                  }
               }

               var2 = false;
               var1 = -1;
               var3 = -1;
               var4 = -1;
            }

            label214:
            try {
               break label229;
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label214;
            }
         }

         while(true) {
            Throwable var5 = var10000;

            try {
               throw var5;
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               continue;
            }
         }
      }

      StringBuilder var27;
      if (!var2) {
         var27 = new StringBuilder();
         var27.append("(");
         var27.append(this.memoryMapIdx);
         var27.append(": not in use)");
         return var27.toString();
      } else {
         var27 = new StringBuilder();
         var27.append("(");
         var27.append(this.memoryMapIdx);
         var27.append(": ");
         var27.append(var1 - var3);
         var27.append('/');
         var27.append(var1);
         var27.append(", offset: ");
         var27.append(this.runOffset);
         var27.append(", length: ");
         var27.append(this.pageSize);
         var27.append(", elemSize: ");
         var27.append(var4);
         var27.append(')');
         return var27.toString();
      }
   }
}
