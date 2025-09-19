package net.bytebuddy.matcher;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.DeclaredByType;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class DeclaringTypeMatcher<T extends DeclaredByType> extends ElementMatcher.Junction.ForNonNullValues<T> {
   private final ElementMatcher<? super TypeDescription.Generic> matcher;

   public DeclaringTypeMatcher(ElementMatcher<? super TypeDescription.Generic> var1) {
      this.matcher = var1;
   }

   protected boolean doMatch(T var1) {
      TypeDefinition var3 = var1.getDeclaringType();
      boolean var2;
      if (var3 != null && this.matcher.matches(var3.asGenericType())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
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
         return this.matcher.equals(((DeclaringTypeMatcher)var1).matcher);
      }
   }

   public int hashCode() {
      return super.hashCode() * 31 + this.matcher.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("declaredBy(");
      var1.append(this.matcher);
      var1.append(")");
      return var1.toString();
   }
}
