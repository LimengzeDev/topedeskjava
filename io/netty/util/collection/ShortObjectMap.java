package io.netty.util.collection;

import java.util.Map;

public interface ShortObjectMap<V> extends Map<Short, V> {
   boolean containsKey(short var1);

   Iterable<PrimitiveEntry<V>> entries();

   V get(short var1);

   V put(short var1, V var2);

   V remove(short var1);

   public interface PrimitiveEntry<V> {
      short key();

      void setValue(V var1);

      V value();
   }
}
