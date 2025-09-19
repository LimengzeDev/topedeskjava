package net.bytebuddy.matcher;

import java.util.Iterator;
import java.util.Set;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class StringSetMatcher extends ElementMatcher.Junction.ForNonNullValues<String> {
   private final Set<String> values;

   public StringSetMatcher(Set<String> var1) {
      this.values = var1;
   }

   protected boolean doMatch(String var1) {
      return this.values.contains(var1);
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
         return this.values.equals(((StringSetMatcher)var1).values);
      }
   }

   public int hashCode() {
      return super.hashCode() * 31 + this.values.hashCode();
   }

   public String toString() {
      StringBuilder var3 = new StringBuilder();
      var3.append("in(");
      Iterator var4 = this.values.iterator();

      String var2;
      for(boolean var1 = true; var4.hasNext(); var3.append(var2)) {
         var2 = (String)var4.next();
         if (var1) {
            var1 = false;
         } else {
            var3.append(", ");
         }
      }

      var3.append(")");
      return var3.toString();
   }
}
