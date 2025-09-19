package com.google.common.collect;

import com.google.common.base.Predicates;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

class FilteredEntryMultimap$AsMap$1EntrySetImpl extends Maps.EntrySet<K, Collection<V>> {
   final FilteredEntryMultimap.AsMap this$1;

   FilteredEntryMultimap$AsMap$1EntrySetImpl(FilteredEntryMultimap.AsMap var1) {
      this.this$1 = var1;
   }

   public Iterator<Map.Entry<K, Collection<V>>> iterator() {
      return new AbstractIterator<Map.Entry<K, Collection<V>>>(this) {
         final Iterator<Map.Entry<K, Collection<V>>> backingIterator;
         final FilteredEntryMultimap$AsMap$1EntrySetImpl this$2;

         {
            this.this$2 = var1;
            this.backingIterator = var1.this$1.this$0.unfiltered.asMap().entrySet().iterator();
         }

         protected Map.Entry<K, Collection<V>> computeNext() {
            while(true) {
               if (this.backingIterator.hasNext()) {
                  Map.Entry var2 = (Map.Entry)this.backingIterator.next();
                  Object var1 = var2.getKey();
                  Collection var3 = FilteredEntryMultimap.filterCollection((Collection)var2.getValue(), this.this$2.this$1.this$0.new ValuePredicate(var1));
                  if (var3.isEmpty()) {
                     continue;
                  }

                  return Maps.immutableEntry(var1, var3);
               }

               return (Map.Entry)this.endOfData();
            }
         }
      };
   }

   Map<K, Collection<V>> map() {
      return this.this$1;
   }

   public boolean removeAll(Collection<?> var1) {
      return this.this$1.this$0.removeEntriesIf(Predicates.in(var1));
   }

   public boolean retainAll(Collection<?> var1) {
      return this.this$1.this$0.removeEntriesIf(Predicates.not(Predicates.in(var1)));
   }

   public int size() {
      return Iterators.size(this.iterator());
   }
}
