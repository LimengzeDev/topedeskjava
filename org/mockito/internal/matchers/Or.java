package org.mockito.internal.matchers;

import java.io.Serializable;
import org.mockito.ArgumentMatcher;
import org.mockito.ArgumentMatcher$-CC;

public class Or implements ArgumentMatcher<Object>, Serializable {
   private final ArgumentMatcher m1;
   private final ArgumentMatcher m2;

   public Or(ArgumentMatcher<?> var1, ArgumentMatcher<?> var2) {
      this.m1 = var1;
      this.m2 = var2;
   }

   public boolean matches(Object var1) {
      boolean var2;
      if (!this.m1.matches(var1) && !this.m2.matches(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public String toString() {
      ArgumentMatcher var1 = this.m1;
      ArgumentMatcher var3 = this.m2;
      StringBuilder var2 = new StringBuilder();
      var2.append("or(");
      var2.append(var1);
      var2.append(", ");
      var2.append(var3);
      var2.append(")");
      return var2.toString();
   }

   public Class<?> type() {
      Class var1;
      if (this.m1.type().isAssignableFrom(this.m2.type())) {
         var1 = this.m1.type();
      } else if (this.m2.type().isAssignableFrom(this.m1.type())) {
         var1 = this.m2.type();
      } else {
         var1 = ArgumentMatcher$-CC.$default$type(this);
      }

      return var1;
   }
}
