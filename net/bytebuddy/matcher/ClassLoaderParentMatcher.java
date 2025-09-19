package net.bytebuddy.matcher;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class ClassLoaderParentMatcher<T extends ClassLoader> extends ElementMatcher.Junction.AbstractBase<T> {
   @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
   @MaybeNull
   private final ClassLoader classLoader;

   public ClassLoaderParentMatcher(@MaybeNull ClassLoader var1) {
      this.classLoader = var1;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         ClassLoader var2 = this.classLoader;
         ClassLoader var3 = ((ClassLoaderParentMatcher)var1).classLoader;
         if (var3 != null) {
            if (var2 == null) {
               return false;
            }

            if (!var2.equals(var3)) {
               return false;
            }
         } else if (var2 != null) {
            return false;
         }

         return true;
      }
   }

   public int hashCode() {
      int var2 = this.getClass().hashCode() * 31;
      ClassLoader var3 = this.classLoader;
      int var1 = var2;
      if (var3 != null) {
         var1 = var2 + var3.hashCode();
      }

      return var1;
   }

   public boolean matches(@MaybeNull T var1) {
      ClassLoader var3 = this.classLoader;

      while(true) {
         boolean var2 = true;
         if (var3 == null) {
            if (var1 != null) {
               var2 = false;
            }

            return var2;
         }

         if (var3 == var1) {
            return true;
         }

         var3 = var3.getParent();
      }
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("isParentOf(");
      var1.append(this.classLoader);
      var1.append(')');
      return var1.toString();
   }
}
