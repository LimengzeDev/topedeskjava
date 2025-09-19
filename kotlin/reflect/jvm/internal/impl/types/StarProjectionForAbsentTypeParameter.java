package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class StarProjectionForAbsentTypeParameter extends TypeProjectionBase {
   private final KotlinType nullableAnyType;

   public StarProjectionForAbsentTypeParameter(KotlinBuiltIns var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinBuiltIns");
      super();
      SimpleType var2 = var1.getNullableAnyType();
      Intrinsics.checkNotNullExpressionValue(var2, "kotlinBuiltIns.nullableAnyType");
      this.nullableAnyType = (KotlinType)var2;
   }

   public Variance getProjectionKind() {
      return Variance.OUT_VARIANCE;
   }

   public KotlinType getType() {
      return this.nullableAnyType;
   }

   public boolean isStarProjection() {
      return true;
   }

   public TypeProjection refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return (TypeProjection)this;
   }
}
