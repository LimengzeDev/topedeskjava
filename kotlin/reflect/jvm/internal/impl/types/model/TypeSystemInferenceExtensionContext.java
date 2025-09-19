package kotlin.reflect.jvm.internal.impl.types.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public interface TypeSystemInferenceExtensionContext extends TypeSystemCommonSuperTypesContext, TypeSystemContext {
   public static final class DefaultImpls {
      public static List<SimpleTypeMarker> fastCorrespondingSupertypes(TypeSystemInferenceExtensionContext var0, SimpleTypeMarker var1, TypeConstructorMarker var2) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         Intrinsics.checkNotNullParameter(var2, "constructor");
         return TypeSystemContext.DefaultImpls.fastCorrespondingSupertypes((TypeSystemContext)var0, var1, var2);
      }

      public static TypeArgumentMarker get(TypeSystemInferenceExtensionContext var0, TypeArgumentListMarker var1, int var2) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         return TypeSystemContext.DefaultImpls.get((TypeSystemContext)var0, var1, var2);
      }

      public static TypeArgumentMarker getArgumentOrNull(TypeSystemInferenceExtensionContext var0, SimpleTypeMarker var1, int var2) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         return TypeSystemContext.DefaultImpls.getArgumentOrNull((TypeSystemContext)var0, var1, var2);
      }

      public static boolean hasFlexibleNullability(TypeSystemInferenceExtensionContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         return TypeSystemContext.DefaultImpls.hasFlexibleNullability((TypeSystemContext)var0, var1);
      }

      public static boolean isCapturedType(TypeSystemInferenceExtensionContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         return TypeSystemContext.DefaultImpls.isCapturedType((TypeSystemContext)var0, var1);
      }

      public static boolean isClassType(TypeSystemInferenceExtensionContext var0, SimpleTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         return TypeSystemContext.DefaultImpls.isClassType((TypeSystemContext)var0, var1);
      }

      public static boolean isDefinitelyNotNullType(TypeSystemInferenceExtensionContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         return TypeSystemContext.DefaultImpls.isDefinitelyNotNullType((TypeSystemContext)var0, var1);
      }

      public static boolean isDynamic(TypeSystemInferenceExtensionContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         return TypeSystemContext.DefaultImpls.isDynamic((TypeSystemContext)var0, var1);
      }

      public static boolean isIntegerLiteralType(TypeSystemInferenceExtensionContext var0, SimpleTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         return TypeSystemContext.DefaultImpls.isIntegerLiteralType((TypeSystemContext)var0, var1);
      }

      public static boolean isMarkedNullable(TypeSystemInferenceExtensionContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         return TypeSystemContext.DefaultImpls.isMarkedNullable((TypeSystemContext)var0, var1);
      }

      public static boolean isNothing(TypeSystemInferenceExtensionContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         return TypeSystemContext.DefaultImpls.isNothing((TypeSystemContext)var0, var1);
      }

      public static SimpleTypeMarker lowerBoundIfFlexible(TypeSystemInferenceExtensionContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         return TypeSystemContext.DefaultImpls.lowerBoundIfFlexible((TypeSystemContext)var0, var1);
      }

      public static int size(TypeSystemInferenceExtensionContext var0, TypeArgumentListMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         return TypeSystemContext.DefaultImpls.size((TypeSystemContext)var0, var1);
      }

      public static TypeConstructorMarker typeConstructor(TypeSystemInferenceExtensionContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         return TypeSystemContext.DefaultImpls.typeConstructor((TypeSystemContext)var0, var1);
      }

      public static SimpleTypeMarker upperBoundIfFlexible(TypeSystemInferenceExtensionContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         return TypeSystemContext.DefaultImpls.upperBoundIfFlexible((TypeSystemContext)var0, var1);
      }
   }
}
