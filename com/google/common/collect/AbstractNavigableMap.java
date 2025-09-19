package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

abstract class AbstractNavigableMap<K, V> extends Maps.IteratorBasedAbstractMap<K, V> implements NavigableMap<K, V> {
   @NullableDecl
   public Map.Entry<K, V> ceilingEntry(K var1) {
      return this.tailMap(var1, true).firstEntry();
   }

   public K ceilingKey(K var1) {
      return Maps.keyOrNull(this.ceilingEntry(var1));
   }

   abstract Iterator<Map.Entry<K, V>> descendingEntryIterator();

   public NavigableSet<K> descendingKeySet() {
      return this.descendingMap().navigableKeySet();
   }

   public NavigableMap<K, V> descendingMap() {
      return new DescendingMap(this);
   }

   @NullableDecl
   public Map.Entry<K, V> firstEntry() {
      return (Map.Entry)Iterators.getNext(this.entryIterator(), (Object)null);
   }

   public K firstKey() {
      Map.Entry var1 = this.firstEntry();
      if (var1 != null) {
         return var1.getKey();
      } else {
         throw new NoSuchElementException();
      }
   }

   @NullableDecl
   public Map.Entry<K, V> floorEntry(K var1) {
      return this.headMap(var1, true).lastEntry();
   }

   public K floorKey(K var1) {
      return Maps.keyOrNull(this.floorEntry(var1));
   }

   @NullableDecl
   public abstract V get(@NullableDecl Object var1);

   public SortedMap<K, V> headMap(K var1) {
      return this.headMap(var1, false);
   }

   @NullableDecl
   public Map.Entry<K, V> higherEntry(K var1) {
      return this.tailMap(var1, false).firstEntry();
   }

   public K higherKey(K var1) {
      return Maps.keyOrNull(this.higherEntry(var1));
   }

   public Set<K> keySet() {
      return this.navigableKeySet();
   }

   @NullableDecl
   public Map.Entry<K, V> lastEntry() {
      return (Map.Entry)Iterators.getNext(this.descendingEntryIterator(), (Object)null);
   }

   public K lastKey() {
      Map.Entry var1 = this.lastEntry();
      if (var1 != null) {
         return var1.getKey();
      } else {
         throw new NoSuchElementException();
      }
   }

   @NullableDecl
   public Map.Entry<K, V> lowerEntry(K var1) {
      return this.headMap(var1, false).lastEntry();
   }

   public K lowerKey(K var1) {
      return Maps.keyOrNull(this.lowerEntry(var1));
   }

   public NavigableSet<K> navigableKeySet() {
      return new Maps.NavigableKeySet(this);
   }

   @NullableDecl
   public Map.Entry<K, V> pollFirstEntry() {
      return (Map.Entry)Iterators.pollNext(this.entryIterator());
   }

   @NullableDecl
   public Map.Entry<K, V> pollLastEntry() {
      return (Map.Entry)Iterators.pollNext(this.descendingEntryIterator());
   }

   public SortedMap<K, V> subMap(K var1, K var2) {
      return this.subMap(var1, true, var2, false);
   }

   public SortedMap<K, V> tailMap(K var1) {
      return this.tailMap(var1, true);
   }

   private final class DescendingMap extends Maps.DescendingMap<K, V> {
      final AbstractNavigableMap this$0;

      private DescendingMap(AbstractNavigableMap var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      DescendingMap(AbstractNavigableMap var1, Object var2) {
         this(var1);
      }

      Iterator<Map.Entry<K, V>> entryIterator() {
         return this.this$0.descendingEntryIterator();
      }

      NavigableMap<K, V> forward() {
         return this.this$0;
      }
   }
}
