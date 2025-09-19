package net.bytebuddy.matcher;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class DeclaringMethodMatcher<T extends TypeDefinition> extends ElementMatcher.Junction.ForNonNullValues<T> {
   private final ElementMatcher<? super MethodList<?>> matcher;

   public DeclaringMethodMatcher(ElementMatcher<? super MethodList<? extends MethodDescription>> var1) {
      this.matcher = var1;
   }

   protected boolean doMatch(T var1) {
      return this.matcher.matches(var1.getDeclaredMethods());
   }

   public boolean equals(@MaybeNull Object var1) {
      if (!super.equals(var1)) {
         return false;
      } else if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         return this.matcher.equals(((DeclaringMethodMatcher)var1).matcher);
      }
   }

   public int hashCode() {
      return super.hashCode() * 31 + this.matcher.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("declaresMethods(");
      var1.append(this.matcher);
      var1.append(")");
      return var1.toString();
   }
}
