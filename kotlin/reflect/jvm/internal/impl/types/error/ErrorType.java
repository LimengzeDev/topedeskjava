package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class ErrorType extends SimpleType {
   private final List<TypeProjection> arguments;
   private final TypeConstructor constructor;
   private final String debugMessage;
   private final String[] formatParams;
   private final boolean isMarkedNullable;
   private final ErrorTypeKind kind;
   private final MemberScope memberScope;

   public ErrorType(TypeConstructor var1, MemberScope var2, ErrorTypeKind var3, List<? extends TypeProjection> var4, boolean var5, String... var6) {
      Intrinsics.checkNotNullParameter(var1, "constructor");
      Intrinsics.checkNotNullParameter(var2, "memberScope");
      Intrinsics.checkNotNullParameter(var3, "kind");
      Intrinsics.checkNotNullParameter(var4, "arguments");
      Intrinsics.checkNotNullParameter(var6, "formatParams");
      super();
      this.constructor = var1;
      this.memberScope = var2;
      this.kind = var3;
      this.arguments = var4;
      this.isMarkedNullable = var5;
      this.formatParams = var6;
      StringCompanionObject var7 = StringCompanionObject.INSTANCE;
      String var8 = var3.getDebugMessage();
      Object[] var9 = Arrays.copyOf(var6, var6.length);
      var8 = String.format(var8, Arrays.copyOf(var9, var9.length));
      Intrinsics.checkNotNullExpressionValue(var8, "format(format, *args)");
      this.debugMessage = var8;
   }

   // $FF: synthetic method
   public ErrorType(TypeConstructor var1, MemberScope var2, ErrorTypeKind var3, List var4, boolean var5, String[] var6, int var7, DefaultConstructorMarker var8) {
      if ((var7 & 8) != 0) {
         var4 = CollectionsKt.emptyList();
      }

      if ((var7 & 16) != 0) {
         var5 = false;
      }

      this(var1, var2, var3, var4, var5, var6);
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

   public final String getDebugMessage() {
      return this.debugMessage;
   }

   public final ErrorTypeKind getKind() {
      return this.kind;
   }

   public MemberScope getMemberScope() {
      return this.memberScope;
   }

   public boolean isMarkedNullable() {
      return this.isMarkedNullable;
   }

   public SimpleType makeNullableAsSpecified(boolean var1) {
      TypeConstructor var6 = this.getConstructor();
      MemberScope var4 = this.getMemberScope();
      ErrorTypeKind var2 = this.kind;
      List var5 = this.getArguments();
      String[] var3 = this.formatParams;
      return (SimpleType)(new ErrorType(var6, var4, var2, var5, var1, (String[])Arrays.copyOf(var3, var3.length)));
   }

   public ErrorType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return this;
   }

   public SimpleType replaceAttributes(TypeAttributes var1) {
      Intrinsics.checkNotNullParameter(var1, "newAttributes");
      return (SimpleType)this;
   }
}
