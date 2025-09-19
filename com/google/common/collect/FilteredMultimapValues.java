package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

final class FilteredMultimapValues<K, V> extends AbstractCollection<V> {
   private final FilteredMultimap<K, V> multimap;

   FilteredMultimapValues(FilteredMultimap<K, V> var1) {
      this.multimap = (FilteredMultimap)Preconditions.checkNotNull(var1);
   }

   public void clear() {
      this.multimap.clear();
   }

   public boolean contains(@NullableDecl Object var1) {
      return this.multimap.containsValue(var1);
   }

   public Iterator<V> iterator() {
      return Maps.valueIterator(this.multimap.entries().iterator());
   }

   public boolean remove(@NullableDecl Object var1) {
      Predicate var3 = this.multimap.entryPredicate();
      Iterator var4 = this.multimap.unfiltered().entries().iterator();

      Map.Entry var2;
      do {
         if (!var4.hasNext()) {
            return false;
         }

         var2 = (Map.Entry)var4.next();
      } while(!var3.apply(var2) || !Objects.equal(var2.getValue(), var1));

      var4.remove();
      return true;
   }

   public boolean removeAll(Collection<?> var1) {
      return Iterables.removeIf(this.multimap.unfiltered().entries(), Predicates.and(this.multimap.entryPredicate(), Maps.valuePredicateOnEntries(Predicates.in(var1))));
   }

   public boolean retainAll(Collection<?> var1) {
      return Iterables.removeIf(this.multimap.unfiltered().entries(), Predicates.and(this.multimap.entryPredicate(), Maps.valuePredicateOnEntries(Predicates.not(Predicates.in(var1)))));
   }

   public int size() {
      return this.multimap.size();
   }
}
