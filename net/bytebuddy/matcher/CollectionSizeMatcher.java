package net.bytebuddy.matcher;

import java.util.Collection;
import java.util.Iterator;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class CollectionSizeMatcher<T extends Iterable<?>> extends ElementMatcher.Junction.ForNonNullValues<T> {
   private final int size;

   public CollectionSizeMatcher(int var1) {
      this.size = var1;
   }

   protected boolean doMatch(T var1) {
      boolean var5 = var1 instanceof Collection;
      boolean var4 = true;
      boolean var3 = true;
      if (var5) {
         if (((Collection)var1).size() != this.size) {
            var3 = false;
         }

         return var3;
      } else {
         Iterator var6 = var1.iterator();

         int var2;
         for(var2 = 0; var6.hasNext(); ++var2) {
            var6.next();
         }

         if (var2 == this.size) {
            var3 = var4;
         } else {
            var3 = false;
         }

         return var3;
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
         return this.size == ((CollectionSizeMatcher)var1).size;
      }
   }

   public int hashCode() {
      return super.hashCode() * 31 + this.size;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ofSize(");
      var1.append(this.size);
      var1.append(')');
      return var1.toString();
   }
}
