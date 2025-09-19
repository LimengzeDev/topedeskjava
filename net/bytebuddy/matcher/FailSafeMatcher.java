package net.bytebuddy.matcher;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class FailSafeMatcher<T> extends ElementMatcher.Junction.AbstractBase<T> {
   private final boolean fallback;
   private final ElementMatcher<? super T> matcher;

   public FailSafeMatcher(ElementMatcher<? super T> var1, boolean var2) {
      this.matcher = var1;
      this.fallback = var2;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         boolean var2 = this.fallback;
         FailSafeMatcher var3 = (FailSafeMatcher)var1;
         if (var2 != var3.fallback) {
            return false;
         } else {
            return this.matcher.equals(var3.matcher);
         }
      }
   }

   public int hashCode() {
      return (this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.fallback;
   }

   public boolean matches(@MaybeNull T var1) {
      try {
         boolean var2 = this.matcher.matches(var1);
         return var2;
      } catch (Exception var3) {
         return this.fallback;
      }
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("failSafe(try(");
      var1.append(this.matcher);
      var1.append(") or ");
      var1.append(this.fallback);
      var1.append(")");
      return var1.toString();
   }
}
