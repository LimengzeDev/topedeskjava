package net.bytebuddy.matcher;

import java.util.Iterator;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class HasSuperClassMatcher<T extends TypeDescription> extends ElementMatcher.Junction.ForNonNullValues<T> {
   private final ElementMatcher<? super TypeDescription.Generic> matcher;

   public HasSuperClassMatcher(ElementMatcher<? super TypeDescription.Generic> var1) {
      this.matcher = var1;
   }

   protected boolean doMatch(T var1) {
      if (var1.isInterface()) {
         return this.matcher.matches(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class));
      } else {
         Iterator var3 = var1.iterator();

         TypeDefinition var2;
         do {
            if (!var3.hasNext()) {
               return false;
            }

            var2 = (TypeDefinition)var3.next();
         } while(!this.matcher.matches(var2.asGenericType()));

         return true;
      }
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
         return this.matcher.equals(((HasSuperClassMatcher)var1).matcher);
      }
   }

   public int hashCode() {
      return super.hashCode() * 31 + this.matcher.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("hasSuperClass(");
      var1.append(this.matcher);
      var1.append(")");
      return var1.toString();
   }
}
