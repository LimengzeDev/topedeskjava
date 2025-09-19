package org.mockito.internal.matchers;

import java.io.Serializable;

public class LessThan<T extends Comparable<T>> extends CompareTo<T> implements Serializable {
   public LessThan(T var1) {
      super(var1);
   }

   protected String getName() {
      return "lt";
   }

   protected boolean matchResult(int var1) {
      boolean var2;
      if (var1 < 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
}
