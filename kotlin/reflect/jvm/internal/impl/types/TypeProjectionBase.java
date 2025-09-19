package kotlin.reflect.jvm.internal.impl.types;

public abstract class TypeProjectionBase implements TypeProjection {
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof TypeProjection)) {
         return false;
      } else {
         TypeProjection var2 = (TypeProjection)var1;
         if (this.isStarProjection() != var2.isStarProjection()) {
            return false;
         } else if (this.getProjectionKind() != var2.getProjectionKind()) {
            return false;
         } else {
            return this.getType().equals(var2.getType());
         }
      }
   }

   public int hashCode() {
      int var2 = this.getProjectionKind().hashCode();
      int var1;
      if (TypeUtils.noExpectedType(this.getType())) {
         var1 = var2 * 31 + 19;
      } else {
         if (this.isStarProjection()) {
            var1 = 17;
         } else {
            var1 = this.getType().hashCode();
         }

         var1 += var2 * 31;
      }

      return var1;
   }

   public String toString() {
      if (this.isStarProjection()) {
         return "*";
      } else if (this.getProjectionKind() == Variance.INVARIANT) {
         return this.getType().toString();
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.getProjectionKind());
         var1.append(" ");
         var1.append(this.getType());
         return var1.toString();
      }
   }
}
