package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

abstract class AbstractMultimap<K, V> implements Multimap<K, V> {
   @MonotonicNonNullDecl
   private transient Map<K, Collection<V>> asMap;
   @MonotonicNonNullDecl
   private transient Collection<Map.Entry<K, V>> entries;
   @MonotonicNonNullDecl
   private transient Set<K> keySet;
   @MonotonicNonNullDecl
   private transient Multiset<K> keys;
   @MonotonicNonNullDecl
   private transient Collection<V> values;

   public Map<K, Collection<V>> asMap() {
      Map var2 = this.asMap;
      Map var1 = var2;
      if (var2 == null) {
         var1 = this.createAsMap();
         this.asMap = var1;
      }

      return var1;
   }

   public boolean containsEntry(@NullableDecl Object var1, @NullableDecl Object var2) {
      Collection var4 = (Collection)this.asMap().get(var1);
      boolean var3;
      if (var4 != null && var4.contains(var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public boolean containsValue(@NullableDecl Object var1) {
      Iterator var2 = this.asMap().values().iterator();

      do {
         if (!var2.hasNext()) {
            return false;
         }
      } while(!((Collection)var2.next()).contains(var1));

      return true;
   }

   abstract Map<K, Collection<V>> createAsMap();

   abstract Collection<Map.Entry<K, V>> createEntries();

   abstract Set<K> createKeySet();

   abstract Multiset<K> createKeys();

   abstract Collection<V> createValues();

   public Collection<Map.Entry<K, V>> entries() {
      Collection var2 = this.entries;
      Collection var1 = var2;
      if (var2 == null) {
         var1 = this.createEntries();
         this.entries = var1;
      }

      return var1;
   }

   abstract Iterator<Map.Entry<K, V>> entryIterator();

   public boolean equals(@NullableDecl Object var1) {
      return Multimaps.equalsImpl(this, var1);
   }

   public int hashCode() {
      return this.asMap().hashCode();
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.size() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Set<K> keySet() {
      Set var2 = this.keySet;
      Set var1 = var2;
      if (var2 == null) {
         var1 = this.createKeySet();
         this.keySet = var1;
      }

      return var1;
   }

   public Multiset<K> keys() {
      Multiset var2 = this.keys;
      Multiset var1 = var2;
      if (var2 == null) {
         var1 = this.createKeys();
         this.keys = var1;
      }

      return var1;
   }

   public boolean put(@NullableDecl K var1, @NullableDecl V var2) {
      return this.get(var1).add(var2);
   }

   public boolean putAll(Multimap<? extends K, ? extends V> var1) {
      Iterator var3 = var1.entries().iterator();

      boolean var2;
      Map.Entry var4;
      for(var2 = false; var3.hasNext(); var2 |= this.put(var4.getKey(), var4.getValue())) {
         var4 = (Map.Entry)var3.next();
      }

      return var2;
   }

   public boolean putAll(@NullableDecl K var1, Iterable<? extends V> var2) {
      Preconditions.checkNotNull(var2);
      boolean var5 = var2 instanceof Collection;
      boolean var4 = true;
      boolean var3 = true;
      if (var5) {
         Collection var7 = (Collection)var2;
         if (var7.isEmpty() || !this.get(var1).addAll(var7)) {
            var3 = false;
         }

         return var3;
      } else {
         Iterator var6 = var2.iterator();
         if (var6.hasNext() && Iterators.addAll(this.get(var1), var6)) {
            var3 = var4;
         } else {
            var3 = false;
         }

         return var3;
      }
   }

   public boolean remove(@NullableDecl Object var1, @NullableDecl Object var2) {
      Collection var4 = (Collection)this.asMap().get(var1);
      boolean var3;
      if (var4 != null && var4.remove(var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public Collection<V> replaceValues(@NullableDecl K var1, Iterable<? extends V> var2) {
      Preconditions.checkNotNull(var2);
      Collection var3 = this.removeAll(var1);
      this.putAll(var1, var2);
      return var3;
   }

   public String toString() {
      return this.asMap().toString();
   }

   Iterator<V> valueIterator() {
      return Maps.valueIterator(this.entries().iterator());
   }

   public Collection<V> values() {
      Collection var2 = this.values;
      Collection var1 = var2;
      if (var2 == null) {
         var1 = this.createValues();
         this.values = var1;
      }

      return var1;
   }

   class Entries extends Multimaps.Entries<K, V> {
      final AbstractMultimap this$0;

      Entries(AbstractMultimap var1) {
         this.this$0 = var1;
      }

      public Iterator<Map.Entry<K, V>> iterator() {
         return this.this$0.entryIterator();
      }

      Multimap<K, V> multimap() {
         return this.this$0;
      }
   }

   class EntrySet extends AbstractMultimap<K, V>.Entries implements Set<Map.Entry<K, V>> {
      final AbstractMultimap this$0;

      EntrySet(AbstractMultimap var1) {
         super(var1);
         this.this$0 = var1;
      }

      public boolean equals(@NullableDecl Object var1) {
         return Sets.equalsImpl(this, var1);
      }

      public int hashCode() {
         return Sets.hashCodeImpl(this);
      }
   }

   class Values extends AbstractCollection<V> {
      final AbstractMultimap this$0;

      Values(AbstractMultimap var1) {
         this.this$0 = var1;
      }

      public void clear() {
         this.this$0.clear();
      }

      public boolean contains(@NullableDecl Object var1) {
         return this.this$0.containsValue(var1);
      }

      public Iterator<V> iterator() {
         return this.this$0.valueIterator();
      }

      public int size() {
         return this.this$0.size();
      }
   }
}
