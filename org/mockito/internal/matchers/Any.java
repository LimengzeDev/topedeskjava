package org.mockito.internal.matchers;

import java.io.Serializable;
import org.mockito.ArgumentMatcher;

public class Any implements ArgumentMatcher<Object>, Serializable {
   public static final Any ANY = new Any();

   public boolean matches(Object var1) {
      return true;
   }

   public String toString() {
      return "<any>";
   }

   public Class<?> type() {
      return Object.class;
   }
}
