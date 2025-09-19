package net.bytebuddy.matcher;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class DeclaringFieldMatcher<T extends TypeDefinition> extends ElementMatcher.Junction.ForNonNullValues<T> {
   private final ElementMatcher<? super FieldList<?>> matcher;

   public DeclaringFieldMatcher(ElementMatcher<? super FieldList<? extends FieldDescription>> var1) {
      this.matcher = var1;
   }

   protected boolean doMatch(T var1) {
      return this.matcher.matches(var1.getDeclaredFields());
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
         return this.matcher.equals(((DeclaringFieldMatcher)var1).matcher);
      }
   }

   public int hashCode() {
      return super.hashCode() * 31 + this.matcher.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("declaresFields(");
      var1.append(this.matcher);
      var1.append(")");
      return var1.toString();
   }
}
