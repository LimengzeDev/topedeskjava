package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NoSuchElementException;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class TreeRangeMap<K extends Comparable, V> implements RangeMap<K, V> {
   private static final RangeMap EMPTY_SUB_RANGE_MAP = new RangeMap() {
      public Map<Range, Object> asDescendingMapOfRanges() {
         return Collections.emptyMap();
      }

      public Map<Range, Object> asMapOfRanges() {
         return Collections.emptyMap();
      }

      public void clear() {
      }

      @NullableDecl
      public Object get(Comparable var1) {
         return null;
      }

      @NullableDecl
      public Map.Entry<Range, Object> getEntry(Comparable var1) {
         return null;
      }

      public void put(Range var1, Object var2) {
         Preconditions.checkNotNull(var1);
         StringBuilder var3 = new StringBuilder();
         var3.append("Cannot insert range ");
         var3.append(var1);
         var3.append(" into an empty subRangeMap");
         throw new IllegalArgumentException(var3.toString());
      }

      public void putAll(RangeMap var1) {
         if (!var1.asMapOfRanges().isEmpty()) {
            throw new IllegalArgumentException("Cannot putAll(nonEmptyRangeMap) into an empty subRangeMap");
         }
      }

      public void putCoalescing(Range var1, Object var2) {
         Preconditions.checkNotNull(var1);
         StringBuilder var3 = new StringBuilder();
         var3.append("Cannot insert range ");
         var3.append(var1);
         var3.append(" into an empty subRangeMap");
         throw new IllegalArgumentException(var3.toString());
      }

      public void remove(Range var1) {
         Preconditions.checkNotNull(var1);
      }

      public Range span() {
         throw new NoSuchElementException();
      }

      public RangeMap subRangeMap(Range var1) {
         Preconditions.checkNotNull(var1);
         return this;
      }
   };
   private final NavigableMap<Cut<K>, RangeMapEntry<K, V>> entriesByLowerBound = Maps.newTreeMap();

   private TreeRangeMap() {
   }

   private static <K extends Comparable, V> Range<K> coalesce(Range<K> var0, V var1, @NullableDecl Map.Entry<Cut<K>, RangeMapEntry<K, V>> var2) {
      Range var3 = var0;
      if (var2 != null) {
         var3 = var0;
         if (((RangeMapEntry)var2.getValue()).getKey().isConnected(var0)) {
            var3 = var0;
            if (((RangeMapEntry)var2.getValue()).getValue().equals(var1)) {
               var3 = var0.span(((RangeMapEntry)var2.getValue()).getKey());
            }
         }
      }

      return var3;
   }

   private Range<K> coalescedRange(Range<K> var1, V var2) {
      return coalesce(coalesce(var1, var2, this.entriesByLowerBound.lowerEntry(var1.lowerBound)), var2, this.entriesByLowerBound.floorEntry(var1.upperBound));
   }

   public static <K extends Comparable, V> TreeRangeMap<K, V> create() {
      return new TreeRangeMap();
   }

   private RangeMap<K, V> emptySubRangeMap() {
      return EMPTY_SUB_RANGE_MAP;
   }

   private void putRangeMapEntry(Cut<K> var1, Cut<K> var2, V var3) {
      this.entriesByLowerBound.put(var1, new RangeMapEntry(var1, var2, var3));
   }

   public Map<Range<K>, V> asDescendingMapOfRanges() {
      return new AsMapOfRanges(this, this.entriesByLowerBound.descendingMap().values());
   }

   public Map<Range<K>, V> asMapOfRanges() {
      return new AsMapOfRanges(this, this.entriesByLowerBound.values());
   }

   public void clear() {
      this.entriesByLowerBound.clear();
   }

   public boolean equals(@NullableDecl Object var1) {
      if (var1 instanceof RangeMap) {
         RangeMap var2 = (RangeMap)var1;
         return this.asMapOfRanges().equals(var2.asMapOfRanges());
      } else {
         return false;
      }
   }

   @NullableDecl
   public V get(K var1) {
      Map.Entry var2 = this.getEntry(var1);
      Object var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = var2.getValue();
      }

      return var3;
   }

   @NullableDecl
   public Map.Entry<Range<K>, V> getEntry(K var1) {
      Map.Entry var2 = this.entriesByLowerBound.floorEntry(Cut.belowValue(var1));
      return var2 != null && ((RangeMapEntry)var2.getValue()).contains(var1) ? (Map.Entry)var2.getValue() : null;
   }

   public int hashCode() {
      return this.asMapOfRanges().hashCode();
   }

   public void put(Range<K> var1, V var2) {
      if (!var1.isEmpty()) {
         Preconditions.checkNotNull(var2);
         this.remove(var1);
         this.entriesByLowerBound.put(var1.lowerBound, new RangeMapEntry(var1, var2));
      }

   }

   public void putAll(RangeMap<K, V> var1) {
      Iterator var2 = var1.asMapOfRanges().entrySet().iterator();

      while(var2.hasNext()) {
         Map.Entry var3 = (Map.Entry)var2.next();
         this.put((Range)var3.getKey(), var3.getValue());
      }

   }

   public void putCoalescing(Range<K> var1, V var2) {
      if (this.entriesByLowerBound.isEmpty()) {
         this.put(var1, var2);
      } else {
         this.put(this.coalescedRange(var1, Preconditions.checkNotNull(var2)), var2);
      }
   }

   public void remove(Range<K> var1) {
      if (!var1.isEmpty()) {
         Map.Entry var3 = this.entriesByLowerBound.lowerEntry(var1.lowerBound);
         if (var3 != null) {
            RangeMapEntry var2 = (RangeMapEntry)var3.getValue();
            if (var2.getUpperBound().compareTo(var1.lowerBound) > 0) {
               if (var2.getUpperBound().compareTo(var1.upperBound) > 0) {
                  this.putRangeMapEntry(var1.upperBound, var2.getUpperBound(), ((RangeMapEntry)var3.getValue()).getValue());
               }

               this.putRangeMapEntry(var2.getLowerBound(), var1.lowerBound, ((RangeMapEntry)var3.getValue()).getValue());
            }
         }

         Map.Entry var4 = this.entriesByLowerBound.lowerEntry(var1.upperBound);
         if (var4 != null) {
            RangeMapEntry var5 = (RangeMapEntry)var4.getValue();
            if (var5.getUpperBound().compareTo(var1.upperBound) > 0) {
               this.putRangeMapEntry(var1.upperBound, var5.getUpperBound(), ((RangeMapEntry)var4.getValue()).getValue());
            }
         }

         this.entriesByLowerBound.subMap(var1.lowerBound, var1.upperBound).clear();
      }
   }

   public Range<K> span() {
      Map.Entry var1 = this.entriesByLowerBound.firstEntry();
      Map.Entry var2 = this.entriesByLowerBound.lastEntry();
      if (var1 != null) {
         return Range.create(((RangeMapEntry)var1.getValue()).getKey().lowerBound, ((RangeMapEntry)var2.getValue()).getKey().upperBound);
      } else {
         throw new NoSuchElementException();
      }
   }

   public RangeMap<K, V> subRangeMap(Range<K> var1) {
      return (RangeMap)(var1.equals(Range.all()) ? this : new SubRangeMap(this, var1));
   }

   public String toString() {
      return this.entriesByLowerBound.values().toString();
   }

   private final class AsMapOfRanges extends Maps.IteratorBasedAbstractMap<Range<K>, V> {
      final Iterable<Map.Entry<Range<K>, V>> entryIterable;
      final TreeRangeMap this$0;

      AsMapOfRanges(TreeRangeMap var1, Iterable var2) {
         this.this$0 = var1;
         this.entryIterable = var2;
      }

      public boolean containsKey(@NullableDecl Object var1) {
         boolean var2;
         if (this.get(var1) != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      Iterator<Map.Entry<Range<K>, V>> entryIterator() {
         return this.entryIterable.iterator();
      }

      public V get(@NullableDecl Object var1) {
         if (var1 instanceof Range) {
            Range var2 = (Range)var1;
            RangeMapEntry var3 = (RangeMapEntry)this.this$0.entriesByLowerBound.get(var2.lowerBound);
            if (var3 != null && var3.getKey().equals(var2)) {
               return var3.getValue();
            }
         }

         return null;
      }

      public int size() {
         return this.this$0.entriesByLowerBound.size();
      }
   }

   private static final class RangeMapEntry<K extends Comparable, V> extends AbstractMapEntry<Range<K>, V> {
      private final Range<K> range;
      private final V value;

      RangeMapEntry(Cut<K> var1, Cut<K> var2, V var3) {
         this(Range.create(var1, var2), var3);
      }

      RangeMapEntry(Range<K> var1, V var2) {
         this.range = var1;
         this.value = var2;
      }

      public boolean contains(K var1) {
         return this.range.contains(var1);
      }

      public Range<K> getKey() {
         return this.range;
      }

      Cut<K> getLowerBound() {
         return this.range.lowerBound;
      }

      Cut<K> getUpperBound() {
         return this.range.upperBound;
      }

      public V getValue() {
         return this.value;
      }
   }

   private class SubRangeMap implements RangeMap<K, V> {
      private final Range<K> subRange;
      final TreeRangeMap this$0;

      SubRangeMap(TreeRangeMap var1, Range var2) {
         this.this$0 = var1;
         this.subRange = var2;
      }

      public Map<Range<K>, V> asDescendingMapOfRanges() {
         return new TreeRangeMap<K, V>..SubRangeMap.SubRangeMapAsMap(this) {
            final SubRangeMap this$1;

            {
               this.this$1 = var1;
            }

            Iterator<Map.Entry<Range<K>, V>> entryIterator() {
               return (Iterator)(this.this$1.subRange.isEmpty() ? Iterators.emptyIterator() : new AbstractIterator<Map.Entry<Range<K>, V>>(this, this.this$1.this$0.entriesByLowerBound.headMap(this.this$1.subRange.upperBound, false).descendingMap().values().iterator()) {
                  final <undefinedtype> this$2;
                  final Iterator val$backingItr;

                  {
                     this.this$2 = var1;
                     this.val$backingItr = var2;
                  }

                  protected Map.Entry<Range<K>, V> computeNext() {
                     if (this.val$backingItr.hasNext()) {
                        RangeMapEntry var1 = (RangeMapEntry)this.val$backingItr.next();
                        return var1.getUpperBound().compareTo(this.this$2.this$1.subRange.lowerBound) <= 0 ? (Map.Entry)this.endOfData() : Maps.immutableEntry(var1.getKey().intersection(this.this$2.this$1.subRange), var1.getValue());
                     } else {
                        return (Map.Entry)this.endOfData();
                     }
                  }
               });
            }
         };
      }

      public Map<Range<K>, V> asMapOfRanges() {
         return new SubRangeMapAsMap(this);
      }

      public void clear() {
         this.this$0.remove(this.subRange);
      }

      public boolean equals(@NullableDecl Object var1) {
         if (var1 instanceof RangeMap) {
            RangeMap var2 = (RangeMap)var1;
            return this.asMapOfRanges().equals(var2.asMapOfRanges());
         } else {
            return false;
         }
      }

      @NullableDecl
      public V get(K var1) {
         Object var2;
         if (this.subRange.contains(var1)) {
            var2 = this.this$0.get(var1);
         } else {
            var2 = null;
         }

         return var2;
      }

      @NullableDecl
      public Map.Entry<Range<K>, V> getEntry(K var1) {
         if (this.subRange.contains(var1)) {
            Map.Entry var2 = this.this$0.getEntry(var1);
            if (var2 != null) {
               return Maps.immutableEntry(((Range)var2.getKey()).intersection(this.subRange), var2.getValue());
            }
         }

         return null;
      }

      public int hashCode() {
         return this.asMapOfRanges().hashCode();
      }

      public void put(Range<K> var1, V var2) {
         Preconditions.checkArgument(this.subRange.encloses(var1), "Cannot put range %s into a subRangeMap(%s)", var1, this.subRange);
         this.this$0.put(var1, var2);
      }

      public void putAll(RangeMap<K, V> var1) {
         if (!var1.asMapOfRanges().isEmpty()) {
            Range var2 = var1.span();
            Preconditions.checkArgument(this.subRange.encloses(var2), "Cannot putAll rangeMap with span %s into a subRangeMap(%s)", var2, this.subRange);
            this.this$0.putAll(var1);
         }
      }

      public void putCoalescing(Range<K> var1, V var2) {
         if (!this.this$0.entriesByLowerBound.isEmpty() && !var1.isEmpty() && this.subRange.encloses(var1)) {
            this.put(this.this$0.coalescedRange(var1, Preconditions.checkNotNull(var2)).intersection(this.subRange), var2);
         } else {
            this.put(var1, var2);
         }
      }

      public void remove(Range<K> var1) {
         if (var1.isConnected(this.subRange)) {
            this.this$0.remove(var1.intersection(this.subRange));
         }

      }

      public Range<K> span() {
         Map.Entry var1 = this.this$0.entriesByLowerBound.floorEntry(this.subRange.lowerBound);
         Cut var3;
         if (var1 != null && ((RangeMapEntry)var1.getValue()).getUpperBound().compareTo(this.subRange.lowerBound) > 0) {
            var3 = this.subRange.lowerBound;
         } else {
            var3 = (Cut)this.this$0.entriesByLowerBound.ceilingKey(this.subRange.lowerBound);
            if (var3 == null || var3.compareTo(this.subRange.upperBound) >= 0) {
               throw new NoSuchElementException();
            }
         }

         Map.Entry var2 = this.this$0.entriesByLowerBound.lowerEntry(this.subRange.upperBound);
         if (var2 != null) {
            Cut var4;
            if (((RangeMapEntry)var2.getValue()).getUpperBound().compareTo(this.subRange.upperBound) >= 0) {
               var4 = this.subRange.upperBound;
            } else {
               var4 = ((RangeMapEntry)var2.getValue()).getUpperBound();
            }

            return Range.create(var3, var4);
         } else {
            throw new NoSuchElementException();
         }
      }

      public RangeMap<K, V> subRangeMap(Range<K> var1) {
         return !var1.isConnected(this.subRange) ? this.this$0.emptySubRangeMap() : this.this$0.subRangeMap(var1.intersection(this.subRange));
      }

      public String toString() {
         return this.asMapOfRanges().toString();
      }

      class SubRangeMapAsMap extends AbstractMap<Range<K>, V> {
         final SubRangeMap this$1;

         SubRangeMapAsMap(SubRangeMap var1) {
            this.this$1 = var1;
         }

         private boolean removeEntryIf(Predicate<? super Map.Entry<Range<K>, V>> var1) {
            ArrayList var2 = Lists.newArrayList();
            Iterator var3 = this.entrySet().iterator();

            while(var3.hasNext()) {
               Map.Entry var4 = (Map.Entry)var3.next();
               if (var1.apply(var4)) {
                  var2.add(var4.getKey());
               }
            }

            var3 = var2.iterator();

            while(var3.hasNext()) {
               Range var5 = (Range)var3.next();
               this.this$1.this$0.remove(var5);
            }

            return var2.isEmpty() ^ true;
         }

         public void clear() {
            this.this$1.clear();
         }

         public boolean containsKey(Object var1) {
            boolean var2;
            if (this.get(var1) != null) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         Iterator<Map.Entry<Range<K>, V>> entryIterator() {
            if (this.this$1.subRange.isEmpty()) {
               return Iterators.emptyIterator();
            } else {
               Cut var1 = (Cut)MoreObjects.firstNonNull(this.this$1.this$0.entriesByLowerBound.floorKey(this.this$1.subRange.lowerBound), this.this$1.subRange.lowerBound);
               return new AbstractIterator<Map.Entry<Range<K>, V>>(this, this.this$1.this$0.entriesByLowerBound.tailMap(var1, true).values().iterator()) {
                  final SubRangeMapAsMap this$2;
                  final Iterator val$backingItr;

                  {
                     this.this$2 = var1;
                     this.val$backingItr = var2;
                  }

                  protected Map.Entry<Range<K>, V> computeNext() {
                     while(true) {
                        if (this.val$backingItr.hasNext()) {
                           RangeMapEntry var1 = (RangeMapEntry)this.val$backingItr.next();
                           if (var1.getLowerBound().compareTo(this.this$2.this$1.subRange.upperBound) >= 0) {
                              return (Map.Entry)this.endOfData();
                           }

                           if (var1.getUpperBound().compareTo(this.this$2.this$1.subRange.lowerBound) <= 0) {
                              continue;
                           }

                           return Maps.immutableEntry(var1.getKey().intersection(this.this$2.this$1.subRange), var1.getValue());
                        }

                        return (Map.Entry)this.endOfData();
                     }
                  }
               };
            }
         }

         public Set<Map.Entry<Range<K>, V>> entrySet() {
            return new Maps.EntrySet<Range<K>, V>(this) {
               final SubRangeMapAsMap this$2;

               {
                  this.this$2 = var1;
               }

               public boolean isEmpty() {
                  return this.iterator().hasNext() ^ true;
               }

               public Iterator<Map.Entry<Range<K>, V>> iterator() {
                  return this.this$2.entryIterator();
               }

               Map<Range<K>, V> map() {
                  return this.this$2;
               }

               public boolean retainAll(Collection<?> var1) {
                  return this.this$2.removeEntryIf(Predicates.not(Predicates.in(var1)));
               }

               public int size() {
                  return Iterators.size(this.iterator());
               }
            };
         }

         public V get(Object var1) {
            boolean var10001;
            Range var2;
            try {
               if (!(var1 instanceof Range)) {
                  return null;
               }

               var2 = (Range)var1;
               if (!this.this$1.subRange.encloses(var2) || var2.isEmpty()) {
                  return null;
               }
            } catch (ClassCastException var7) {
               var10001 = false;
               return null;
            }

            RangeMapEntry var8;
            label56: {
               Map.Entry var9;
               label55: {
                  try {
                     if (var2.lowerBound.compareTo(this.this$1.subRange.lowerBound) == 0) {
                        var9 = this.this$1.this$0.entriesByLowerBound.floorEntry(var2.lowerBound);
                        break label55;
                     }
                  } catch (ClassCastException var6) {
                     var10001 = false;
                     return null;
                  }

                  try {
                     var8 = (RangeMapEntry)this.this$1.this$0.entriesByLowerBound.get(var2.lowerBound);
                     break label56;
                  } catch (ClassCastException var4) {
                     var10001 = false;
                     return null;
                  }
               }

               if (var9 != null) {
                  try {
                     var8 = (RangeMapEntry)var9.getValue();
                  } catch (ClassCastException var5) {
                     var10001 = false;
                     return null;
                  }
               } else {
                  var8 = null;
               }
            }

            if (var8 != null) {
               try {
                  if (var8.getKey().isConnected(this.this$1.subRange) && var8.getKey().intersection(this.this$1.subRange).equals(var2)) {
                     var1 = var8.getValue();
                     return var1;
                  }
               } catch (ClassCastException var3) {
                  var10001 = false;
               }
            }

            return null;
         }

         public Set<Range<K>> keySet() {
            return new Maps.KeySet<Range<K>, V>(this, this) {
               final SubRangeMapAsMap this$2;

               {
                  this.this$2 = var1;
               }

               public boolean remove(@NullableDecl Object var1) {
                  boolean var2;
                  if (this.this$2.remove(var1) != null) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  return var2;
               }

               public boolean retainAll(Collection<?> var1) {
                  return this.this$2.removeEntryIf(Predicates.compose(Predicates.not(Predicates.in(var1)), Maps.keyFunction()));
               }
            };
         }

         public V remove(Object var1) {
            Object var2 = this.get(var1);
            if (var2 != null) {
               Range var3 = (Range)var1;
               this.this$1.this$0.remove(var3);
               return var2;
            } else {
               return null;
            }
         }

         public Collection<V> values() {
            return new Maps.Values<Range<K>, V>(this, this) {
               final SubRangeMapAsMap this$2;

               {
                  this.this$2 = var1;
               }

               public boolean removeAll(Collection<?> var1) {
                  return this.this$2.removeEntryIf(Predicates.compose(Predicates.in(var1), Maps.valueFunction()));
               }

               public boolean retainAll(Collection<?> var1) {
                  return this.this$2.removeEntryIf(Predicates.compose(Predicates.not(Predicates.in(var1)), Maps.valueFunction()));
               }
            };
         }
      }
   }
}
