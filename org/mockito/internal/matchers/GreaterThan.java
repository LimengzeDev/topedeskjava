package org.mockito.internal.matchers;

import java.io.Serializable;

public class GreaterThan<T extends Comparable<T>> extends CompareTo<T> implements Serializable {
   public GreaterThan(T var1) {
      super(var1);
   }

   protected String getName() {
      return "gt";
   }

   protected boolean matchResult(int var1) {
      boolean var2;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
}
