package net.bytebuddy.matcher;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Queue;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.utility.QueueFactory;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class HasSuperTypeMatcher<T extends TypeDescription> extends ElementMatcher.Junction.ForNonNullValues<T> {
   private final ElementMatcher<? super TypeDescription.Generic> matcher;

   public HasSuperTypeMatcher(ElementMatcher<? super TypeDescription.Generic> var1) {
      this.matcher = var1;
   }

   protected boolean doMatch(T var1) {
      HashSet var2 = new HashSet();
      Iterator var5 = var1.iterator();

      while(var5.hasNext()) {
         TypeDefinition var3 = (TypeDefinition)var5.next();
         if (!var2.add(var3.asErasure())) {
            return false;
         }

         if (this.matcher.matches(var3.asGenericType())) {
            return true;
         }

         Queue var6 = QueueFactory.make(var3.getInterfaces());

         while(!var6.isEmpty()) {
            TypeDefinition var4 = (TypeDefinition)var6.remove();
            if (var2.add(var4.asErasure())) {
               if (this.matcher.matches(var4.asGenericType())) {
                  return true;
               }

               var6.addAll(var4.getInterfaces());
            }
         }
      }

      return false;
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
         return this.matcher.equals(((HasSuperTypeMatcher)var1).matcher);
      }
   }

   public int hashCode() {
      return super.hashCode() * 31 + this.matcher.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("hasSuperType(");
      var1.append(this.matcher);
      var1.append(")");
      return var1.toString();
   }
}
