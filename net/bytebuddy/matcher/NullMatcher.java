package net.bytebuddy.matcher;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class NullMatcher<T> extends ElementMatcher.Junction.AbstractBase<T> {
   private static final NullMatcher<?> INSTANCE = new NullMatcher();

   public static <T> ElementMatcher.Junction<T> make() {
      return INSTANCE;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else {
         return this.getClass() == var1.getClass();
      }
   }

   public int hashCode() {
      return this.getClass().hashCode();
   }

   public boolean matches(@MaybeNull T var1) {
      boolean var2;
      if (var1 == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public String toString() {
      return "isNull()";
   }
}
