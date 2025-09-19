package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class ArrayTable<R, C, V> extends AbstractTable<R, C, V> implements Serializable {
   private static final long serialVersionUID = 0L;
   private final V[][] array;
   private final ImmutableMap<C, Integer> columnKeyToIndex;
   private final ImmutableList<C> columnList;
   @MonotonicNonNullDecl
   private transient ArrayTable<R, C, V>.ColumnMap columnMap;
   private final ImmutableMap<R, Integer> rowKeyToIndex;
   private final ImmutableList<R> rowList;
   @MonotonicNonNullDecl
   private transient ArrayTable<R, C, V>.RowMap rowMap;

   private ArrayTable(ArrayTable<R, C, V> var1) {
      ImmutableList var4 = var1.rowList;
      this.rowList = var4;
      ImmutableList var3 = var1.columnList;
      this.columnList = var3;
      this.rowKeyToIndex = var1.rowKeyToIndex;
      this.columnKeyToIndex = var1.columnKeyToIndex;
      Object[][] var5 = new Object[var4.size()][var3.size()];
      this.array = var5;

      for(int var2 = 0; var2 < this.rowList.size(); ++var2) {
         Object[][] var6 = var1.array;
         System.arraycopy(var6[var2], 0, var5[var2], 0, var6[var2].length);
      }

   }

   private ArrayTable(Table<R, C, V> var1) {
      this(var1.rowKeySet(), var1.columnKeySet());
      this.putAll(var1);
   }

   private ArrayTable(Iterable<? extends R> var1, Iterable<? extends C> var2) {
      ImmutableList var4 = ImmutableList.copyOf(var1);
      this.rowList = var4;
      ImmutableList var5 = ImmutableList.copyOf(var2);
      this.columnList = var5;
      boolean var3;
      if (var4.isEmpty() == var5.isEmpty()) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3);
      this.rowKeyToIndex = Maps.indexMap(var4);
      this.columnKeyToIndex = Maps.indexMap(var5);
      this.array = new Object[var4.size()][var5.size()];
      this.eraseAll();
   }

   public static <R, C, V> ArrayTable<R, C, V> create(Table<R, C, V> var0) {
      ArrayTable var1;
      if (var0 instanceof ArrayTable) {
         var1 = new ArrayTable((ArrayTable)var0);
      } else {
         var1 = new ArrayTable(var0);
      }

      return var1;
   }

   public static <R, C, V> ArrayTable<R, C, V> create(Iterable<? extends R> var0, Iterable<? extends C> var1) {
      return new ArrayTable(var0, var1);
   }

   private Table.Cell<R, C, V> getCell(int var1) {
      return new Tables.AbstractCell<R, C, V>(this, var1) {
         final int columnIndex;
         final int rowIndex;
         final ArrayTable this$0;
         final int val$index;

         {
            this.this$0 = var1;
            this.val$index = var2;
            this.rowIndex = var2 / var1.columnList.size();
            this.columnIndex = var2 % var1.columnList.size();
         }

         public C getColumnKey() {
            return this.this$0.columnList.get(this.columnIndex);
         }

         public R getRowKey() {
            return this.this$0.rowList.get(this.rowIndex);
         }

         public V getValue() {
            return this.this$0.at(this.rowIndex, this.columnIndex);
         }
      };
   }

   private V getValue(int var1) {
      return this.at(var1 / this.columnList.size(), var1 % this.columnList.size());
   }

   public V at(int var1, int var2) {
      Preconditions.checkElementIndex(var1, this.rowList.size());
      Preconditions.checkElementIndex(var2, this.columnList.size());
      return this.array[var1][var2];
   }

   Iterator<Table.Cell<R, C, V>> cellIterator() {
      return new AbstractIndexedListIterator<Table.Cell<R, C, V>>(this, this.size()) {
         final ArrayTable this$0;

         {
            this.this$0 = var1;
         }

         protected Table.Cell<R, C, V> get(int var1) {
            return this.this$0.getCell(var1);
         }
      };
   }

   public Set<Table.Cell<R, C, V>> cellSet() {
      return super.cellSet();
   }

   @Deprecated
   public void clear() {
      throw new UnsupportedOperationException();
   }

   public Map<R, V> column(C var1) {
      Preconditions.checkNotNull(var1);
      Integer var2 = (Integer)this.columnKeyToIndex.get(var1);
      if (var2 == null) {
         var1 = ImmutableMap.of();
      } else {
         var1 = new Column(this, var2);
      }

      return (Map)var1;
   }

   public ImmutableList<C> columnKeyList() {
      return this.columnList;
   }

   public ImmutableSet<C> columnKeySet() {
      return this.columnKeyToIndex.keySet();
   }

   public Map<C, Map<R, V>> columnMap() {
      ColumnMap var2 = this.columnMap;
      ColumnMap var1 = var2;
      if (var2 == null) {
         var1 = new ColumnMap(this);
         this.columnMap = var1;
      }

      return var1;
   }

   public boolean contains(@NullableDecl Object var1, @NullableDecl Object var2) {
      boolean var3;
      if (this.containsRow(var1) && this.containsColumn(var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public boolean containsColumn(@NullableDecl Object var1) {
      return this.columnKeyToIndex.containsKey(var1);
   }

   public boolean containsRow(@NullableDecl Object var1) {
      return this.rowKeyToIndex.containsKey(var1);
   }

   public boolean containsValue(@NullableDecl Object var1) {
      Object[][] var7 = this.array;
      int var4 = var7.length;

      for(int var2 = 0; var2 < var4; ++var2) {
         Object[] var6 = var7[var2];
         int var5 = var6.length;

         for(int var3 = 0; var3 < var5; ++var3) {
            if (Objects.equal(var1, var6[var3])) {
               return true;
            }
         }
      }

      return false;
   }

   public V erase(@NullableDecl Object var1, @NullableDecl Object var2) {
      Integer var3 = (Integer)this.rowKeyToIndex.get(var1);
      Integer var4 = (Integer)this.columnKeyToIndex.get(var2);
      return var3 != null && var4 != null ? this.set(var3, var4, (Object)null) : null;
   }

   public void eraseAll() {
      Object[][] var3 = this.array;
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         Arrays.fill(var3[var1], (Object)null);
      }

   }

   public V get(@NullableDecl Object var1, @NullableDecl Object var2) {
      Integer var3 = (Integer)this.rowKeyToIndex.get(var1);
      Integer var4 = (Integer)this.columnKeyToIndex.get(var2);
      if (var3 != null && var4 != null) {
         var1 = this.at(var3, var4);
      } else {
         var1 = null;
      }

      return var1;
   }

   public boolean isEmpty() {
      boolean var1;
      if (!this.rowList.isEmpty() && !this.columnList.isEmpty()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public V put(R var1, C var2, @NullableDecl V var3) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      Integer var6 = (Integer)this.rowKeyToIndex.get(var1);
      boolean var5 = true;
      boolean var4;
      if (var6 != null) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4, "Row %s not in %s", var1, this.rowList);
      Integer var7 = (Integer)this.columnKeyToIndex.get(var2);
      if (var7 != null) {
         var4 = var5;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4, "Column %s not in %s", var2, this.columnList);
      return this.set(var6, var7, var3);
   }

   public void putAll(Table<? extends R, ? extends C, ? extends V> var1) {
      super.putAll(var1);
   }

   @Deprecated
   public V remove(Object var1, Object var2) {
      throw new UnsupportedOperationException();
   }

   public Map<C, V> row(R var1) {
      Preconditions.checkNotNull(var1);
      Integer var2 = (Integer)this.rowKeyToIndex.get(var1);
      if (var2 == null) {
         var1 = ImmutableMap.of();
      } else {
         var1 = new Row(this, var2);
      }

      return (Map)var1;
   }

   public ImmutableList<R> rowKeyList() {
      return this.rowList;
   }

   public ImmutableSet<R> rowKeySet() {
      return this.rowKeyToIndex.keySet();
   }

   public Map<R, Map<C, V>> rowMap() {
      RowMap var2 = this.rowMap;
      RowMap var1 = var2;
      if (var2 == null) {
         var1 = new RowMap(this);
         this.rowMap = var1;
      }

      return var1;
   }

   public V set(int var1, int var2, @NullableDecl V var3) {
      Preconditions.checkElementIndex(var1, this.rowList.size());
      Preconditions.checkElementIndex(var2, this.columnList.size());
      Object[][] var4 = this.array;
      Object var5 = var4[var1][var2];
      var4[var1][var2] = var3;
      return var5;
   }

   public int size() {
      return this.rowList.size() * this.columnList.size();
   }

   public V[][] toArray(Class<V> var1) {
      Object[][] var4 = (Object[][])Array.newInstance(var1, new int[]{this.rowList.size(), this.columnList.size()});

      for(int var2 = 0; var2 < this.rowList.size(); ++var2) {
         Object[][] var3 = this.array;
         System.arraycopy(var3[var2], 0, var4[var2], 0, var3[var2].length);
      }

      return var4;
   }

   public Collection<V> values() {
      return super.values();
   }

   Iterator<V> valuesIterator() {
      return new AbstractIndexedListIterator<V>(this, this.size()) {
         final ArrayTable this$0;

         {
            this.this$0 = var1;
         }

         protected V get(int var1) {
            return this.this$0.getValue(var1);
         }
      };
   }

   private abstract static class ArrayMap<K, V> extends Maps.IteratorBasedAbstractMap<K, V> {
      private final ImmutableMap<K, Integer> keyIndex;

      private ArrayMap(ImmutableMap<K, Integer> var1) {
         this.keyIndex = var1;
      }

      // $FF: synthetic method
      ArrayMap(ImmutableMap var1, Object var2) {
         this(var1);
      }

      public void clear() {
         throw new UnsupportedOperationException();
      }

      public boolean containsKey(@NullableDecl Object var1) {
         return this.keyIndex.containsKey(var1);
      }

      Iterator<Map.Entry<K, V>> entryIterator() {
         return new AbstractIndexedListIterator<Map.Entry<K, V>>(this, this.size()) {
            final ArrayMap this$0;

            {
               this.this$0 = var1;
            }

            protected Map.Entry<K, V> get(int var1) {
               return this.this$0.getEntry(var1);
            }
         };
      }

      public V get(@NullableDecl Object var1) {
         Integer var2 = (Integer)this.keyIndex.get(var1);
         return var2 == null ? null : this.getValue(var2);
      }

      Map.Entry<K, V> getEntry(int var1) {
         Preconditions.checkElementIndex(var1, this.size());
         return new AbstractMapEntry<K, V>(this, var1) {
            final ArrayMap this$0;
            final int val$index;

            {
               this.this$0 = var1;
               this.val$index = var2;
            }

            public K getKey() {
               return this.this$0.getKey(this.val$index);
            }

            public V getValue() {
               return this.this$0.getValue(this.val$index);
            }

            public V setValue(V var1) {
               return this.this$0.setValue(this.val$index, var1);
            }
         };
      }

      K getKey(int var1) {
         return this.keyIndex.keySet().asList().get(var1);
      }

      abstract String getKeyRole();

      @NullableDecl
      abstract V getValue(int var1);

      public boolean isEmpty() {
         return this.keyIndex.isEmpty();
      }

      public Set<K> keySet() {
         return this.keyIndex.keySet();
      }

      public V put(K var1, V var2) {
         Integer var3 = (Integer)this.keyIndex.get(var1);
         if (var3 != null) {
            return this.setValue(var3, var2);
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append(this.getKeyRole());
            var4.append(" ");
            var4.append(var1);
            var4.append(" not in ");
            var4.append(this.keyIndex.keySet());
            throw new IllegalArgumentException(var4.toString());
         }
      }

      public V remove(Object var1) {
         throw new UnsupportedOperationException();
      }

      @NullableDecl
      abstract V setValue(int var1, V var2);

      public int size() {
         return this.keyIndex.size();
      }
   }

   private class Column extends ArrayMap<R, V> {
      final int columnIndex;
      final ArrayTable this$0;

      Column(ArrayTable var1, int var2) {
         super(var1.rowKeyToIndex, null);
         this.this$0 = var1;
         this.columnIndex = var2;
      }

      String getKeyRole() {
         return "Row";
      }

      V getValue(int var1) {
         return this.this$0.at(var1, this.columnIndex);
      }

      V setValue(int var1, V var2) {
         return this.this$0.set(var1, this.columnIndex, var2);
      }
   }

   private class ColumnMap extends ArrayMap<C, Map<R, V>> {
      final ArrayTable this$0;

      private ColumnMap(ArrayTable var1) {
         super(var1.columnKeyToIndex, null);
         this.this$0 = var1;
      }

      // $FF: synthetic method
      ColumnMap(ArrayTable var1, Object var2) {
         this(var1);
      }

      String getKeyRole() {
         return "Column";
      }

      Map<R, V> getValue(int var1) {
         return this.this$0.new Column(this.this$0, var1);
      }

      public Map<R, V> put(C var1, Map<R, V> var2) {
         throw new UnsupportedOperationException();
      }

      Map<R, V> setValue(int var1, Map<R, V> var2) {
         throw new UnsupportedOperationException();
      }
   }

   private class Row extends ArrayMap<C, V> {
      final int rowIndex;
      final ArrayTable this$0;

      Row(ArrayTable var1, int var2) {
         super(var1.columnKeyToIndex, null);
         this.this$0 = var1;
         this.rowIndex = var2;
      }

      String getKeyRole() {
         return "Column";
      }

      V getValue(int var1) {
         return this.this$0.at(this.rowIndex, var1);
      }

      V setValue(int var1, V var2) {
         return this.this$0.set(this.rowIndex, var1, var2);
      }
   }

   private class RowMap extends ArrayMap<R, Map<C, V>> {
      final ArrayTable this$0;

      private RowMap(ArrayTable var1) {
         super(var1.rowKeyToIndex, null);
         this.this$0 = var1;
      }

      // $FF: synthetic method
      RowMap(ArrayTable var1, Object var2) {
         this(var1);
      }

      String getKeyRole() {
         return "Row";
      }

      Map<C, V> getValue(int var1) {
         return this.this$0.new Row(this.this$0, var1);
      }

      public Map<C, V> put(R var1, Map<C, V> var2) {
         throw new UnsupportedOperationException();
      }

      Map<C, V> setValue(int var1, Map<C, V> var2) {
         throw new UnsupportedOperationException();
      }
   }
}
