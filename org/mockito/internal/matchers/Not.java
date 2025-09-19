package org.mockito.internal.matchers;

import java.io.Serializable;
import org.mockito.ArgumentMatcher;

public class Not implements ArgumentMatcher<Object>, Serializable {
   private final ArgumentMatcher matcher;

   public Not(ArgumentMatcher<?> var1) {
      this.matcher = var1;
   }

   public boolean matches(Object var1) {
      return this.matcher.matches(var1) ^ true;
   }

   public String toString() {
      ArgumentMatcher var1 = this.matcher;
      StringBuilder var2 = new StringBuilder();
      var2.append("not(");
      var2.append(var1);
      var2.append(")");
      return var2.toString();
   }

   public Class<?> type() {
      return this.matcher.type();
   }
}
