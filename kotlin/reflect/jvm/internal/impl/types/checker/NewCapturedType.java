package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

public final class NewCapturedType extends SimpleType implements CapturedTypeMarker {
   private final TypeAttributes attributes;
   private final CaptureStatus captureStatus;
   private final NewCapturedTypeConstructor constructor;
   private final boolean isMarkedNullable;
   private final boolean isProjectionNotNull;
   private final UnwrappedType lowerType;

   public NewCapturedType(CaptureStatus var1, UnwrappedType var2, TypeProjection var3, TypeParameterDescriptor var4) {
      Intrinsics.checkNotNullParameter(var1, "captureStatus");
      Intrinsics.checkNotNullParameter(var3, "projection");
      Intrinsics.checkNotNullParameter(var4, "typeParameter");
      this(var1, new NewCapturedTypeConstructor(var3, (Function0)null, (NewCapturedTypeConstructor)null, var4, 6, (DefaultConstructorMarker)null), var2, (TypeAttributes)null, false, false, 56, (DefaultConstructorMarker)null);
   }

   public NewCapturedType(CaptureStatus var1, NewCapturedTypeConstructor var2, UnwrappedType var3, TypeAttributes var4, boolean var5, boolean var6) {
      Intrinsics.checkNotNullParameter(var1, "captureStatus");
      Intrinsics.checkNotNullParameter(var2, "constructor");
      Intrinsics.checkNotNullParameter(var4, "attributes");
      super();
      this.captureStatus = var1;
      this.constructor = var2;
      this.lowerType = var3;
      this.attributes = var4;
      this.isMarkedNullable = var5;
      this.isProjectionNotNull = var6;
   }

   // $FF: synthetic method
   public NewCapturedType(CaptureStatus var1, NewCapturedTypeConstructor var2, UnwrappedType var3, TypeAttributes var4, boolean var5, boolean var6, int var7, DefaultConstructorMarker var8) {
      if ((var7 & 8) != 0) {
         var4 = TypeAttributes.Companion.getEmpty();
      }

      if ((var7 & 16) != 0) {
         var5 = false;
      }

      if ((var7 & 32) != 0) {
         var6 = false;
      }

      this(var1, var2, var3, var4, var5, var6);
   }

   public List<TypeProjection> getArguments() {
      return CollectionsKt.emptyList();
   }

   public TypeAttributes getAttributes() {
      return this.attributes;
   }

   public final CaptureStatus getCaptureStatus() {
      return this.captureStatus;
   }

   public NewCapturedTypeConstructor getConstructor() {
      return this.constructor;
   }

   public final UnwrappedType getLowerType() {
      return this.lowerType;
   }

   public MemberScope getMemberScope() {
      return (MemberScope)ErrorUtils.createErrorScope(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true);
   }

   public boolean isMarkedNullable() {
      return this.isMarkedNullable;
   }

   public final boolean isProjectionNotNull() {
      return this.isProjectionNotNull;
   }

   public NewCapturedType makeNullableAsSpecified(boolean var1) {
      return new NewCapturedType(this.captureStatus, this.getConstructor(), this.lowerType, this.getAttributes(), var1, false, 32, (DefaultConstructorMarker)null);
   }

   public NewCapturedType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      CaptureStatus var3 = this.captureStatus;
      NewCapturedTypeConstructor var2 = this.getConstructor().refine(var1);
      UnwrappedType var4 = this.lowerType;
      UnwrappedType var5;
      if (var4 != null) {
         var5 = var1.refineType((KotlinTypeMarker)var4).unwrap();
      } else {
         var5 = null;
      }

      return new NewCapturedType(var3, var2, var5, this.getAttributes(), this.isMarkedNullable(), false, 32, (DefaultConstructorMarker)null);
   }

   public SimpleType replaceAttributes(TypeAttributes var1) {
      Intrinsics.checkNotNullParameter(var1, "newAttributes");
      return (SimpleType)(new NewCapturedType(this.captureStatus, this.getConstructor(), this.lowerType, var1, this.isMarkedNullable(), this.isProjectionNotNull));
   }
}
