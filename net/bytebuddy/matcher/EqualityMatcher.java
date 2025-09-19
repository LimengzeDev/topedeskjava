package net.bytebuddy.matcher;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class EqualityMatcher<T> extends ElementMatcher.Junction.AbstractBase<T> {
   private final Object value;

   public EqualityMatcher(Object var1) {
      this.value = var1;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         return this.value.equals(((EqualityMatcher)var1).value);
      }
   }

   public int hashCode() {
      return this.getClass().hashCode() * 31 + this.value.hashCode();
   }

   public boolean matches(@MaybeNull T var1) {
      return this.value.equals(var1);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("is(");
      var1.append(this.value);
      var1.append(")");
      return var1.toString();
   }
}
