package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;

final class TypeArgument {
   private final KotlinType inProjection;
   private final KotlinType outProjection;
   private final TypeParameterDescriptor typeParameter;

   public TypeArgument(TypeParameterDescriptor var1, KotlinType var2, KotlinType var3) {
      Intrinsics.checkNotNullParameter(var1, "typeParameter");
      Intrinsics.checkNotNullParameter(var2, "inProjection");
      Intrinsics.checkNotNullParameter(var3, "outProjection");
      super();
      this.typeParameter = var1;
      this.inProjection = var2;
      this.outProjection = var3;
   }

   public final KotlinType getInProjection() {
      return this.inProjection;
   }

   public final KotlinType getOutProjection() {
      return this.outProjection;
   }

   public final TypeParameterDescriptor getTypeParameter() {
      return this.typeParameter;
   }

   public final boolean isConsistent() {
      return KotlinTypeChecker.DEFAULT.isSubtypeOf(this.inProjection, this.outProjection);
   }
}
