package org.mockito.internal.matchers;

import java.io.Serializable;
import java.util.Objects;
import org.mockito.ArgumentMatcher;
import org.mockito.ArgumentMatcher$-CC;

public class EqualsWithDelta implements ArgumentMatcher<Number>, Serializable {
   private final Number delta;
   private final Number wanted;

   public EqualsWithDelta(Number var1, Number var2) {
      this.wanted = var1;
      this.delta = var2;
   }

   public boolean matches(Number var1) {
      Number var5 = this.wanted;
      boolean var4 = true;
      boolean var2;
      if (var5 == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      boolean var3;
      if (var1 == null) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var2 ^ var3) {
         return false;
      } else if (Objects.equals(var5, var1)) {
         return true;
      } else {
         if (!(this.wanted.doubleValue() - this.delta.doubleValue() <= var1.doubleValue()) || !(var1.doubleValue() <= this.wanted.doubleValue() + this.delta.doubleValue())) {
            var4 = false;
         }

         return var4;
      }
   }

   public String toString() {
      Number var2 = this.wanted;
      Number var3 = this.delta;
      StringBuilder var1 = new StringBuilder();
      var1.append("eq(");
      var1.append(var2);
      var1.append(", ");
      var1.append(var3);
      var1.append(")");
      return var1.toString();
   }

   // $FF: synthetic method
   public Class type() {
      return ArgumentMatcher$-CC.$default$type(this);
   }
}
