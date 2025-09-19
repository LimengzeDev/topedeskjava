package org.mockito.internal.util.collections;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public abstract class Sets {
   public static Set<Object> newMockSafeHashSet(Iterable<Object> var0) {
      return HashCodeAndEqualsSafeSet.of(var0);
   }

   public static Set<Object> newMockSafeHashSet(Object... var0) {
      return HashCodeAndEqualsSafeSet.of(var0);
   }

   public static <T> Set<T> newSet(T... var0) {
      if (var0 != null) {
         return new LinkedHashSet(Arrays.asList(var0));
      } else {
         throw new IllegalArgumentException("Expected an array of elements (or empty array) but received a null.");
      }
   }
}
