package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;

public final class CapturedType extends SimpleType implements CapturedTypeMarker {
   private final TypeAttributes attributes;
   private final CapturedTypeConstructor constructor;
   private final boolean isMarkedNullable;
   private final TypeProjection typeProjection;

   public CapturedType(TypeProjection var1, CapturedTypeConstructor var2, boolean var3, TypeAttributes var4) {
      Intrinsics.checkNotNullParameter(var1, "typeProjection");
      Intrinsics.checkNotNullParameter(var2, "constructor");
      Intrinsics.checkNotNullParameter(var4, "attributes");
      super();
      this.typeProjection = var1;
      this.constructor = var2;
      this.isMarkedNullable = var3;
      this.attributes = var4;
   }

   // $FF: synthetic method
   public CapturedType(TypeProjection var1, CapturedTypeConstructor var2, boolean var3, TypeAttributes var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = (CapturedTypeConstructor)(new CapturedTypeConstructorImpl(var1));
      }

      if ((var5 & 4) != 0) {
         var3 = false;
      }

      if ((var5 & 8) != 0) {
         var4 = TypeAttributes.Companion.getEmpty();
      }

      this(var1, var2, var3, var4);
   }

   public List<TypeProjection> getArguments() {
      return CollectionsKt.emptyList();
   }

   public TypeAttributes getAttributes() {
      return this.attributes;
   }

   public CapturedTypeConstructor getConstructor() {
      return this.constructor;
   }

   public MemberScope getMemberScope() {
      return (MemberScope)ErrorUtils.createErrorScope(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true);
   }

   public boolean isMarkedNullable() {
      return this.isMarkedNullable;
   }

   public CapturedType makeNullableAsSpecified(boolean var1) {
      return var1 == this.isMarkedNullable() ? this : new CapturedType(this.typeProjection, this.getConstructor(), var1, this.getAttributes());
   }

   public CapturedType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      TypeProjection var2 = this.typeProjection.refine(var1);
      Intrinsics.checkNotNullExpressionValue(var2, "typeProjection.refine(kotlinTypeRefiner)");
      return new CapturedType(var2, this.getConstructor(), this.isMarkedNullable(), this.getAttributes());
   }

   public SimpleType replaceAttributes(TypeAttributes var1) {
      Intrinsics.checkNotNullParameter(var1, "newAttributes");
      return (SimpleType)(new CapturedType(this.typeProjection, this.getConstructor(), this.isMarkedNullable(), var1));
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("Captured(");
      var2.append(this.typeProjection);
      var2.append(')');
      String var1;
      if (this.isMarkedNullable()) {
         var1 = "?";
      } else {
         var1 = "";
      }

      var2.append(var1);
      return var2.toString();
   }
}
