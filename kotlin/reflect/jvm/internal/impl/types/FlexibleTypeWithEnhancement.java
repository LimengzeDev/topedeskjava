package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

public final class FlexibleTypeWithEnhancement extends FlexibleType implements TypeWithEnhancement {
   private final KotlinType enhancement;
   private final FlexibleType origin;

   public FlexibleTypeWithEnhancement(FlexibleType var1, KotlinType var2) {
      Intrinsics.checkNotNullParameter(var1, "origin");
      Intrinsics.checkNotNullParameter(var2, "enhancement");
      super(var1.getLowerBound(), var1.getUpperBound());
      this.origin = var1;
      this.enhancement = var2;
   }

   public SimpleType getDelegate() {
      return this.getOrigin().getDelegate();
   }

   public KotlinType getEnhancement() {
      return this.enhancement;
   }

   public FlexibleType getOrigin() {
      return this.origin;
   }

   public UnwrappedType makeNullableAsSpecified(boolean var1) {
      return TypeWithEnhancementKt.wrapEnhancement(this.getOrigin().makeNullableAsSpecified(var1), (KotlinType)this.getEnhancement().unwrap().makeNullableAsSpecified(var1));
   }

   public FlexibleTypeWithEnhancement refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      KotlinType var2 = var1.refineType((KotlinTypeMarker)this.getOrigin());
      Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
      return new FlexibleTypeWithEnhancement((FlexibleType)var2, var1.refineType((KotlinTypeMarker)this.getEnhancement()));
   }

   public String render(DescriptorRenderer var1, DescriptorRendererOptions var2) {
      Intrinsics.checkNotNullParameter(var1, "renderer");
      Intrinsics.checkNotNullParameter(var2, "options");
      return var2.getEnhancedTypes() ? var1.renderType(this.getEnhancement()) : this.getOrigin().render(var1, var2);
   }

   public UnwrappedType replaceAttributes(TypeAttributes var1) {
      Intrinsics.checkNotNullParameter(var1, "newAttributes");
      return TypeWithEnhancementKt.wrapEnhancement(this.getOrigin().replaceAttributes(var1), this.getEnhancement());
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("[@EnhancedForWarnings(");
      var1.append(this.getEnhancement());
      var1.append(")] ");
      var1.append(this.getOrigin());
      return var1.toString();
   }
}
