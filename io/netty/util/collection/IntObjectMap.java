package io.netty.util.collection;

import java.util.Map;

public interface IntObjectMap<V> extends Map<Integer, V> {
   boolean containsKey(int var1);

   Iterable<PrimitiveEntry<V>> entries();

   V get(int var1);

   V put(int var1, V var2);

   V remove(int var1);

   public interface PrimitiveEntry<V> {
      int key();

      void setValue(V var1);

      V value();
   }
}
