package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMapper;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.TypeParameterResolver;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifier;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPrimitiveType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class JavaTypeResolver {
   private final LazyJavaResolverContext c;
   private final RawSubstitution rawSubstitution;
   private final TypeParameterResolver typeParameterResolver;
   private final TypeParameterUpperBoundEraser typeParameterUpperBoundEraser;

   public JavaTypeResolver(LazyJavaResolverContext var1, TypeParameterResolver var2) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "typeParameterResolver");
      super();
      this.c = var1;
      this.typeParameterResolver = var2;
      TypeParameterUpperBoundEraser var3 = new TypeParameterUpperBoundEraser((RawSubstitution)null, 1, (DefaultConstructorMarker)null);
      this.typeParameterUpperBoundEraser = var3;
      this.rawSubstitution = new RawSubstitution(var3);
   }

   private final boolean argumentsMakeSenseOnlyForMutableContainer(JavaClassifierType var1, ClassDescriptor var2) {
      boolean var3 = JavaTypesKt.isSuperWildcard((JavaType)CollectionsKt.lastOrNull(var1.getTypeArguments()));
      boolean var4 = false;
      if (!var3) {
         return false;
      } else {
         List var5 = JavaToKotlinClassMapper.INSTANCE.convertReadOnlyToMutable(var2).getTypeConstructor().getParameters();
         Intrinsics.checkNotNullExpressionValue(var5, "JavaToKotlinClassMapper.…ypeConstructor.parameters");
         TypeParameterDescriptor var6 = (TypeParameterDescriptor)CollectionsKt.lastOrNull(var5);
         var3 = var4;
         if (var6 != null) {
            Variance var7 = var6.getVariance();
            if (var7 == null) {
               var3 = var4;
            } else {
               var3 = var4;
               if (var7 != Variance.OUT_VARIANCE) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   private final List<TypeProjection> computeArguments(JavaClassifierType var1, JavaTypeAttributes var2, TypeConstructor var3) {
      boolean var4;
      List var5;
      label44: {
         label43: {
            if (!var1.isRaw()) {
               if (!var1.getTypeArguments().isEmpty()) {
                  break label43;
               }

               var5 = var3.getParameters();
               Intrinsics.checkNotNullExpressionValue(var5, "constructor.parameters");
               if (!(((Collection)var5).isEmpty() ^ true)) {
                  break label43;
               }
            }

            var4 = true;
            break label44;
         }

         var4 = false;
      }

      var5 = var3.getParameters();
      Intrinsics.checkNotNullExpressionValue(var5, "constructor.parameters");
      if (var4) {
         return this.computeRawTypeArguments(var1, var5, var3, var2);
      } else {
         Collection var8;
         Iterable var9;
         Iterator var10;
         if (var5.size() != var1.getTypeArguments().size()) {
            var9 = (Iterable)var5;
            var8 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var9, 10)));
            var10 = var9.iterator();

            while(var10.hasNext()) {
               TypeParameterDescriptor var15 = (TypeParameterDescriptor)var10.next();
               ErrorTypeKind var13 = ErrorTypeKind.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER;
               String var16 = var15.getName().asString();
               Intrinsics.checkNotNullExpressionValue(var16, "p.name.asString()");
               var8.add(new TypeProjectionImpl((KotlinType)ErrorUtils.createErrorType(var13, var16)));
            }

            return CollectionsKt.toList((Iterable)((List)var8));
         } else {
            var9 = CollectionsKt.withIndex((Iterable)var1.getTypeArguments());
            var8 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var9, 10)));
            var10 = var9.iterator();

            while(var10.hasNext()) {
               IndexedValue var11 = (IndexedValue)var10.next();
               int var14 = var11.component1();
               JavaType var7 = (JavaType)var11.component2();
               var5.size();
               TypeParameterDescriptor var12 = (TypeParameterDescriptor)var5.get(var14);
               JavaTypeAttributes var6 = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, (TypeParameterDescriptor)null, 3, (Object)null);
               Intrinsics.checkNotNullExpressionValue(var12, "parameter");
               var8.add(this.transformToTypeProjection(var7, var6, var12));
            }

            return CollectionsKt.toList((Iterable)((List)var8));
         }
      }
   }

   private final List<TypeProjection> computeRawTypeArguments(JavaClassifierType var1, List<? extends TypeParameterDescriptor> var2, TypeConstructor var3, JavaTypeAttributes var4) {
      Iterable var10 = (Iterable)var2;
      Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var10, 10)));

      TypeProjection var11;
      for(Iterator var6 = var10.iterator(); var6.hasNext(); var5.add(var11)) {
         TypeParameterDescriptor var8 = (TypeParameterDescriptor)var6.next();
         if (TypeUtilsKt.hasTypeParameterRecursiveBounds(var8, (TypeConstructor)null, var4.getVisitedTypeParameters())) {
            var11 = JavaTypeResolverKt.makeStarProjection(var8, var4);
         } else {
            LazyWrappedType var9 = new LazyWrappedType(this.c.getStorageManager(), (Function0)(new Function0<KotlinType>(this, var8, var1, var4, var3) {
               final JavaTypeAttributes $attr;
               final TypeConstructor $constructor;
               final JavaClassifierType $javaType;
               final TypeParameterDescriptor $parameter;
               final JavaTypeResolver this$0;

               {
                  this.this$0 = var1;
                  this.$parameter = var2;
                  this.$javaType = var3;
                  this.$attr = var4;
                  this.$constructor = var5;
               }

               public final KotlinType invoke() {
                  TypeParameterUpperBoundEraser var5 = this.this$0.typeParameterUpperBoundEraser;
                  TypeParameterDescriptor var4 = this.$parameter;
                  boolean var1 = this.$javaType.isRaw();
                  JavaTypeAttributes var3 = this.$attr;
                  ClassifierDescriptor var2 = this.$constructor.getDeclarationDescriptor();
                  SimpleType var6;
                  if (var2 != null) {
                     var6 = var2.getDefaultType();
                  } else {
                     var6 = null;
                  }

                  KotlinType var7 = var5.getErasedUpperBound$descriptors_jvm(var4, var1, var3.withDefaultType(var6));
                  Intrinsics.checkNotNullExpressionValue(var7, "typeParameterUpperBoundE…efaultType)\n            )");
                  return var7;
               }
            }));
            RawSubstitution var7 = this.rawSubstitution;
            JavaTypeAttributes var12;
            if (var1.isRaw()) {
               var12 = var4;
            } else {
               var12 = var4.withFlexibility(JavaTypeFlexibility.INFLEXIBLE);
            }

            var11 = var7.computeProjection(var8, var12, (KotlinType)var9);
         }
      }

      return (List)var5;
   }

   private final SimpleType computeSimpleJavaClassifierType(JavaClassifierType var1, JavaTypeAttributes var2, SimpleType var3) {
      TypeAttributes var5;
      label27: {
         if (var3 != null) {
            TypeAttributes var6 = var3.getAttributes();
            var5 = var6;
            if (var6 != null) {
               break label27;
            }
         }

         var5 = TypeAttributesKt.toDefaultAttributes((Annotations)(new LazyJavaAnnotations(this.c, (JavaAnnotationOwner)var1, false, 4, (DefaultConstructorMarker)null)));
      }

      TypeConstructor var7 = this.computeTypeConstructor(var1, var2);
      TypeConstructor var8 = null;
      if (var7 == null) {
         return null;
      } else {
         boolean var4 = this.isNullable(var2);
         if (var3 != null) {
            var8 = var3.getConstructor();
         }

         return Intrinsics.areEqual(var8, var7) && !var1.isRaw() && var4 ? var3.makeNullableAsSpecified(true) : KotlinTypeFactory.simpleType$default(var5, var7, this.computeArguments(var1, var2, var7), var4, (KotlinTypeRefiner)null, 16, (Object)null);
      }
   }

   private final TypeConstructor computeTypeConstructor(JavaClassifierType var1, JavaTypeAttributes var2) {
      JavaClassifier var3 = var1.getClassifier();
      if (var3 == null) {
         return this.createNotFoundClass(var1);
      } else {
         StringBuilder var6;
         TypeConstructor var10;
         if (var3 instanceof JavaClass) {
            JavaClass var4 = (JavaClass)var3;
            FqName var5 = var4.getFqName();
            if (var5 == null) {
               var6 = new StringBuilder();
               var6.append("Class type should have a FQ name: ");
               var6.append(var3);
               throw new AssertionError(var6.toString());
            }

            ClassDescriptor var9 = this.mapKotlinClass(var1, var2, var5);
            ClassDescriptor var8 = var9;
            if (var9 == null) {
               var8 = this.c.getComponents().getModuleClassResolver().resolveClass(var4);
            }

            if (var8 != null) {
               TypeConstructor var11 = var8.getTypeConstructor();
               var10 = var11;
               if (var11 != null) {
                  return var10;
               }
            }

            var10 = this.createNotFoundClass(var1);
         } else {
            if (!(var3 instanceof JavaTypeParameter)) {
               var6 = new StringBuilder();
               var6.append("Unknown classifier kind: ");
               var6.append(var3);
               throw new IllegalStateException(var6.toString());
            }

            TypeParameterDescriptor var7 = this.typeParameterResolver.resolveTypeParameter((JavaTypeParameter)var3);
            if (var7 != null) {
               var10 = var7.getTypeConstructor();
            } else {
               var10 = null;
            }
         }

         return var10;
      }
   }

   private final TypeConstructor createNotFoundClass(JavaClassifierType var1) {
      ClassId var2 = ClassId.topLevel(new FqName(var1.getClassifierQualifiedName()));
      Intrinsics.checkNotNullExpressionValue(var2, "topLevel(FqName(javaType.classifierQualifiedName))");
      TypeConstructor var3 = this.c.getComponents().getDeserializedDescriptorResolver().getComponents().getNotFoundClasses().getClass(var2, CollectionsKt.listOf(0)).getTypeConstructor();
      Intrinsics.checkNotNullExpressionValue(var3, "c.components.deserialize…istOf(0)).typeConstructor");
      return var3;
   }

   private final boolean isConflictingArgumentFor(Variance var1, TypeParameterDescriptor var2) {
      Variance var5 = var2.getVariance();
      Variance var4 = Variance.INVARIANT;
      boolean var3 = false;
      if (var5 == var4) {
         return false;
      } else {
         if (var1 != var2.getVariance()) {
            var3 = true;
         }

         return var3;
      }
   }

   private final boolean isNullable(JavaTypeAttributes var1) {
      JavaTypeFlexibility var5 = var1.getFlexibility();
      JavaTypeFlexibility var4 = JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND;
      boolean var3 = false;
      if (var5 == var4) {
         return false;
      } else {
         boolean var2 = var3;
         if (!var1.isForAnnotationParameter()) {
            var2 = var3;
            if (var1.getHowThisTypeIsUsed() != TypeUsage.SUPERTYPE) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   private final ClassDescriptor mapKotlinClass(JavaClassifierType var1, JavaTypeAttributes var2, FqName var3) {
      if (var2.isForAnnotationParameter() && Intrinsics.areEqual(var3, JavaTypeResolverKt.access$getJAVA_LANG_CLASS_FQ_NAME$p())) {
         return this.c.getComponents().getReflectionTypes().getKClass();
      } else {
         JavaToKotlinClassMapper var4 = JavaToKotlinClassMapper.INSTANCE;
         ClassDescriptor var5 = JavaToKotlinClassMapper.mapJavaToKotlin$default(var4, var3, this.c.getModule().getBuiltIns(), (Integer)null, 4, (Object)null);
         if (var5 == null) {
            return null;
         } else {
            return !var4.isReadOnly(var5) || var2.getFlexibility() != JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND && var2.getHowThisTypeIsUsed() != TypeUsage.SUPERTYPE && !this.argumentsMakeSenseOnlyForMutableContainer(var1, var5) ? var5 : var4.convertReadOnlyToMutable(var5);
         }
      }
   }

   // $FF: synthetic method
   public static KotlinType transformArrayType$default(JavaTypeResolver var0, JavaArrayType var1, JavaTypeAttributes var2, boolean var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = false;
      }

      return var0.transformArrayType(var1, var2, var3);
   }

   private final KotlinType transformJavaClassifierType(JavaClassifierType var1, JavaTypeAttributes var2) {
      boolean var3;
      if (!var2.isForAnnotationParameter() && var2.getHowThisTypeIsUsed() != TypeUsage.SUPERTYPE) {
         var3 = true;
      } else {
         var3 = false;
      }

      boolean var4 = var1.isRaw();
      KotlinType var6;
      SimpleType var7;
      if (!var4 && !var3) {
         var7 = this.computeSimpleJavaClassifierType(var1, var2, (SimpleType)null);
         if (var7 != null) {
            var6 = (KotlinType)var7;
         } else {
            var6 = (KotlinType)transformJavaClassifierType$errorType(var1);
         }

         return var6;
      } else {
         SimpleType var5 = this.computeSimpleJavaClassifierType(var1, var2.withFlexibility(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND), (SimpleType)null);
         if (var5 == null) {
            return (KotlinType)transformJavaClassifierType$errorType(var1);
         } else {
            var7 = this.computeSimpleJavaClassifierType(var1, var2.withFlexibility(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND), var5);
            if (var7 == null) {
               return (KotlinType)transformJavaClassifierType$errorType(var1);
            } else {
               if (var4) {
                  var6 = (KotlinType)(new RawTypeImpl(var5, var7));
               } else {
                  var6 = (KotlinType)KotlinTypeFactory.flexibleType(var5, var7);
               }

               return var6;
            }
         }
      }
   }

   private static final ErrorType transformJavaClassifierType$errorType(JavaClassifierType var0) {
      return ErrorUtils.createErrorType(ErrorTypeKind.UNRESOLVED_JAVA_CLASS, var0.getPresentableText());
   }

   private final TypeProjection transformToTypeProjection(JavaType var1, JavaTypeAttributes var2, TypeParameterDescriptor var3) {
      TypeProjection var7;
      if (var1 instanceof JavaWildcardType) {
         JavaWildcardType var5 = (JavaWildcardType)var1;
         JavaType var4 = var5.getBound();
         Variance var6;
         if (var5.isExtends()) {
            var6 = Variance.OUT_VARIANCE;
         } else {
            var6 = Variance.IN_VARIANCE;
         }

         if (var4 != null && !this.isConflictingArgumentFor(var6, var3)) {
            var7 = TypeUtilsKt.createProjection(this.transformJavaType(var4, JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, (TypeParameterDescriptor)null, 3, (Object)null)), var6, var3);
         } else {
            var7 = JavaTypeResolverKt.makeStarProjection(var3, var2);
         }
      } else {
         var7 = (TypeProjection)(new TypeProjectionImpl(Variance.INVARIANT, this.transformJavaType(var1, var2)));
      }

      return var7;
   }

   public final KotlinType transformArrayType(JavaArrayType var1, JavaTypeAttributes var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "arrayType");
      Intrinsics.checkNotNullParameter(var2, "attr");
      JavaType var6 = var1.getComponentType();
      JavaPrimitiveType var4;
      if (var6 instanceof JavaPrimitiveType) {
         var4 = (JavaPrimitiveType)var6;
      } else {
         var4 = null;
      }

      PrimitiveType var11;
      if (var4 != null) {
         var11 = var4.getType();
      } else {
         var11 = null;
      }

      LazyJavaAnnotations var5 = new LazyJavaAnnotations(this.c, (JavaAnnotationOwner)var1, true);
      if (var11 != null) {
         SimpleType var14 = this.c.getModule().getBuiltIns().getPrimitiveArrayKotlinType(var11);
         Intrinsics.checkNotNullExpressionValue(var14, "c.module.builtIns.getPri…KotlinType(primitiveType)");
         KotlinType var10 = (KotlinType)var14;
         TypeUtilsKt.replaceAnnotations(var10, Annotations.Companion.create(CollectionsKt.plus((Iterable)var5, (Iterable)var14.getAnnotations())));
         if (!var2.isForAnnotationParameter()) {
            var10 = (KotlinType)KotlinTypeFactory.flexibleType(var14, var14.makeNullableAsSpecified(true));
         }

         return var10;
      } else {
         KotlinType var13 = this.transformJavaType(var6, JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, var2.isForAnnotationParameter(), (TypeParameterDescriptor)null, 2, (Object)null));
         Variance var7;
         SimpleType var8;
         if (var2.isForAnnotationParameter()) {
            if (var3) {
               var7 = Variance.OUT_VARIANCE;
            } else {
               var7 = Variance.INVARIANT;
            }

            var8 = this.c.getModule().getBuiltIns().getArrayType(var7, var13, (Annotations)var5);
            Intrinsics.checkNotNullExpressionValue(var8, "c.module.builtIns.getArr…mponentType, annotations)");
            return (KotlinType)var8;
         } else {
            KotlinBuiltIns var9 = this.c.getModule().getBuiltIns();
            var7 = Variance.INVARIANT;
            Annotations var12 = (Annotations)var5;
            var8 = var9.getArrayType(var7, var13, var12);
            Intrinsics.checkNotNullExpressionValue(var8, "c.module.builtIns.getArr…mponentType, annotations)");
            return (KotlinType)KotlinTypeFactory.flexibleType(var8, this.c.getModule().getBuiltIns().getArrayType(Variance.OUT_VARIANCE, var13, var12).makeNullableAsSpecified(true));
         }
      }
   }

   public final KotlinType transformJavaType(JavaType var1, JavaTypeAttributes var2) {
      Intrinsics.checkNotNullParameter(var2, "attr");
      SimpleType var4;
      KotlinType var6;
      if (var1 instanceof JavaPrimitiveType) {
         PrimitiveType var3 = ((JavaPrimitiveType)var1).getType();
         if (var3 != null) {
            var4 = this.c.getModule().getBuiltIns().getPrimitiveKotlinType(var3);
         } else {
            var4 = this.c.getModule().getBuiltIns().getUnitType();
         }

         Intrinsics.checkNotNullExpressionValue(var4, "{\n                val pr…ns.unitType\n            }");
         var6 = (KotlinType)var4;
      } else if (var1 instanceof JavaClassifierType) {
         var6 = this.transformJavaClassifierType((JavaClassifierType)var1, var2);
      } else if (var1 instanceof JavaArrayType) {
         var6 = transformArrayType$default(this, (JavaArrayType)var1, var2, false, 4, (Object)null);
      } else if (var1 instanceof JavaWildcardType) {
         var1 = ((JavaWildcardType)var1).getBound();
         if (var1 != null) {
            KotlinType var5 = this.transformJavaType(var1, var2);
            var6 = var5;
            if (var5 != null) {
               return var6;
            }
         }

         var4 = this.c.getModule().getBuiltIns().getDefaultBound();
         Intrinsics.checkNotNullExpressionValue(var4, "c.module.builtIns.defaultBound");
         var6 = (KotlinType)var4;
      } else {
         if (var1 != null) {
            StringBuilder var7 = new StringBuilder();
            var7.append("Unsupported type: ");
            var7.append(var1);
            throw new UnsupportedOperationException(var7.toString());
         }

         var4 = this.c.getModule().getBuiltIns().getDefaultBound();
         Intrinsics.checkNotNullExpressionValue(var4, "c.module.builtIns.defaultBound");
         var6 = (KotlinType)var4;
      }

      return var6;
   }
}
