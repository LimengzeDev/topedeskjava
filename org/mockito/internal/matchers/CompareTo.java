package org.mockito.internal.matchers;

import java.io.Serializable;
import org.mockito.ArgumentMatcher;
import org.mockito.ArgumentMatcher$-CC;

public abstract class CompareTo<T extends Comparable<T>> implements ArgumentMatcher<T>, Serializable {
   private final T wanted;

   public CompareTo(T var1) {
      this.wanted = var1;
   }

   protected abstract String getName();

   protected abstract boolean matchResult(int var1);

   public final boolean matches(T var1) {
      if (var1 == null) {
         return false;
      } else {
         return !var1.getClass().isInstance(this.wanted) ? false : this.matchResult(var1.compareTo(this.wanted));
      }
   }

   public final String toString() {
      String var1 = this.getName();
      Comparable var3 = this.wanted;
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append("(");
      var2.append(var3);
      var2.append(")");
      return var2.toString();
   }

   // $FF: synthetic method
   public Class type() {
      return ArgumentMatcher$-CC.$default$type(this);
   }
}
