package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.DynamicTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class DynamicType extends FlexibleType implements DynamicTypeMarker {
   private final TypeAttributes attributes;

   public DynamicType(KotlinBuiltIns var1, TypeAttributes var2) {
      Intrinsics.checkNotNullParameter(var1, "builtIns");
      Intrinsics.checkNotNullParameter(var2, "attributes");
      SimpleType var3 = var1.getNothingType();
      Intrinsics.checkNotNullExpressionValue(var3, "builtIns.nothingType");
      SimpleType var4 = var1.getNullableAnyType();
      Intrinsics.checkNotNullExpressionValue(var4, "builtIns.nullableAnyType");
      super(var3, var4);
      this.attributes = var2;
   }

   public TypeAttributes getAttributes() {
      return this.attributes;
   }

   public SimpleType getDelegate() {
      return this.getUpperBound();
   }

   public boolean isMarkedNullable() {
      return false;
   }

   public DynamicType makeNullableAsSpecified(boolean var1) {
      return this;
   }

   public DynamicType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return this;
   }

   public String render(DescriptorRenderer var1, DescriptorRendererOptions var2) {
      Intrinsics.checkNotNullParameter(var1, "renderer");
      Intrinsics.checkNotNullParameter(var2, "options");
      return "dynamic";
   }

   public DynamicType replaceAttributes(TypeAttributes var1) {
      Intrinsics.checkNotNullParameter(var1, "newAttributes");
      return new DynamicType(TypeUtilsKt.getBuiltIns((KotlinType)this.getDelegate()), var1);
   }
}
