package net.bytebuddy.matcher;

import java.lang.annotation.ElementType;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class AnnotationTargetMatcher<T extends AnnotationDescription> extends ElementMatcher.Junction.ForNonNullValues<T> {
   private final ElementType elementType;

   public AnnotationTargetMatcher(ElementType var1) {
      this.elementType = var1;
   }

   protected boolean doMatch(T var1) {
      return var1.isSupportedOn(this.elementType);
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
         return this.elementType.equals(((AnnotationTargetMatcher)var1).elementType);
      }
   }

   public int hashCode() {
      return super.hashCode() * 31 + this.elementType.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("targetsElement(");
      var1.append(this.elementType);
      var1.append(")");
      return var1.toString();
   }
}
