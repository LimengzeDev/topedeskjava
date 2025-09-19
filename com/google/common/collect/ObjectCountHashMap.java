package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

class ObjectCountHashMap<K> {
   static final float DEFAULT_LOAD_FACTOR = 1.0F;
   static final int DEFAULT_SIZE = 3;
   private static final long HASH_MASK = -4294967296L;
   private static final int MAXIMUM_CAPACITY = 1073741824;
   private static final long NEXT_MASK = 4294967295L;
   static final int UNSET = -1;
   transient long[] entries;
   transient Object[] keys;
   private transient float loadFactor;
   transient int modCount;
   transient int size;
   private transient int[] table;
   private transient int threshold;
   transient int[] values;

   ObjectCountHashMap() {
      this.init(3, 1.0F);
   }

   ObjectCountHashMap(int var1) {
      this(var1, 1.0F);
   }

   ObjectCountHashMap(int var1, float var2) {
      this.init(var1, var2);
   }

   ObjectCountHashMap(ObjectCountHashMap<? extends K> var1) {
      this.init(var1.size(), 1.0F);

      for(int var2 = var1.firstIndex(); var2 != -1; var2 = var1.nextIndex(var2)) {
         this.put(var1.getKey(var2), var1.getValue(var2));
      }

   }

   public static <K> ObjectCountHashMap<K> create() {
      return new ObjectCountHashMap();
   }

   public static <K> ObjectCountHashMap<K> createWithExpectedSize(int var0) {
      return new ObjectCountHashMap(var0);
   }

   private static int getHash(long var0) {
      return (int)(var0 >>> 32);
   }

   private static int getNext(long var0) {
      return (int)var0;
   }

   private int hashTableMask() {
      return this.table.length - 1;
   }

   private static long[] newEntries(int var0) {
      long[] var1 = new long[var0];
      Arrays.fill(var1, -1L);
      return var1;
   }

   private static int[] newTable(int var0) {
      int[] var1 = new int[var0];
      Arrays.fill(var1, -1);
      return var1;
   }

   private int remove(@NullableDecl Object var1, int var2) {
      int var6 = this.hashTableMask() & var2;
      int var3 = this.table[var6];
      if (var3 == -1) {
         return 0;
      } else {
         int var4;
         int var5;
         for(var4 = -1; getHash(this.entries[var3]) != var2 || !Objects.equal(var1, this.keys[var3]); var3 = var5) {
            var5 = getNext(this.entries[var3]);
            if (var5 == -1) {
               return 0;
            }

            var4 = var3;
         }

         var2 = this.values[var3];
         if (var4 == -1) {
            this.table[var6] = getNext(this.entries[var3]);
         } else {
            long[] var7 = this.entries;
            var7[var4] = swapNext(var7[var4], getNext(var7[var3]));
         }

         this.moveLastEntry(var3);
         --this.size;
         ++this.modCount;
         return var2;
      }
   }

   private void resizeMeMaybe(int var1) {
      int var3 = this.entries.length;
      if (var1 > var3) {
         int var2 = Math.max(1, var3 >>> 1) + var3;
         var1 = var2;
         if (var2 < 0) {
            var1 = Integer.MAX_VALUE;
         }

         if (var1 != var3) {
            this.resizeEntries(var1);
         }
      }

   }

   private void resizeTable(int var1) {
      if (this.table.length >= 1073741824) {
         this.threshold = Integer.MAX_VALUE;
      } else {
         int var2 = (int)((float)var1 * this.loadFactor);
         int[] var7 = newTable(var1);
         long[] var8 = this.entries;
         int var3 = var7.length;

         for(var1 = 0; var1 < this.size; ++var1) {
            int var4 = getHash(var8[var1]);
            int var6 = var4 & var3 - 1;
            int var5 = var7[var6];
            var7[var6] = var1;
            var8[var1] = (long)var4 << 32 | (long)var5 & 4294967295L;
         }

         this.threshold = var2 + 1;
         this.table = var7;
      }
   }

   private static long swapNext(long var0, int var2) {
      return var0 & -4294967296L | (long)var2 & 4294967295L;
   }

   public void clear() {
      ++this.modCount;
      Arrays.fill(this.keys, 0, this.size, (Object)null);
      Arrays.fill(this.values, 0, this.size, 0);
      Arrays.fill(this.table, -1);
      Arrays.fill(this.entries, -1L);
      this.size = 0;
   }

