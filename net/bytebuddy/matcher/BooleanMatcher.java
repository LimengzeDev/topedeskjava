package net.bytebuddy.matcher;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class BooleanMatcher<T> extends ElementMatcher.Junction.AbstractBase<T> {
   private static final BooleanMatcher<?> FALSE = new BooleanMatcher(false);
   private static final BooleanMatcher<?> TRUE = new BooleanMatcher(true);
   protected final boolean matches;

   public BooleanMatcher(boolean var1) {
      this.matches = var1;
   }

   public static <T> ElementMatcher.Junction<T> of(boolean var0) {
      BooleanMatcher var1;
      if (var0) {
         var1 = TRUE;
      } else {
         var1 = FALSE;
      }

      return var1;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         return this.matches == ((BooleanMatcher)var1).matches;
      }
   }

   public int hashCode() {
      return this.getClass().hashCode() * 31 + this.matches;
   }

   public boolean matches(@MaybeNull T var1) {
      return this.matches;
   }

   public String toString() {
      return Boolean.toString(this.matches);
   }
}
