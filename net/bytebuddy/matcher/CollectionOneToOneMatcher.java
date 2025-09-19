package net.bytebuddy.matcher;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class CollectionOneToOneMatcher<T> extends ElementMatcher.Junction.ForNonNullValues<Iterable<? extends T>> {
   private final List<? extends ElementMatcher<? super T>> matchers;

   public CollectionOneToOneMatcher(List<? extends ElementMatcher<? super T>> var1) {
      this.matchers = var1;
   }

   protected boolean doMatch(Iterable<? extends T> var1) {
      if (var1 instanceof Collection && ((Collection)var1).size() != this.matchers.size()) {
         return false;
      } else {
         Iterator var2 = this.matchers.iterator();
         Iterator var3 = var1.iterator();

         Object var4;
         do {
            if (!var3.hasNext()) {
               return true;
            }

            var4 = var3.next();
         } while(var2.hasNext() && ((ElementMatcher)var2.next()).matches(var4));

         return false;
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
         return this.matchers.equals(((CollectionOneToOneMatcher)var1).matchers);
      }
   }

   public int hashCode() {
      return super.hashCode() * 31 + this.matchers.hashCode();
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder("containing(");
      Iterator var4 = this.matchers.iterator();

      Object var3;
      for(boolean var1 = true; var4.hasNext(); var2.append(var3)) {
         var3 = var4.next();
         if (var1) {
            var1 = false;
         } else {
            var2.append(", ");
         }
      }

      var2.append(')');
      return var2.toString();
   }
}
