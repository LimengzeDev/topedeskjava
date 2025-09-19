package com.google.common.collect;

import com.google.errorprone.annotations.Immutable;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

@Immutable(
   containerOf = {"R", "C", "V"}
)
final class DenseImmutableTable<R, C, V> extends RegularImmutableTable<R, C, V> {
   private final int[] cellColumnIndices;
   private final int[] cellRowIndices;
   private final int[] columnCounts;
   private final ImmutableMap<C, Integer> columnKeyToIndex;
   private final ImmutableMap<C, ImmutableMap<R, V>> columnMap;
   private final int[] rowCounts;
   private final ImmutableMap<R, Integer> rowKeyToIndex;
   private final ImmutableMap<R, ImmutableMap<C, V>> rowMap;
   private final V[][] values;

   DenseImmutableTable(ImmutableList<Table.Cell<R, C, V>> var1, ImmutableSet<R> var2, ImmutableSet<C> var3) {
      int var5 = var2.size();
      int var6 = var3.size();
      int var4 = 0;
      this.values = new Object[var5][var6];
      ImmutableMap var10 = Maps.indexMap(var2);
      this.rowKeyToIndex = var10;
      ImmutableMap var12 = Maps.indexMap(var3);
      this.columnKeyToIndex = var12;
      this.rowCounts = new int[var10.size()];
      this.columnCounts = new int[var12.size()];
      int[] var11 = new int[var1.size()];

      int[] var13;
      for(var13 = new int[var1.size()]; var4 < var1.size(); ++var4) {
         Table.Cell var7 = (Table.Cell)var1.get(var4);
         Object var8 = var7.getRowKey();
         Object var9 = var7.getColumnKey();
         var6 = (Integer)this.rowKeyToIndex.get(var8);
         var5 = (Integer)this.columnKeyToIndex.get(var9);
         this.checkNoDuplicate(var8, var9, this.values[var6][var5], var7.getValue());
         this.values[var6][var5] = var7.getValue();
         int[] var14 = this.rowCounts;
         int var10002 = var14[var6]++;
         var14 = this.columnCounts;
         var10002 = var14[var5]++;
         var11[var4] = var6;
         var13[var4] = var5;
      }

      this.cellRowIndices = var11;
      this.cellColumnIndices = var13;
      this.rowMap = new RowMap(this);
      this.columnMap = new ColumnMap(this);
   }

   public ImmutableMap<C, Map<R, V>> columnMap() {
      return ImmutableMap.copyOf((Map)this.columnMap);
   }

   ImmutableTable.SerializedForm createSerializedForm() {
      return ImmutableTable.SerializedForm.create(this, this.cellRowIndices, this.cellColumnIndices);
   }

   public V get(@NullableDecl Object var1, @NullableDecl Object var2) {
      Integer var3 = (Integer)this.rowKeyToIndex.get(var1);
      Integer var4 = (Integer)this.columnKeyToIndex.get(var2);
      if (var3 != null && var4 != null) {
         var1 = this.values[var3][var4];
      } else {
         var1 = null;
      }

      return var1;
   }

   Table.Cell<R, C, V> getCell(int var1) {
      int var2 = this.cellRowIndices[var1];
      var1 = this.cellColumnIndices[var1];
      return cellOf(this.rowKeySet().asList().get(var2), this.columnKeySet().asList().get(var1), this.values[var2][var1]);
   }

   V getValue(int var1) {
      return this.values[this.cellRowIndices[var1]][this.cellColumnIndices[var1]];
   }

   public ImmutableMap<R, Map<C, V>> rowMap() {
      return ImmutableMap.copyOf((Map)this.rowMap);
   }

   public int size() {
      return this.cellRowIndices.length;
   }

   private final class Column extends ImmutableArrayMap<R, V> {
      private final int columnIndex;
      final DenseImmutableTable this$0;

      Column(DenseImmutableTable var1, int var2) {
         super(var1.columnCounts[var2]);
         this.this$0 = var1;
         this.columnIndex = var2;
      }

      V getValue(int var1) {
         return this.this$0.values[var1][this.columnIndex];
      }

