package net.bytebuddy.matcher;

import java.util.Iterator;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class CollectionItemMatcher<T> extends ElementMatcher.Junction.ForNonNullValues<Iterable<? extends T>> {
   private final ElementMatcher<? super T> matcher;

   public CollectionItemMatcher(ElementMatcher<? super T> var1) {
      this.matcher = var1;
   }

   protected boolean doMatch(Iterable<? extends T> var1) {
      Iterator var2 = var1.iterator();

      Object var3;
      do {
         if (!var2.hasNext()) {
            return false;
         }

         var3 = var2.next();
      } while(!this.matcher.matches(var3));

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
         return this.matcher.equals(((CollectionItemMatcher)var1).matcher);
      }
   }

   public int hashCode() {
      return super.hashCode() * 31 + this.matcher.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("whereOne(");
      var1.append(this.matcher);
      var1.append(")");
      return var1.toString();
   }
}
