package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

class FilteredEntryMultimap<K, V> extends AbstractMultimap<K, V> implements FilteredMultimap<K, V> {
   final Predicate<? super Map.Entry<K, V>> predicate;
   final Multimap<K, V> unfiltered;

   FilteredEntryMultimap(Multimap<K, V> var1, Predicate<? super Map.Entry<K, V>> var2) {
      this.unfiltered = (Multimap)Preconditions.checkNotNull(var1);
      this.predicate = (Predicate)Preconditions.checkNotNull(var2);
   }

   static <E> Collection<E> filterCollection(Collection<E> var0, Predicate<? super E> var1) {
      return (Collection)(var0 instanceof Set ? Sets.filter((Set)var0, var1) : Collections2.filter(var0, var1));
   }

   private boolean satisfies(K var1, V var2) {
      return this.predicate.apply(Maps.immutableEntry(var1, var2));
   }

   public void clear() {
      this.entries().clear();
   }

   public boolean containsKey(@NullableDecl Object var1) {
      boolean var2;
      if (this.asMap().get(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   Map<K, Collection<V>> createAsMap() {
      return new AsMap(this);
   }

   Collection<Map.Entry<K, V>> createEntries() {
      return filterCollection(this.unfiltered.entries(), this.predicate);
   }

   Set<K> createKeySet() {
      return this.asMap().keySet();
   }

   Multiset<K> createKeys() {
      return new Keys(this);
   }

   Collection<V> createValues() {
      return new FilteredMultimapValues(this);
   }

   Iterator<Map.Entry<K, V>> entryIterator() {
      throw new AssertionError("should never be called");
   }

   public Predicate<? super Map.Entry<K, V>> entryPredicate() {
      return this.predicate;
   }

   public Collection<V> get(K var1) {
      return filterCollection(this.unfiltered.get(var1), new ValuePredicate(this, var1));
   }

   public Collection<V> removeAll(@NullableDecl Object var1) {
      return (Collection)MoreObjects.firstNonNull(this.asMap().remove(var1), this.unmodifiableEmptyCollection());
   }

   boolean removeEntriesIf(Predicate<? super Map.Entry<K, Collection<V>>> var1) {
      Iterator var3 = this.unfiltered.asMap().entrySet().iterator();
      boolean var2 = false;

      while(var3.hasNext()) {
         Map.Entry var5 = (Map.Entry)var3.next();
         Object var4 = var5.getKey();
         Collection var6 = filterCollection((Collection)var5.getValue(), new ValuePredicate(this, var4));
         if (!var6.isEmpty() && var1.apply(Maps.immutableEntry(var4, var6))) {
            if (var6.size() == ((Collection)var5.getValue()).size()) {
               var3.remove();
            } else {
               var6.clear();
            }

            var2 = true;
         }
      }

      return var2;
   }

   public int size() {
      return this.entries().size();
   }

   public Multimap<K, V> unfiltered() {
      return this.unfiltered;
   }

   Collection<V> unmodifiableEmptyCollection() {
      Object var1;
      if (this.unfiltered instanceof SetMultimap) {
         var1 = Collections.emptySet();
      } else {
         var1 = Collections.emptyList();
      }

      return (Collection)var1;
   }

   class AsMap extends Maps.ViewCachingAbstractMap<K, Collection<V>> {
      final FilteredEntryMultimap this$0;

      AsMap(FilteredEntryMultimap var1) {
         this.this$0 = var1;
      }

      public void clear() {
         this.this$0.clear();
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

      Set<Map.Entry<K, Collection<V>>> createEntrySet() {
         return new FilteredEntryMultimap$AsMap$1EntrySetImpl(this);
      }

      Set<K> createKeySet() {
         return new FilteredEntryMultimap$AsMap$1KeySetImpl(this);
      }

      Collection<Collection<V>> createValues() {
         return new FilteredEntryMultimap$AsMap$1ValuesImpl(this);
      }

      public Collection<V> get(@NullableDecl Object var1) {
         Collection var3 = (Collection)this.this$0.unfiltered.asMap().get(var1);
         Object var2 = null;
         if (var3 == null) {
            return null;
         } else {
            Collection var4 = FilteredEntryMultimap.filterCollection(var3, this.this$0.new ValuePredicate(this.this$0, var1));
            if (var4.isEmpty()) {
               var4 = (Collection)var2;
            }

            return var4;
         }
      }

      public Collection<V> remove(@NullableDecl Object var1) {
         Collection var3 = (Collection)this.this$0.unfiltered.asMap().get(var1);
         if (var3 == null) {
            return null;
         } else {
            ArrayList var2 = Lists.newArrayList();
            Iterator var4 = var3.iterator();

            while(var4.hasNext()) {
               Object var5 = var4.next();
               if (this.this$0.satisfies(var1, var5)) {
                  var4.remove();
                  var2.add(var5);
               }
            }

            if (var2.isEmpty()) {
               return null;
            } else if (this.this$0.unfiltered instanceof SetMultimap) {
               return Collections.unmodifiableSet(Sets.newLinkedHashSet(var2));
            } else {
               return Collections.unmodifiableList(var2);
            }
         }
      }
   }

   class Keys extends Multimaps.Keys<K, V> {
      final FilteredEntryMultimap this$0;

      Keys(FilteredEntryMultimap var1) {
         super(var1);
         this.this$0 = var1;
      }

      public Set<Multiset.Entry<K>> entrySet() {
         return new Multisets.EntrySet<K>(this) {
            final Keys this$1;

            {
               this.this$1 = var1;
            }

            private boolean removeEntriesIf(Predicate<? super Multiset.Entry<K>> var1) {
               return this.this$1.this$0.removeEntriesIf(new Predicate<Map.Entry<K, Collection<V>>>(this, var1) {
                  final <undefinedtype> this$2;
                  final Predicate val$predicate;

                  {
                     this.this$2 = var1;
                     this.val$predicate = var2;
                  }

                  public boolean apply(Map.Entry<K, Collection<V>> var1) {
                     return this.val$predicate.apply(Multisets.immutableEntry(var1.getKey(), ((Collection)var1.getValue()).size()));
                  }
               });
            }

            public Iterator<Multiset.Entry<K>> iterator() {
               return this.this$1.entryIterator();
            }

            Multiset<K> multiset() {
               return this.this$1;
            }

            public boolean removeAll(Collection<?> var1) {
               return this.removeEntriesIf(Predicates.in(var1));
            }

            public boolean retainAll(Collection<?> var1) {
               return this.removeEntriesIf(Predicates.not(Predicates.in(var1)));
            }

            public int size() {
               return this.this$1.this$0.keySet().size();
            }
         };
      }

      public int remove(@NullableDecl Object var1, int var2) {
         CollectPreconditions.checkNonnegative(var2, "occurrences");
         if (var2 == 0) {
            return this.count(var1);
         } else {
            Collection var5 = (Collection)this.this$0.unfiltered.asMap().get(var1);
            int var3 = 0;
            if (var5 == null) {
               return 0;
            } else {
               Iterator var6 = var5.iterator();

               while(var6.hasNext()) {
                  Object var7 = var6.next();
                  if (this.this$0.satisfies(var1, var7)) {
                     int var4 = var3 + 1;
                     var3 = var4;
                     if (var4 <= var2) {
                        var6.remove();
                        var3 = var4;
                     }
                  }
               }

               return var3;
            }
         }
      }
   }

   final class ValuePredicate implements Predicate<V> {
      private final K key;
      final FilteredEntryMultimap this$0;

      ValuePredicate(FilteredEntryMultimap var1, Object var2) {
         this.this$0 = var1;
         this.key = var2;
      }

      public boolean apply(@NullableDecl V var1) {
         return this.this$0.satisfies(this.key, var1);
      }
   }
}
