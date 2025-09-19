package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;

public final class CapturedTypeConstructorImpl implements CapturedTypeConstructor {
   private NewCapturedTypeConstructor newTypeConstructor;
   private final TypeProjection projection;

   public CapturedTypeConstructorImpl(TypeProjection var1) {
      Intrinsics.checkNotNullParameter(var1, "projection");
      super();
      this.projection = var1;
      this.getProjection().getProjectionKind();
      Variance var2 = Variance.INVARIANT;
   }

   public KotlinBuiltIns getBuiltIns() {
      KotlinBuiltIns var1 = this.getProjection().getType().getConstructor().getBuiltIns();
      Intrinsics.checkNotNullExpressionValue(var1, "projection.type.constructor.builtIns");
      return var1;
   }

   public Void getDeclarationDescriptor() {
      return null;
   }

   public final NewCapturedTypeConstructor getNewTypeConstructor() {
      return this.newTypeConstructor;
   }

   public List<TypeParameterDescriptor> getParameters() {
      return CollectionsKt.emptyList();
   }

   public TypeProjection getProjection() {
      return this.projection;
   }

   public Collection<KotlinType> getSupertypes() {
      KotlinType var1;
      if (this.getProjection().getProjectionKind() == Variance.OUT_VARIANCE) {
         var1 = this.getProjection().getType();
      } else {
         var1 = (KotlinType)this.getBuiltIns().getNullableAnyType();
      }

      Intrinsics.checkNotNullExpressionValue(var1, "if (projection.projectio… builtIns.nullableAnyType");
      return (Collection)CollectionsKt.listOf(var1);
   }

   public boolean isDenotable() {
      return false;
   }

   public CapturedTypeConstructorImpl refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      TypeProjection var2 = this.getProjection().refine(var1);
      Intrinsics.checkNotNullExpressionValue(var2, "projection.refine(kotlinTypeRefiner)");
      return new CapturedTypeConstructorImpl(var2);
   }

   public final void setNewTypeConstructor(NewCapturedTypeConstructor var1) {
      this.newTypeConstructor = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("CapturedTypeConstructor(");
      var1.append(this.getProjection());
      var1.append(')');
      return var1.toString();
   }
}
