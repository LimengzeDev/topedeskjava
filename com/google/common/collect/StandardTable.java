package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.base.Supplier;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

class StandardTable<R, C, V> extends AbstractTable<R, C, V> implements Serializable {
   private static final long serialVersionUID = 0L;
   @GwtTransient
   final Map<R, Map<C, V>> backingMap;
   @MonotonicNonNullDecl
   private transient Set<C> columnKeySet;
   @MonotonicNonNullDecl
   private transient StandardTable<R, C, V>.ColumnMap columnMap;
   @GwtTransient
   final Supplier<? extends Map<C, V>> factory;
   @MonotonicNonNullDecl
   private transient Map<R, Map<C, V>> rowMap;

   StandardTable(Map<R, Map<C, V>> var1, Supplier<? extends Map<C, V>> var2) {
      this.backingMap = var1;
      this.factory = var2;
   }

   private boolean containsMapping(Object var1, Object var2, Object var3) {
      boolean var4;
      if (var3 != null && var3.equals(this.get(var1, var2))) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   private Map<C, V> getOrCreate(R var1) {
      Map var3 = (Map)this.backingMap.get(var1);
      Map var2 = var3;
      if (var3 == null) {
         var2 = (Map)this.factory.get();
         this.backingMap.put(var1, var2);
      }

      return var2;
   }

   private Map<R, V> removeColumn(Object var1) {
      LinkedHashMap var5 = new LinkedHashMap();
      Iterator var4 = this.backingMap.entrySet().iterator();

      while(var4.hasNext()) {
         Map.Entry var3 = (Map.Entry)var4.next();
         Object var2 = ((Map)var3.getValue()).remove(var1);
         if (var2 != null) {
            var5.put(var3.getKey(), var2);
            if (((Map)var3.getValue()).isEmpty()) {
               var4.remove();
            }
         }
      }

      return var5;
   }

   private boolean removeMapping(Object var1, Object var2, Object var3) {
      if (this.containsMapping(var1, var2, var3)) {
         this.remove(var1, var2);
         return true;
      } else {
         return false;
      }
   }

   Iterator<Table.Cell<R, C, V>> cellIterator() {
      return new CellIterator(this);
   }

   public Set<Table.Cell<R, C, V>> cellSet() {
      return super.cellSet();
   }

   public void clear() {
      this.backingMap.clear();
   }

   public Map<R, V> column(C var1) {
      return new Column(this, var1);
   }

   public Set<C> columnKeySet() {
      Set var2 = this.columnKeySet;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new ColumnKeySet(this);
         this.columnKeySet = (Set)var1;
      }

      return (Set)var1;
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
      if (var1 != null && var2 != null && super.contains(var1, var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public boolean containsColumn(@NullableDecl Object var1) {
      if (var1 == null) {
         return false;
      } else {
         Iterator var2 = this.backingMap.values().iterator();

         do {
            if (!var2.hasNext()) {
               return false;
            }
         } while(!Maps.safeContainsKey((Map)var2.next(), var1));

         return true;
      }
   }

   public boolean containsRow(@NullableDecl Object var1) {
      boolean var2;
      if (var1 != null && Maps.safeContainsKey(this.backingMap, var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean containsValue(@NullableDecl Object var1) {
      boolean var2;
      if (var1 != null && super.containsValue(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   Iterator<C> createColumnKeyIterator() {
      return new ColumnKeyIterator(this);
   }

   Map<R, Map<C, V>> createRowMap() {
      return new RowMap(this);
   }

   public V get(@NullableDecl Object var1, @NullableDecl Object var2) {
      if (var1 != null && var2 != null) {
         var1 = super.get(var1, var2);
      } else {
         var1 = null;
      }

      return var1;
   }

   public boolean isEmpty() {
      return this.backingMap.isEmpty();
   }

   public V put(R var1, C var2, V var3) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      Preconditions.checkNotNull(var3);
      return this.getOrCreate(var1).put(var2, var3);
   }

   public V remove(@NullableDecl Object var1, @NullableDecl Object var2) {
      if (var1 != null && var2 != null) {
         Map var3 = (Map)Maps.safeGet(this.backingMap, var1);
         if (var3 == null) {
            return null;
         } else {
            var2 = var3.remove(var2);
            if (var3.isEmpty()) {
               this.backingMap.remove(var1);
            }

            return var2;
         }
      } else {
         return null;
      }
   }

   public Map<C, V> row(R var1) {
      return new Row(this, var1);
   }

   public Set<R> rowKeySet() {
      return this.rowMap().keySet();
   }

   public Map<R, Map<C, V>> rowMap() {
      Map var2 = this.rowMap;
      Map var1 = var2;
      if (var2 == null) {
         var1 = this.createRowMap();
         this.rowMap = var1;
      }

      return var1;
   }

   public int size() {
      Iterator var2 = this.backingMap.values().iterator();

      int var1;
      for(var1 = 0; var2.hasNext(); var1 += ((Map)var2.next()).size()) {
      }

      return var1;
   }

   public Collection<V> values() {
      return super.values();
   }

   private class CellIterator implements Iterator<Table.Cell<R, C, V>> {
      Iterator<Map.Entry<C, V>> columnIterator;
      @NullableDecl
      Map.Entry<R, Map<C, V>> rowEntry;
      final Iterator<Map.Entry<R, Map<C, V>>> rowIterator;
      final StandardTable this$0;

      private CellIterator(StandardTable var1) {
         this.this$0 = var1;
         this.rowIterator = var1.backingMap.entrySet().iterator();
         this.columnIterator = Iterators.emptyModifiableIterator();
      }

      // $FF: synthetic method
      CellIterator(StandardTable var1, Object var2) {
         this(var1);
      }

      public boolean hasNext() {
         boolean var1;
         if (!this.rowIterator.hasNext() && !this.columnIterator.hasNext()) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      public Table.Cell<R, C, V> next() {
         Map.Entry var1;
         if (!this.columnIterator.hasNext()) {
            var1 = (Map.Entry)this.rowIterator.next();
            this.rowEntry = var1;
            this.columnIterator = ((Map)var1.getValue()).entrySet().iterator();
         }

         var1 = (Map.Entry)this.columnIterator.next();
         return Tables.immutableCell(this.rowEntry.getKey(), var1.getKey(), var1.getValue());
      }

      public void remove() {
         this.columnIterator.remove();
         if (((Map)this.rowEntry.getValue()).isEmpty()) {
            this.rowIterator.remove();
            this.rowEntry = null;
         }

      }
   }

   private class Column extends Maps.ViewCachingAbstractMap<R, V> {
      final C columnKey;
      final StandardTable this$0;

      Column(StandardTable var1, Object var2) {
         this.this$0 = var1;
         this.columnKey = Preconditions.checkNotNull(var2);
      }

      public boolean containsKey(Object var1) {
         return this.this$0.contains(var1, this.columnKey);
      }

      Set<Map.Entry<R, V>> createEntrySet() {
         return new EntrySet(this);
      }

      Set<R> createKeySet() {
         return new KeySet(this);
      }

      Collection<V> createValues() {
         return new Values(this);
      }

      public V get(Object var1) {
         return this.this$0.get(var1, this.columnKey);
      }

      public V put(R var1, V var2) {
         return this.this$0.put(var1, this.columnKey, var2);
      }

      public V remove(Object var1) {
         return this.this$0.remove(var1, this.columnKey);
      }

      boolean removeFromColumnIf(Predicate<? super Map.Entry<R, V>> var1) {
         Iterator var5 = this.this$0.backingMap.entrySet().iterator();
         boolean var2 = false;

         while(var5.hasNext()) {
            Map.Entry var6 = (Map.Entry)var5.next();
            Map var7 = (Map)var6.getValue();
            Object var4 = var7.get(this.columnKey);
            if (var4 != null && var1.apply(Maps.immutableEntry(var6.getKey(), var4))) {
               var7.remove(this.columnKey);
               boolean var3 = true;
               var2 = var3;
               if (var7.isEmpty()) {
                  var5.remove();
                  var2 = var3;
               }
            }
         }

         return var2;
      }

      private class EntrySet extends Sets.ImprovedAbstractSet<Map.Entry<R, V>> {
         final Column this$1;

         private EntrySet(Column var1) {
            this.this$1 = var1;
         }

         // $FF: synthetic method
         EntrySet(Column var1, Object var2) {
            this(var1);
         }

         public void clear() {
            this.this$1.removeFromColumnIf(Predicates.alwaysTrue());
         }

         public boolean contains(Object var1) {
            if (var1 instanceof Map.Entry) {
               Map.Entry var2 = (Map.Entry)var1;
               return this.this$1.this$0.containsMapping(var2.getKey(), this.this$1.columnKey, var2.getValue());
            } else {
               return false;
            }
         }

         public boolean isEmpty() {
            return this.this$1.this$0.containsColumn(this.this$1.columnKey) ^ true;
         }

         public Iterator<Map.Entry<R, V>> iterator() {
            return this.this$1.new EntrySetIterator(this.this$1);
         }

         public boolean remove(Object var1) {
            if (var1 instanceof Map.Entry) {
               Map.Entry var2 = (Map.Entry)var1;
               return this.this$1.this$0.removeMapping(var2.getKey(), this.this$1.columnKey, var2.getValue());
            } else {
               return false;
            }
         }

         public boolean retainAll(Collection<?> var1) {
            return this.this$1.removeFromColumnIf(Predicates.not(Predicates.in(var1)));
         }

         public int size() {
            Iterator var2 = this.this$1.this$0.backingMap.values().iterator();
            int var1 = 0;

            while(var2.hasNext()) {
               if (((Map)var2.next()).containsKey(this.this$1.columnKey)) {
                  ++var1;
               }
            }

            return var1;
         }
      }

      private class EntrySetIterator extends AbstractIterator<Map.Entry<R, V>> {
         final Iterator<Map.Entry<R, Map<C, V>>> iterator;
         final Column this$1;

         private EntrySetIterator(Column var1) {
            this.this$1 = var1;
            this.iterator = var1.this$0.backingMap.entrySet().iterator();
         }

         // $FF: synthetic method
         EntrySetIterator(Column var1, Object var2) {
            this(var1);
         }

         protected Map.Entry<R, V> computeNext() {
            while(true) {
               if (this.iterator.hasNext()) {
                  Map.Entry var1 = (Map.Entry)this.iterator.next();
                  if (!((Map)var1.getValue()).containsKey(this.this$1.columnKey)) {
                     continue;
                  }

                  return new StandardTable$Column$EntrySetIterator$1EntryImpl(this, var1);
               }

               return (Map.Entry)this.endOfData();
            }
         }
      }

      private class KeySet extends Maps.KeySet<R, V> {
         final Column this$1;

         KeySet(Column var1) {
            super(var1);
            this.this$1 = var1;
         }

         public boolean contains(Object var1) {
            return this.this$1.this$0.contains(var1, this.this$1.columnKey);
         }

         public boolean remove(Object var1) {
            boolean var2;
            if (this.this$1.this$0.remove(var1, this.this$1.columnKey) != null) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         public boolean retainAll(Collection<?> var1) {
            return this.this$1.removeFromColumnIf(Maps.keyPredicateOnEntries(Predicates.not(Predicates.in(var1))));
         }
      }

      private class Values extends Maps.Values<R, V> {
         final Column this$1;

         Values(Column var1) {
            super(var1);
            this.this$1 = var1;
         }

         public boolean remove(Object var1) {
            boolean var2;
            if (var1 != null && this.this$1.removeFromColumnIf(Maps.valuePredicateOnEntries(Predicates.equalTo(var1)))) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         public boolean removeAll(Collection<?> var1) {
            return this.this$1.removeFromColumnIf(Maps.valuePredicateOnEntries(Predicates.in(var1)));
         }

         public boolean retainAll(Collection<?> var1) {
            return this.this$1.removeFromColumnIf(Maps.valuePredicateOnEntries(Predicates.not(Predicates.in(var1))));
         }
      }
   }

   private class ColumnKeyIterator extends AbstractIterator<C> {
      Iterator<Map.Entry<C, V>> entryIterator;
      final Iterator<Map<C, V>> mapIterator;
      final Map<C, V> seen;
      final StandardTable this$0;

      private ColumnKeyIterator(StandardTable var1) {
         this.this$0 = var1;
         this.seen = (Map)var1.factory.get();
         this.mapIterator = var1.backingMap.values().iterator();
         this.entryIterator = Iterators.emptyIterator();
      }

      // $FF: synthetic method
      ColumnKeyIterator(StandardTable var1, Object var2) {
         this(var1);
      }

      protected C computeNext() {
         while(true) {
            if (this.entryIterator.hasNext()) {
               Map.Entry var1 = (Map.Entry)this.entryIterator.next();
               if (!this.seen.containsKey(var1.getKey())) {
                  this.seen.put(var1.getKey(), var1.getValue());
                  return var1.getKey();
               }
            } else {
               if (!this.mapIterator.hasNext()) {
                  return this.endOfData();
               }

               this.entryIterator = ((Map)this.mapIterator.next()).entrySet().iterator();
            }
         }
      }
   }

   private class ColumnKeySet extends StandardTable<R, C, V>.TableSet<C> {
      final StandardTable this$0;

      private ColumnKeySet(StandardTable var1) {
         super(var1, null);
         this.this$0 = var1;
      }

      // $FF: synthetic method
      ColumnKeySet(StandardTable var1, Object var2) {
         this(var1);
      }

      public boolean contains(Object var1) {
         return this.this$0.containsColumn(var1);
      }

      public Iterator<C> iterator() {
         return this.this$0.createColumnKeyIterator();
      }

      public boolean remove(Object var1) {
         boolean var2 = false;
         if (var1 == null) {
            return false;
         } else {
            Iterator var5 = this.this$0.backingMap.values().iterator();

            while(var5.hasNext()) {
               Map var4 = (Map)var5.next();
               if (var4.keySet().remove(var1)) {
                  boolean var3 = true;
                  var2 = var3;
                  if (var4.isEmpty()) {
                     var5.remove();
                     var2 = var3;
                  }
               }
            }

            return var2;
         }
      }

      public boolean removeAll(Collection<?> var1) {
         Preconditions.checkNotNull(var1);
         Iterator var4 = this.this$0.backingMap.values().iterator();
         boolean var2 = false;

         while(var4.hasNext()) {
            Map var5 = (Map)var4.next();
            if (Iterators.removeAll(var5.keySet().iterator(), var1)) {
               boolean var3 = true;
               var2 = var3;
               if (var5.isEmpty()) {
                  var4.remove();
                  var2 = var3;
               }
            }
         }

         return var2;
      }

      public boolean retainAll(Collection<?> var1) {
         Preconditions.checkNotNull(var1);
         Iterator var4 = this.this$0.backingMap.values().iterator();
         boolean var2 = false;

         while(var4.hasNext()) {
            Map var5 = (Map)var4.next();
            if (var5.keySet().retainAll(var1)) {
               boolean var3 = true;
               var2 = var3;
               if (var5.isEmpty()) {
                  var4.remove();
                  var2 = var3;
               }
            }
         }

         return var2;
      }

      public int size() {
         return Iterators.size(this.iterator());
      }
   }

   private class ColumnMap extends Maps.ViewCachingAbstractMap<C, Map<R, V>> {
      final StandardTable this$0;

      private ColumnMap(StandardTable var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      ColumnMap(StandardTable var1, Object var2) {
         this(var1);
      }

      public boolean containsKey(Object var1) {
         return this.this$0.containsColumn(var1);
      }

      public Set<Map.Entry<C, Map<R, V>>> createEntrySet() {
         return new ColumnMapEntrySet(this);
      }

      Collection<Map<R, V>> createValues() {
         return new ColumnMapValues(this);
      }

      public Map<R, V> get(Object var1) {
         Map var2;
         if (this.this$0.containsColumn(var1)) {
            var2 = this.this$0.column(var1);
         } else {
            var2 = null;
         }

         return var2;
      }

      public Set<C> keySet() {
         return this.this$0.columnKeySet();
      }

      public Map<R, V> remove(Object var1) {
         Map var2;
         if (this.this$0.containsColumn(var1)) {
            var2 = this.this$0.removeColumn(var1);
         } else {
            var2 = null;
         }

         return var2;
      }

      class ColumnMapEntrySet extends StandardTable<R, C, V>.TableSet<Map.Entry<C, Map<R, V>>> {
         final ColumnMap this$1;

         ColumnMapEntrySet(ColumnMap var1) {
            super(var1.this$0, null);
            this.this$1 = var1;
         }

         public boolean contains(Object var1) {
            if (var1 instanceof Map.Entry) {
               Map.Entry var3 = (Map.Entry)var1;
               if (this.this$1.this$0.containsColumn(var3.getKey())) {
                  Object var2 = var3.getKey();
                  return this.this$1.get(var2).equals(var3.getValue());
               }
            }

            return false;
         }

         public Iterator<Map.Entry<C, Map<R, V>>> iterator() {
            return Maps.asMapEntryIterator(this.this$1.this$0.columnKeySet(), new Function<C, Map<R, V>>(this) {
               final ColumnMapEntrySet this$2;

               {
                  this.this$2 = var1;
               }

               public Map<R, V> apply(C var1) {
                  return this.this$2.this$1.this$0.column(var1);
               }
            });
         }

         public boolean remove(Object var1) {
            if (this.contains(var1)) {
               Map.Entry var2 = (Map.Entry)var1;
               this.this$1.this$0.removeColumn(var2.getKey());
               return true;
            } else {
               return false;
            }
         }

         public boolean removeAll(Collection<?> var1) {
            Preconditions.checkNotNull(var1);
            return Sets.removeAllImpl(this, (Iterator)var1.iterator());
         }

         public boolean retainAll(Collection<?> var1) {
            Preconditions.checkNotNull(var1);
            Iterator var4 = Lists.newArrayList(this.this$1.this$0.columnKeySet().iterator()).iterator();
            boolean var2 = false;

            while(var4.hasNext()) {
               Object var3 = var4.next();
               if (!var1.contains(Maps.immutableEntry(var3, this.this$1.this$0.column(var3)))) {
                  this.this$1.this$0.removeColumn(var3);
                  var2 = true;
               }
            }

            return var2;
         }

         public int size() {
            return this.this$1.this$0.columnKeySet().size();
         }
      }

      private class ColumnMapValues extends Maps.Values<C, Map<R, V>> {
         final ColumnMap this$1;

         ColumnMapValues(ColumnMap var1) {
            super(var1);
            this.this$1 = var1;
         }

         public boolean remove(Object var1) {
            Iterator var3 = this.this$1.entrySet().iterator();

            Map.Entry var2;
            do {
               if (!var3.hasNext()) {
                  return false;
               }

               var2 = (Map.Entry)var3.next();
            } while(!((Map)var2.getValue()).equals(var1));

            this.this$1.this$0.removeColumn(var2.getKey());
            return true;
         }

         public boolean removeAll(Collection<?> var1) {
            Preconditions.checkNotNull(var1);
            Iterator var3 = Lists.newArrayList(this.this$1.this$0.columnKeySet().iterator()).iterator();
            boolean var2 = false;

            while(var3.hasNext()) {
               Object var4 = var3.next();
               if (var1.contains(this.this$1.this$0.column(var4))) {
                  this.this$1.this$0.removeColumn(var4);
                  var2 = true;
               }
            }

            return var2;
         }

         public boolean retainAll(Collection<?> var1) {
            Preconditions.checkNotNull(var1);
            Iterator var4 = Lists.newArrayList(this.this$1.this$0.columnKeySet().iterator()).iterator();
            boolean var2 = false;

            while(var4.hasNext()) {
               Object var3 = var4.next();
               if (!var1.contains(this.this$1.this$0.column(var3))) {
                  this.this$1.this$0.removeColumn(var3);
                  var2 = true;
               }
            }

            return var2;
         }
      }
   }

   class Row extends Maps.IteratorBasedAbstractMap<C, V> {
      @NullableDecl
      Map<C, V> backingRowMap;
      final R rowKey;
      final StandardTable this$0;

      Row(StandardTable var1, Object var2) {
         this.this$0 = var1;
         this.rowKey = Preconditions.checkNotNull(var2);
      }

      Map<C, V> backingRowMap() {
         Map var1 = this.backingRowMap;
         if (var1 == null || var1.isEmpty() && this.this$0.backingMap.containsKey(this.rowKey)) {
            var1 = this.computeBackingRowMap();
            this.backingRowMap = var1;
         } else {
            var1 = this.backingRowMap;
         }

         return var1;
      }

      public void clear() {
         Map var1 = this.backingRowMap();
         if (var1 != null) {
            var1.clear();
         }

         this.maintainEmptyInvariant();
      }

      Map<C, V> computeBackingRowMap() {
         return (Map)this.this$0.backingMap.get(this.rowKey);
      }

      public boolean containsKey(Object var1) {
         Map var3 = this.backingRowMap();
         boolean var2;
         if (var1 != null && var3 != null && Maps.safeContainsKey(var3, var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      Iterator<Map.Entry<C, V>> entryIterator() {
         Map var1 = this.backingRowMap();
         return var1 == null ? Iterators.emptyModifiableIterator() : new Iterator<Map.Entry<C, V>>(this, var1.entrySet().iterator()) {
            final Row this$1;
            final Iterator val$iterator;

            {
               this.this$1 = var1;
               this.val$iterator = var2;
            }

            public boolean hasNext() {
               return this.val$iterator.hasNext();
            }

            public Map.Entry<C, V> next() {
               return this.this$1.wrapEntry((Map.Entry)this.val$iterator.next());
            }

            public void remove() {
               this.val$iterator.remove();
               this.this$1.maintainEmptyInvariant();
            }
         };
      }

      public V get(Object var1) {
         Map var2 = this.backingRowMap();
         if (var1 != null && var2 != null) {
            var1 = Maps.safeGet(var2, var1);
         } else {
            var1 = null;
         }

         return var1;
      }

      void maintainEmptyInvariant() {
         if (this.backingRowMap() != null && this.backingRowMap.isEmpty()) {
            this.this$0.backingMap.remove(this.rowKey);
            this.backingRowMap = null;
         }

      }

      public V put(C var1, V var2) {
         Preconditions.checkNotNull(var1);
         Preconditions.checkNotNull(var2);
         Map var3 = this.backingRowMap;
         return var3 != null && !var3.isEmpty() ? this.backingRowMap.put(var1, var2) : this.this$0.put(this.rowKey, var1, var2);
      }

      public V remove(Object var1) {
         Map var2 = this.backingRowMap();
         if (var2 == null) {
            return null;
         } else {
            var1 = Maps.safeRemove(var2, var1);
            this.maintainEmptyInvariant();
            return var1;
         }
      }

      public int size() {
         Map var2 = this.backingRowMap();
         int var1;
         if (var2 == null) {
            var1 = 0;
         } else {
            var1 = var2.size();
         }

         return var1;
      }

      Map.Entry<C, V> wrapEntry(Map.Entry<C, V> var1) {
         return new ForwardingMapEntry<C, V>(this, var1) {
            final Row this$1;
            final Map.Entry val$entry;

            {
               this.this$1 = var1;
               this.val$entry = var2;
            }

            protected Map.Entry<C, V> delegate() {
               return this.val$entry;
            }

            public boolean equals(Object var1) {
               return this.standardEquals(var1);
            }

            public V setValue(V var1) {
               return super.setValue(Preconditions.checkNotNull(var1));
            }
         };
      }
   }

   class RowMap extends Maps.ViewCachingAbstractMap<R, Map<C, V>> {
      final StandardTable this$0;

      RowMap(StandardTable var1) {
         this.this$0 = var1;
      }

      public boolean containsKey(Object var1) {
         return this.this$0.containsRow(var1);
      }

      protected Set<Map.Entry<R, Map<C, V>>> createEntrySet() {
         return new EntrySet(this);
      }

      public Map<C, V> get(Object var1) {
         Map var2;
         if (this.this$0.containsRow(var1)) {
            var2 = this.this$0.row(var1);
         } else {
            var2 = null;
         }

         return var2;
      }

      public Map<C, V> remove(Object var1) {
         Map var2;
         if (var1 == null) {
            var2 = null;
         } else {
            var2 = (Map)this.this$0.backingMap.remove(var1);
         }

         return var2;
      }

      class EntrySet extends StandardTable<R, C, V>.TableSet<Map.Entry<R, Map<C, V>>> {
         final RowMap this$1;

         EntrySet(RowMap var1) {
            super(var1.this$0, null);
            this.this$1 = var1;
         }

         public boolean contains(Object var1) {
            boolean var4 = var1 instanceof Map.Entry;
            boolean var3 = false;
            boolean var2 = var3;
            if (var4) {
               Map.Entry var5 = (Map.Entry)var1;
               var2 = var3;
               if (var5.getKey() != null) {
                  var2 = var3;
                  if (var5.getValue() instanceof Map) {
                     var2 = var3;
                     if (Collections2.safeContains(this.this$1.this$0.backingMap.entrySet(), var5)) {
                        var2 = true;
                     }
                  }
               }
            }

            return var2;
         }

         public Iterator<Map.Entry<R, Map<C, V>>> iterator() {
            return Maps.asMapEntryIterator(this.this$1.this$0.backingMap.keySet(), new Function<R, Map<C, V>>(this) {
               final EntrySet this$2;

               {
                  this.this$2 = var1;
               }

               public Map<C, V> apply(R var1) {
                  return this.this$2.this$1.this$0.row(var1);
               }
            });
         }

         public boolean remove(Object var1) {
            boolean var4 = var1 instanceof Map.Entry;
            boolean var3 = false;
            boolean var2 = var3;
            if (var4) {
               Map.Entry var5 = (Map.Entry)var1;
               var2 = var3;
               if (var5.getKey() != null) {
                  var2 = var3;
                  if (var5.getValue() instanceof Map) {
                     var2 = var3;
                     if (this.this$1.this$0.backingMap.entrySet().remove(var5)) {
                        var2 = true;
                     }
                  }
               }
            }

            return var2;
         }

         public int size() {
            return this.this$1.this$0.backingMap.size();
         }
      }
   }

   private abstract class TableSet<T> extends Sets.ImprovedAbstractSet<T> {
      final StandardTable this$0;

      private TableSet(StandardTable var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      TableSet(StandardTable var1, Object var2) {
         this(var1);
      }

      public void clear() {
         this.this$0.backingMap.clear();
      }

      public boolean isEmpty() {
         return this.this$0.backingMap.isEmpty();
      }
   }
}
