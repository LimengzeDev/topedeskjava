package net.bytebuddy.matcher;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.ByteCodeElement;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class AccessibilityMatcher<T extends ByteCodeElement> extends ElementMatcher.Junction.ForNonNullValues<T> {
   private final TypeDescription typeDescription;

   public AccessibilityMatcher(TypeDescription var1) {
      this.typeDescription = var1;
   }

   protected boolean doMatch(T var1) {
      return var1.isAccessibleTo(this.typeDescription);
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
         return this.typeDescription.equals(((AccessibilityMatcher)var1).typeDescription);
      }
   }

   public int hashCode() {
      return super.hashCode() * 31 + this.typeDescription.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("isAccessibleTo(");
      var1.append(this.typeDescription);
      var1.append(")");
      return var1.toString();
   }
}
