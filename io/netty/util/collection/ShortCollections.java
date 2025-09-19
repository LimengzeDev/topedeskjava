package io.netty.util.collection;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public final class ShortCollections {
   private static final ShortObjectMap<Object> EMPTY_MAP = new EmptyMap();

   private ShortCollections() {
   }

   public static <V> ShortObjectMap<V> emptyMap() {
      return EMPTY_MAP;
   }

   public static <V> ShortObjectMap<V> unmodifiableMap(ShortObjectMap<V> var0) {
      return new UnmodifiableMap(var0);
   }

   private static final class EmptyMap implements ShortObjectMap<Object> {
      private EmptyMap() {
      }

      // $FF: synthetic method
      EmptyMap(Object var1) {
         this();
      }

      public void clear() {
      }

      public boolean containsKey(Object var1) {
         return false;
      }

      public boolean containsKey(short var1) {
         return false;
      }

      public boolean containsValue(Object var1) {
         return false;
      }

      public Iterable<ShortObjectMap.PrimitiveEntry<Object>> entries() {
         return Collections.emptySet();
      }

      public Set<Map.Entry<Short, Object>> entrySet() {
         return Collections.emptySet();
      }

      public Object get(Object var1) {
         return null;
      }

      public Object get(short var1) {
         return null;
      }

      public boolean isEmpty() {
         return true;
      }

      public Set<Short> keySet() {
         return Collections.emptySet();
      }

      public Object put(Short var1, Object var2) {
         throw new UnsupportedOperationException();
      }

      public Object put(short var1, Object var2) {
         throw new UnsupportedOperationException("put");
      }

      public void putAll(Map<? extends Short, ?> var1) {
         throw new UnsupportedOperationException();
      }

      public Object remove(Object var1) {
         return null;
      }

      public Object remove(short var1) {
         return null;
      }

      public int size() {
         return 0;
      }

      public Collection<Object> values() {
         return Collections.emptyList();
      }
   }

   private static final class UnmodifiableMap<V> implements ShortObjectMap<V> {
      private Iterable<ShortObjectMap.PrimitiveEntry<V>> entries;
      private Set<Map.Entry<Short, V>> entrySet;
      private Set<Short> keySet;
      private final ShortObjectMap<V> map;
      private Collection<V> values;

      UnmodifiableMap(ShortObjectMap<V> var1) {
         this.map = var1;
      }

      public void clear() {
         throw new UnsupportedOperationException("clear");
      }

      public boolean containsKey(Object var1) {
         return this.map.containsKey(var1);
      }

      public boolean containsKey(short var1) {
         return this.map.containsKey(var1);
      }

      public boolean containsValue(Object var1) {
         return this.map.containsValue(var1);
      }

      public Iterable<ShortObjectMap.PrimitiveEntry<V>> entries() {
         if (this.entries == null) {
            this.entries = new Iterable<ShortObjectMap.PrimitiveEntry<V>>(this) {
               final UnmodifiableMap this$0;

               {
                  this.this$0 = var1;
               }

               public Iterator<ShortObjectMap.PrimitiveEntry<V>> iterator() {
                  UnmodifiableMap var1 = this.this$0;
                  return var1.new IteratorImpl(var1, var1.map.entries().iterator());
               }
            };
         }

         return this.entries;
      }

      public Set<Map.Entry<Short, V>> entrySet() {
         if (this.entrySet == null) {
            this.entrySet = Collections.unmodifiableSet(this.map.entrySet());
         }

         return this.entrySet;
      }

      public V get(Object var1) {
         return this.map.get(var1);
      }

      public V get(short var1) {
         return this.map.get(var1);
      }

      public boolean isEmpty() {
         return this.map.isEmpty();
      }

      public Set<Short> keySet() {
         if (this.keySet == null) {
            this.keySet = Collections.unmodifiableSet(this.map.keySet());
         }

         return this.keySet;
      }

      public V put(Short var1, V var2) {
         throw new UnsupportedOperationException("put");
      }

      public V put(short var1, V var2) {
         throw new UnsupportedOperationException("put");
      }

      public void putAll(Map<? extends Short, ? extends V> var1) {
         throw new UnsupportedOperationException("putAll");
      }

      public V remove(Object var1) {
         throw new UnsupportedOperationException("remove");
      }

      public V remove(short var1) {
         throw new UnsupportedOperationException("remove");
      }

      public int size() {
         return this.map.size();
      }

      public Collection<V> values() {
         if (this.values == null) {
            this.values = Collections.unmodifiableCollection(this.map.values());
         }

         return this.values;
      }

      private class EntryImpl implements ShortObjectMap.PrimitiveEntry<V> {
         private final ShortObjectMap.PrimitiveEntry<V> entry;
         final UnmodifiableMap this$0;

         EntryImpl(UnmodifiableMap var1, ShortObjectMap.PrimitiveEntry var2) {
            this.this$0 = var1;
            this.entry = var2;
         }

         public short key() {
            return this.entry.key();
         }

         public void setValue(V var1) {
            throw new UnsupportedOperationException("setValue");
         }

         public V value() {
            return this.entry.value();
         }
      }

      private class IteratorImpl implements Iterator<ShortObjectMap.PrimitiveEntry<V>> {
         final Iterator<ShortObjectMap.PrimitiveEntry<V>> iter;
         final UnmodifiableMap this$0;

         IteratorImpl(UnmodifiableMap var1, Iterator var2) {
            this.this$0 = var1;
            this.iter = var2;
         }

         public boolean hasNext() {
            return this.iter.hasNext();
         }

         public ShortObjectMap.PrimitiveEntry<V> next() {
            if (this.hasNext()) {
               return this.this$0.new EntryImpl(this.this$0, (ShortObjectMap.PrimitiveEntry)this.iter.next());
            } else {
               throw new NoSuchElementException();
            }
         }

         public void remove() {
            throw new UnsupportedOperationException("remove");
         }
      }
   }
}
