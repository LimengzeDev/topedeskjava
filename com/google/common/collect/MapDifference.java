package com.google.common.collect;

import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public interface MapDifference<K, V> {
   boolean areEqual();

   Map<K, ValueDifference<V>> entriesDiffering();

   Map<K, V> entriesInCommon();

   Map<K, V> entriesOnlyOnLeft();

   Map<K, V> entriesOnlyOnRight();

   boolean equals(@NullableDecl Object var1);

   int hashCode();

   public interface ValueDifference<V> {
      boolean equals(@NullableDecl Object var1);

      int hashCode();

      V leftValue();

      V rightValue();
   }
}
