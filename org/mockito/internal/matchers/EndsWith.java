package org.mockito.internal.matchers;

import java.io.Serializable;
import org.mockito.ArgumentMatcher;
import org.mockito.ArgumentMatcher$-CC;

public class EndsWith implements ArgumentMatcher<String>, Serializable {
   private final String suffix;

   public EndsWith(String var1) {
      this.suffix = var1;
   }

   public boolean matches(String var1) {
      boolean var2;
      if (var1 != null && var1.endsWith(this.suffix)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public String toString() {
      String var1 = this.suffix;
      StringBuilder var2 = new StringBuilder();
      var2.append("endsWith(\"");
      var2.append(var1);
      var2.append("\")");
      return var2.toString();
   }

   // $FF: synthetic method
   public Class type() {
      return ArgumentMatcher$-CC.$default$type(this);
   }
}
