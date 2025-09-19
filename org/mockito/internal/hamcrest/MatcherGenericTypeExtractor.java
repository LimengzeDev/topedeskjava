package org.mockito.internal.hamcrest;

import org.hamcrest.BaseMatcher;
import org.hamcrest.Matcher;
import org.mockito.internal.util.reflection.GenericTypeExtractor;

public final class MatcherGenericTypeExtractor {
   private MatcherGenericTypeExtractor() {
   }

   public static Class<?> genericTypeOfMatcher(Class<?> var0) {
      return GenericTypeExtractor.genericTypeOf(var0, BaseMatcher.class, Matcher.class);
   }
}
