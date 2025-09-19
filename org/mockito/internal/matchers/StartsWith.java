package org.mockito.internal.matchers;

import java.io.Serializable;
import org.mockito.ArgumentMatcher;
import org.mockito.ArgumentMatcher$-CC;

public class StartsWith implements ArgumentMatcher<String>, Serializable {
   private final String prefix;

   public StartsWith(String var1) {
      this.prefix = var1;
   }

   public boolean matches(String var1) {
      boolean var2;
      if (var1 != null && var1.startsWith(this.prefix)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public String toString() {
      String var1 = this.prefix;
      StringBuilder var2 = new StringBuilder();
      var2.append("startsWith(\"");
      var2.append(var1);
      var2.append("\")");
      return var2.toString();
   }

   // $FF: synthetic method
   public Class type() {
      return ArgumentMatcher$-CC.$default$type(this);
   }
}
