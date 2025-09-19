package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

class CompactHashSet<E> extends AbstractSet<E> implements Serializable {
   static final int DEFAULT_SIZE = 3;
   private static final long HASH_MASK = -4294967296L;
   private static final float LOAD_FACTOR = 1.0F;
   private static final long NEXT_MASK = 4294967295L;
   static final int UNSET = -1;
   @MonotonicNonNullDecl
   transient Object[] elements;
   @MonotonicNonNullDecl
   private transient long[] entries;
   transient int modCount;
   private transient int size;
   @MonotonicNonNullDecl
   private transient int[] table;

   CompactHashSet() {
      this.init(3);
   }

   CompactHashSet(int var1) {
      this.init(var1);
   }

   public static <E> CompactHashSet<E> create() {
      return new CompactHashSet();
   }

   public static <E> CompactHashSet<E> create(Collection<? extends E> var0) {
      CompactHashSet var1 = createWithExpectedSize(var0.size());
      var1.addAll(var0);
      return var1;
   }

   public static <E> CompactHashSet<E> create(E... var0) {
      CompactHashSet var1 = createWithExpectedSize(var0.length);
      Collections.addAll(var1, var0);
      return var1;
   }

   public static <E> CompactHashSet<E> createWithExpectedSize(int var0) {
      return new CompactHashSet(var0);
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
            this.add(var1.readObject());
         }

      }
   }

   private boolean remove(Object var1, int var2) {
      int var6 = this.hashTableMask() & var2;
      int var3 = this.table[var6];
      if (var3 == -1) {
         return false;
      } else {
         int var4;
         int var5;
         for(var4 = -1; getHash(this.entries[var3]) != var2 || !Objects.equal(var1, this.elements[var3]); var3 = var5) {
            var5 = getNext(this.entries[var3]);
            if (var5 == -1) {
               return false;
            }

            var4 = var3;
         }

         if (var4 == -1) {
            this.table[var6] = getNext(this.entries[var3]);
         } else {
            long[] var7 = this.entries;
            var7[var4] = swapNext(var7[var4], getNext(var7[var3]));
         }

         this.moveLastEntry(var3);
         --this.size;
         ++this.modCount;
         return true;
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
         var1.writeObject(this.elements[var2]);
      }

   }

   public boolean add(@NullableDecl E var1) {
      if (this.needsAllocArrays()) {
         this.allocArrays();
      }

      long[] var10 = this.entries;
      Object[] var11 = this.elements;
      int var5 = Hashing.smearedHash(var1);
      int var6 = this.hashTableMask() & var5;
      int var4 = this.size;
      int[] var9 = this.table;
      int var3 = var9[var6];
      int var2 = var3;
      if (var3 == -1) {
         var9[var6] = var4;
      } else {
         while(true) {
            long var7 = var10[var2];
            if (getHash(var7) == var5 && Objects.equal(var1, var11[var2])) {
               return false;
            }

            var3 = getNext(var7);
            if (var3 == -1) {
               var10[var2] = swapNext(var7, var4);
               break;
            }

            var2 = var3;
         }
      }

      if (var4 != Integer.MAX_VALUE) {
         var2 = var4 + 1;
         this.resizeMeMaybe(var2);
         this.insertEntry(var4, var1, var5);
         this.size = var2;
         var2 = this.table.length;
         if (Hashing.needsResizing(var4, var2, 1.0)) {
            this.resizeTable(var2 * 2);
         }

         ++this.modCount;
         return true;
      } else {
         throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
      }
   }

   int adjustAfterRemove(int var1, int var2) {
      return var1 - 1;
   }

   void allocArrays() {
      Preconditions.checkState(this.needsAllocArrays(), "Arrays already allocated");
      int var1 = this.modCount;
      this.table = newTable(Hashing.closedTableSize(var1, 1.0));
      this.entries = newEntries(var1);
      this.elements = new Object[var1];
   }

   public void clear() {
      if (!this.needsAllocArrays()) {
         ++this.modCount;
         Arrays.fill(this.elements, 0, this.size, (Object)null);
         Arrays.fill(this.table, -1);
         Arrays.fill(this.entries, 0, this.size, -1L);
         this.size = 0;
      }
   }

   public boolean contains(@NullableDecl Object var1) {
      if (this.needsAllocArrays()) {
         return false;
      } else {
         int var3 = Hashing.smearedHash(var1);

         long var4;
         for(int var2 = this.table[this.hashTableMask() & var3]; var2 != -1; var2 = getNext(var4)) {
            var4 = this.entries[var2];
            if (getHash(var4) == var3 && Objects.equal(var1, this.elements[var2])) {
               return true;
            }
         }

         return false;
      }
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

      Preconditions.checkArgument(var2, "Initial capacity must be non-negative");
      this.modCount = Math.max(1, var1);
   }

   void insertEntry(int var1, E var2, int var3) {
      this.entries[var1] = (long)var3 << 32 | 4294967295L;
      this.elements[var1] = var2;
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

   public Iterator<E> iterator() {
      return new Iterator<E>(this) {
         int currentIndex;
         int expectedModCount;
         int indexToRemove;
         final CompactHashSet this$0;

         {
            this.this$0 = var1;
            this.expectedModCount = var1.modCount;
            this.currentIndex = var1.firstEntryIndex();
            this.indexToRemove = -1;
         }

         private void checkForConcurrentModification() {
            if (this.this$0.modCount != this.expectedModCount) {
               throw new ConcurrentModificationException();
            }
         }

         public boolean hasNext() {
            boolean var1;
            if (this.currentIndex >= 0) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public E next() {
            this.checkForConcurrentModification();
            if (this.hasNext()) {
               this.indexToRemove = this.currentIndex;
               Object[] var2 = this.this$0.elements;
               int var1 = this.currentIndex;
               Object var3 = var2[var1];
               this.currentIndex = this.this$0.getSuccessor(var1);
               return var3;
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
            CompactHashSet var2 = this.this$0;
            var2.remove(var2.elements[this.indexToRemove], CompactHashSet.getHash(this.this$0.entries[this.indexToRemove]));
            this.currentIndex = this.this$0.adjustAfterRemove(this.currentIndex, this.indexToRemove);
            this.indexToRemove = -1;
         }
      };
   }

   void moveLastEntry(int var1) {
      int var4 = this.size() - 1;
      if (var1 < var4) {
         Object[] var8 = this.elements;
         var8[var1] = var8[var4];
         var8[var4] = null;
         long[] var9 = this.entries;
         long var6 = var9[var4];
         var9[var1] = var6;
         var9[var4] = -1L;
         int var5 = getHash(var6) & this.hashTableMask();
         int[] var10 = this.table;
         int var3 = var10[var5];
         int var2 = var3;
         if (var3 == var4) {
            var10[var5] = var1;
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
         this.elements[var1] = null;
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

   public boolean remove(@NullableDecl Object var1) {
      return this.needsAllocArrays() ? false : this.remove(var1, Hashing.smearedHash(var1));
   }

   void resizeEntries(int var1) {
      this.elements = Arrays.copyOf(this.elements, var1);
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

   public Object[] toArray() {
      return this.needsAllocArrays() ? new Object[0] : Arrays.copyOf(this.elements, this.size);
   }

   public <T> T[] toArray(T[] var1) {
      if (this.needsAllocArrays()) {
         if (var1.length > 0) {
            var1[0] = null;
         }

         return var1;
      } else {
         return ObjectArrays.toArrayImpl(this.elements, 0, this.size, var1);
      }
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
}
