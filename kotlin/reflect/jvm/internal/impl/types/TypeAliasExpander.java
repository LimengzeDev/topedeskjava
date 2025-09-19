package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class TypeAliasExpander {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final TypeAliasExpander NON_REPORTING;
   private final TypeAliasExpansionReportStrategy reportStrategy;
   private final boolean shouldCheckBounds;

   static {
      NON_REPORTING = new TypeAliasExpander((TypeAliasExpansionReportStrategy)TypeAliasExpansionReportStrategy.DO_NOTHING.INSTANCE, false);
   }

   public TypeAliasExpander(TypeAliasExpansionReportStrategy var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "reportStrategy");
      super();
      this.reportStrategy = var1;
      this.shouldCheckBounds = var2;
   }

   private final void checkRepeatedAnnotations(Annotations var1, Annotations var2) {
      Iterable var3 = (Iterable)var1;
      Collection var4 = (Collection)(new HashSet());
      Iterator var7 = var3.iterator();

      while(var7.hasNext()) {
         var4.add(((AnnotationDescriptor)var7.next()).getFqName());
      }

      HashSet var5 = (HashSet)var4;
      var7 = var2.iterator();

      while(var7.hasNext()) {
         AnnotationDescriptor var6 = (AnnotationDescriptor)var7.next();
         if (var5.contains(var6.getFqName())) {
            this.reportStrategy.repeatedAnnotation(var6);
         }
      }

   }

   private final void checkTypeArgumentsSubstitution(KotlinType var1, KotlinType var2) {
      TypeSubstitutor var4 = TypeSubstitutor.create(var2);
      Intrinsics.checkNotNullExpressionValue(var4, "create(substitutedType)");
      Iterator var9 = ((Iterable)var2.getArguments()).iterator();

      for(int var3 = 0; var9.hasNext(); ++var3) {
         Object var5 = var9.next();
         if (var3 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         TypeProjection var7 = (TypeProjection)var5;
         if (!var7.isStarProjection()) {
            KotlinType var10 = var7.getType();
            Intrinsics.checkNotNullExpressionValue(var10, "substitutedArgument.type");
            if (!TypeUtilsKt.containsTypeAliasParameters(var10)) {
               TypeProjection var8 = (TypeProjection)var1.getArguments().get(var3);
               TypeParameterDescriptor var11 = (TypeParameterDescriptor)var1.getConstructor().getParameters().get(var3);
               if (this.shouldCheckBounds) {
                  TypeAliasExpansionReportStrategy var6 = this.reportStrategy;
                  KotlinType var13 = var8.getType();
                  Intrinsics.checkNotNullExpressionValue(var13, "unsubstitutedArgument.type");
                  KotlinType var12 = var7.getType();
                  Intrinsics.checkNotNullExpressionValue(var12, "substitutedArgument.type");
                  Intrinsics.checkNotNullExpressionValue(var11, "typeParameter");
                  var6.boundsViolationInSubstitution(var4, var13, var12, var11);
               }
            }
         }
      }

   }

   private final DynamicType combineAttributes(DynamicType var1, TypeAttributes var2) {
      return var1.replaceAttributes(this.createdCombinedAttributes((KotlinType)var1, var2));
   }

   private final SimpleType combineAttributes(SimpleType var1, TypeAttributes var2) {
      KotlinType var3 = (KotlinType)var1;
      if (!KotlinTypeKt.isError(var3)) {
         var1 = TypeSubstitutionKt.replace$default(var1, (List)null, this.createdCombinedAttributes(var3, var2), 1, (Object)null);
      }

      return var1;
   }

   private final SimpleType combineNullability(SimpleType var1, KotlinType var2) {
      var1 = TypeUtils.makeNullableIfNeeded(var1, var2.isMarkedNullable());
      Intrinsics.checkNotNullExpressionValue(var1, "makeNullableIfNeeded(thi…romType.isMarkedNullable)");
      return var1;
   }

   private final SimpleType combineNullabilityAndAnnotations(SimpleType var1, KotlinType var2) {
      return this.combineAttributes(this.combineNullability(var1, var2), var2.getAttributes());
   }

   private final SimpleType createAbbreviation(TypeAliasExpansion var1, TypeAttributes var2, boolean var3) {
      TypeConstructor var4 = var1.getDescriptor().getTypeConstructor();
      Intrinsics.checkNotNullExpressionValue(var4, "descriptor.typeConstructor");
      return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(var2, var4, var1.getArguments(), var3, (MemberScope)MemberScope.Empty.INSTANCE);
   }

   private final TypeAttributes createdCombinedAttributes(KotlinType var1, TypeAttributes var2) {
      return KotlinTypeKt.isError(var1) ? var1.getAttributes() : var2.add(var1.getAttributes());
   }

   private final TypeProjection expandNonArgumentTypeProjection(TypeProjection var1, TypeAliasExpansion var2, int var3) {
      KotlinType var6 = (KotlinType)var1.getType().unwrap();
      if (DynamicTypesKt.isDynamic(var6)) {
         return var1;
      } else {
         SimpleType var7 = TypeSubstitutionKt.asSimpleType(var6);
         KotlinType var9 = (KotlinType)var7;
         TypeProjection var16 = var1;
         if (!KotlinTypeKt.isError(var9)) {
            if (!TypeUtilsKt.requiresTypeAliasExpansion(var9)) {
               var16 = var1;
            } else {
               TypeConstructor var8 = var7.getConstructor();
               ClassifierDescriptor var17 = var8.getDeclarationDescriptor();
               var8.getParameters().size();
               var7.getArguments().size();
               if (var17 instanceof TypeParameterDescriptor) {
                  var16 = var1;
               } else if (var17 instanceof TypeAliasDescriptor) {
                  TypeAliasDescriptor var18 = (TypeAliasDescriptor)var17;
                  boolean var5 = var2.isRecursion(var18);
                  int var4 = 0;
                  if (var5) {
                     this.reportStrategy.recursiveTypeAlias(var18);
                     Variance var12 = Variance.INVARIANT;
                     ErrorTypeKind var14 = ErrorTypeKind.RECURSIVE_TYPE_ALIAS;
                     String var21 = var18.getName().toString();
                     Intrinsics.checkNotNullExpressionValue(var21, "typeDescriptor.name.toString()");
                     return (TypeProjection)(new TypeProjectionImpl(var12, (KotlinType)ErrorUtils.createErrorType(var14, var21)));
                  }

                  Iterable var10 = (Iterable)var7.getArguments();
                  Collection var22 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var10, 10)));

                  for(Iterator var11 = var10.iterator(); var11.hasNext(); ++var4) {
                     Object var23 = var11.next();
                     if (var4 < 0) {
                        CollectionsKt.throwIndexOverflow();
                     }

                     var22.add(this.expandTypeProjection((TypeProjection)var23, var2, (TypeParameterDescriptor)var8.getParameters().get(var4), var3 + 1));
                  }

                  List var20 = (List)var22;
                  SimpleType var19 = this.expandRecursively(TypeAliasExpansion.Companion.create(var2, var18, var20), var7.getAttributes(), var7.isMarkedNullable(), var3 + 1, false);
                  SimpleType var13 = this.substituteArguments(var7, var2, var3);
                  if (DynamicTypesKt.isDynamic((KotlinType)var19)) {
                     var13 = var19;
                  } else {
                     var13 = SpecialTypesKt.withAbbreviation(var19, var13);
                  }

                  var16 = (TypeProjection)(new TypeProjectionImpl(var1.getProjectionKind(), (KotlinType)var13));
               } else {
                  KotlinType var15 = (KotlinType)this.substituteArguments(var7, var2, var3);
                  this.checkTypeArgumentsSubstitution(var9, var15);
                  var16 = (TypeProjection)(new TypeProjectionImpl(var1.getProjectionKind(), var15));
               }
            }
         }

         return var16;
      }
   }

   private final SimpleType expandRecursively(TypeAliasExpansion var1, TypeAttributes var2, boolean var3, int var4, boolean var5) {
      TypeProjection var6 = this.expandTypeProjection((TypeProjection)(new TypeProjectionImpl(Variance.INVARIANT, (KotlinType)var1.getDescriptor().getUnderlyingType())), var1, (TypeParameterDescriptor)null, var4);
      KotlinType var7 = var6.getType();
      Intrinsics.checkNotNullExpressionValue(var7, "expandedProjection.type");
      SimpleType var10 = TypeSubstitutionKt.asSimpleType(var7);
      if (KotlinTypeKt.isError((KotlinType)var10)) {
         return var10;
      } else {
         var6.getProjectionKind();
         Variance var8 = Variance.INVARIANT;
         this.checkRepeatedAnnotations(var10.getAnnotations(), AnnotationsTypeAttributeKt.getAnnotations(var2));
         var10 = TypeUtils.makeNullableIfNeeded(this.combineAttributes(var10, var2), var3);
         Intrinsics.checkNotNullExpressionValue(var10, "expandedType.combineAttr…fNeeded(it, isNullable) }");
         SimpleType var9 = var10;
         if (var5) {
            var9 = SpecialTypesKt.withAbbreviation(var10, this.createAbbreviation(var1, var2, var3));
         }

         return var9;
      }
   }

   private final TypeProjection expandTypeProjection(TypeProjection var1, TypeAliasExpansion var2, TypeParameterDescriptor var3, int var4) {
      Companion.assertRecursionDepth(var4, var2.getDescriptor());
      if (var1.isStarProjection()) {
         Intrinsics.checkNotNull(var3);
         var1 = TypeUtils.makeStarProjection(var3);
         Intrinsics.checkNotNullExpressionValue(var1, "makeStarProjection(typeParameterDescriptor!!)");
         return var1;
      } else {
         KotlinType var8 = var1.getType();
         Intrinsics.checkNotNullExpressionValue(var8, "underlyingProjection.type");
         TypeProjection var5 = var2.getReplacement(var8.getConstructor());
         if (var5 == null) {
            return this.expandNonArgumentTypeProjection(var1, var2, var4);
         } else if (var5.isStarProjection()) {
            Intrinsics.checkNotNull(var3);
            var1 = TypeUtils.makeStarProjection(var3);
            Intrinsics.checkNotNullExpressionValue(var1, "makeStarProjection(typeParameterDescriptor!!)");
            return var1;
         } else {
            UnwrappedType var7 = var5.getType().unwrap();
            TypeAliasExpander var6 = (TypeAliasExpander)this;
            Variance var11 = var5.getProjectionKind();
            Intrinsics.checkNotNullExpressionValue(var11, "argument.projectionKind");
            Variance var9 = var1.getProjectionKind();
            Intrinsics.checkNotNullExpressionValue(var9, "underlyingProjection.projectionKind");
            if (var9 == var11) {
               var9 = var11;
            } else if (var9 == Variance.INVARIANT) {
               var9 = var11;
            } else if (var11 != Variance.INVARIANT) {
               this.reportStrategy.conflictingProjection(var2.getDescriptor(), var3, (KotlinType)var7);
               var9 = var11;
            }

            label44: {
               if (var3 != null) {
                  Variance var12 = var3.getVariance();
                  var11 = var12;
                  if (var12 != null) {
                     break label44;
                  }
               }

               var11 = Variance.INVARIANT;
            }

            Intrinsics.checkNotNullExpressionValue(var11, "typeParameterDescriptor?…nce ?: Variance.INVARIANT");
            if (var11 != var9 && var11 != Variance.INVARIANT) {
               if (var9 == Variance.INVARIANT) {
                  var9 = Variance.INVARIANT;
               } else {
                  this.reportStrategy.conflictingProjection(var2.getDescriptor(), var3, (KotlinType)var7);
               }
            }

            this.checkRepeatedAnnotations(var8.getAnnotations(), var7.getAnnotations());
            UnwrappedType var10;
            if (var7 instanceof DynamicType) {
               var10 = (UnwrappedType)this.combineAttributes((DynamicType)var7, var8.getAttributes());
            } else {
               var10 = (UnwrappedType)this.combineNullabilityAndAnnotations(TypeSubstitutionKt.asSimpleType((KotlinType)var7), var8);
            }

            return (TypeProjection)(new TypeProjectionImpl(var9, (KotlinType)var10));
         }
      }
   }

   private final SimpleType substituteArguments(SimpleType var1, TypeAliasExpansion var2, int var3) {
      TypeConstructor var7 = var1.getConstructor();
      Iterable var5 = (Iterable)var1.getArguments();
      Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10)));
      Iterator var8 = var5.iterator();

      for(int var4 = 0; var8.hasNext(); ++var4) {
         Object var10 = var8.next();
         if (var4 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         TypeProjection var9 = (TypeProjection)var10;
         TypeProjection var11 = this.expandTypeProjection(var9, var2, (TypeParameterDescriptor)var7.getParameters().get(var4), var3 + 1);
         if (!var11.isStarProjection()) {
            var11 = (TypeProjection)(new TypeProjectionImpl(var11.getProjectionKind(), TypeUtils.makeNullableIfNeeded(var11.getType(), var9.getType().isMarkedNullable())));
         }

         var6.add(var11);
      }

      return TypeSubstitutionKt.replace$default(var1, (List)var6, (TypeAttributes)null, 2, (Object)null);
   }

   public final SimpleType expand(TypeAliasExpansion var1, TypeAttributes var2) {
      Intrinsics.checkNotNullParameter(var1, "typeAliasExpansion");
      Intrinsics.checkNotNullParameter(var2, "attributes");
      return this.expandRecursively(var1, var2, false, 0, true);
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final void assertRecursionDepth(int var1, TypeAliasDescriptor var2) {
         if (var1 > 100) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Too deep recursion while expanding type alias ");
            var3.append(var2.getName());
            throw new AssertionError(var3.toString());
         }
      }
   }
}
