package org.mockito.internal.matchers.apachecommons;

import java.io.Serializable;
import org.mockito.ArgumentMatcher;
import org.mockito.ArgumentMatcher$-CC;

public class ReflectionEquals implements ArgumentMatcher<Object>, Serializable {
   private final String[] excludeFields;
   private final Object wanted;

   public ReflectionEquals(Object var1, String... var2) {
      this.wanted = var1;
      this.excludeFields = var2;
   }

   public boolean matches(Object var1) {
      return EqualsBuilder.reflectionEquals(this.wanted, var1, this.excludeFields);
   }

   public String toString() {
      Object var2 = this.wanted;
      StringBuilder var1 = new StringBuilder();
      var1.append("refEq(");
      var1.append(var2);
      var1.append(")");
      return var1.toString();
   }

   // $FF: synthetic method
   public Class type() {
      return ArgumentMatcher$-CC.$default$type(this);
   }
}
