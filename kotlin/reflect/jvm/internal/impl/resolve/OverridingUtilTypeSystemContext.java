package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.ClassicTypeCheckerStateKt;
import kotlin.reflect.jvm.internal.impl.types.checker.ClassicTypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DynamicTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.RawTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;

public final class OverridingUtilTypeSystemContext implements ClassicTypeSystemContext {
   private final Function2<KotlinType, KotlinType, Boolean> customSubtype;
   private final KotlinTypeChecker.TypeConstructorEquality equalityAxioms;
   private final KotlinTypePreparator kotlinTypePreparator;
   private final KotlinTypeRefiner kotlinTypeRefiner;
   private final Map<TypeConstructor, TypeConstructor> matchingTypeConstructors;

   public OverridingUtilTypeSystemContext(Map<TypeConstructor, ? extends TypeConstructor> var1, KotlinTypeChecker.TypeConstructorEquality var2, KotlinTypeRefiner var3, KotlinTypePreparator var4, Function2<? super KotlinType, ? super KotlinType, Boolean> var5) {
      Intrinsics.checkNotNullParameter(var2, "equalityAxioms");
      Intrinsics.checkNotNullParameter(var3, "kotlinTypeRefiner");
      Intrinsics.checkNotNullParameter(var4, "kotlinTypePreparator");
      super();
      this.matchingTypeConstructors = var1;
      this.equalityAxioms = var2;
      this.kotlinTypeRefiner = var3;
      this.kotlinTypePreparator = var4;
      this.customSubtype = var5;
   }

   private final boolean areEqualTypeConstructorsByAxioms(TypeConstructor var1, TypeConstructor var2) {
      boolean var3 = this.equalityAxioms.equals(var1, var2);
      boolean var4 = true;
      if (var3) {
         return true;
      } else {
         Map var5 = this.matchingTypeConstructors;
         if (var5 == null) {
            return false;
         } else {
            TypeConstructor var6 = (TypeConstructor)var5.get(var1);
            TypeConstructor var7 = (TypeConstructor)this.matchingTypeConstructors.get(var2);
            if (var6 != null) {
               var3 = var4;
               if (Intrinsics.areEqual(var6, var2)) {
                  return var3;
               }
            }

            if (var7 != null && Intrinsics.areEqual(var7, var1)) {
               var3 = var4;
            } else {
               var3 = false;
            }

            return var3;
         }
      }
   }

   public boolean areEqualTypeConstructors(TypeConstructorMarker var1, TypeConstructorMarker var2) {
      Intrinsics.checkNotNullParameter(var1, "c1");
      Intrinsics.checkNotNullParameter(var2, "c2");
      if (var1 instanceof TypeConstructor) {
         if (!(var2 instanceof TypeConstructor)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
         } else {
            boolean var3;
            if (!ClassicTypeSystemContext.DefaultImpls.areEqualTypeConstructors(this, var1, var2) && !this.areEqualTypeConstructorsByAxioms((TypeConstructor)var1, (TypeConstructor)var2)) {
               var3 = false;
            } else {
               var3 = true;
            }

            return var3;
         }
      } else {
         throw new IllegalArgumentException("Failed requirement.".toString());
      }
   }

   public int argumentsCount(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.argumentsCount(this, var1);
   }

   public TypeArgumentListMarker asArgumentList(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.asArgumentList(this, var1);
   }

   public CapturedTypeMarker asCapturedType(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.asCapturedType(this, var1);
   }

   public DefinitelyNotNullTypeMarker asDefinitelyNotNullType(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.asDefinitelyNotNullType(this, var1);
   }

   public DynamicTypeMarker asDynamicType(FlexibleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.asDynamicType(this, var1);
   }

   public FlexibleTypeMarker asFlexibleType(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.asFlexibleType(this, var1);
   }

   public RawTypeMarker asRawType(FlexibleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.asRawType(this, var1);
   }

   public SimpleTypeMarker asSimpleType(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.asSimpleType(this, var1);
   }

   public TypeArgumentMarker asTypeArgument(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.asTypeArgument(this, var1);
   }

   public SimpleTypeMarker captureFromArguments(SimpleTypeMarker var1, CaptureStatus var2) {
      return ClassicTypeSystemContext.DefaultImpls.captureFromArguments(this, var1, var2);
   }

   public CaptureStatus captureStatus(CapturedTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.captureStatus(this, var1);
   }

   public KotlinTypeMarker createFlexibleType(SimpleTypeMarker var1, SimpleTypeMarker var2) {
      return ClassicTypeSystemContext.DefaultImpls.createFlexibleType(this, var1, var2);
   }

