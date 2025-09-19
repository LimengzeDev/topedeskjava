package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

public abstract class DelegatingSimpleType extends SimpleType {
   public List<TypeProjection> getArguments() {
      return this.getDelegate().getArguments();
   }

   public TypeAttributes getAttributes() {
      return this.getDelegate().getAttributes();
   }

   public TypeConstructor getConstructor() {
      return this.getDelegate().getConstructor();
   }

   protected abstract SimpleType getDelegate();

   public MemberScope getMemberScope() {
      return this.getDelegate().getMemberScope();
   }

   public boolean isMarkedNullable() {
      return this.getDelegate().isMarkedNullable();
   }

   public SimpleType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      KotlinType var2 = var1.refineType((KotlinTypeMarker)this.getDelegate());
      Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
      return (SimpleType)this.replaceDelegate((SimpleType)var2);
   }

   public abstract DelegatingSimpleType replaceDelegate(SimpleType var1);
}
