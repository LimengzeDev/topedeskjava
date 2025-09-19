package com.google.common.collect;

import java.util.Arrays;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;

class CompactLinkedHashMap<K, V> extends CompactHashMap<K, V> {
   private static final int ENDPOINT = -2;
   private final boolean accessOrder;
   private transient int firstEntry;
   private transient int lastEntry;
   @MonotonicNonNullDecl
   transient long[] links;

   CompactLinkedHashMap() {
      this(3);
   }

   CompactLinkedHashMap(int var1) {
      this(var1, false);
   }

   CompactLinkedHashMap(int var1, boolean var2) {
      super(var1);
      this.accessOrder = var2;
   }

   public static <K, V> CompactLinkedHashMap<K, V> create() {
      return new CompactLinkedHashMap();
   }

   public static <K, V> CompactLinkedHashMap<K, V> createWithExpectedSize(int var0) {
      return new CompactLinkedHashMap(var0);
   }

   private int getPredecessor(int var1) {
      return (int)(this.links[var1] >>> 32);
   }

   private void setPredecessor(int var1, int var2) {
      long[] var3 = this.links;
      var3[var1] = var3[var1] & 4294967295L | (long)var2 << 32;
   }

   private void setSucceeds(int var1, int var2) {
      if (var1 == -2) {
         this.firstEntry = var2;
      } else {
         this.setSuccessor(var1, var2);
      }

      if (var2 == -2) {
         this.lastEntry = var1;
      } else {
         this.setPredecessor(var2, var1);
      }

   }

   private void setSuccessor(int var1, int var2) {
      long[] var3 = this.links;
      var3[var1] = var3[var1] & -4294967296L | (long)var2 & 4294967295L;
   }

   void accessEntry(int var1) {
      if (this.accessOrder) {
         this.setSucceeds(this.getPredecessor(var1), this.getSuccessor(var1));
         this.setSucceeds(this.lastEntry, var1);
         this.setSucceeds(var1, -2);
         ++this.modCount;
      }

   }

   int adjustAfterRemove(int var1, int var2) {
      int var3 = var1;
      if (var1 >= this.size()) {
         var3 = var2;
      }

      return var3;
   }

   void allocArrays() {
      super.allocArrays();
      long[] var1 = new long[this.keys.length];
      this.links = var1;
      Arrays.fill(var1, -1L);
   }

   public void clear() {
      if (!this.needsAllocArrays()) {
         this.firstEntry = -2;
         this.lastEntry = -2;
         Arrays.fill(this.links, 0, this.size(), -1L);
         super.clear();
      }
   }

   int firstEntryIndex() {
      return this.firstEntry;
   }

   int getSuccessor(int var1) {
      return (int)this.links[var1];
   }

   void init(int var1) {
      super.init(var1);
      this.firstEntry = -2;
      this.lastEntry = -2;
   }

   void insertEntry(int var1, K var2, V var3, int var4) {
      super.insertEntry(var1, var2, var3, var4);
      this.setSucceeds(this.lastEntry, var1);
      this.setSucceeds(var1, -2);
   }

   void moveLastEntry(int var1) {
      int var2 = this.size() - 1;
      super.moveLastEntry(var1);
      this.setSucceeds(this.getPredecessor(var1), this.getSuccessor(var1));
      if (var1 < var2) {
         this.setSucceeds(this.getPredecessor(var2), var1);
         this.setSucceeds(var1, this.getSuccessor(var2));
      }

      this.links[var2] = -1L;
   }

   void resizeEntries(int var1) {
      super.resizeEntries(var1);
      long[] var3 = this.links;
      int var2 = var3.length;
      var3 = Arrays.copyOf(var3, var1);
      this.links = var3;
      if (var2 < var1) {
         Arrays.fill(var3, var2, var1, -1L);
      }

   }
}
