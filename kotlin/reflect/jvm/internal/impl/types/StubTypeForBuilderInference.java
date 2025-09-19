package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import kotlin.reflect.jvm.internal.impl.types.model.StubTypeMarker;

public final class StubTypeForBuilderInference extends AbstractStubType implements StubTypeMarker {
   private final TypeConstructor constructor;
   private final MemberScope memberScope;

   public StubTypeForBuilderInference(NewTypeVariableConstructor var1, boolean var2, TypeConstructor var3) {
      Intrinsics.checkNotNullParameter(var1, "originalTypeVariable");
      Intrinsics.checkNotNullParameter(var3, "constructor");
      super(var1, var2);
      this.constructor = var3;
      this.memberScope = var1.getBuiltIns().getAnyType().getMemberScope();
   }

   public TypeConstructor getConstructor() {
      return this.constructor;
   }

   public MemberScope getMemberScope() {
      return this.memberScope;
   }

   public AbstractStubType materialize(boolean var1) {
      return (AbstractStubType)(new StubTypeForBuilderInference(this.getOriginalTypeVariable(), var1, this.getConstructor()));
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("Stub (BI): ");
      var2.append(this.getOriginalTypeVariable());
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
