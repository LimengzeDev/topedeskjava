package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;

public abstract class FlexibleType extends UnwrappedType implements FlexibleTypeMarker {
   private final SimpleType lowerBound;
   private final SimpleType upperBound;

   public FlexibleType(SimpleType var1, SimpleType var2) {
      Intrinsics.checkNotNullParameter(var1, "lowerBound");
      Intrinsics.checkNotNullParameter(var2, "upperBound");
      super((DefaultConstructorMarker)null);
      this.lowerBound = var1;
      this.upperBound = var2;
   }

   public List<TypeProjection> getArguments() {
      return this.getDelegate().getArguments();
   }

   public TypeAttributes getAttributes() {
      return this.getDelegate().getAttributes();
   }

   public TypeConstructor getConstructor() {
      return this.getDelegate().getConstructor();
   }

   public abstract SimpleType getDelegate();

   public final SimpleType getLowerBound() {
      return this.lowerBound;
   }

   public MemberScope getMemberScope() {
      return this.getDelegate().getMemberScope();
   }

   public final SimpleType getUpperBound() {
      return this.upperBound;
   }

   public boolean isMarkedNullable() {
      return this.getDelegate().isMarkedNullable();
   }

   public abstract String render(DescriptorRenderer var1, DescriptorRendererOptions var2);

   public String toString() {
      return DescriptorRenderer.DEBUG_TEXT.renderType((KotlinType)this);
   }
}
