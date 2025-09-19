package io.netty.util.collection;

import java.util.Map;

public interface CharObjectMap<V> extends Map<Character, V> {
   boolean containsKey(char var1);

   Iterable<PrimitiveEntry<V>> entries();

   V get(char var1);

   V put(char var1, V var2);

   V remove(char var1);

   public interface PrimitiveEntry<V> {
      char key();

      void setValue(V var1);

      V value();
   }
}
