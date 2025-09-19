package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

public abstract class AbstractStubType extends SimpleType {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final boolean isMarkedNullable;
   private final MemberScope memberScope;
   private final NewTypeVariableConstructor originalTypeVariable;

   public AbstractStubType(NewTypeVariableConstructor var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "originalTypeVariable");
      super();
      this.originalTypeVariable = var1;
      this.isMarkedNullable = var2;
      this.memberScope = (MemberScope)ErrorUtils.createErrorScope(ErrorScopeKind.STUB_TYPE_SCOPE, var1.toString());
   }

   public List<TypeProjection> getArguments() {
      return CollectionsKt.emptyList();
   }

   public TypeAttributes getAttributes() {
      return TypeAttributes.Companion.getEmpty();
   }

   public MemberScope getMemberScope() {
      return this.memberScope;
   }

   public final NewTypeVariableConstructor getOriginalTypeVariable() {
      return this.originalTypeVariable;
   }

   public boolean isMarkedNullable() {
      return this.isMarkedNullable;
   }

   public SimpleType makeNullableAsSpecified(boolean var1) {
      SimpleType var2;
      if (var1 == this.isMarkedNullable()) {
         var2 = (SimpleType)this;
      } else {
         var2 = (SimpleType)this.materialize(var1);
      }

      return var2;
   }

   public abstract AbstractStubType materialize(boolean var1);

   public AbstractStubType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return this;
   }

   public SimpleType replaceAttributes(TypeAttributes var1) {
      Intrinsics.checkNotNullParameter(var1, "newAttributes");
      return (SimpleType)this;
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