   public boolean containsKey(@NullableDecl Object var1) {
      boolean var2;
      if (this.indexOf(var1) != -1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   void ensureCapacity(int var1) {
      if (var1 > this.entries.length) {
         this.resizeEntries(var1);
      }

      if (var1 >= this.threshold) {
         this.resizeTable(Math.max(2, Integer.highestOneBit(var1 - 1) << 1));
      }

   }

   int firstIndex() {
      byte var1;
      if (this.size == 0) {
         var1 = -1;
      } else {
         var1 = 0;
      }

      return var1;
   }

   public int get(@NullableDecl Object var1) {
      int var2 = this.indexOf(var1);
      if (var2 == -1) {
         var2 = 0;
      } else {
         var2 = this.values[var2];
      }

      return var2;
   }

   Multiset.Entry<K> getEntry(int var1) {
      Preconditions.checkElementIndex(var1, this.size);
      return new MapEntry(this, var1);
   }

   K getKey(int var1) {
      Preconditions.checkElementIndex(var1, this.size);
      return this.keys[var1];
   }

   int getValue(int var1) {
      Preconditions.checkElementIndex(var1, this.size);
      return this.values[var1];
   }

   int indexOf(@NullableDecl Object var1) {
      int var3 = Hashing.smearedHash(var1);

      long var4;
      for(int var2 = this.table[this.hashTableMask() & var3]; var2 != -1; var2 = getNext(var4)) {
         var4 = this.entries[var2];
         if (getHash(var4) == var3 && Objects.equal(var1, this.keys[var2])) {
            return var2;
         }
      }

      return -1;
   }

   void init(int var1, float var2) {
      boolean var5 = false;
      boolean var4;
      if (var1 >= 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4, "Initial capacity must be non-negative");
      var4 = var5;
      if (var2 > 0.0F) {
         var4 = true;
      }

      Preconditions.checkArgument(var4, "Illegal load factor");
      int var3 = Hashing.closedTableSize(var1, (double)var2);
      this.table = newTable(var3);
      this.loadFactor = var2;
      this.keys = new Object[var1];
      this.values = new int[var1];
      this.entries = newEntries(var1);
      this.threshold = Math.max(1, (int)((float)var3 * var2));
   }

   void insertEntry(int var1, @NullableDecl K var2, int var3, int var4) {
      this.entries[var1] = (long)var4 << 32 | 4294967295L;
      this.keys[var1] = var2;
      this.values[var1] = var3;
   }

   void moveLastEntry(int var1) {
      int var4 = this.size() - 1;
      if (var1 < var4) {
         Object[] var9 = this.keys;
         var9[var1] = var9[var4];
         int[] var8 = this.values;
         var8[var1] = var8[var4];
         var9[var4] = null;
         var8[var4] = 0;
         long[] var10 = this.entries;
         long var6 = var10[var4];
         var10[var1] = var6;
         var10[var4] = -1L;
         int var5 = getHash(var6) & this.hashTableMask();
         var8 = this.table;
         int var3 = var8[var5];
         int var2 = var3;
         if (var3 == var4) {
            var8[var5] = var1;
         } else {
            while(true) {
               var6 = this.entries[var2];
               var3 = getNext(var6);
               if (var3 == var4) {
                  this.entries[var2] = swapNext(var6, var1);
                  break;
               }

               var2 = var3;
            }
         }
      } else {
         this.keys[var1] = null;
         this.values[var1] = 0;
         this.entries[var1] = -1L;
      }

   }

   int nextIndex(int var1) {
      ++var1;
      if (var1 >= this.size) {
         var1 = -1;
      }

      return var1;
   }

   int nextIndexAfterRemove(int var1, int var2) {
      return var1 - 1;
   }

   public int put(@NullableDecl K var1, int var2) {
      CollectPreconditions.checkPositive(var2, "count");
      long[] var12 = this.entries;
      Object[] var10 = this.keys;
      int[] var11 = this.values;
      int var5 = Hashing.smearedHash(var1);
      int var7 = this.hashTableMask() & var5;
      int var6 = this.size;
      int[] var13 = this.table;
      int var4 = var13[var7];
      int var3 = var4;
      if (var4 == -1) {
         var13[var7] = var6;
      } else {
         while(true) {
            long var8 = var12[var3];
            if (getHash(var8) == var5 && Objects.equal(var1, var10[var3])) {
               var4 = var11[var3];
               var11[var3] = var2;
               return var4;
            }

            var4 = getNext(var8);
            if (var4 == -1) {
               var12[var3] = swapNext(var8, var6);
               break;
            }

            var3 = var4;
         }
      }

      if (var6 != Integer.MAX_VALUE) {
         var3 = var6 + 1;
         this.resizeMeMaybe(var3);
         this.insertEntry(var6, var1, var2, var5);
         this.size = var3;
         if (var6 >= this.threshold) {
            this.resizeTable(this.table.length * 2);
         }

         ++this.modCount;
         return 0;
      } else {
         throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
      }
   }

   public int remove(@NullableDecl Object var1) {
      return this.remove(var1, Hashing.smearedHash(var1));
   }

   int removeEntry(int var1) {
      return this.remove(this.keys[var1], getHash(this.entries[var1]));
   }

   void resizeEntries(int var1) {
      this.keys = Arrays.copyOf(this.keys, var1);
      this.values = Arrays.copyOf(this.values, var1);
      long[] var3 = this.entries;
      int var2 = var3.length;
      var3 = Arrays.copyOf(var3, var1);
      if (var1 > var2) {
         Arrays.fill(var3, var2, var1, -1L);
      }

      this.entries = var3;
   }

   void setValue(int var1, int var2) {
      Preconditions.checkElementIndex(var1, this.size);
      this.values[var1] = var2;
   }

   int size() {
      return this.size;
   }

   class MapEntry extends Multisets.AbstractEntry<K> {
      @NullableDecl
      final K key;
      int lastKnownIndex;
      final ObjectCountHashMap this$0;

      MapEntry(ObjectCountHashMap var1, int var2) {
         this.this$0 = var1;
         this.key = var1.keys[var2];
         this.lastKnownIndex = var2;
      }

      public int getCount() {
         this.updateLastKnownIndex();
         int var1;
         if (this.lastKnownIndex == -1) {
            var1 = 0;
         } else {
            var1 = this.this$0.values[this.lastKnownIndex];
         }

         return var1;
      }

      public K getElement() {
         return this.key;
      }

      public int setCount(int var1) {
         this.updateLastKnownIndex();
         if (this.lastKnownIndex == -1) {
            this.this$0.put(this.key, var1);
            return 0;
         } else {
            int var2 = this.this$0.values[this.lastKnownIndex];
            this.this$0.values[this.lastKnownIndex] = var1;
            return var2;
         }
      }

      void updateLastKnownIndex() {
         int var1 = this.lastKnownIndex;
         if (var1 == -1 || var1 >= this.this$0.size() || !Objects.equal(this.key, this.this$0.keys[this.lastKnownIndex])) {
            this.lastKnownIndex = this.this$0.indexOf(this.key);
         }

      }
   }
}
