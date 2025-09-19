package org.mockito.internal.matchers;

import java.io.Serializable;
import org.mockito.ArgumentMatcher;
import org.mockito.ArgumentMatcher$-CC;

public class And implements ArgumentMatcher<Object>, Serializable {
   private final ArgumentMatcher m1;
   private final ArgumentMatcher m2;

   public And(ArgumentMatcher<?> var1, ArgumentMatcher<?> var2) {
      this.m1 = var1;
      this.m2 = var2;
   }

   public boolean matches(Object var1) {
      boolean var2;
      if (this.m1.matches(var1) && this.m2.matches(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public String toString() {
      ArgumentMatcher var2 = this.m1;
      ArgumentMatcher var1 = this.m2;
      StringBuilder var3 = new StringBuilder();
      var3.append("and(");
      var3.append(var2);
      var3.append(", ");
      var3.append(var1);
      var3.append(")");
      return var3.toString();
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
