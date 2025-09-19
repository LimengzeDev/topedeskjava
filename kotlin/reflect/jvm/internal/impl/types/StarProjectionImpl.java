package kotlin.reflect.jvm.internal.impl.types;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class StarProjectionImpl extends TypeProjectionBase {
   private final Lazy _type$delegate;
   private final TypeParameterDescriptor typeParameter;

   public StarProjectionImpl(TypeParameterDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "typeParameter");
      super();
      this.typeParameter = var1;
      this._type$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0)(new Function0<KotlinType>(this) {
         final StarProjectionImpl this$0;

         {
            this.this$0 = var1;
         }

         public final KotlinType invoke() {
            return StarProjectionImplKt.starProjectionType(this.this$0.typeParameter);
         }
      }));
   }

   private final KotlinType get_type() {
      return (KotlinType)this._type$delegate.getValue();
   }

   public Variance getProjectionKind() {
      return Variance.OUT_VARIANCE;
   }

   public KotlinType getType() {
      return this.get_type();
   }

   public boolean isStarProjection() {
      return true;
   }

   public TypeProjection refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return (TypeProjection)this;
   }
}
