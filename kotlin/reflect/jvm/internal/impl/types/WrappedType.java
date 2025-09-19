package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

public abstract class WrappedType extends KotlinType {
   public WrappedType() {
      super((DefaultConstructorMarker)null);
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

   protected abstract KotlinType getDelegate();

   public MemberScope getMemberScope() {
      return this.getDelegate().getMemberScope();
   }

   public boolean isComputed() {
      return true;
   }

   public boolean isMarkedNullable() {
      return this.getDelegate().isMarkedNullable();
   }

   public String toString() {
      String var1;
      if (this.isComputed()) {
         var1 = this.getDelegate().toString();
      } else {
         var1 = "<Not computed yet>";
      }

      return var1;
   }

   public final UnwrappedType unwrap() {
      KotlinType var1;
      for(var1 = this.getDelegate(); var1 instanceof WrappedType; var1 = ((WrappedType)var1).getDelegate()) {
      }

      Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
      return (UnwrappedType)var1;
   }
}
