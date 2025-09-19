package kotlin.reflect.jvm.internal.impl.types.model;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;

public interface TypeSystemContext extends TypeSystemOptimizationContext {
   boolean areEqualTypeConstructors(TypeConstructorMarker var1, TypeConstructorMarker var2);

   int argumentsCount(KotlinTypeMarker var1);

   TypeArgumentListMarker asArgumentList(SimpleTypeMarker var1);

   CapturedTypeMarker asCapturedType(SimpleTypeMarker var1);

   DefinitelyNotNullTypeMarker asDefinitelyNotNullType(SimpleTypeMarker var1);

   DynamicTypeMarker asDynamicType(FlexibleTypeMarker var1);

   FlexibleTypeMarker asFlexibleType(KotlinTypeMarker var1);

   RawTypeMarker asRawType(FlexibleTypeMarker var1);

   SimpleTypeMarker asSimpleType(KotlinTypeMarker var1);

   TypeArgumentMarker asTypeArgument(KotlinTypeMarker var1);

   SimpleTypeMarker captureFromArguments(SimpleTypeMarker var1, CaptureStatus var2);

   CaptureStatus captureStatus(CapturedTypeMarker var1);

   List<SimpleTypeMarker> fastCorrespondingSupertypes(SimpleTypeMarker var1, TypeConstructorMarker var2);

   TypeArgumentMarker get(TypeArgumentListMarker var1, int var2);

   TypeArgumentMarker getArgument(KotlinTypeMarker var1, int var2);

   TypeArgumentMarker getArgumentOrNull(SimpleTypeMarker var1, int var2);

   List<TypeArgumentMarker> getArguments(KotlinTypeMarker var1);

   TypeParameterMarker getParameter(TypeConstructorMarker var1, int var2);

   List<TypeParameterMarker> getParameters(TypeConstructorMarker var1);

   KotlinTypeMarker getType(TypeArgumentMarker var1);

   TypeParameterMarker getTypeParameter(TypeVariableTypeConstructorMarker var1);

   TypeParameterMarker getTypeParameterClassifier(TypeConstructorMarker var1);

   List<KotlinTypeMarker> getUpperBounds(TypeParameterMarker var1);

   TypeVariance getVariance(TypeArgumentMarker var1);

   TypeVariance getVariance(TypeParameterMarker var1);

   boolean hasFlexibleNullability(KotlinTypeMarker var1);

   boolean hasRecursiveBounds(TypeParameterMarker var1, TypeConstructorMarker var2);

   KotlinTypeMarker intersectTypes(List<? extends KotlinTypeMarker> var1);

   boolean isAnyConstructor(TypeConstructorMarker var1);

   boolean isCapturedType(KotlinTypeMarker var1);

   boolean isClassType(SimpleTypeMarker var1);

   boolean isClassTypeConstructor(TypeConstructorMarker var1);

   boolean isCommonFinalClassConstructor(TypeConstructorMarker var1);

   boolean isDefinitelyNotNullType(KotlinTypeMarker var1);

   boolean isDenotable(TypeConstructorMarker var1);

   boolean isDynamic(KotlinTypeMarker var1);

   boolean isError(KotlinTypeMarker var1);

   boolean isIntegerLiteralType(SimpleTypeMarker var1);

   boolean isIntegerLiteralTypeConstructor(TypeConstructorMarker var1);

   boolean isIntersection(TypeConstructorMarker var1);

   boolean isMarkedNullable(KotlinTypeMarker var1);

   boolean isMarkedNullable(SimpleTypeMarker var1);

   boolean isNotNullTypeParameter(KotlinTypeMarker var1);

   boolean isNothing(KotlinTypeMarker var1);

   boolean isNothingConstructor(TypeConstructorMarker var1);

   boolean isNullableType(KotlinTypeMarker var1);

   boolean isOldCapturedType(CapturedTypeMarker var1);

   boolean isPrimitiveType(SimpleTypeMarker var1);

   boolean isProjectionNotNull(CapturedTypeMarker var1);

   boolean isSingleClassifierType(SimpleTypeMarker var1);

   boolean isStarProjection(TypeArgumentMarker var1);

   boolean isStubType(SimpleTypeMarker var1);

   boolean isStubTypeForBuilderInference(SimpleTypeMarker var1);

   boolean isTypeVariableType(KotlinTypeMarker var1);

   SimpleTypeMarker lowerBound(FlexibleTypeMarker var1);

   SimpleTypeMarker lowerBoundIfFlexible(KotlinTypeMarker var1);

   KotlinTypeMarker lowerType(CapturedTypeMarker var1);

   KotlinTypeMarker makeDefinitelyNotNullOrNotNull(KotlinTypeMarker var1);

   SimpleTypeMarker original(DefinitelyNotNullTypeMarker var1);

   int parametersCount(TypeConstructorMarker var1);

   Collection<KotlinTypeMarker> possibleIntegerTypes(SimpleTypeMarker var1);

   TypeArgumentMarker projection(CapturedTypeConstructorMarker var1);

   int size(TypeArgumentListMarker var1);

   TypeCheckerState.SupertypesPolicy substitutionSupertypePolicy(SimpleTypeMarker var1);

   Collection<KotlinTypeMarker> supertypes(TypeConstructorMarker var1);

   CapturedTypeConstructorMarker typeConstructor(CapturedTypeMarker var1);

   TypeConstructorMarker typeConstructor(KotlinTypeMarker var1);

   TypeConstructorMarker typeConstructor(SimpleTypeMarker var1);

   SimpleTypeMarker upperBound(FlexibleTypeMarker var1);

