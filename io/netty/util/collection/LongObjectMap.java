package io.netty.util.collection;

import java.util.Map;

public interface LongObjectMap<V> extends Map<Long, V> {
   boolean containsKey(long var1);

   Iterable<PrimitiveEntry<V>> entries();

   V get(long var1);

   V put(long var1, V var3);

   V remove(long var1);

   public interface PrimitiveEntry<V> {
      long key();

      void setValue(V var1);

      V value();
   }
}
