package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Map;

class ImmutableSortedMap$1EntrySet extends ImmutableMapEntrySet<K, V> {
   final ImmutableSortedMap this$0;

   ImmutableSortedMap$1EntrySet(ImmutableSortedMap var1) {
      this.this$0 = var1;
   }

   ImmutableList<Map.Entry<K, V>> createAsList() {
      return new ImmutableList<Map.Entry<K, V>>(this) {
         final ImmutableSortedMap$1EntrySet this$1;

         {
            this.this$1 = var1;
         }

         public Map.Entry<K, V> get(int var1) {
            return new AbstractMap.SimpleImmutableEntry(ImmutableSortedMap.access$100(this.this$1.this$0).asList().get(var1), ImmutableSortedMap.access$200(this.this$1.this$0).get(var1));
         }

         boolean isPartialView() {
            return true;
         }

         public int size() {
            return this.this$1.this$0.size();
         }
      };
   }

   public UnmodifiableIterator<Map.Entry<K, V>> iterator() {
      return this.asList().iterator();
   }

   ImmutableMap<K, V> map() {
      return this.this$0;
   }
}
