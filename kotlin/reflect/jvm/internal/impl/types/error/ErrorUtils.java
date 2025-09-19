package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;

public final class ErrorUtils {
   public static final ErrorUtils INSTANCE = new ErrorUtils();
   private static final ErrorClassDescriptor errorClass;
   private static final ModuleDescriptor errorModule;
   private static final PropertyDescriptor errorProperty;
   private static final Set<PropertyDescriptor> errorPropertyGroup;
   private static final KotlinType errorPropertyType;
   private static final KotlinType errorTypeForLoopInSupertypes;

   static {
      errorModule = (ModuleDescriptor)ErrorModuleDescriptor.INSTANCE;
      String var0 = String.format(ErrorEntity.ERROR_CLASS.getDebugText(), Arrays.copyOf(new Object[]{"unknown class"}, 1));
      Intrinsics.checkNotNullExpressionValue(var0, "format(this, *args)");
      Name var1 = Name.special(var0);
      Intrinsics.checkNotNullExpressionValue(var1, "special(ErrorEntity.ERRO….format(\"unknown class\"))");
      errorClass = new ErrorClassDescriptor(var1);
      errorTypeForLoopInSupertypes = (KotlinType)createErrorType(ErrorTypeKind.CYCLIC_SUPERTYPES);
      errorPropertyType = (KotlinType)createErrorType(ErrorTypeKind.ERROR_PROPERTY_TYPE);
      PropertyDescriptor var2 = (PropertyDescriptor)(new ErrorPropertyDescriptor());
      errorProperty = var2;
      errorPropertyGroup = SetsKt.setOf(var2);
   }

   private ErrorUtils() {
   }

   @JvmStatic
   public static final ErrorScope createErrorScope(ErrorScopeKind var0, boolean var1, String... var2) {
      Intrinsics.checkNotNullParameter(var0, "kind");
      Intrinsics.checkNotNullParameter(var2, "formatParams");
      ErrorScope var3;
      if (var1) {
         var3 = (ErrorScope)(new ThrowingScope(var0, (String[])Arrays.copyOf(var2, var2.length)));
      } else {
         var3 = new ErrorScope(var0, (String[])Arrays.copyOf(var2, var2.length));
      }

      return var3;
   }

   @JvmStatic
   public static final ErrorScope createErrorScope(ErrorScopeKind var0, String... var1) {
      Intrinsics.checkNotNullParameter(var0, "kind");
      Intrinsics.checkNotNullParameter(var1, "formatParams");
      return createErrorScope(var0, false, (String[])Arrays.copyOf(var1, var1.length));
   }

   @JvmStatic
   public static final ErrorType createErrorType(ErrorTypeKind var0, String... var1) {
      Intrinsics.checkNotNullParameter(var0, "kind");
      Intrinsics.checkNotNullParameter(var1, "formatParams");
      return INSTANCE.createErrorTypeWithArguments(var0, CollectionsKt.emptyList(), (String[])Arrays.copyOf(var1, var1.length));
   }

   @JvmStatic
   public static final boolean isError(DeclarationDescriptor var0) {
      boolean var1;
      if (var0 != null) {
         ErrorUtils var2 = INSTANCE;
         if (var2.isErrorClass(var0) || var2.isErrorClass(var0.getContainingDeclaration()) || var0 == errorModule) {
            var1 = true;
            return var1;
         }
      }

      var1 = false;
      return var1;
   }

   private final boolean isErrorClass(DeclarationDescriptor var1) {
      return var1 instanceof ErrorClassDescriptor;
   }

   @JvmStatic
   public static final boolean isUninferredTypeVariable(KotlinType var0) {
      boolean var2 = false;
      if (var0 == null) {
         return false;
      } else {
         TypeConstructor var3 = var0.getConstructor();
         boolean var1 = var2;
         if (var3 instanceof ErrorTypeConstructor) {
            var1 = var2;
            if (((ErrorTypeConstructor)var3).getKind() == ErrorTypeKind.UNINFERRED_TYPE_VARIABLE) {
               var1 = true;
            }
         }

         return var1;
      }
   }

   public final ErrorType createErrorType(ErrorTypeKind var1, TypeConstructor var2, String... var3) {
      Intrinsics.checkNotNullParameter(var1, "kind");
      Intrinsics.checkNotNullParameter(var2, "typeConstructor");
      Intrinsics.checkNotNullParameter(var3, "formatParams");
      return this.createErrorTypeWithArguments(var1, CollectionsKt.emptyList(), var2, (String[])Arrays.copyOf(var3, var3.length));
   }

   public final ErrorTypeConstructor createErrorTypeConstructor(ErrorTypeKind var1, String... var2) {
      Intrinsics.checkNotNullParameter(var1, "kind");
      Intrinsics.checkNotNullParameter(var2, "formatParams");
      return new ErrorTypeConstructor(var1, (String[])Arrays.copyOf(var2, var2.length));
   }

   public final ErrorType createErrorTypeWithArguments(ErrorTypeKind var1, List<? extends TypeProjection> var2, TypeConstructor var3, String... var4) {
      Intrinsics.checkNotNullParameter(var1, "kind");
      Intrinsics.checkNotNullParameter(var2, "arguments");
      Intrinsics.checkNotNullParameter(var3, "typeConstructor");
      Intrinsics.checkNotNullParameter(var4, "formatParams");
      return new ErrorType(var3, (MemberScope)createErrorScope(ErrorScopeKind.ERROR_TYPE_SCOPE, var3.toString()), var1, var2, false, (String[])Arrays.copyOf(var4, var4.length));
   }

   public final ErrorType createErrorTypeWithArguments(ErrorTypeKind var1, List<? extends TypeProjection> var2, String... var3) {
      Intrinsics.checkNotNullParameter(var1, "kind");
      Intrinsics.checkNotNullParameter(var2, "arguments");
      Intrinsics.checkNotNullParameter(var3, "formatParams");
      return this.createErrorTypeWithArguments(var1, var2, (TypeConstructor)this.createErrorTypeConstructor(var1, (String[])Arrays.copyOf(var3, var3.length)), (String[])Arrays.copyOf(var3, var3.length));
   }

   public final ErrorClassDescriptor getErrorClass() {
      return errorClass;
   }

   public final ModuleDescriptor getErrorModule() {
      return errorModule;
   }

   public final Set<PropertyDescriptor> getErrorPropertyGroup() {
      return errorPropertyGroup;
   }

   public final KotlinType getErrorPropertyType() {
      return errorPropertyType;
   }

   public final KotlinType getErrorTypeForLoopInSupertypes() {
      return errorTypeForLoopInSupertypes;
   }
}
