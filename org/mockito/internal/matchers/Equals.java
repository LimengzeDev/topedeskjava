package org.mockito.internal.matchers;

import java.io.Serializable;
import org.mockito.ArgumentMatcher;
import org.mockito.ArgumentMatcher$-CC;
import org.mockito.internal.matchers.text.ValuePrinter;

public class Equals implements ArgumentMatcher<Object>, ContainsExtraTypeInfo, Serializable {
   private final Object wanted;

   public Equals(Object var1) {
      this.wanted = var1;
   }

   private String describe(Object var1) {
      return ValuePrinter.print(var1);
   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof Equals;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         Equals var4 = (Equals)var1;
         var1 = this.wanted;
         if (var1 != null || var4.wanted != null) {
            var2 = var3;
            if (var1 == null) {
               return var2;
            }

            var2 = var3;
            if (!var1.equals(var4.wanted)) {
               return var2;
            }
         }

         var2 = true;
         return var2;
      }
   }

   public final Object getWanted() {
      return this.wanted;
   }

   public int hashCode() {
      return 1;
   }

   public boolean matches(Object var1) {
      return Equality.areEqual(this.wanted, var1);
   }

   public String toString() {
      return this.describe(this.wanted);
   }

   public String toStringWithType(String var1) {
      String var2 = this.describe(this.wanted);
      StringBuilder var3 = new StringBuilder();
      var3.append("(");
      var3.append(var1);
      var3.append(") ");
      var3.append(var2);
      return var3.toString();
   }

   public Class<?> type() {
      Object var1 = this.wanted;
      Class var2;
      if (var1 != null) {
         var2 = var1.getClass();
      } else {
         var2 = ArgumentMatcher$-CC.$default$type(this);
      }

      return var2;
   }

   public boolean typeMatches(Object var1) {
      boolean var2;
      if (this.wanted != null && var1 != null && var1.getClass() == this.wanted.getClass()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
}
