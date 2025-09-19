package org.mockito.internal.matchers;

import java.io.Serializable;
import java.util.Objects;
import org.mockito.ArgumentMatcher;

public class NotNull<T> implements ArgumentMatcher<T>, Serializable {
   public static final NotNull<Object> NOT_NULL = new NotNull(Object.class);
   private final Class<T> type;

   public NotNull(Class<T> var1) {
      Objects.requireNonNull(var1);
      Class var2 = (Class)var1;
      this.type = var1;
   }

   public boolean matches(Object var1) {
      boolean var2;
      if (var1 != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public String toString() {
      return "notNull()";
   }

   public Class<T> type() {
      return this.type;
   }
}