   public List<SimpleTypeMarker> fastCorrespondingSupertypes(SimpleTypeMarker var1, TypeConstructorMarker var2) {
      return ClassicTypeSystemContext.DefaultImpls.fastCorrespondingSupertypes(this, var1, var2);
   }

   public TypeArgumentMarker get(TypeArgumentListMarker var1, int var2) {
      return ClassicTypeSystemContext.DefaultImpls.get(this, var1, var2);
   }

   public TypeArgumentMarker getArgument(KotlinTypeMarker var1, int var2) {
      return ClassicTypeSystemContext.DefaultImpls.getArgument(this, var1, var2);
   }

   public TypeArgumentMarker getArgumentOrNull(SimpleTypeMarker var1, int var2) {
      return ClassicTypeSystemContext.DefaultImpls.getArgumentOrNull(this, var1, var2);
   }

   public List<TypeArgumentMarker> getArguments(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getArguments(this, var1);
   }

   public FqNameUnsafe getClassFqNameUnsafe(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getClassFqNameUnsafe(this, var1);
   }

   public TypeParameterMarker getParameter(TypeConstructorMarker var1, int var2) {
      return ClassicTypeSystemContext.DefaultImpls.getParameter(this, var1, var2);
   }

   public List<TypeParameterMarker> getParameters(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getParameters(this, var1);
   }

   public PrimitiveType getPrimitiveArrayType(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getPrimitiveArrayType(this, var1);
   }

   public PrimitiveType getPrimitiveType(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getPrimitiveType(this, var1);
   }

   public KotlinTypeMarker getRepresentativeUpperBound(TypeParameterMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getRepresentativeUpperBound(this, var1);
   }

   public KotlinTypeMarker getType(TypeArgumentMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getType(this, var1);
   }

   public TypeParameterMarker getTypeParameter(TypeVariableTypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getTypeParameter(this, var1);
   }

   public TypeParameterMarker getTypeParameterClassifier(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getTypeParameterClassifier(this, var1);
   }

   public KotlinTypeMarker getUnsubstitutedUnderlyingType(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getUnsubstitutedUnderlyingType(this, var1);
   }

   public List<KotlinTypeMarker> getUpperBounds(TypeParameterMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getUpperBounds(this, var1);
   }

   public TypeVariance getVariance(TypeArgumentMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getVariance(this, (TypeArgumentMarker)var1);
   }

   public TypeVariance getVariance(TypeParameterMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getVariance(this, (TypeParameterMarker)var1);
   }

   public boolean hasAnnotation(KotlinTypeMarker var1, FqName var2) {
      return ClassicTypeSystemContext.DefaultImpls.hasAnnotation(this, var1, var2);
   }

   public boolean hasFlexibleNullability(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.hasFlexibleNullability(this, var1);
   }

   public boolean hasRecursiveBounds(TypeParameterMarker var1, TypeConstructorMarker var2) {
      return ClassicTypeSystemContext.DefaultImpls.hasRecursiveBounds(this, var1, var2);
   }

   public boolean identicalArguments(SimpleTypeMarker var1, SimpleTypeMarker var2) {
      return ClassicTypeSystemContext.DefaultImpls.identicalArguments(this, var1, var2);
   }

   public KotlinTypeMarker intersectTypes(List<? extends KotlinTypeMarker> var1) {
      return ClassicTypeSystemContext.DefaultImpls.intersectTypes(this, var1);
   }

   public boolean isAnyConstructor(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isAnyConstructor(this, var1);
   }

   public boolean isCapturedType(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isCapturedType(this, var1);
   }

   public boolean isClassType(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isClassType(this, var1);
   }

   public boolean isClassTypeConstructor(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isClassTypeConstructor(this, var1);
   }

   public boolean isCommonFinalClassConstructor(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isCommonFinalClassConstructor(this, var1);
   }

   public boolean isDefinitelyNotNullType(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isDefinitelyNotNullType(this, var1);
   }

   public boolean isDenotable(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isDenotable(this, var1);
   }

   public boolean isDynamic(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isDynamic(this, var1);
   }

   public boolean isError(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isError(this, var1);
   }

   public boolean isInlineClass(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isInlineClass(this, var1);
   }

   public boolean isIntegerLiteralType(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isIntegerLiteralType(this, var1);
   }

   public boolean isIntegerLiteralTypeConstructor(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isIntegerLiteralTypeConstructor(this, var1);
   }

   public boolean isIntersection(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isIntersection(this, var1);
   }

   public boolean isMarkedNullable(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isMarkedNullable(this, (KotlinTypeMarker)var1);
   }

   public boolean isMarkedNullable(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isMarkedNullable(this, (SimpleTypeMarker)var1);
   }

   public boolean isNotNullTypeParameter(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isNotNullTypeParameter(this, var1);
   }

