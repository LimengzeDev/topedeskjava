package org.mockito.internal.matchers;

import java.io.Serializable;
import org.mockito.ArgumentMatcher;
import org.mockito.ArgumentMatcher$-CC;
import org.mockito.internal.matchers.text.ValuePrinter;

public class Same implements ArgumentMatcher<Object>, Serializable {
   private final Object wanted;

   public Same(Object var1) {
      this.wanted = var1;
   }

   public boolean matches(Object var1) {
      boolean var2;
      if (this.wanted == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public String toString() {
      String var2 = ValuePrinter.print(this.wanted);
      StringBuilder var1 = new StringBuilder();
      var1.append("same(");
      var1.append(var2);
      var1.append(")");
      return var1.toString();
   }

   public Class<?> type() {
      Object var1 = this.wanted;
      Class var2;
      if (var1 != null) {
         var2 = var1.getClass();
      } else {
         var2 = ArgumentMatcher$-CC.$default$type(this);
      }

      return var2;
   }
}
