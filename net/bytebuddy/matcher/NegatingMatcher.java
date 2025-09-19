package net.bytebuddy.matcher;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class NegatingMatcher<T> extends ElementMatcher.Junction.AbstractBase<T> {
   private final ElementMatcher<? super T> matcher;

   public NegatingMatcher(ElementMatcher<? super T> var1) {
      this.matcher = var1;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         return this.matcher.equals(((NegatingMatcher)var1).matcher);
      }
   }

   public int hashCode() {
      return this.getClass().hashCode() * 31 + this.matcher.hashCode();
   }

   public boolean matches(@MaybeNull T var1) {
      return this.matcher.matches(var1) ^ true;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("not(");
      var1.append(this.matcher);
      var1.append(')');
      return var1.toString();
   }
}
