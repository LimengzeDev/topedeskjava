package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

class StandardRowSortedTable<R, C, V> extends StandardTable<R, C, V> implements RowSortedTable<R, C, V> {
   private static final long serialVersionUID = 0L;

   StandardRowSortedTable(SortedMap<R, Map<C, V>> var1, Supplier<? extends Map<C, V>> var2) {
      super(var1, var2);
   }

   private SortedMap<R, Map<C, V>> sortedBackingMap() {
      return (SortedMap)this.backingMap;
   }

   SortedMap<R, Map<C, V>> createRowMap() {
      return new RowSortedMap(this);
   }

   public SortedSet<R> rowKeySet() {
      return (SortedSet)this.rowMap().keySet();
   }

   public SortedMap<R, Map<C, V>> rowMap() {
      return (SortedMap)super.rowMap();
   }

   private class RowSortedMap extends StandardTable<R, C, V>.RowMap implements SortedMap<R, Map<C, V>> {
      final StandardRowSortedTable this$0;

      private RowSortedMap(StandardRowSortedTable var1) {
         super();
         this.this$0 = var1;
      }

      // $FF: synthetic method
      RowSortedMap(StandardRowSortedTable var1, Object var2) {
         this(var1);
      }

      public Comparator<? super R> comparator() {
         return this.this$0.sortedBackingMap().comparator();
      }

      SortedSet<R> createKeySet() {
         return new Maps.SortedKeySet(this);
      }

      public R firstKey() {
         return this.this$0.sortedBackingMap().firstKey();
      }

      public SortedMap<R, Map<C, V>> headMap(R var1) {
         Preconditions.checkNotNull(var1);
         return (new StandardRowSortedTable(this.this$0.sortedBackingMap().headMap(var1), this.this$0.factory)).rowMap();
      }

      public SortedSet<R> keySet() {
         return (SortedSet)super.keySet();
      }

      public R lastKey() {
         return this.this$0.sortedBackingMap().lastKey();
      }

      public SortedMap<R, Map<C, V>> subMap(R var1, R var2) {
         Preconditions.checkNotNull(var1);
         Preconditions.checkNotNull(var2);
         return (new StandardRowSortedTable(this.this$0.sortedBackingMap().subMap(var1, var2), this.this$0.factory)).rowMap();
      }

      public SortedMap<R, Map<C, V>> tailMap(R var1) {
         Preconditions.checkNotNull(var1);
         return (new StandardRowSortedTable(this.this$0.sortedBackingMap().tailMap(var1), this.this$0.factory)).rowMap();
      }
   }
}
