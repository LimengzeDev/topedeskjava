package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class JavaTypeEnhancement {
   private final JavaResolverSettings javaResolverSettings;

   public JavaTypeEnhancement(JavaResolverSettings var1) {
      Intrinsics.checkNotNullParameter(var1, "javaResolverSettings");
      super();
      this.javaResolverSettings = var1;
   }

   private final SimpleResult enhanceInflexible(SimpleType var1, Function1<? super Integer, JavaTypeQualifiers> var2, int var3, TypeComponentPosition var4, boolean var5, boolean var6) {
      boolean var9 = TypeComponentPositionKt.shouldEnhance(var4);
      boolean var7;
      if (var6 && var5) {
         var7 = false;
      } else {
         var7 = true;
      }

      if (!var9 && var1.getArguments().isEmpty()) {
         return new SimpleResult((SimpleType)null, 1, false);
      } else {
         ClassifierDescriptor var10 = var1.getConstructor().getDeclarationDescriptor();
         if (var10 == null) {
            return new SimpleResult((SimpleType)null, 1, false);
         } else {
            JavaTypeQualifiers var11;
            Boolean var12;
            ClassifierDescriptor var13;
            TypeConstructor var34;
            label149: {
               var11 = (JavaTypeQualifiers)var2.invoke(var3);
               var13 = TypeEnhancementKt.access$enhanceMutability(var10, var11, var4);
               var12 = TypeEnhancementKt.access$getEnhancedNullability(var11, var4);
               if (var13 != null) {
                  TypeConstructor var23 = var13.getTypeConstructor();
                  var34 = var23;
                  if (var23 != null) {
                     break label149;
                  }
               }

               var34 = var1.getConstructor();
            }

            Intrinsics.checkNotNullExpressionValue(var34, "enhancedClassifier?.typeConstructor ?: constructor");
            int var8 = var3 + 1;
            Iterable var24 = (Iterable)var1.getArguments();
            List var14 = var34.getParameters();
            Intrinsics.checkNotNullExpressionValue(var14, "typeConstructor.parameters");
            Iterable var16 = (Iterable)var14;
            Iterator var37 = var24.iterator();
            Iterator var15 = var16.iterator();

            Object var25;
            TypeProjection var31;
            ArrayList var39;
            for(var39 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(var24, 10), CollectionsKt.collectionSizeOrDefault(var16, 10))); var37.hasNext() && var15.hasNext(); var39.add(var31)) {
               var25 = var37.next();
               TypeParameterDescriptor var17 = (TypeParameterDescriptor)var15.next();
               TypeProjection var18 = (TypeProjection)var25;
               Result var26;
               KotlinType var28;
               if (!var7) {
                  var26 = new Result((KotlinType)null, 0);
               } else if (!var18.isStarProjection()) {
                  var26 = this.enhancePossiblyFlexible(var18.getType().unwrap(), var2, var8, var6);
               } else if (((JavaTypeQualifiers)var2.invoke(var8)).getNullability() == NullabilityQualifier.FORCE_FLEXIBILITY) {
                  var28 = (KotlinType)var18.getType().unwrap();
                  var26 = new Result((KotlinType)KotlinTypeFactory.flexibleType(FlexibleTypesKt.lowerIfFlexible(var28).makeNullableAsSpecified(false), FlexibleTypesKt.upperIfFlexible(var28).makeNullableAsSpecified(true)), 1);
               } else {
                  var26 = new Result((KotlinType)null, 1);
               }

               var8 += var26.getSubtreeSize();
               Variance var40;
               if (var26.getType() != null) {
                  var28 = var26.getType();
                  var40 = var18.getProjectionKind();
                  Intrinsics.checkNotNullExpressionValue(var40, "arg.projectionKind");
                  var31 = TypeUtilsKt.createProjection(var28, var40, var17);
               } else if (var13 != null && !var18.isStarProjection()) {
                  var28 = var18.getType();
                  Intrinsics.checkNotNullExpressionValue(var28, "arg.type");
                  var40 = var18.getProjectionKind();
                  Intrinsics.checkNotNullExpressionValue(var40, "arg.projectionKind");
                  var31 = TypeUtilsKt.createProjection(var28, var40, var17);
               } else if (var13 != null) {
                  var31 = TypeUtils.makeStarProjection(var17);
               } else {
                  var31 = null;
               }
            }

            List var33 = (List)var39;
            int var32 = var8 - var3;
            Iterable var19;
            boolean var22;
            if (var13 == null && var12 == null) {
               label168: {
                  var19 = (Iterable)var33;
                  if (!(var19 instanceof Collection) || !((Collection)var19).isEmpty()) {
                     Iterator var20 = var19.iterator();

                     while(var20.hasNext()) {
                        if ((TypeProjection)var20.next() == null) {
                           var22 = true;
                        } else {
                           var22 = false;
                        }

                        if (!var22) {
                           var22 = false;
                           break label168;
                        }
                     }
                  }

                  var22 = true;
               }

               if (var22) {
                  return new SimpleResult((SimpleType)null, var32, false);
               }
            }

            Annotations var38 = var1.getAnnotations();
            EnhancedTypeAnnotations var21 = TypeEnhancementKt.access$getENHANCED_MUTABILITY_ANNOTATIONS$p();
            if (var13 != null) {
               var22 = true;
            } else {
               var22 = false;
            }

            if (!var22) {
               var21 = null;
            }

            Annotations var35 = (Annotations)var21;
            var21 = TypeEnhancementKt.access$getENHANCED_NULLABILITY_ANNOTATIONS$p();
            if (var12 != null) {
               var22 = true;
            } else {
               var22 = false;
            }

            if (!var22) {
               var21 = null;
            }

            TypeAttributes var36 = TypeAttributesKt.toDefaultAttributes(TypeEnhancementKt.access$compositeAnnotationsOrSingle(CollectionsKt.listOfNotNull(new Annotations[]{var38, var35, (Annotations)var21})));
            var19 = (Iterable)var33;
            var24 = (Iterable)var1.getArguments();
            var37 = var19.iterator();
            var15 = var24.iterator();

            TypeProjection var27;
            for(var39 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(var19, 10), CollectionsKt.collectionSizeOrDefault(var24, 10))); var37.hasNext() && var15.hasNext(); var39.add(var27)) {
               var25 = var37.next();
               var27 = (TypeProjection)var15.next();
               var31 = (TypeProjection)var25;
               if (var31 != null) {
                  var27 = var31;
               }
            }

            List var29 = (List)var39;
            if (var12 != null) {
               var5 = var12;
            } else {
               var5 = var1.isMarkedNullable();
            }

            SimpleType var30 = KotlinTypeFactory.simpleType$default(var36, var34, var29, var5, (KotlinTypeRefiner)null, 16, (Object)null);
            var1 = var30;
            if (var11.getDefinitelyNotNull()) {
               var1 = this.notNullTypeParameter(var30);
            }

            if (var12 != null && var11.isNullabilityQualifierForWarning()) {
               var5 = true;
            } else {
               var5 = false;
            }

            return new SimpleResult(var1, var32, var5);
         }
      }
   }

   // $FF: synthetic method
   static SimpleResult enhanceInflexible$default(JavaTypeEnhancement var0, SimpleType var1, Function1 var2, int var3, TypeComponentPosition var4, boolean var5, boolean var6, int var7, Object var8) {
      if ((var7 & 8) != 0) {
         var5 = false;
      }

      if ((var7 & 16) != 0) {
         var6 = false;
      }

      return var0.enhanceInflexible(var1, var2, var3, var4, var5, var6);
   }

   private final Result enhancePossiblyFlexible(UnwrappedType var1, Function1<? super Integer, JavaTypeQualifiers> var2, int var3, boolean var4) {
      boolean var5 = KotlinTypeKt.isError((KotlinType)var1);
      SimpleType var6 = null;
      if (var5) {
         return new Result((KotlinType)null, 1);
      } else {
         Result var13;
         if (var1 instanceof FlexibleType) {
            var5 = var1 instanceof RawType;
            FlexibleType var7 = (FlexibleType)var1;
            SimpleResult var8 = this.enhanceInflexible(var7.getLowerBound(), var2, var3, TypeComponentPosition.FLEXIBLE_LOWER, var5, var4);
            SimpleResult var9 = this.enhanceInflexible(var7.getUpperBound(), var2, var3, TypeComponentPosition.FLEXIBLE_UPPER, var5, var4);
            var8.getSubtreeSize();
            var9.getSubtreeSize();
            if (var8.getType() == null && var9.getType() == null) {
               var1 = var6;
            } else {
               SimpleType var11;
               if (!var8.getForWarnings() && !var9.getForWarnings()) {
                  SimpleType var10;
                  if (var5) {
                     var11 = var8.getType();
                     var10 = var11;
                     if (var11 == null) {
                        var10 = var7.getLowerBound();
                     }

                     var6 = var9.getType();
                     var11 = var6;
                     if (var6 == null) {
                        var11 = var7.getUpperBound();
                     }

                     var1 = (UnwrappedType)(new RawTypeImpl(var10, var11));
                  } else {
                     var11 = var8.getType();
                     var10 = var11;
                     if (var11 == null) {
                        var10 = var7.getLowerBound();
                     }

                     var6 = var9.getType();
                     var11 = var6;
                     if (var6 == null) {
                        var11 = var7.getUpperBound();
                     }

                     var1 = KotlinTypeFactory.flexibleType(var10, var11);
                  }
               } else {
                  UnwrappedType var12;
                  label61: {
                     var6 = var9.getType();
                     if (var6 != null) {
                        SimpleType var16 = var8.getType();
                        var11 = var16;
                        if (var16 == null) {
                           var11 = var6;
                        }

                        UnwrappedType var14 = KotlinTypeFactory.flexibleType(var11, var6);
                        var12 = var14;
                        if (var14 != null) {
                           break label61;
                        }
                     }

                     var11 = var8.getType();
                     Intrinsics.checkNotNull(var11);
                     var12 = (UnwrappedType)var11;
                  }

                  var1 = TypeWithEnhancementKt.wrapEnhancement(var1, (KotlinType)var12);
               }
            }

            var13 = new Result((KotlinType)var1, var8.getSubtreeSize());
         } else {
            if (!(var1 instanceof SimpleType)) {
               throw new NoWhenBranchMatchedException();
            }

            SimpleResult var15 = enhanceInflexible$default(this, (SimpleType)var1, var2, var3, TypeComponentPosition.INFLEXIBLE, false, var4, 8, (Object)null);
            if (var15.getForWarnings()) {
               var1 = TypeWithEnhancementKt.wrapEnhancement(var1, (KotlinType)var15.getType());
            } else {
               var1 = (UnwrappedType)var15.getType();
            }

            var13 = new Result((KotlinType)var1, var15.getSubtreeSize());
         }

         return var13;
      }
   }

   private final SimpleType notNullTypeParameter(SimpleType var1) {
      if (this.javaResolverSettings.getCorrectNullabilityForNotNullTypeParameter()) {
         var1 = SpecialTypesKt.makeSimpleTypeDefinitelyNotNullOrNotNull(var1, true);
      } else {
         var1 = (SimpleType)(new NotNullTypeParameterImpl(var1));
      }

      return var1;
   }

   public final KotlinType enhance(KotlinType var1, Function1<? super Integer, JavaTypeQualifiers> var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      Intrinsics.checkNotNullParameter(var2, "qualifiers");
      return this.enhancePossiblyFlexible(var1.unwrap(), var2, 0, var3).getType();
   }

   private static final class Result {
      private final int subtreeSize;
      private final KotlinType type;

      public Result(KotlinType var1, int var2) {
         this.type = var1;
         this.subtreeSize = var2;
      }

      public final int getSubtreeSize() {
         return this.subtreeSize;
      }

      public final KotlinType getType() {
         return this.type;
      }
   }

   private static final class SimpleResult {
      private final boolean forWarnings;
      private final int subtreeSize;
      private final SimpleType type;

      public SimpleResult(SimpleType var1, int var2, boolean var3) {
         this.type = var1;
         this.subtreeSize = var2;
         this.forWarnings = var3;
      }

      public final boolean getForWarnings() {
         return this.forWarnings;
      }

      public final int getSubtreeSize() {
         return this.subtreeSize;
      }

      public final SimpleType getType() {
         return this.type;
      }
   }
}
