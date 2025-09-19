package net.bytebuddy.matcher;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class MethodOverrideMatcher<T extends MethodDescription> extends ElementMatcher.Junction.ForNonNullValues<T> {
   private final ElementMatcher<? super TypeDescription.Generic> matcher;

   public MethodOverrideMatcher(ElementMatcher<? super TypeDescription.Generic> var1) {
      this.matcher = var1;
   }

   private boolean matches(MethodDescription var1, List<? extends TypeDefinition> var2, Set<TypeDescription> var3) {
      Iterator var4 = var2.iterator();

      TypeDefinition var5;
      do {
         do {
            if (!var4.hasNext()) {
               return false;
            }

            var5 = (TypeDefinition)var4.next();
         } while(!var3.add(var5.asErasure()));
      } while(!this.matches(var1, var5) && !this.matches(var1, var5.getInterfaces(), var3));

      return true;
   }

   private boolean matches(MethodDescription var1, TypeDefinition var2) {
      Iterator var3 = ((MethodList)var2.getDeclaredMethods().filter(ElementMatchers.isVirtual())).iterator();

      while(var3.hasNext()) {
         if (((MethodDescription)var3.next()).asSignatureToken().equals(var1.asSignatureToken())) {
            if (this.matcher.matches(var2.asGenericType())) {
               return true;
            }
            break;
         }
      }

      return false;
   }

   protected boolean doMatch(T var1) {
      HashSet var3 = new HashSet();
      Iterator var2 = var1.getDeclaringType().iterator();

      TypeDefinition var4;
      do {
         if (!var2.hasNext()) {
            return false;
         }

         var4 = (TypeDefinition)var2.next();
      } while(!this.matches(var1, var4) && !this.matches(var1, var4.getInterfaces(), var3));

      return true;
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
         return this.matcher.equals(((MethodOverrideMatcher)var1).matcher);
      }
   }

   public int hashCode() {
      return super.hashCode() * 31 + this.matcher.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("isOverriddenFrom(");
      var1.append(this.matcher);
      var1.append(")");
      return var1.toString();
   }
}