      boolean isPartialView() {
         return true;
      }

      ImmutableMap<R, Integer> keyToIndex() {
         return this.this$0.rowKeyToIndex;
      }
   }

   private final class ColumnMap extends ImmutableArrayMap<C, ImmutableMap<R, V>> {
      final DenseImmutableTable this$0;

      private ColumnMap(DenseImmutableTable var1) {
         super(var1.columnCounts.length);
         this.this$0 = var1;
      }

      // $FF: synthetic method
      ColumnMap(DenseImmutableTable var1, Object var2) {
         this(var1);
      }

      ImmutableMap<R, V> getValue(int var1) {
         return this.this$0.new Column(this.this$0, var1);
      }

      boolean isPartialView() {
         return false;
      }

      ImmutableMap<C, Integer> keyToIndex() {
         return this.this$0.columnKeyToIndex;
      }
   }

   private abstract static class ImmutableArrayMap<K, V> extends ImmutableMap.IteratorBasedImmutableMap<K, V> {
      private final int size;

      ImmutableArrayMap(int var1) {
         this.size = var1;
      }

      private boolean isFull() {
         boolean var1;
         if (this.size == this.keyToIndex().size()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      ImmutableSet<K> createKeySet() {
         ImmutableSet var1;
         if (this.isFull()) {
            var1 = this.keyToIndex().keySet();
         } else {
            var1 = super.createKeySet();
         }

         return var1;
      }

      UnmodifiableIterator<Map.Entry<K, V>> entryIterator() {
         return new AbstractIterator<Map.Entry<K, V>>(this) {
            private int index;
            private final int maxIndex;
            final ImmutableArrayMap this$0;

            {
               this.this$0 = var1;
               this.index = -1;
               this.maxIndex = var1.keyToIndex().size();
            }

            protected Map.Entry<K, V> computeNext() {
               int var1 = this.index;

               while(true) {
                  this.index = var1 + 1;
                  var1 = this.index;
                  if (var1 >= this.maxIndex) {
                     return (Map.Entry)this.endOfData();
                  }

                  Object var2 = this.this$0.getValue(var1);
                  if (var2 != null) {
                     return Maps.immutableEntry(this.this$0.getKey(this.index), var2);
                  }

                  var1 = this.index;
               }
            }
         };
      }

      public V get(@NullableDecl Object var1) {
         Integer var2 = (Integer)this.keyToIndex().get(var1);
         if (var2 == null) {
            var1 = null;
         } else {
            var1 = this.getValue(var2);
         }

         return var1;
      }

      K getKey(int var1) {
         return this.keyToIndex().keySet().asList().get(var1);
      }

      @NullableDecl
      abstract V getValue(int var1);

      abstract ImmutableMap<K, Integer> keyToIndex();

      public int size() {
         return this.size;
      }
   }

   private final class Row extends ImmutableArrayMap<C, V> {
      private final int rowIndex;
      final DenseImmutableTable this$0;

      Row(DenseImmutableTable var1, int var2) {
         super(var1.rowCounts[var2]);
         this.this$0 = var1;
         this.rowIndex = var2;
      }

      V getValue(int var1) {
         return this.this$0.values[this.rowIndex][var1];
      }

      boolean isPartialView() {
         return true;
      }

      ImmutableMap<C, Integer> keyToIndex() {
         return this.this$0.columnKeyToIndex;
      }
   }

   private final class RowMap extends ImmutableArrayMap<R, ImmutableMap<C, V>> {
      final DenseImmutableTable this$0;

      private RowMap(DenseImmutableTable var1) {
         super(var1.rowCounts.length);
         this.this$0 = var1;
      }

      // $FF: synthetic method
      RowMap(DenseImmutableTable var1, Object var2) {
         this(var1);
      }

      ImmutableMap<C, V> getValue(int var1) {
         return this.this$0.new Row(this.this$0, var1);
      }

      boolean isPartialView() {
         return false;
      }

      ImmutableMap<R, Integer> keyToIndex() {
         return this.this$0.rowKeyToIndex;
      }
   }
}
