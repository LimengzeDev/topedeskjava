package org.mockito.internal.matchers;

import java.io.Serializable;
import java.util.regex.Pattern;
import org.mockito.ArgumentMatcher;
import org.mockito.ArgumentMatcher$-CC;

public class Find implements ArgumentMatcher<String>, Serializable {
   private final String regex;

   public Find(String var1) {
      this.regex = var1;
   }

   public boolean matches(String var1) {
      boolean var2;
      if (var1 != null && Pattern.compile(this.regex).matcher(var1).find()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public String toString() {
      String var2 = this.regex.replace("\\", "\\\\");
      StringBuilder var1 = new StringBuilder();
      var1.append("find(\"");
      var1.append(var2);
      var1.append("\")");
      return var1.toString();
   }

   // $FF: synthetic method
   public Class type() {
      return ArgumentMatcher$-CC.$default$type(this);
   }
}
