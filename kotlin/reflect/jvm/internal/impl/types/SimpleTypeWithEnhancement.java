package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

public final class SimpleTypeWithEnhancement extends DelegatingSimpleType implements TypeWithEnhancement {
   private final SimpleType delegate;
   private final KotlinType enhancement;

   public SimpleTypeWithEnhancement(SimpleType var1, KotlinType var2) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      Intrinsics.checkNotNullParameter(var2, "enhancement");
      super();
      this.delegate = var1;
      this.enhancement = var2;
   }

   protected SimpleType getDelegate() {
      return this.delegate;
   }

   public KotlinType getEnhancement() {
      return this.enhancement;
   }

   public SimpleType getOrigin() {
      return this.getDelegate();
   }

   public SimpleType makeNullableAsSpecified(boolean var1) {
      UnwrappedType var2 = TypeWithEnhancementKt.wrapEnhancement((UnwrappedType)this.getOrigin().makeNullableAsSpecified(var1), (KotlinType)this.getEnhancement().unwrap().makeNullableAsSpecified(var1));
      Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
      return (SimpleType)var2;
   }

   public SimpleTypeWithEnhancement refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      KotlinType var2 = var1.refineType((KotlinTypeMarker)this.getDelegate());
      Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
      return new SimpleTypeWithEnhancement((SimpleType)var2, var1.refineType((KotlinTypeMarker)this.getEnhancement()));
   }

   public SimpleType replaceAttributes(TypeAttributes var1) {
      Intrinsics.checkNotNullParameter(var1, "newAttributes");
      UnwrappedType var2 = TypeWithEnhancementKt.wrapEnhancement((UnwrappedType)this.getOrigin().replaceAttributes(var1), this.getEnhancement());
      Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
      return (SimpleType)var2;
   }

   public SimpleTypeWithEnhancement replaceDelegate(SimpleType var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      return new SimpleTypeWithEnhancement(var1, this.getEnhancement());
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
