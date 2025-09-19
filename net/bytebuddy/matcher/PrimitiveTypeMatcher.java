package net.bytebuddy.matcher;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class PrimitiveTypeMatcher<T extends TypeDefinition> extends ElementMatcher.Junction.ForNonNullValues<T> {
   protected boolean doMatch(T var1) {
      return var1.isPrimitive();
   }

   public boolean equals(@MaybeNull Object var1) {
      if (!super.equals(var1)) {
         return false;
      } else if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else {
         return this.getClass() == var1.getClass();
      }
   }

   public int hashCode() {
      return super.hashCode();
   }

   public String toString() {
      return "isPrimitive()";
   }
}
