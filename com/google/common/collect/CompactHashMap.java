package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {
   static final int DEFAULT_SIZE = 3;
   private static final long HASH_MASK = -4294967296L;
   private static final float LOAD_FACTOR = 1.0F;
   private static final long NEXT_MASK = 4294967295L;
   static final int UNSET = -1;
   @MonotonicNonNullDecl
   transient long[] entries;
   @MonotonicNonNullDecl
   private transient Set<Map.Entry<K, V>> entrySetView;
   @MonotonicNonNullDecl
   private transient Set<K> keySetView;
   @MonotonicNonNullDecl
   transient Object[] keys;
   transient int modCount;
   private transient int size;
   @MonotonicNonNullDecl
   private transient int[] table;
   @MonotonicNonNullDecl
   transient Object[] values;
   @MonotonicNonNullDecl
   private transient Collection<V> valuesView;

   CompactHashMap() {
      this.init(3);
   }

   CompactHashMap(int var1) {
      this.init(var1);
   }

   public static <K, V> CompactHashMap<K, V> create() {
      return new CompactHashMap();
   }

   public static <K, V> CompactHashMap<K, V> createWithExpectedSize(int var0) {
      return new CompactHashMap(var0);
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

   private int indexOf(@NullableDecl Object var1) {
      if (this.needsAllocArrays()) {
         return -1;
      } else {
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

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      int var3 = var1.readInt();
      if (var3 < 0) {
         StringBuilder var4 = new StringBuilder();
         var4.append("Invalid size: ");
         var4.append(var3);
         throw new InvalidObjectException(var4.toString());
      } else {
         this.init(var3);

         for(int var2 = 0; var2 < var3; ++var2) {
            this.put(var1.readObject(), var1.readObject());
         }

      }
   }

   @NullableDecl
   private V remove(@NullableDecl Object var1, int var2) {
      int var6 = this.hashTableMask() & var2;
      int var3 = this.table[var6];
      if (var3 == -1) {
         return null;
      } else {
         int var4;
         int var5;
         for(var4 = -1; getHash(this.entries[var3]) != var2 || !Objects.equal(var1, this.keys[var3]); var3 = var5) {
            var5 = getNext(this.entries[var3]);
            if (var5 == -1) {
               return null;
            }

            var4 = var3;
         }

         Object var7 = this.values[var3];
         if (var4 == -1) {
            this.table[var6] = getNext(this.entries[var3]);
         } else {
            long[] var8 = this.entries;
            var8[var4] = swapNext(var8[var4], getNext(var8[var3]));
         }

         this.moveLastEntry(var3);
         --this.size;
         ++this.modCount;
         return var7;
      }
   }

   private V removeEntry(int var1) {
      return this.remove(this.keys[var1], getHash(this.entries[var1]));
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
      int[] var7 = newTable(var1);
      long[] var6 = this.entries;
      int var2 = var7.length;

      for(var1 = 0; var1 < this.size; ++var1) {
         int var3 = getHash(var6[var1]);
         int var5 = var3 & var2 - 1;
         int var4 = var7[var5];
         var7[var5] = var1;
         var6[var1] = (long)var3 << 32 | (long)var4 & 4294967295L;
      }

      this.table = var7;
   }

   private static long swapNext(long var0, int var2) {
      return var0 & -4294967296L | (long)var2 & 4294967295L;
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      var1.writeInt(this.size);

      for(int var2 = this.firstEntryIndex(); var2 >= 0; var2 = this.getSuccessor(var2)) {
         var1.writeObject(this.keys[var2]);
         var1.writeObject(this.values[var2]);
      }

   }

   void accessEntry(int var1) {
   }

   int adjustAfterRemove(int var1, int var2) {
      return var1 - 1;
   }

   void allocArrays() {
      Preconditions.checkState(this.needsAllocArrays(), "Arrays already allocated");
      int var1 = this.modCount;
      this.table = newTable(Hashing.closedTableSize(var1, 1.0));
      this.entries = newEntries(var1);
      this.keys = new Object[var1];
      this.values = new Object[var1];
   }

   public void clear() {
      if (!this.needsAllocArrays()) {
         ++this.modCount;
         Arrays.fill(this.keys, 0, this.size, (Object)null);
         Arrays.fill(this.values, 0, this.size, (Object)null);
         Arrays.fill(this.table, -1);
         Arrays.fill(this.entries, 0, this.size, -1L);
         this.size = 0;
      }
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

   public boolean containsValue(@NullableDecl Object var1) {
      for(int var2 = 0; var2 < this.size; ++var2) {
         if (Objects.equal(var1, this.values[var2])) {
            return true;
         }
      }

      return false;
   }

   Set<Map.Entry<K, V>> createEntrySet() {
      return new EntrySetView(this);
   }

   Set<K> createKeySet() {
      return new KeySetView(this);
   }

   Collection<V> createValues() {
      return new ValuesView(this);
   }

   public Set<Map.Entry<K, V>> entrySet() {
      Set var2 = this.entrySetView;
      Set var1 = var2;
      if (var2 == null) {
         var1 = this.createEntrySet();
         this.entrySetView = var1;
      }

      return var1;
   }

   Iterator<Map.Entry<K, V>> entrySetIterator() {
      return new CompactHashMap<K, V>.Itr<Map.Entry<K, V>>(this) {
         final CompactHashMap this$0;

         {
            this.this$0 = var1;
         }

         Map.Entry<K, V> getOutput(int var1) {
            return this.this$0.new MapEntry(this.this$0, var1);
         }
      };
   }

   int firstEntryIndex() {
      byte var1;
      if (this.isEmpty()) {
         var1 = -1;
      } else {
         var1 = 0;
      }

      return var1;
   }

   public V get(@NullableDecl Object var1) {
      int var2 = this.indexOf(var1);
      this.accessEntry(var2);
      if (var2 == -1) {
         var1 = null;
      } else {
         var1 = this.values[var2];
      }

      return var1;
   }

   int getSuccessor(int var1) {
      ++var1;
      if (var1 >= this.size) {
         var1 = -1;
      }

      return var1;
   }

   void init(int var1) {
      boolean var2;
      if (var1 >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "Expected size must be non-negative");
      this.modCount = Math.max(1, var1);
   }

   void insertEntry(int var1, @NullableDecl K var2, @NullableDecl V var3, int var4) {
      this.entries[var1] = (long)var4 << 32 | 4294967295L;
      this.keys[var1] = var2;
      this.values[var1] = var3;
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.size == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Set<K> keySet() {
      Set var2 = this.keySetView;
      Set var1 = var2;
      if (var2 == null) {
         var1 = this.createKeySet();
         this.keySetView = var1;
      }

      return var1;
   }

   Iterator<K> keySetIterator() {
      return new CompactHashMap<K, V>.Itr<K>(this) {
         final CompactHashMap this$0;

         {
            this.this$0 = var1;
         }

         K getOutput(int var1) {
            return this.this$0.keys[var1];
         }
      };
   }

   void moveLastEntry(int var1) {
      int var4 = this.size() - 1;
      if (var1 < var4) {
         Object[] var9 = this.keys;
         var9[var1] = var9[var4];
         Object[] var8 = this.values;
         var8[var1] = var8[var4];
         var9[var4] = null;
         var8[var4] = null;
         long[] var10 = this.entries;
         long var6 = var10[var4];
         var10[var1] = var6;
         var10[var4] = -1L;
         int var5 = getHash(var6) & this.hashTableMask();
         int[] var11 = this.table;
         int var3 = var11[var5];
         int var2 = var3;
         if (var3 == var4) {
            var11[var5] = var1;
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
         this.values[var1] = null;
         this.entries[var1] = -1L;
      }

   }

   boolean needsAllocArrays() {
      boolean var1;
      if (this.table == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @NullableDecl
   public V put(@NullableDecl K var1, @NullableDecl V var2) {
      if (this.needsAllocArrays()) {
         this.allocArrays();
      }

      long[] var11 = this.entries;
      Object[] var13 = this.keys;
      Object[] var10 = this.values;
      int var6 = Hashing.smearedHash(var1);
      int var7 = this.hashTableMask() & var6;
      int var5 = this.size;
      int[] var12 = this.table;
      int var4 = var12[var7];
      int var3 = var4;
      if (var4 == -1) {
         var12[var7] = var5;
      } else {
         while(true) {
            long var8 = var11[var3];
            if (getHash(var8) == var6 && Objects.equal(var1, var13[var3])) {
               var1 = var10[var3];
               var10[var3] = var2;
               this.accessEntry(var3);
               return var1;
            }

            var4 = getNext(var8);
            if (var4 == -1) {
               var11[var3] = swapNext(var8, var5);
               break;
            }

            var3 = var4;
         }
      }

      if (var5 != Integer.MAX_VALUE) {
         var3 = var5 + 1;
         this.resizeMeMaybe(var3);
         this.insertEntry(var5, var1, var2, var6);
         this.size = var3;
         var3 = this.table.length;
         if (Hashing.needsResizing(var5, var3, 1.0)) {
            this.resizeTable(var3 * 2);
         }

         ++this.modCount;
         return null;
      } else {
         throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
      }
   }

   @NullableDecl
   public V remove(@NullableDecl Object var1) {
      return this.needsAllocArrays() ? null : this.remove(var1, Hashing.smearedHash(var1));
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

   public int size() {
      return this.size;
   }

   public void trimToSize() {
      if (!this.needsAllocArrays()) {
         int var1 = this.size;
         if (var1 < this.entries.length) {
            this.resizeEntries(var1);
         }

         var1 = Hashing.closedTableSize(var1, 1.0);
         if (var1 < this.table.length) {
            this.resizeTable(var1);
         }

      }
   }

   public Collection<V> values() {
      Collection var2 = this.valuesView;
      Collection var1 = var2;
      if (var2 == null) {
         var1 = this.createValues();
         this.valuesView = var1;
      }

      return var1;
   }

   Iterator<V> valuesIterator() {
      return new CompactHashMap<K, V>.Itr<V>(this) {
         final CompactHashMap this$0;

         {
            this.this$0 = var1;
         }

         V getOutput(int var1) {
            return this.this$0.values[var1];
         }
      };
   }

   class EntrySetView extends AbstractSet<Map.Entry<K, V>> {
      final CompactHashMap this$0;

      EntrySetView(CompactHashMap var1) {
         this.this$0 = var1;
      }

      public void clear() {
         this.this$0.clear();
      }

      public boolean contains(@NullableDecl Object var1) {
         boolean var5 = var1 instanceof Map.Entry;
         boolean var4 = false;
         boolean var3 = var4;
         if (var5) {
            Map.Entry var6 = (Map.Entry)var1;
            int var2 = this.this$0.indexOf(var6.getKey());
            var3 = var4;
            if (var2 != -1) {
               var3 = var4;
               if (Objects.equal(this.this$0.values[var2], var6.getValue())) {
                  var3 = true;
               }
            }
         }

         return var3;
      }

      public Iterator<Map.Entry<K, V>> iterator() {
         return this.this$0.entrySetIterator();
      }

      public boolean remove(@NullableDecl Object var1) {
         if (var1 instanceof Map.Entry) {
            Map.Entry var3 = (Map.Entry)var1;
            int var2 = this.this$0.indexOf(var3.getKey());
            if (var2 != -1 && Objects.equal(this.this$0.values[var2], var3.getValue())) {
               this.this$0.removeEntry(var2);
               return true;
            }
         }

         return false;
      }

      public int size() {
         return this.this$0.size;
      }
   }

   private abstract class Itr<T> implements Iterator<T> {
      int currentIndex;
      int expectedModCount;
      int indexToRemove;
      final CompactHashMap this$0;

      private Itr(CompactHashMap var1) {
         this.this$0 = var1;
         this.expectedModCount = var1.modCount;
         this.currentIndex = var1.firstEntryIndex();
         this.indexToRemove = -1;
      }

      // $FF: synthetic method
      Itr(CompactHashMap var1, Object var2) {
         this(var1);
      }

      private void checkForConcurrentModification() {
         if (this.this$0.modCount != this.expectedModCount) {
            throw new ConcurrentModificationException();
         }
      }

      abstract T getOutput(int var1);

      public boolean hasNext() {
         boolean var1;
         if (this.currentIndex >= 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public T next() {
         this.checkForConcurrentModification();
         if (this.hasNext()) {
            int var1 = this.currentIndex;
            this.indexToRemove = var1;
            Object var2 = this.getOutput(var1);
            this.currentIndex = this.this$0.getSuccessor(this.currentIndex);
            return var2;
         } else {
            throw new NoSuchElementException();
         }
      }

      public void remove() {
         this.checkForConcurrentModification();
         boolean var1;
         if (this.indexToRemove >= 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         CollectPreconditions.checkRemove(var1);
         ++this.expectedModCount;
         this.this$0.removeEntry(this.indexToRemove);
         this.currentIndex = this.this$0.adjustAfterRemove(this.currentIndex, this.indexToRemove);
         this.indexToRemove = -1;
      }
   }

   class KeySetView extends AbstractSet<K> {
      final CompactHashMap this$0;

      KeySetView(CompactHashMap var1) {
         this.this$0 = var1;
      }

      public void clear() {
         this.this$0.clear();
      }

      public boolean contains(Object var1) {
         return this.this$0.containsKey(var1);
      }

      public Iterator<K> iterator() {
         return this.this$0.keySetIterator();
      }

      public boolean remove(@NullableDecl Object var1) {
         int var2 = this.this$0.indexOf(var1);
         if (var2 == -1) {
            return false;
         } else {
            this.this$0.removeEntry(var2);
            return true;
         }
      }

      public int size() {
         return this.this$0.size;
      }
   }

   final class MapEntry extends AbstractMapEntry<K, V> {
      @NullableDecl
      private final K key;
      private int lastKnownIndex;
      final CompactHashMap this$0;

      MapEntry(CompactHashMap var1, int var2) {
         this.this$0 = var1;
         this.key = var1.keys[var2];
         this.lastKnownIndex = var2;
      }

      private void updateLastKnownIndex() {
         int var1 = this.lastKnownIndex;
         if (var1 == -1 || var1 >= this.this$0.size() || !Objects.equal(this.key, this.this$0.keys[this.lastKnownIndex])) {
            this.lastKnownIndex = this.this$0.indexOf(this.key);
         }

      }

      public K getKey() {
         return this.key;
      }

      public V getValue() {
         this.updateLastKnownIndex();
         Object var1;
         if (this.lastKnownIndex == -1) {
            var1 = null;
         } else {
            var1 = this.this$0.values[this.lastKnownIndex];
         }

         return var1;
      }

      public V setValue(V var1) {
         this.updateLastKnownIndex();
         if (this.lastKnownIndex == -1) {
            this.this$0.put(this.key, var1);
            return null;
         } else {
            Object var2 = this.this$0.values[this.lastKnownIndex];
            this.this$0.values[this.lastKnownIndex] = var1;
            return var2;
         }
      }
   }

   class ValuesView extends AbstractCollection<V> {
      final CompactHashMap this$0;

      ValuesView(CompactHashMap var1) {
         this.this$0 = var1;
      }

      public void clear() {
         this.this$0.clear();
      }

      public Iterator<V> iterator() {
         return this.this$0.valuesIterator();
      }

      public int size() {
         return this.this$0.size;
      }
   }
}
