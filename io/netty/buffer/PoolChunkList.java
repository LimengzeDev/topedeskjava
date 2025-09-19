package io.netty.buffer;

import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

final class PoolChunkList<T> implements PoolChunkListMetric {
   static final boolean $assertionsDisabled = false;
   private static final Iterator<PoolChunkMetric> EMPTY_METRICS = Collections.emptyList().iterator();
   private final PoolArena<T> arena;
   private PoolChunk<T> head;
   private final int maxCapacity;
   private final int maxUsage;
   private final int minUsage;
   private final PoolChunkList<T> nextList;
   private PoolChunkList<T> prevList;

   PoolChunkList(PoolArena<T> var1, PoolChunkList<T> var2, int var3, int var4, int var5) {
      this.arena = var1;
      this.nextList = var2;
      this.minUsage = var3;
      this.maxUsage = var4;
      this.maxCapacity = calculateMaxCapacity(var3, var5);
   }

   private static int calculateMaxCapacity(int var0, int var1) {
      var0 = minUsage0(var0);
      return var0 == 100 ? 0 : (int)((long)var1 * (100L - (long)var0) / 100L);
   }

   private static int minUsage0(int var0) {
      return Math.max(1, var0);
   }

   private boolean move(PoolChunk<T> var1) {
      if (var1.usage() < this.minUsage) {
         return this.move0(var1);
      } else {
         this.add0(var1);
         return true;
      }
   }

   private boolean move0(PoolChunk<T> var1) {
      PoolChunkList var2 = this.prevList;
      return var2 == null ? false : var2.move(var1);
   }

   private void remove(PoolChunk<T> var1) {
      if (var1 == this.head) {
         var1 = var1.next;
         this.head = var1;
         if (var1 != null) {
            var1.prev = null;
         }
      } else {
         PoolChunk var2 = var1.next;
         var1.prev.next = var2;
         if (var2 != null) {
            var2.prev = var1.prev;
         }
      }

   }

   void add(PoolChunk<T> var1) {
      if (var1.usage() >= this.maxUsage) {
         this.nextList.add(var1);
      } else {
         this.add0(var1);
      }
   }

   void add0(PoolChunk<T> var1) {
      var1.parent = this;
      if (this.head == null) {
         this.head = var1;
         var1.prev = null;
         var1.next = null;
      } else {
         var1.prev = null;
         var1.next = this.head;
         this.head.prev = var1;
         this.head = var1;
      }

   }

   boolean allocate(PooledByteBuf<T> var1, int var2, int var3) {
      PoolChunk var6 = this.head;
      if (var6 != null && var3 <= this.maxCapacity) {
         PoolChunk var7;
         do {
            long var4 = var6.allocate(var3);
            if (var4 >= 0L) {
               var6.initBuf(var1, var4, var2);
               if (var6.usage() >= this.maxUsage) {
                  this.remove(var6);
                  this.nextList.add(var6);
               }

               return true;
            }

            var7 = var6.next;
            var6 = var7;
         } while(var7 != null);

         return false;
      } else {
         return false;
      }
   }

   void destroy(PoolArena<T> var1) {
      for(PoolChunk var2 = this.head; var2 != null; var2 = var2.next) {
         var1.destroyChunk(var2);
      }

      this.head = null;
   }

   boolean free(PoolChunk<T> var1, long var2) {
      var1.free(var2);
      if (var1.usage() < this.minUsage) {
         this.remove(var1);
         return this.move0(var1);
      } else {
         return true;
      }
   }

   public Iterator<PoolChunkMetric> iterator() {
      PoolArena var3 = this.arena;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label283: {
         Iterator var36;
         try {
            if (this.head == null) {
               var36 = EMPTY_METRICS;
               return var36;
            }
         } catch (Throwable var34) {
            var10000 = var34;
            var10001 = false;
            break label283;
         }

         PoolChunk var1;
         ArrayList var4;
         try {
            var4 = new ArrayList();
            var1 = this.head;
         } catch (Throwable var33) {
            var10000 = var33;
            var10001 = false;
            break label283;
         }

         while(true) {
            PoolChunk var2;
            try {
               var4.add(var1);
               var2 = var1.next;
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break;
            }

            var1 = var2;
            if (var2 == null) {
               try {
                  var36 = var4.iterator();
                  return var36;
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break;
               }
            }
         }
      }

      while(true) {
         Throwable var35 = var10000;

         try {
            throw var35;
         } catch (Throwable var30) {
            var10000 = var30;
            var10001 = false;
            continue;
         }
      }
   }

   public int maxUsage() {
      return Math.min(this.maxUsage, 100);
   }

   public int minUsage() {
      return minUsage0(this.minUsage);
   }

   void prevList(PoolChunkList<T> var1) {
      this.prevList = var1;
   }

   public String toString() {
      StringBuilder var4 = new StringBuilder();
      PoolArena var3 = this.arena;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label364: {
         PoolChunk var2;
         try {
            var2 = this.head;
         } catch (Throwable var46) {
            var10000 = var46;
            var10001 = false;
            break label364;
         }

         PoolChunk var1 = var2;
         if (var2 == null) {
            label344:
            try {
               return "none";
            } catch (Throwable var42) {
               var10000 = var42;
               var10001 = false;
               break label344;
            }
         } else {
            while(true) {
               try {
                  var4.append(var1);
                  var1 = var1.next;
               } catch (Throwable var44) {
                  var10000 = var44;
                  var10001 = false;
                  break;
               }

               if (var1 == null) {
                  try {
                     ;
                  } catch (Throwable var43) {
                     var10000 = var43;
                     var10001 = false;
                     break;
                  }

                  return var4.toString();
               }

               try {
                  var4.append(StringUtil.NEWLINE);
               } catch (Throwable var45) {
                  var10000 = var45;
                  var10001 = false;
                  break;
               }
            }
         }
      }

      while(true) {
         Throwable var47 = var10000;

         try {
            throw var47;
         } catch (Throwable var41) {
            var10000 = var41;
            var10001 = false;
            continue;
         }
      }
   }
}
