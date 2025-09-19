package org.mockito.internal.matchers;

import java.io.Serializable;
import org.mockito.ArgumentMatcher;
import org.mockito.internal.util.Primitives;

public class InstanceOf implements ArgumentMatcher<Object>, Serializable {
   final Class<?> clazz;
   private final String description;

   public InstanceOf(Class<?> var1) {
      String var2 = var1.getCanonicalName();
      StringBuilder var3 = new StringBuilder();
      var3.append("isA(");
      var3.append(var2);
      var3.append(")");
      this(var1, var3.toString());
   }

   public InstanceOf(Class<?> var1, String var2) {
      this.clazz = var1;
      this.description = var2;
   }

   public boolean matches(Object var1) {
      boolean var2;
      if (var1 == null || !Primitives.isAssignableFromWrapper(var1.getClass(), this.clazz) && !this.clazz.isAssignableFrom(var1.getClass())) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public String toString() {
      return this.description;
   }

   public Class<?> type() {
      return this.clazz;
   }
}
