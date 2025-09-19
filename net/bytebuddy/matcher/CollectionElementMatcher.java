package net.bytebuddy.matcher;

import java.util.Iterator;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class CollectionElementMatcher<T> extends ElementMatcher.Junction.ForNonNullValues<Iterable<? extends T>> {
   private final int index;
   private final ElementMatcher<? super T> matcher;

   public CollectionElementMatcher(int var1, ElementMatcher<? super T> var2) {
      this.index = var1;
      this.matcher = var2;
   }

   protected boolean doMatch(Iterable<? extends T> var1) {
      Iterator var5 = var1.iterator();
      boolean var4 = false;

      for(int var2 = 0; var2 < this.index; ++var2) {
         if (!var5.hasNext()) {
            return false;
         }

         var5.next();
      }

      boolean var3 = var4;
      if (var5.hasNext()) {
         var3 = var4;
         if (this.matcher.matches(var5.next())) {
            var3 = true;
         }
      }

      return var3;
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
         int var2 = this.index;
         CollectionElementMatcher var3 = (CollectionElementMatcher)var1;
         if (var2 != var3.index) {
            return false;
         } else {
            return this.matcher.equals(var3.matcher);
         }
      }
   }

   public int hashCode() {
      return (super.hashCode() * 31 + this.index) * 31 + this.matcher.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("with(");
      var1.append(this.index);
      var1.append(" matches ");
      var1.append(this.matcher);
      var1.append(")");
      return var1.toString();
   }
}