   SimpleTypeMarker upperBoundIfFlexible(KotlinTypeMarker var1);

   KotlinTypeMarker withNullability(KotlinTypeMarker var1, boolean var2);

   SimpleTypeMarker withNullability(SimpleTypeMarker var1, boolean var2);

   public static final class DefaultImpls {
      public static List<SimpleTypeMarker> fastCorrespondingSupertypes(TypeSystemContext var0, SimpleTypeMarker var1, TypeConstructorMarker var2) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         Intrinsics.checkNotNullParameter(var2, "constructor");
         return null;
      }

      public static TypeArgumentMarker get(TypeSystemContext var0, TypeArgumentListMarker var1, int var2) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         TypeArgumentMarker var3;
         if (var1 instanceof SimpleTypeMarker) {
            var3 = var0.getArgument((KotlinTypeMarker)var1, var2);
         } else {
            if (!(var1 instanceof ArgumentList)) {
               StringBuilder var5 = new StringBuilder();
               var5.append("unknown type argument list type: ");
               var5.append(var1);
               var5.append(", ");
               var5.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
               throw new IllegalStateException(var5.toString().toString());
            }

            Object var4 = ((ArgumentList)var1).get(var2);
            Intrinsics.checkNotNullExpressionValue(var4, "get(index)");
            var3 = (TypeArgumentMarker)var4;
         }

         return var3;
      }

      public static TypeArgumentMarker getArgumentOrNull(TypeSystemContext var0, SimpleTypeMarker var1, int var2) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         boolean var4 = false;
         boolean var3 = var4;
         if (var2 >= 0) {
            var3 = var4;
            if (var2 < var0.argumentsCount((KotlinTypeMarker)var1)) {
               var3 = true;
            }
         }

         return var3 ? var0.getArgument((KotlinTypeMarker)var1, var2) : null;
      }

      public static boolean hasFlexibleNullability(TypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         boolean var2;
         if (var0.isMarkedNullable(var0.lowerBoundIfFlexible(var1)) != var0.isMarkedNullable(var0.upperBoundIfFlexible(var1))) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public static boolean isCapturedType(TypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         SimpleTypeMarker var4 = var0.asSimpleType(var1);
         CapturedTypeMarker var3;
         if (var4 != null) {
            var3 = var0.asCapturedType(var4);
         } else {
            var3 = null;
         }

         boolean var2;
         if (var3 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public static boolean isClassType(TypeSystemContext var0, SimpleTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         return var0.isClassTypeConstructor(var0.typeConstructor(var1));
      }

      public static boolean isDefinitelyNotNullType(TypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         SimpleTypeMarker var4 = var0.asSimpleType(var1);
         DefinitelyNotNullTypeMarker var3;
         if (var4 != null) {
            var3 = var0.asDefinitelyNotNullType(var4);
         } else {
            var3 = null;
         }

         boolean var2;
         if (var3 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public static boolean isDynamic(TypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         FlexibleTypeMarker var4 = var0.asFlexibleType(var1);
         DynamicTypeMarker var3;
         if (var4 != null) {
            var3 = var0.asDynamicType(var4);
         } else {
            var3 = null;
         }

         boolean var2;
         if (var3 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public static boolean isIntegerLiteralType(TypeSystemContext var0, SimpleTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         return var0.isIntegerLiteralTypeConstructor(var0.typeConstructor(var1));
      }

      public static boolean isMarkedNullable(TypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         boolean var2;
         if (var1 instanceof SimpleTypeMarker && var0.isMarkedNullable((SimpleTypeMarker)var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public static boolean isNothing(TypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         boolean var2;
         if (var0.isNothingConstructor(var0.typeConstructor(var1)) && !var0.isNullableType(var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public static SimpleTypeMarker lowerBoundIfFlexible(TypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         FlexibleTypeMarker var2 = var0.asFlexibleType(var1);
         SimpleTypeMarker var4;
         if (var2 != null) {
            SimpleTypeMarker var3 = var0.lowerBound(var2);
            var4 = var3;
            if (var3 != null) {
               return var4;
            }
         }

         var4 = var0.asSimpleType(var1);
         Intrinsics.checkNotNull(var4);
         return var4;
      }

      public static int size(TypeSystemContext var0, TypeArgumentListMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         int var2;
         if (var1 instanceof SimpleTypeMarker) {
            var2 = var0.argumentsCount((KotlinTypeMarker)var1);
         } else {
            if (!(var1 instanceof ArgumentList)) {
               StringBuilder var3 = new StringBuilder();
               var3.append("unknown type argument list type: ");
               var3.append(var1);
               var3.append(", ");
               var3.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
               throw new IllegalStateException(var3.toString().toString());
            }

            var2 = ((ArgumentList)var1).size();
         }

         return var2;
      }

      public static TypeConstructorMarker typeConstructor(TypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         SimpleTypeMarker var3 = var0.asSimpleType(var1);
         SimpleTypeMarker var2 = var3;
         if (var3 == null) {
            var2 = var0.lowerBoundIfFlexible(var1);
         }

         return var0.typeConstructor(var2);
      }

      public static SimpleTypeMarker upperBoundIfFlexible(TypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "$receiver");
         FlexibleTypeMarker var2 = var0.asFlexibleType(var1);
         SimpleTypeMarker var4;
         if (var2 != null) {
            SimpleTypeMarker var3 = var0.upperBound(var2);
            var4 = var3;
            if (var3 != null) {
               return var4;
            }
         }

         var4 = var0.asSimpleType(var1);
         Intrinsics.checkNotNull(var4);
         return var4;
      }
   }
}
