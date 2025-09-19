package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class CapturedTypeApproximationKt {
   public static final ApproximationBounds<KotlinType> approximateCapturedTypes(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "type");
      if (FlexibleTypesKt.isFlexible(var0)) {
         ApproximationBounds var17 = approximateCapturedTypes((KotlinType)FlexibleTypesKt.lowerIfFlexible(var0));
         ApproximationBounds var16 = approximateCapturedTypes((KotlinType)FlexibleTypesKt.upperIfFlexible(var0));
         return new ApproximationBounds(TypeWithEnhancementKt.inheritEnhancement(KotlinTypeFactory.flexibleType(FlexibleTypesKt.lowerIfFlexible((KotlinType)var17.getLower()), FlexibleTypesKt.upperIfFlexible((KotlinType)var16.getLower())), var0), TypeWithEnhancementKt.inheritEnhancement(KotlinTypeFactory.flexibleType(FlexibleTypesKt.lowerIfFlexible((KotlinType)var17.getUpper()), FlexibleTypesKt.upperIfFlexible((KotlinType)var16.getUpper())), var0));
      } else {
         TypeConstructor var6 = var0.getConstructor();
         KotlinType var13;
         if (CapturedTypeConstructorKt.isCaptured(var0)) {
            Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            TypeProjection var14 = ((CapturedTypeConstructor)var6).getProjection();
            var13 = var14.getType();
            Intrinsics.checkNotNullExpressionValue(var13, "typeProjection.type");
            var13 = approximateCapturedTypes$makeNullableIfNeeded(var13, var0);
            Variance var19 = var14.getProjectionKind();
            int var11 = CapturedTypeApproximationKt.WhenMappings.$EnumSwitchMapping$0[var19.ordinal()];
            ApproximationBounds var8;
            if (var11 != 2) {
               if (var11 != 3) {
                  StringBuilder var9 = new StringBuilder();
                  var9.append("Only nontrivial projections should have been captured, not: ");
                  var9.append(var14);
                  throw new AssertionError(var9.toString());
               }

               SimpleType var15 = TypeUtilsKt.getBuiltIns(var0).getNothingType();
               Intrinsics.checkNotNullExpressionValue(var15, "type.builtIns.nothingType");
               var8 = new ApproximationBounds(approximateCapturedTypes$makeNullableIfNeeded((KotlinType)var15, var0), var13);
            } else {
               SimpleType var10 = TypeUtilsKt.getBuiltIns(var0).getNullableAnyType();
               Intrinsics.checkNotNullExpressionValue(var10, "type.builtIns.nullableAnyType");
               var8 = new ApproximationBounds(var13, var10);
            }

            return var8;
         } else if (!var0.getArguments().isEmpty() && var0.getArguments().size() == var6.getParameters().size()) {
            ArrayList var3 = new ArrayList();
            ArrayList var4 = new ArrayList();
            Iterable var5 = (Iterable)var0.getArguments();
            List var20 = var6.getParameters();
            Intrinsics.checkNotNullExpressionValue(var20, "typeConstructor.parameters");
            Iterator var18 = CollectionsKt.zip(var5, (Iterable)var20).iterator();

            while(var18.hasNext()) {
               Pair var7 = (Pair)var18.next();
               TypeProjection var21 = (TypeProjection)var7.component1();
               TypeParameterDescriptor var23 = (TypeParameterDescriptor)var7.component2();
               Intrinsics.checkNotNullExpressionValue(var23, "typeParameter");
               TypeArgument var24 = toTypeArgument(var21, var23);
               if (var21.isStarProjection()) {
                  var3.add(var24);
                  var4.add(var24);
               } else {
                  ApproximationBounds var25 = approximateProjection(var24);
                  TypeArgument var22 = (TypeArgument)var25.component1();
                  var24 = (TypeArgument)var25.component2();
                  var3.add(var22);
                  var4.add(var24);
               }
            }

            boolean var1;
            label71: {
               var5 = (Iterable)var3;
               boolean var2 = var5 instanceof Collection;
               var1 = true;
               if (!var2 || !((Collection)var5).isEmpty()) {
                  var18 = var5.iterator();

                  while(var18.hasNext()) {
                     if (((TypeArgument)var18.next()).isConsistent() ^ true) {
                        break label71;
                     }
                  }
               }

               var1 = false;
            }

            if (var1) {
               SimpleType var12 = TypeUtilsKt.getBuiltIns(var0).getNothingType();
               Intrinsics.checkNotNullExpressionValue(var12, "type.builtIns.nothingType");
               var13 = (KotlinType)var12;
            } else {
               var13 = replaceTypeArguments(var0, (List)var3);
            }

            return new ApproximationBounds(var13, replaceTypeArguments(var0, (List)var4));
         } else {
            return new ApproximationBounds(var0, var0);
         }
      }
   }

   private static final KotlinType approximateCapturedTypes$makeNullableIfNeeded(KotlinType var0, KotlinType var1) {
      var0 = TypeUtils.makeNullableIfNeeded(var0, var1.isMarkedNullable());
      Intrinsics.checkNotNullExpressionValue(var0, "makeNullableIfNeeded(this, type.isMarkedNullable)");
      return var0;
   }

   public static final TypeProjection approximateCapturedTypesIfNecessary(TypeProjection var0, boolean var1) {
      if (var0 == null) {
         return null;
      } else if (var0.isStarProjection()) {
         return var0;
      } else {
         KotlinType var3 = var0.getType();
         Intrinsics.checkNotNullExpressionValue(var3, "typeProjection.type");
         if (!TypeUtils.contains(var3, (Function1)null.INSTANCE)) {
            return var0;
         } else {
            Variance var2 = var0.getProjectionKind();
            Intrinsics.checkNotNullExpressionValue(var2, "typeProjection.projectionKind");
            if (var2 == Variance.OUT_VARIANCE) {
               return (TypeProjection)(new TypeProjectionImpl(var2, (KotlinType)approximateCapturedTypes(var3).getUpper()));
            } else {
               return var1 ? (TypeProjection)(new TypeProjectionImpl(var2, (KotlinType)approximateCapturedTypes(var3).getLower())) : substituteCapturedTypesWithProjections(var0);
            }
         }
      }
   }

   private static final ApproximationBounds<TypeArgument> approximateProjection(TypeArgument var0) {
      ApproximationBounds var2 = approximateCapturedTypes(var0.getInProjection());
      KotlinType var1 = (KotlinType)var2.component1();
      KotlinType var3 = (KotlinType)var2.component2();
      ApproximationBounds var4 = approximateCapturedTypes(var0.getOutProjection());
      KotlinType var5 = (KotlinType)var4.component1();
      KotlinType var6 = (KotlinType)var4.component2();
      return new ApproximationBounds(new TypeArgument(var0.getTypeParameter(), var3, var5), new TypeArgument(var0.getTypeParameter(), var1, var6));
   }

   private static final KotlinType replaceTypeArguments(KotlinType var0, List<TypeArgument> var1) {
      var0.getArguments().size();
      var1.size();
      Iterable var2 = (Iterable)var1;
      Collection var3 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
      Iterator var4 = var2.iterator();

      while(var4.hasNext()) {
         var3.add(toTypeProjection((TypeArgument)var4.next()));
      }

      return TypeSubstitutionKt.replace$default(var0, (List)var3, (Annotations)null, (List)null, 6, (Object)null);
   }

   private static final TypeProjection substituteCapturedTypesWithProjections(TypeProjection var0) {
      TypeSubstitutor var1 = TypeSubstitutor.create((TypeSubstitution)(new TypeConstructorSubstitution() {
         public TypeProjection get(TypeConstructor var1) {
            Intrinsics.checkNotNullParameter(var1, "key");
            CapturedTypeConstructor var2;
            if (var1 instanceof CapturedTypeConstructor) {
               var2 = (CapturedTypeConstructor)var1;
            } else {
               var2 = null;
            }

            if (var2 == null) {
               return null;
            } else {
               return var2.getProjection().isStarProjection() ? (TypeProjection)(new TypeProjectionImpl(Variance.OUT_VARIANCE, var2.getProjection().getType())) : var2.getProjection();
            }
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var1, "create(object : TypeCons…ojection\n        }\n    })");
      return var1.substituteWithoutApproximation(var0);
   }

   private static final TypeArgument toTypeArgument(TypeProjection var0, TypeParameterDescriptor var1) {
      Variance var3 = TypeSubstitutor.combine(var1.getVariance(), var0);
      int var2 = CapturedTypeApproximationKt.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
      KotlinType var4;
      TypeArgument var5;
      KotlinType var7;
      if (var2 != 1) {
         SimpleType var6;
         if (var2 != 2) {
            if (var2 != 3) {
               throw new NoWhenBranchMatchedException();
            }

            var6 = DescriptorUtilsKt.getBuiltIns((DeclarationDescriptor)var1).getNothingType();
            Intrinsics.checkNotNullExpressionValue(var6, "typeParameter.builtIns.nothingType");
            var7 = (KotlinType)var6;
            var4 = var0.getType();
            Intrinsics.checkNotNullExpressionValue(var4, "type");
            var5 = new TypeArgument(var1, var7, var4);
         } else {
            var4 = var0.getType();
            Intrinsics.checkNotNullExpressionValue(var4, "type");
            var6 = DescriptorUtilsKt.getBuiltIns((DeclarationDescriptor)var1).getNullableAnyType();
            Intrinsics.checkNotNullExpressionValue(var6, "typeParameter.builtIns.nullableAnyType");
            var5 = new TypeArgument(var1, var4, (KotlinType)var6);
         }
      } else {
         var7 = var0.getType();
         Intrinsics.checkNotNullExpressionValue(var7, "type");
         var4 = var0.getType();
         Intrinsics.checkNotNullExpressionValue(var4, "type");
         var5 = new TypeArgument(var1, var7, var4);
      }

      return var5;
   }

   private static final TypeProjection toTypeProjection(TypeArgument var0) {
      var0.isConsistent();
      TypeProjection var1;
      if (!Intrinsics.areEqual(var0.getInProjection(), var0.getOutProjection()) && var0.getTypeParameter().getVariance() != Variance.IN_VARIANCE) {
         if (KotlinBuiltIns.isNothing(var0.getInProjection()) && var0.getTypeParameter().getVariance() != Variance.IN_VARIANCE) {
            var1 = (TypeProjection)(new TypeProjectionImpl(toTypeProjection$removeProjectionIfRedundant(var0, Variance.OUT_VARIANCE), var0.getOutProjection()));
         } else if (KotlinBuiltIns.isNullableAny(var0.getOutProjection())) {
            var1 = (TypeProjection)(new TypeProjectionImpl(toTypeProjection$removeProjectionIfRedundant(var0, Variance.IN_VARIANCE), var0.getInProjection()));
         } else {
            var1 = (TypeProjection)(new TypeProjectionImpl(toTypeProjection$removeProjectionIfRedundant(var0, Variance.OUT_VARIANCE), var0.getOutProjection()));
         }
      } else {
         var1 = (TypeProjection)(new TypeProjectionImpl(var0.getInProjection()));
      }

      return var1;
   }

   private static final Variance toTypeProjection$removeProjectionIfRedundant(TypeArgument var0, Variance var1) {
      Variance var2 = var1;
      if (var1 == var0.getTypeParameter().getVariance()) {
         var2 = Variance.INVARIANT;
      }

      return var2;
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[Variance.values().length];
         var0[Variance.INVARIANT.ordinal()] = 1;
         var0[Variance.IN_VARIANCE.ordinal()] = 2;
         var0[Variance.OUT_VARIANCE.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
