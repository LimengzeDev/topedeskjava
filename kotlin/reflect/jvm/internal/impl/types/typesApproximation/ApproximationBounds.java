package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.internal.Intrinsics;

public final class ApproximationBounds<T> {
   private final T lower;
   private final T upper;

   public ApproximationBounds(T var1, T var2) {
      this.lower = var1;
      this.upper = var2;
   }

   public final T component1() {
      return this.lower;
   }

   public final T component2() {
      return this.upper;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ApproximationBounds)) {
         return false;
      } else {
         ApproximationBounds var2 = (ApproximationBounds)var1;
         if (!Intrinsics.areEqual(this.lower, var2.lower)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.upper, var2.upper);
         }
      }
   }

   public final T getLower() {
      return this.lower;
   }

   public final T getUpper() {
      return this.upper;
   }

   public int hashCode() {
      Object var3 = this.lower;
      int var2 = 0;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      var3 = this.upper;
      if (var3 != null) {
         var2 = var3.hashCode();
      }

      return var1 * 31 + var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ApproximationBounds(lower=");
      var1.append(this.lower);
      var1.append(", upper=");
      var1.append(this.upper);
      var1.append(')');
      return var1.toString();
   }
}
