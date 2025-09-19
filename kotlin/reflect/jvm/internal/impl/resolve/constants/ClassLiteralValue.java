package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

public final class ClassLiteralValue {
   private final int arrayNestedness;
   private final ClassId classId;

   public ClassLiteralValue(ClassId var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "classId");
      super();
      this.classId = var1;
      this.arrayNestedness = var2;
   }

   public final ClassId component1() {
      return this.classId;
   }

   public final int component2() {
      return this.arrayNestedness;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ClassLiteralValue)) {
         return false;
      } else {
         ClassLiteralValue var2 = (ClassLiteralValue)var1;
         if (!Intrinsics.areEqual(this.classId, var2.classId)) {
            return false;
         } else {
            return this.arrayNestedness == var2.arrayNestedness;
         }
      }
   }

   public final int getArrayNestedness() {
      return this.arrayNestedness;
   }

   public final ClassId getClassId() {
      return this.classId;
   }

   public int hashCode() {
      return this.classId.hashCode() * 31 + this.arrayNestedness;
   }

   public String toString() {
      StringBuilder var4 = new StringBuilder();
      int var3 = this.arrayNestedness;
      byte var2 = 0;

      int var1;
      for(var1 = 0; var1 < var3; ++var1) {
         var4.append("kotlin/Array<");
      }

      var4.append(this.classId);
      var3 = this.arrayNestedness;

      for(var1 = var2; var1 < var3; ++var1) {
         var4.append(">");
      }

      String var5 = var4.toString();
      Intrinsics.checkNotNullExpressionValue(var5, "StringBuilder().apply(builderAction).toString()");
      return var5;
   }
}
