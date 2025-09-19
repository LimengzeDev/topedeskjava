package org.mockito.internal.matchers;

import java.io.Serializable;
import java.util.regex.Pattern;
import org.mockito.ArgumentMatcher;
import org.mockito.ArgumentMatcher$-CC;

public class Matches implements ArgumentMatcher<Object>, Serializable {
   private final Pattern pattern;

   public Matches(String var1) {
      this(Pattern.compile(var1));
   }

   public Matches(Pattern var1) {
      this.pattern = var1;
   }

   public boolean matches(Object var1) {
      boolean var2;
      if (var1 instanceof String && this.pattern.matcher((String)var1).find()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public String toString() {
      String var2 = this.pattern.pattern().replace("\\", "\\\\");
      StringBuilder var1 = new StringBuilder();
      var1.append("matches(\"");
      var1.append(var2);
      var1.append("\")");
      return var1.toString();
   }

   // $FF: synthetic method
   public Class type() {
      return ArgumentMatcher$-CC.$default$type(this);
   }
}
