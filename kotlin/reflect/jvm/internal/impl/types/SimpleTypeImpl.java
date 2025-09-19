package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScope;
import kotlin.reflect.jvm.internal.impl.types.error.ThrowingScope;

final class SimpleTypeImpl extends SimpleType {
   private final List<TypeProjection> arguments;
   private final TypeConstructor constructor;
   private final boolean isMarkedNullable;
   private final MemberScope memberScope;
   private final Function1<KotlinTypeRefiner, SimpleType> refinedTypeFactory;

   public SimpleTypeImpl(TypeConstructor var1, List<? extends TypeProjection> var2, boolean var3, MemberScope var4, Function1<? super KotlinTypeRefiner, ? extends SimpleType> var5) {
      Intrinsics.checkNotNullParameter(var1, "constructor");
      Intrinsics.checkNotNullParameter(var2, "arguments");
      Intrinsics.checkNotNullParameter(var4, "memberScope");
      Intrinsics.checkNotNullParameter(var5, "refinedTypeFactory");
      super();
      this.constructor = var1;
      this.arguments = var2;
      this.isMarkedNullable = var3;
      this.memberScope = var4;
      this.refinedTypeFactory = var5;
      if (this.getMemberScope() instanceof ErrorScope && !(this.getMemberScope() instanceof ThrowingScope)) {
         StringBuilder var6 = new StringBuilder();
         var6.append("SimpleTypeImpl should not be created for error type: ");
         var6.append(this.getMemberScope());
         var6.append('\n');
         var6.append(this.getConstructor());
         throw new IllegalStateException(var6.toString());
      }
   }

   public List<TypeProjection> getArguments() {
      return this.arguments;
   }

   public TypeAttributes getAttributes() {
      return TypeAttributes.Companion.getEmpty();
   }

   public TypeConstructor getConstructor() {
      return this.constructor;
   }

   public MemberScope getMemberScope() {
      return this.memberScope;
   }

   public boolean isMarkedNullable() {
      return this.isMarkedNullable;
   }

   public SimpleType makeNullableAsSpecified(boolean var1) {
      SimpleType var2;
      if (var1 == this.isMarkedNullable()) {
         var2 = (SimpleType)this;
      } else if (var1) {
         var2 = (SimpleType)(new NullableSimpleType((SimpleType)this));
      } else {
         var2 = (SimpleType)(new NotNullSimpleType((SimpleType)this));
      }

      return var2;
   }

   public SimpleType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      SimpleType var2 = (SimpleType)this.refinedTypeFactory.invoke(var1);
      SimpleType var3 = var2;
      if (var2 == null) {
         var3 = (SimpleType)this;
      }

      return var3;
   }

   public SimpleType replaceAttributes(TypeAttributes var1) {
      Intrinsics.checkNotNullParameter(var1, "newAttributes");
      SimpleType var2;
      if (var1.isEmpty()) {
         var2 = (SimpleType)this;
      } else {
         var2 = (SimpleType)(new SimpleTypeWithAttributes((SimpleType)this, var1));
      }

      return var2;
   }
}
