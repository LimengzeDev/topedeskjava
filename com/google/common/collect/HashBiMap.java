package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class HashBiMap<K, V> extends AbstractMap<K, V> implements BiMap<K, V>, Serializable {
   private static final int ABSENT = -1;
   private static final int ENDPOINT = -2;
   private transient Set<Map.Entry<K, V>> entrySet;
   @NullableDecl
   private transient int firstInInsertionOrder;
   private transient int[] hashTableKToV;
   private transient int[] hashTableVToK;
   @MonotonicNonNullDecl
   private transient BiMap<V, K> inverse;
   private transient Set<K> keySet;
   transient K[] keys;
   @NullableDecl
   private transient int lastInInsertionOrder;
   transient int modCount;
   private transient int[] nextInBucketKToV;
   private transient int[] nextInBucketVToK;
   private transient int[] nextInInsertionOrder;
   private transient int[] prevInInsertionOrder;
   transient int size;
   private transient Set<V> valueSet;
   transient V[] values;

   private HashBiMap(int var1) {
      this.init(var1);
   }

   private int bucket(int var1) {
      return var1 & this.hashTableKToV.length - 1;
   }

   public static <K, V> HashBiMap<K, V> create() {
      return create(16);
   }

   public static <K, V> HashBiMap<K, V> create(int var0) {
      return new HashBiMap(var0);
   }

   public static <K, V> HashBiMap<K, V> create(Map<? extends K, ? extends V> var0) {
      HashBiMap var1 = create(var0.size());
      var1.putAll(var0);
      return var1;
   }

   private static int[] createFilledWithAbsent(int var0) {
      int[] var1 = new int[var0];
      Arrays.fill(var1, -1);
      return var1;
   }

   private void deleteFromTableKToV(int var1, int var2) {
      boolean var5;
      if (var1 != -1) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkArgument(var5);
      var2 = this.bucket(var2);
      int[] var7 = this.hashTableKToV;
      int[] var6;
      if (var7[var2] == var1) {
         var6 = this.nextInBucketKToV;
         var7[var2] = var6[var1];
         var6[var1] = -1;
      } else {
         int var3 = var7[var2];
         var2 = this.nextInBucketKToV[var3];

         while(true) {
            int var4 = var3;
            var3 = var2;
            if (var2 == -1) {
               StringBuilder var8 = new StringBuilder();
               var8.append("Expected to find entry with key ");
               var8.append(this.keys[var1]);
               throw new AssertionError(var8.toString());
            }

            if (var2 == var1) {
               var6 = this.nextInBucketKToV;
               var6[var4] = var6[var1];
               var6[var1] = -1;
               return;
            }

            var2 = this.nextInBucketKToV[var2];
         }
      }
   }

   private void deleteFromTableVToK(int var1, int var2) {
      boolean var5;
      if (var1 != -1) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkArgument(var5);
      var2 = this.bucket(var2);
      int[] var7 = this.hashTableVToK;
      int[] var6;
      if (var7[var2] == var1) {
         var6 = this.nextInBucketVToK;
         var7[var2] = var6[var1];
         var6[var1] = -1;
      } else {
         int var3 = var7[var2];
         var2 = this.nextInBucketVToK[var3];

         while(true) {
            int var4 = var3;
            var3 = var2;
            if (var2 == -1) {
               StringBuilder var8 = new StringBuilder();
               var8.append("Expected to find entry with value ");
               var8.append(this.values[var1]);
               throw new AssertionError(var8.toString());
            }

            if (var2 == var1) {
               var6 = this.nextInBucketVToK;
               var6[var4] = var6[var1];
               var6[var1] = -1;
               return;
            }

            var2 = this.nextInBucketVToK[var2];
         }
      }
   }

   private void ensureCapacity(int var1) {
      int[] var3 = this.nextInBucketKToV;
      int var2;
      if (var3.length < var1) {
         var2 = ImmutableCollection.Builder.expandedCapacity(var3.length, var1);
         this.keys = Arrays.copyOf(this.keys, var2);
         this.values = Arrays.copyOf(this.values, var2);
         this.nextInBucketKToV = expandAndFillWithAbsent(this.nextInBucketKToV, var2);
         this.nextInBucketVToK = expandAndFillWithAbsent(this.nextInBucketVToK, var2);
         this.prevInInsertionOrder = expandAndFillWithAbsent(this.prevInInsertionOrder, var2);
         this.nextInInsertionOrder = expandAndFillWithAbsent(this.nextInInsertionOrder, var2);
      }

      if (this.hashTableKToV.length < var1) {
         var1 = Hashing.closedTableSize(var1, 1.0);
         this.hashTableKToV = createFilledWithAbsent(var1);
         this.hashTableVToK = createFilledWithAbsent(var1);

         for(var1 = 0; var1 < this.size; var3[var2] = var1++) {
            var2 = this.bucket(Hashing.smearedHash(this.keys[var1]));
            int[] var4 = this.nextInBucketKToV;
            var3 = this.hashTableKToV;
            var4[var1] = var3[var2];
            var3[var2] = var1;
            var2 = this.bucket(Hashing.smearedHash(this.values[var1]));
            var4 = this.nextInBucketVToK;
            var3 = this.hashTableVToK;
            var4[var1] = var3[var2];
         }
      }

   }

   private static int[] expandAndFillWithAbsent(int[] var0, int var1) {
      int var2 = var0.length;
      var0 = Arrays.copyOf(var0, var1);
      Arrays.fill(var0, var2, var1, -1);
      return var0;
   }

   private void insertIntoTableKToV(int var1, int var2) {
      boolean var3;
      if (var1 != -1) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3);
      var2 = this.bucket(var2);
      int[] var5 = this.nextInBucketKToV;
      int[] var4 = this.hashTableKToV;
      var5[var1] = var4[var2];
      var4[var2] = var1;
   }

   private void insertIntoTableVToK(int var1, int var2) {
      boolean var3;
      if (var1 != -1) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3);
      var2 = this.bucket(var2);
      int[] var5 = this.nextInBucketVToK;
      int[] var4 = this.hashTableVToK;
      var5[var1] = var4[var2];
      var4[var2] = var1;
   }

   private void moveEntryToIndex(int var1, int var2) {
      if (var1 != var2) {
         int var4 = this.prevInInsertionOrder[var1];
         int var3 = this.nextInInsertionOrder[var1];
         this.setSucceeds(var4, var2);
         this.setSucceeds(var2, var3);
         Object[] var7 = this.keys;
         Object var8 = var7[var1];
         Object[] var9 = this.values;
         Object var6 = var9[var1];
         var7[var2] = var8;
         var9[var2] = var6;
         var3 = this.bucket(Hashing.smearedHash(var8));
         int[] var11 = this.hashTableKToV;
         int var5;
         if (var11[var3] == var1) {
            var11[var3] = var2;
         } else {
            var4 = var11[var3];

            for(var3 = this.nextInBucketKToV[var4]; var3 != var1; var3 = var5) {
               var5 = this.nextInBucketKToV[var3];
               var4 = var3;
            }

            this.nextInBucketKToV[var4] = var2;
         }

         var11 = this.nextInBucketKToV;
         var11[var2] = var11[var1];
         var11[var1] = -1;
         var3 = this.bucket(Hashing.smearedHash(var6));
         int[] var10 = this.hashTableVToK;
         if (var10[var3] == var1) {
            var10[var3] = var2;
         } else {
            var4 = var10[var3];

            for(var3 = this.nextInBucketVToK[var4]; var3 != var1; var3 = var5) {
               var5 = this.nextInBucketVToK[var3];
               var4 = var3;
            }

            this.nextInBucketVToK[var4] = var2;
         }

         var10 = this.nextInBucketVToK;
         var10[var2] = var10[var1];
         var10[var1] = -1;
      }
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      int var2 = Serialization.readCount(var1);
      this.init(16);
      Serialization.populateMap(this, var1, var2);
   }

   private void removeEntry(int var1, int var2, int var3) {
      boolean var4;
      if (var1 != -1) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4);
      this.deleteFromTableKToV(var1, var2);
      this.deleteFromTableVToK(var1, var3);
      this.setSucceeds(this.prevInInsertionOrder[var1], this.nextInInsertionOrder[var1]);
      this.moveEntryToIndex(this.size - 1, var1);
      Object[] var5 = this.keys;
      var1 = this.size;
      var5[var1 - 1] = null;
      this.values[var1 - 1] = null;
      this.size = var1 - 1;
      ++this.modCount;
   }

   private void replaceKeyInEntry(int var1, @NullableDecl K var2, boolean var3) {
      boolean var11;
      if (var1 != -1) {
         var11 = true;
      } else {
         var11 = false;
      }

      Preconditions.checkArgument(var11);
      int var10 = Hashing.smearedHash(var2);
      int var4 = this.findEntryByKey(var2, var10);
      int var6 = this.lastInInsertionOrder;
      int var5 = -2;
      int var7 = var1;
      if (var4 != -1) {
         if (!var3) {
            StringBuilder var12 = new StringBuilder();
            var12.append("Key already present in map: ");
            var12.append(var2);
            throw new IllegalArgumentException(var12.toString());
         }

         int var8 = this.prevInInsertionOrder[var4];
         int var9 = this.nextInInsertionOrder[var4];
         this.removeEntryKeyHashKnown(var4, var10);
         var6 = var8;
         var5 = var9;
         var7 = var1;
         if (var1 == this.size) {
            var7 = var4;
            var6 = var8;
            var5 = var9;
         }
      }

      if (var6 == var7) {
         var1 = this.prevInInsertionOrder[var7];
      } else {
         var1 = var6;
         if (var6 == this.size) {
            var1 = var4;
         }
      }

      if (var5 == var7) {
         var4 = this.nextInInsertionOrder[var7];
      } else if (var5 != this.size) {
         var4 = var5;
      }

      this.setSucceeds(this.prevInInsertionOrder[var7], this.nextInInsertionOrder[var7]);
      this.deleteFromTableKToV(var7, Hashing.smearedHash(this.keys[var7]));
      this.keys[var7] = var2;
      this.insertIntoTableKToV(var7, Hashing.smearedHash(var2));
      this.setSucceeds(var1, var7);
      this.setSucceeds(var7, var4);
   }

   private void replaceValueInEntry(int var1, @NullableDecl V var2, boolean var3) {
      boolean var7;
      if (var1 != -1) {
         var7 = true;
      } else {
         var7 = false;
      }

      Preconditions.checkArgument(var7);
      int var6 = Hashing.smearedHash(var2);
      int var5 = this.findEntryByValue(var2, var6);
      int var4 = var1;
      if (var5 != -1) {
         if (!var3) {
            StringBuilder var8 = new StringBuilder();
            var8.append("Value already present in map: ");
            var8.append(var2);
            throw new IllegalArgumentException(var8.toString());
         }

         this.removeEntryValueHashKnown(var5, var6);
         var4 = var1;
         if (var1 == this.size) {
            var4 = var5;
         }
      }

      this.deleteFromTableVToK(var4, Hashing.smearedHash(this.values[var4]));
      this.values[var4] = var2;
      this.insertIntoTableVToK(var4, var6);
   }

   private void setSucceeds(int var1, int var2) {
      if (var1 == -2) {
         this.firstInInsertionOrder = var2;
      } else {
         this.nextInInsertionOrder[var1] = var2;
      }

      if (var2 == -2) {
         this.lastInInsertionOrder = var1;
      } else {
         this.prevInInsertionOrder[var2] = var1;
      }

   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      Serialization.writeMap(this, var1);
   }

   public void clear() {
      Arrays.fill(this.keys, 0, this.size, (Object)null);
      Arrays.fill(this.values, 0, this.size, (Object)null);
      Arrays.fill(this.hashTableKToV, -1);
      Arrays.fill(this.hashTableVToK, -1);
      Arrays.fill(this.nextInBucketKToV, 0, this.size, -1);
      Arrays.fill(this.nextInBucketVToK, 0, this.size, -1);
      Arrays.fill(this.prevInInsertionOrder, 0, this.size, -1);
      Arrays.fill(this.nextInInsertionOrder, 0, this.size, -1);
      this.size = 0;
      this.firstInInsertionOrder = -2;
      this.lastInInsertionOrder = -2;
      ++this.modCount;
   }

   public boolean containsKey(@NullableDecl Object var1) {
      boolean var2;
      if (this.findEntryByKey(var1) != -1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean containsValue(@NullableDecl Object var1) {
      boolean var2;
      if (this.findEntryByValue(var1) != -1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public Set<Map.Entry<K, V>> entrySet() {
      Set var2 = this.entrySet;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new EntrySet(this);
         this.entrySet = (Set)var1;
      }

      return (Set)var1;
   }

   int findEntry(@NullableDecl Object var1, int var2, int[] var3, int[] var4, Object[] var5) {
      for(var2 = var3[this.bucket(var2)]; var2 != -1; var2 = var4[var2]) {
         if (Objects.equal(var5[var2], var1)) {
            return var2;
         }
      }

      return -1;
   }

   int findEntryByKey(@NullableDecl Object var1) {
      return this.findEntryByKey(var1, Hashing.smearedHash(var1));
   }

   int findEntryByKey(@NullableDecl Object var1, int var2) {
      return this.findEntry(var1, var2, this.hashTableKToV, this.nextInBucketKToV, this.keys);
   }

   int findEntryByValue(@NullableDecl Object var1) {
      return this.findEntryByValue(var1, Hashing.smearedHash(var1));
   }

   int findEntryByValue(@NullableDecl Object var1, int var2) {
      return this.findEntry(var1, var2, this.hashTableVToK, this.nextInBucketVToK, this.values);
   }

   @NullableDecl
   public V forcePut(@NullableDecl K var1, @NullableDecl V var2) {
      return this.put(var1, var2, true);
   }

   @NullableDecl
   public V get(@NullableDecl Object var1) {
      int var2 = this.findEntryByKey(var1);
      if (var2 == -1) {
         var1 = null;
      } else {
         var1 = this.values[var2];
      }

      return var1;
   }

   @NullableDecl
   K getInverse(@NullableDecl Object var1) {
      int var2 = this.findEntryByValue(var1);
      if (var2 == -1) {
         var1 = null;
      } else {
         var1 = this.keys[var2];
      }

      return var1;
   }

   void init(int var1) {
      CollectPreconditions.checkNonnegative(var1, "expectedSize");
      int var2 = Hashing.closedTableSize(var1, 1.0);
      this.size = 0;
      this.keys = (Object[])(new Object[var1]);
      this.values = (Object[])(new Object[var1]);
      this.hashTableKToV = createFilledWithAbsent(var2);
      this.hashTableVToK = createFilledWithAbsent(var2);
      this.nextInBucketKToV = createFilledWithAbsent(var1);
      this.nextInBucketVToK = createFilledWithAbsent(var1);
      this.firstInInsertionOrder = -2;
      this.lastInInsertionOrder = -2;
      this.prevInInsertionOrder = createFilledWithAbsent(var1);
      this.nextInInsertionOrder = createFilledWithAbsent(var1);
   }

   public BiMap<V, K> inverse() {
      BiMap var2 = this.inverse;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new Inverse(this);
         this.inverse = (BiMap)var1;
      }

      return (BiMap)var1;
   }

   public Set<K> keySet() {
      Set var2 = this.keySet;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new KeySet(this);
         this.keySet = (Set)var1;
      }

      return (Set)var1;
   }

   public V put(@NullableDecl K var1, @NullableDecl V var2) {
      return this.put(var1, var2, false);
   }

   @NullableDecl
   V put(@NullableDecl K var1, @NullableDecl V var2, boolean var3) {
      int var4 = Hashing.smearedHash(var1);
      int var5 = this.findEntryByKey(var1, var4);
      if (var5 != -1) {
         var1 = this.values[var5];
         if (Objects.equal(var1, var2)) {
            return var2;
         } else {
            this.replaceValueInEntry(var5, var2, var3);
            return var1;
         }
      } else {
         var5 = Hashing.smearedHash(var2);
         int var6 = this.findEntryByValue(var2, var5);
         if (var3) {
            if (var6 != -1) {
               this.removeEntryValueHashKnown(var6, var5);
            }
         } else {
            if (var6 == -1) {
               var3 = true;
            } else {
               var3 = false;
            }

            Preconditions.checkArgument(var3, "Value already present: %s", var2);
         }

         this.ensureCapacity(this.size + 1);
         Object[] var7 = this.keys;
         var6 = this.size;
         var7[var6] = var1;
         this.values[var6] = var2;
         this.insertIntoTableKToV(var6, var4);
         this.insertIntoTableVToK(this.size, var5);
         this.setSucceeds(this.lastInInsertionOrder, this.size);
         this.setSucceeds(this.size, -2);
         ++this.size;
         ++this.modCount;
         return null;
      }
   }

   @NullableDecl
   K putInverse(@NullableDecl V var1, @NullableDecl K var2, boolean var3) {
      int var5 = Hashing.smearedHash(var1);
      int var4 = this.findEntryByValue(var1, var5);
      if (var4 != -1) {
         var1 = this.keys[var4];
         if (Objects.equal(var1, var2)) {
            return var2;
         } else {
            this.replaceKeyInEntry(var4, var2, var3);
            return var1;
         }
      } else {
         var4 = this.lastInInsertionOrder;
         int var6 = Hashing.smearedHash(var2);
         int var7 = this.findEntryByKey(var2, var6);
         if (var3) {
            if (var7 != -1) {
               var4 = this.prevInInsertionOrder[var7];
               this.removeEntryKeyHashKnown(var7, var6);
            }
         } else {
            if (var7 == -1) {
               var3 = true;
            } else {
               var3 = false;
            }

            Preconditions.checkArgument(var3, "Key already present: %s", var2);
         }

         this.ensureCapacity(this.size + 1);
         Object[] var8 = this.keys;
         var7 = this.size;
         var8[var7] = var2;
         this.values[var7] = var1;
         this.insertIntoTableKToV(var7, var6);
         this.insertIntoTableVToK(this.size, var5);
         if (var4 == -2) {
            var5 = this.firstInInsertionOrder;
         } else {
            var5 = this.nextInInsertionOrder[var4];
         }

         this.setSucceeds(var4, this.size);
         this.setSucceeds(this.size, var5);
         ++this.size;
         ++this.modCount;
         return null;
      }
   }

   @NullableDecl
   public V remove(@NullableDecl Object var1) {
      int var3 = Hashing.smearedHash(var1);
      int var2 = this.findEntryByKey(var1, var3);
      if (var2 == -1) {
         return null;
      } else {
         var1 = this.values[var2];
         this.removeEntryKeyHashKnown(var2, var3);
         return var1;
      }
   }

   void removeEntry(int var1) {
      this.removeEntryKeyHashKnown(var1, Hashing.smearedHash(this.keys[var1]));
   }

   void removeEntryKeyHashKnown(int var1, int var2) {
      this.removeEntry(var1, var2, Hashing.smearedHash(this.values[var1]));
   }

   void removeEntryValueHashKnown(int var1, int var2) {
      this.removeEntry(var1, Hashing.smearedHash(this.keys[var1]), var2);
   }

   @NullableDecl
   K removeInverse(@NullableDecl Object var1) {
      int var2 = Hashing.smearedHash(var1);
      int var3 = this.findEntryByValue(var1, var2);
      if (var3 == -1) {
         return null;
      } else {
         var1 = this.keys[var3];
         this.removeEntryValueHashKnown(var3, var2);
         return var1;
      }
   }

   public int size() {
      return this.size;
   }

   public Set<V> values() {
      Set var2 = this.valueSet;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new ValueSet(this);
         this.valueSet = (Set)var1;
      }

      return (Set)var1;
   }

   final class EntryForKey extends AbstractMapEntry<K, V> {
      int index;
      @NullableDecl
      final K key;
      final HashBiMap this$0;

      EntryForKey(HashBiMap var1, int var2) {
         this.this$0 = var1;
         this.key = var1.keys[var2];
         this.index = var2;
      }

      public K getKey() {
         return this.key;
      }

      @NullableDecl
      public V getValue() {
         this.updateIndex();
         Object var1;
         if (this.index == -1) {
            var1 = null;
         } else {
            var1 = this.this$0.values[this.index];
         }

         return var1;
      }

      public V setValue(V var1) {
         this.updateIndex();
         if (this.index == -1) {
            return this.this$0.put(this.key, var1);
         } else {
            Object var2 = this.this$0.values[this.index];
            if (Objects.equal(var2, var1)) {
               return var1;
            } else {
               this.this$0.replaceValueInEntry(this.index, var1, false);
               return var2;
            }
         }
      }

      void updateIndex() {
         int var1 = this.index;
         if (var1 == -1 || var1 > this.this$0.size || !Objects.equal(this.this$0.keys[this.index], this.key)) {
            this.index = this.this$0.findEntryByKey(this.key);
         }

      }
   }

   static final class EntryForValue<K, V> extends AbstractMapEntry<V, K> {
      final HashBiMap<K, V> biMap;
      int index;
      final V value;

      EntryForValue(HashBiMap<K, V> var1, int var2) {
         this.biMap = var1;
         this.value = var1.values[var2];
         this.index = var2;
      }

      private void updateIndex() {
         int var1 = this.index;
         if (var1 == -1 || var1 > this.biMap.size || !Objects.equal(this.value, this.biMap.values[this.index])) {
            this.index = this.biMap.findEntryByValue(this.value);
         }

      }

      public V getKey() {
         return this.value;
      }

      public K getValue() {
         this.updateIndex();
         Object var1;
         if (this.index == -1) {
            var1 = null;
         } else {
            var1 = this.biMap.keys[this.index];
         }

         return var1;
      }

      public K setValue(K var1) {
         this.updateIndex();
         if (this.index == -1) {
            return this.biMap.putInverse(this.value, var1, false);
         } else {
            Object var2 = this.biMap.keys[this.index];
            if (Objects.equal(var2, var1)) {
               return var1;
            } else {
               this.biMap.replaceKeyInEntry(this.index, var1, false);
               return var2;
            }
         }
      }
   }

   final class EntrySet extends View<K, V, Map.Entry<K, V>> {
      final HashBiMap this$0;

      EntrySet(HashBiMap var1) {
         super(var1);
         this.this$0 = var1;
      }

      public boolean contains(@NullableDecl Object var1) {
         boolean var5 = var1 instanceof Map.Entry;
         boolean var4 = false;
         boolean var3 = var4;
         if (var5) {
            Map.Entry var6 = (Map.Entry)var1;
            var1 = var6.getKey();
            Object var7 = var6.getValue();
            int var2 = this.this$0.findEntryByKey(var1);
            var3 = var4;
            if (var2 != -1) {
               var3 = var4;
               if (Objects.equal(var7, this.this$0.values[var2])) {
                  var3 = true;
               }
            }
         }

         return var3;
      }

      Map.Entry<K, V> forEntry(int var1) {
         return this.this$0.new EntryForKey(this.this$0, var1);
      }

      public boolean remove(@NullableDecl Object var1) {
         if (var1 instanceof Map.Entry) {
            Map.Entry var4 = (Map.Entry)var1;
            var1 = var4.getKey();
            Object var5 = var4.getValue();
            int var2 = Hashing.smearedHash(var1);
            int var3 = this.this$0.findEntryByKey(var1, var2);
            if (var3 != -1 && Objects.equal(var5, this.this$0.values[var3])) {
               this.this$0.removeEntryKeyHashKnown(var3, var2);
               return true;
            }
         }

         return false;
      }
   }

   static class Inverse<K, V> extends AbstractMap<V, K> implements BiMap<V, K>, Serializable {
      private final HashBiMap<K, V> forward;
      private transient Set<Map.Entry<V, K>> inverseEntrySet;

      Inverse(HashBiMap<K, V> var1) {
         this.forward = var1;
      }

      private void readObject(ObjectInputStream var1) throws ClassNotFoundException, IOException {
         var1.defaultReadObject();
         this.forward.inverse = this;
      }

      public void clear() {
         this.forward.clear();
      }

      public boolean containsKey(@NullableDecl Object var1) {
         return this.forward.containsValue(var1);
      }

      public boolean containsValue(@NullableDecl Object var1) {
         return this.forward.containsKey(var1);
      }

      public Set<Map.Entry<V, K>> entrySet() {
         Set var2 = this.inverseEntrySet;
         Object var1 = var2;
         if (var2 == null) {
            var1 = new InverseEntrySet(this.forward);
            this.inverseEntrySet = (Set)var1;
         }

         return (Set)var1;
      }

      @NullableDecl
      public K forcePut(@NullableDecl V var1, @NullableDecl K var2) {
         return this.forward.putInverse(var1, var2, true);
      }

      @NullableDecl
      public K get(@NullableDecl Object var1) {
         return this.forward.getInverse(var1);
      }

      public BiMap<K, V> inverse() {
         return this.forward;
      }

      public Set<V> keySet() {
         return this.forward.values();
      }

      @NullableDecl
      public K put(@NullableDecl V var1, @NullableDecl K var2) {
         return this.forward.putInverse(var1, var2, false);
      }

      @NullableDecl
      public K remove(@NullableDecl Object var1) {
         return this.forward.removeInverse(var1);
      }

      public int size() {
         return this.forward.size;
      }

      public Set<K> values() {
         return this.forward.keySet();
      }
   }

   static class InverseEntrySet<K, V> extends View<K, V, Map.Entry<V, K>> {
      InverseEntrySet(HashBiMap<K, V> var1) {
         super(var1);
      }

      public boolean contains(@NullableDecl Object var1) {
         boolean var5 = var1 instanceof Map.Entry;
         boolean var4 = false;
         boolean var3 = var4;
         if (var5) {
            Map.Entry var6 = (Map.Entry)var1;
            var1 = var6.getKey();
            Object var7 = var6.getValue();
            int var2 = this.biMap.findEntryByValue(var1);
            var3 = var4;
            if (var2 != -1) {
               var3 = var4;
               if (Objects.equal(this.biMap.keys[var2], var7)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }

      Map.Entry<V, K> forEntry(int var1) {
         return new EntryForValue(this.biMap, var1);
      }

      public boolean remove(Object var1) {
         if (var1 instanceof Map.Entry) {
            Map.Entry var4 = (Map.Entry)var1;
            var1 = var4.getKey();
            Object var5 = var4.getValue();
            int var3 = Hashing.smearedHash(var1);
            int var2 = this.biMap.findEntryByValue(var1, var3);
            if (var2 != -1 && Objects.equal(this.biMap.keys[var2], var5)) {
               this.biMap.removeEntryValueHashKnown(var2, var3);
               return true;
            }
         }

         return false;
      }
   }

   final class KeySet extends View<K, V, K> {
      final HashBiMap this$0;

      KeySet(HashBiMap var1) {
         super(var1);
         this.this$0 = var1;
      }

      public boolean contains(@NullableDecl Object var1) {
         return this.this$0.containsKey(var1);
      }

      K forEntry(int var1) {
         return this.this$0.keys[var1];
      }

      public boolean remove(@NullableDecl Object var1) {
         int var2 = Hashing.smearedHash(var1);
         int var3 = this.this$0.findEntryByKey(var1, var2);
         if (var3 != -1) {
            this.this$0.removeEntryKeyHashKnown(var3, var2);
            return true;
         } else {
            return false;
         }
      }
   }

   final class ValueSet extends View<K, V, V> {
      final HashBiMap this$0;

      ValueSet(HashBiMap var1) {
         super(var1);
         this.this$0 = var1;
      }

      public boolean contains(@NullableDecl Object var1) {
         return this.this$0.containsValue(var1);
      }

      V forEntry(int var1) {
         return this.this$0.values[var1];
      }

      public boolean remove(@NullableDecl Object var1) {
         int var2 = Hashing.smearedHash(var1);
         int var3 = this.this$0.findEntryByValue(var1, var2);
         if (var3 != -1) {
            this.this$0.removeEntryValueHashKnown(var3, var2);
            return true;
         } else {
            return false;
         }
      }
   }

   abstract static class View<K, V, T> extends AbstractSet<T> {
      final HashBiMap<K, V> biMap;

      View(HashBiMap<K, V> var1) {
         this.biMap = var1;
      }

      public void clear() {
         this.biMap.clear();
      }

      abstract T forEntry(int var1);

      public Iterator<T> iterator() {
         return new Iterator<T>(this) {
            private int expectedModCount;
            private int index;
            private int indexToRemove;
            private int remaining;
            final View this$0;

            {
               this.this$0 = var1;
               this.index = var1.biMap.firstInInsertionOrder;
               this.indexToRemove = -1;
               this.expectedModCount = var1.biMap.modCount;
               this.remaining = var1.biMap.size;
            }

            private void checkForComodification() {
               if (this.this$0.biMap.modCount != this.expectedModCount) {
                  throw new ConcurrentModificationException();
               }
            }

            public boolean hasNext() {
               this.checkForComodification();
               boolean var1;
               if (this.index != -2 && this.remaining > 0) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public T next() {
               if (this.hasNext()) {
                  Object var1 = this.this$0.forEntry(this.index);
                  this.indexToRemove = this.index;
                  this.index = this.this$0.biMap.nextInInsertionOrder[this.index];
                  --this.remaining;
                  return var1;
               } else {
                  throw new NoSuchElementException();
               }
            }

            public void remove() {
               this.checkForComodification();
               boolean var1;
               if (this.indexToRemove != -1) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               CollectPreconditions.checkRemove(var1);
               this.this$0.biMap.removeEntry(this.indexToRemove);
               if (this.index == this.this$0.biMap.size) {
                  this.index = this.indexToRemove;
               }

               this.indexToRemove = -1;
               this.expectedModCount = this.this$0.biMap.modCount;
            }
         };
      }

      public int size() {
         return this.biMap.size;
      }
   }
}