   public boolean isNothing(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isNothing(this, var1);
   }

   public boolean isNothingConstructor(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isNothingConstructor(this, var1);
   }

   public boolean isNullableType(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isNullableType(this, var1);
   }

   public boolean isOldCapturedType(CapturedTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isOldCapturedType(this, var1);
   }

   public boolean isPrimitiveType(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isPrimitiveType(this, var1);
   }

   public boolean isProjectionNotNull(CapturedTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isProjectionNotNull(this, var1);
   }

   public boolean isSingleClassifierType(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isSingleClassifierType(this, var1);
   }

   public boolean isStarProjection(TypeArgumentMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isStarProjection(this, var1);
   }

   public boolean isStubType(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isStubType(this, var1);
   }

   public boolean isStubTypeForBuilderInference(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isStubTypeForBuilderInference(this, var1);
   }

   public boolean isTypeVariableType(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isTypeVariableType(this, var1);
   }

   public boolean isUnderKotlinPackage(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isUnderKotlinPackage(this, var1);
   }

   public SimpleTypeMarker lowerBound(FlexibleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.lowerBound(this, var1);
   }

   public SimpleTypeMarker lowerBoundIfFlexible(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.lowerBoundIfFlexible(this, var1);
   }

   public KotlinTypeMarker lowerType(CapturedTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.lowerType(this, var1);
   }

   public KotlinTypeMarker makeDefinitelyNotNullOrNotNull(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.makeDefinitelyNotNullOrNotNull(this, var1);
   }

   public KotlinTypeMarker makeNullable(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.makeNullable(this, var1);
   }

   public TypeCheckerState newTypeCheckerState(boolean var1, boolean var2) {
      if (this.customSubtype == null) {
         KotlinTypeRefiner var3 = this.kotlinTypeRefiner;
         KotlinTypePreparator var4 = this.kotlinTypePreparator;
         return ClassicTypeCheckerStateKt.createClassicTypeCheckerState(var1, var2, (ClassicTypeSystemContext)this, var4, var3);
      } else {
         return (TypeCheckerState)(new TypeCheckerState(var1, var2, this, this.kotlinTypePreparator, this.kotlinTypeRefiner) {
            final OverridingUtilTypeSystemContext this$0;

            {
               this.this$0 = var3;
            }

            public boolean customIsSubtypeOf(KotlinTypeMarker var1, KotlinTypeMarker var2) {
               Intrinsics.checkNotNullParameter(var1, "subType");
               Intrinsics.checkNotNullParameter(var2, "superType");
               if (var1 instanceof KotlinType) {
                  if (var2 instanceof KotlinType) {
                     return (Boolean)this.this$0.customSubtype.invoke(var1, var2);
                  } else {
                     throw new IllegalArgumentException("Failed requirement.".toString());
                  }
               } else {
                  throw new IllegalArgumentException("Failed requirement.".toString());
               }
            }
         });
      }
   }

   public SimpleTypeMarker original(DefinitelyNotNullTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.original(this, var1);
   }

   public int parametersCount(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.parametersCount(this, var1);
   }

   public Collection<KotlinTypeMarker> possibleIntegerTypes(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.possibleIntegerTypes(this, var1);
   }

   public TypeArgumentMarker projection(CapturedTypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.projection(this, var1);
   }

   public int size(TypeArgumentListMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.size(this, var1);
   }

   public TypeCheckerState.SupertypesPolicy substitutionSupertypePolicy(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.substitutionSupertypePolicy(this, var1);
   }

   public Collection<KotlinTypeMarker> supertypes(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.supertypes(this, var1);
   }

   public CapturedTypeConstructorMarker typeConstructor(CapturedTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.typeConstructor(this, (CapturedTypeMarker)var1);
   }

   public TypeConstructorMarker typeConstructor(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.typeConstructor(this, (KotlinTypeMarker)var1);
   }

   public TypeConstructorMarker typeConstructor(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.typeConstructor(this, (SimpleTypeMarker)var1);
   }

   public SimpleTypeMarker upperBound(FlexibleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.upperBound(this, var1);
   }

   public SimpleTypeMarker upperBoundIfFlexible(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.upperBoundIfFlexible(this, var1);
   }

   public KotlinTypeMarker withNullability(KotlinTypeMarker var1, boolean var2) {
      return ClassicTypeSystemContext.DefaultImpls.withNullability(this, (KotlinTypeMarker)var1, var2);
   }

   public SimpleTypeMarker withNullability(SimpleTypeMarker var1, boolean var2) {
      return ClassicTypeSystemContext.DefaultImpls.withNullability(this, (SimpleTypeMarker)var1, var2);
   }
}
