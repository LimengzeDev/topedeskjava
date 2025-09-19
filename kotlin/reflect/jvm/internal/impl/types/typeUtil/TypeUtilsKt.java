package kotlin.reflect.jvm.internal.impl.types.typeUtil;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.AbstractStubType;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.StubTypeForBuilderInference;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;

public final class TypeUtilsKt {
   public static final TypeProjection asTypeProjection(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (TypeProjection)(new TypeProjectionImpl(var0));
   }

   public static final boolean contains(KotlinType var0, Function1<? super UnwrappedType, Boolean> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "predicate");
      return TypeUtils.contains(var0, var1);
   }

   private static final boolean containsSelfTypeParameter(KotlinType var0, TypeConstructor var1, Set<? extends TypeParameterDescriptor> var2) {
      boolean var4 = Intrinsics.areEqual(var0.getConstructor(), var1);
      boolean var5 = true;
      if (var4) {
         return true;
      } else {
         ClassifierDescriptor var6 = var0.getConstructor().getDeclarationDescriptor();
         ClassifierDescriptorWithTypeParameters var13;
         if (var6 instanceof ClassifierDescriptorWithTypeParameters) {
            var13 = (ClassifierDescriptorWithTypeParameters)var6;
         } else {
            var13 = null;
         }

         List var14;
         if (var13 != null) {
            var14 = var13.getDeclaredTypeParameters();
         } else {
            var14 = null;
         }

         Iterable var9 = CollectionsKt.withIndex((Iterable)var0.getArguments());
         if (!(var9 instanceof Collection) || !((Collection)var9).isEmpty()) {
            Iterator var7 = var9.iterator();

            while(var7.hasNext()) {
               IndexedValue var10 = (IndexedValue)var7.next();
               int var3 = var10.component1();
               TypeProjection var8 = (TypeProjection)var10.component2();
               TypeParameterDescriptor var11;
               if (var14 != null) {
                  var11 = (TypeParameterDescriptor)CollectionsKt.getOrNull(var14, var3);
               } else {
                  var11 = null;
               }

               boolean var12;
               if (var11 != null && var2 != null && var2.contains(var11)) {
                  var12 = true;
               } else {
                  var12 = false;
               }

               if (!var12 && !var8.isStarProjection()) {
                  var0 = var8.getType();
                  Intrinsics.checkNotNullExpressionValue(var0, "argument.type");
                  var4 = containsSelfTypeParameter(var0, var1, var2);
               } else {
                  var4 = false;
               }

               if (var4) {
                  var4 = var5;
                  return var4;
               }
            }
         }

         var4 = false;
         return var4;
      }
   }

   public static final boolean containsTypeAliasParameters(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return contains(var0, (Function1)null.INSTANCE);
   }

   public static final TypeProjection createProjection(KotlinType var0, Variance var1, TypeParameterDescriptor var2) {
      Intrinsics.checkNotNullParameter(var0, "type");
      Intrinsics.checkNotNullParameter(var1, "projectionKind");
      Variance var3;
      if (var2 != null) {
         var3 = var2.getVariance();
      } else {
         var3 = null;
      }

      Variance var4 = var1;
      if (var3 == var1) {
         var4 = Variance.INVARIANT;
      }

      return (TypeProjection)(new TypeProjectionImpl(var4, var0));
   }

   public static final Set<TypeParameterDescriptor> extractTypeParametersFromUpperBounds(KotlinType var0, Set<? extends TypeParameterDescriptor> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Set var2 = (Set)(new LinkedHashSet());
      extractTypeParametersFromUpperBounds(var0, var0, var2, var1);
      return var2;
   }

   private static final void extractTypeParametersFromUpperBounds(KotlinType var0, KotlinType var1, Set<TypeParameterDescriptor> var2, Set<? extends TypeParameterDescriptor> var3) {
      ClassifierDescriptor var6 = var0.getConstructor().getDeclarationDescriptor();
      if (var6 instanceof TypeParameterDescriptor) {
         if (!Intrinsics.areEqual(var0.getConstructor(), var1.getConstructor())) {
            ((Collection)var2).add(var6);
         } else {
            Iterator var10 = ((TypeParameterDescriptor)var6).getUpperBounds().iterator();

            while(var10.hasNext()) {
               var0 = (KotlinType)var10.next();
               Intrinsics.checkNotNullExpressionValue(var0, "upperBound");
               extractTypeParametersFromUpperBounds(var0, var1, var2, var3);
            }
         }
      } else {
         var6 = var0.getConstructor().getDeclarationDescriptor();
         ClassifierDescriptorWithTypeParameters var11;
         if (var6 instanceof ClassifierDescriptorWithTypeParameters) {
            var11 = (ClassifierDescriptorWithTypeParameters)var6;
         } else {
            var11 = null;
         }

         List var12;
         if (var11 != null) {
            var12 = var11.getDeclaredTypeParameters();
         } else {
            var12 = null;
         }

         Iterator var7 = var0.getArguments().iterator();

         for(int var4 = 0; var7.hasNext(); ++var4) {
            TypeProjection var8 = (TypeProjection)var7.next();
            TypeParameterDescriptor var9;
            if (var12 != null) {
               var9 = (TypeParameterDescriptor)CollectionsKt.getOrNull(var12, var4);
            } else {
               var9 = null;
            }

            boolean var5;
            if (var9 != null && var3 != null && var3.contains(var9)) {
               var5 = true;
            } else {
               var5 = false;
            }

            if (!var5 && !var8.isStarProjection() && !CollectionsKt.contains((Iterable)var2, var8.getType().getConstructor().getDeclarationDescriptor()) && !Intrinsics.areEqual(var8.getType().getConstructor(), var1.getConstructor())) {
               var0 = var8.getType();
               Intrinsics.checkNotNullExpressionValue(var0, "argument.type");
               extractTypeParametersFromUpperBounds(var0, var1, var2, var3);
            }
         }
      }

   }

   public static final KotlinBuiltIns getBuiltIns(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      KotlinBuiltIns var1 = var0.getConstructor().getBuiltIns();
      Intrinsics.checkNotNullExpressionValue(var1, "constructor.builtIns");
      return var1;
   }

   public static final KotlinType getRepresentativeUpperBound(TypeParameterDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      List var4 = var0.getUpperBounds();
      Intrinsics.checkNotNullExpressionValue(var4, "upperBounds");
      ((Collection)var4).isEmpty();
      var4 = var0.getUpperBounds();
      Intrinsics.checkNotNullExpressionValue(var4, "upperBounds");
      Iterator var7 = ((Iterable)var4).iterator();

      KotlinType var5;
      Object var11;
      while(true) {
         boolean var3 = var7.hasNext();
         var11 = null;
         var5 = null;
         if (!var3) {
            break;
         }

         Object var6 = var7.next();
         ClassifierDescriptor var8 = ((KotlinType)var6).getConstructor().getDeclarationDescriptor();
         ClassDescriptor var12 = var5;
         if (var8 instanceof ClassDescriptor) {
            var12 = (ClassDescriptor)var8;
         }

         boolean var2 = false;
         boolean var1;
         if (var12 == null) {
            var1 = var2;
         } else {
            var1 = var2;
            if (var12.getKind() != ClassKind.INTERFACE) {
               var1 = var2;
               if (var12.getKind() != ClassKind.ANNOTATION_CLASS) {
                  var1 = true;
               }
            }
         }

         if (var1) {
            var11 = var6;
            break;
         }
      }

      var5 = (KotlinType)var11;
      KotlinType var13 = var5;
      if (var5 == null) {
         List var9 = var0.getUpperBounds();
         Intrinsics.checkNotNullExpressionValue(var9, "upperBounds");
         Object var10 = CollectionsKt.first(var9);
         Intrinsics.checkNotNullExpressionValue(var10, "upperBounds.first()");
         var13 = (KotlinType)var10;
      }

      return var13;
   }

   public static final boolean hasTypeParameterRecursiveBounds(TypeParameterDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "typeParameter");
      return hasTypeParameterRecursiveBounds$default(var0, (TypeConstructor)null, (Set)null, 6, (Object)null);
   }

   public static final boolean hasTypeParameterRecursiveBounds(TypeParameterDescriptor var0, TypeConstructor var1, Set<? extends TypeParameterDescriptor> var2) {
      Intrinsics.checkNotNullParameter(var0, "typeParameter");
      List var6 = var0.getUpperBounds();
      Intrinsics.checkNotNullExpressionValue(var6, "typeParameter.upperBounds");
      Iterable var8 = (Iterable)var6;
      boolean var5 = var8 instanceof Collection;
      boolean var4 = true;
      if (!var5 || !((Collection)var8).isEmpty()) {
         Iterator var9 = var8.iterator();

         while(var9.hasNext()) {
            KotlinType var7 = (KotlinType)var9.next();
            Intrinsics.checkNotNullExpressionValue(var7, "upperBound");
            boolean var3;
            if (!containsSelfTypeParameter(var7, var0.getDefaultType().getConstructor(), var2) || var1 != null && !Intrinsics.areEqual(var7.getConstructor(), var1)) {
               var3 = false;
            } else {
               var3 = true;
            }

            if (var3) {
               return var4;
            }
         }
      }

      var4 = false;
      return var4;
   }

   // $FF: synthetic method
   public static boolean hasTypeParameterRecursiveBounds$default(TypeParameterDescriptor var0, TypeConstructor var1, Set var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var1 = null;
      }

      if ((var3 & 4) != 0) {
         var2 = null;
      }

      return hasTypeParameterRecursiveBounds(var0, var1, var2);
   }

   public static final boolean isStubType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var3 = var0 instanceof AbstractStubType;
      boolean var2 = false;
      if (!var3) {
         boolean var1;
         if (var0 instanceof DefinitelyNotNullType && ((DefinitelyNotNullType)var0).getOriginal() instanceof AbstractStubType) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (!var1) {
            return var2;
         }
      }

      var2 = true;
      return var2;
   }

   public static final boolean isStubTypeForBuilderInference(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var3 = var0 instanceof StubTypeForBuilderInference;
      boolean var2 = false;
      if (!var3) {
         boolean var1;
         if (var0 instanceof DefinitelyNotNullType && ((DefinitelyNotNullType)var0).getOriginal() instanceof StubTypeForBuilderInference) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (!var1) {
            return var2;
         }
      }

      var2 = true;
      return var2;
   }

   public static final boolean isSubtypeOf(KotlinType var0, KotlinType var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "superType");
      return KotlinTypeChecker.DEFAULT.isSubtypeOf(var0, var1);
   }

   public static final boolean isTypeAliasParameter(ClassifierDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0 instanceof TypeParameterDescriptor && ((TypeParameterDescriptor)var0).getContainingDeclaration() instanceof TypeAliasDescriptor) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isTypeParameter(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return TypeUtils.isTypeParameter(var0);
   }

   public static final boolean isUnresolvedType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "type");
      boolean var1;
      if (var0 instanceof ErrorType && ((ErrorType)var0).getKind().isUnresolved()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final KotlinType makeNotNullable(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0 = TypeUtils.makeNotNullable(var0);
      Intrinsics.checkNotNullExpressionValue(var0, "makeNotNullable(this)");
      return var0;
   }

   public static final KotlinType makeNullable(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0 = TypeUtils.makeNullable(var0);
      Intrinsics.checkNotNullExpressionValue(var0, "makeNullable(this)");
      return var0;
   }

   public static final KotlinType replaceAnnotations(KotlinType var0, Annotations var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "newAnnotations");
      return var0.getAnnotations().isEmpty() && var1.isEmpty() ? var0 : (KotlinType)var0.unwrap().replaceAttributes(TypeAttributesKt.replaceAnnotations(var0.getAttributes(), var1));
   }

   public static final KotlinType replaceArgumentsWithStarProjectionOrMapped(KotlinType var0, TypeSubstitutor var1, Map<TypeConstructor, ? extends TypeProjection> var2, Variance var3, Set<? extends TypeParameterDescriptor> var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "substitutor");
      Intrinsics.checkNotNullParameter(var2, "substitutionMap");
      Intrinsics.checkNotNullParameter(var3, "variance");
      UnwrappedType var9 = var0.unwrap();
      boolean var5;
      SimpleType var6;
      SimpleType var7;
      UnwrappedType var13;
      List var14;
      Iterable var15;
      TypeProjection var16;
      if (var9 instanceof FlexibleType) {
         FlexibleType var8 = (FlexibleType)var9;
         var7 = var8.getLowerBound();
         var6 = var7;
         Collection var10;
         Iterator var11;
         TypeParameterDescriptor var12;
         if (!var7.getConstructor().getParameters().isEmpty()) {
            if (var7.getConstructor().getDeclarationDescriptor() == null) {
               var6 = var7;
            } else {
               var14 = var7.getConstructor().getParameters();
               Intrinsics.checkNotNullExpressionValue(var14, "constructor.parameters");
               var15 = (Iterable)var14;
               var10 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var15, 10)));
               var11 = var15.iterator();

               while(true) {
                  if (!var11.hasNext()) {
                     var6 = TypeSubstitutionKt.replace$default(var7, (List)var10, (TypeAttributes)null, 2, (Object)null);
                     break;
                  }

                  var12 = (TypeParameterDescriptor)var11.next();
                  var16 = (TypeProjection)CollectionsKt.getOrNull(var0.getArguments(), var12.getIndex());
                  if (var4 != null && var4.contains(var12)) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  if (var5 || var16 == null || !var2.containsKey(var16.getType().getConstructor())) {
                     var16 = (TypeProjection)(new StarProjectionImpl(var12));
                  }

                  var10.add(var16);
               }
            }
         }

         SimpleType var19 = var8.getUpperBound();
         var7 = var19;
         if (!var19.getConstructor().getParameters().isEmpty()) {
            if (var19.getConstructor().getDeclarationDescriptor() == null) {
               var7 = var19;
            } else {
               List var17 = var19.getConstructor().getParameters();
               Intrinsics.checkNotNullExpressionValue(var17, "constructor.parameters");
               Iterable var18 = (Iterable)var17;
               var10 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var18, 10)));
               var11 = var18.iterator();

               while(true) {
                  if (!var11.hasNext()) {
                     var7 = TypeSubstitutionKt.replace$default(var19, (List)var10, (TypeAttributes)null, 2, (Object)null);
                     break;
                  }

                  var12 = (TypeParameterDescriptor)var11.next();
                  TypeProjection var20 = (TypeProjection)CollectionsKt.getOrNull(var0.getArguments(), var12.getIndex());
                  if (var4 != null && var4.contains(var12)) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  if (var5 || var20 == null || !var2.containsKey(var20.getType().getConstructor())) {
                     var20 = (TypeProjection)(new StarProjectionImpl(var12));
                  }

                  var10.add(var20);
               }
            }
         }

         var13 = KotlinTypeFactory.flexibleType(var6, var7);
      } else {
         if (!(var9 instanceof SimpleType)) {
            throw new NoWhenBranchMatchedException();
         }

         var7 = (SimpleType)var9;
         var6 = var7;
         if (!var7.getConstructor().getParameters().isEmpty()) {
            if (var7.getConstructor().getDeclarationDescriptor() == null) {
               var6 = var7;
            } else {
               var14 = var7.getConstructor().getParameters();
               Intrinsics.checkNotNullExpressionValue(var14, "constructor.parameters");
               var15 = (Iterable)var14;
               Collection var21 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var15, 10)));
               Iterator var22 = var15.iterator();

               while(true) {
                  if (!var22.hasNext()) {
                     var6 = TypeSubstitutionKt.replace$default(var7, (List)var21, (TypeAttributes)null, 2, (Object)null);
                     break;
                  }

                  TypeParameterDescriptor var23 = (TypeParameterDescriptor)var22.next();
                  var16 = (TypeProjection)CollectionsKt.getOrNull(var0.getArguments(), var23.getIndex());
                  if (var4 != null && var4.contains(var23)) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  if (var5 || var16 == null || !var2.containsKey(var16.getType().getConstructor())) {
                     var16 = (TypeProjection)(new StarProjectionImpl(var23));
                  }

                  var21.add(var16);
               }
            }
         }

         var13 = (UnwrappedType)var6;
      }

      var0 = var1.safeSubstitute((KotlinType)TypeWithEnhancementKt.inheritEnhancement(var13, (KotlinType)var9), var3);
      Intrinsics.checkNotNullExpressionValue(var0, "replaceArgumentsByParame…ubstitute(it, variance) }");
      return var0;
   }

   public static final KotlinType replaceArgumentsWithStarProjections(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      UnwrappedType var3 = var0.unwrap();
      SimpleType var1;
      SimpleType var5;
      List var6;
      Collection var7;
      UnwrappedType var11;
      if (var3 instanceof FlexibleType) {
         FlexibleType var2 = (FlexibleType)var3;
         var1 = var2.getLowerBound();
         var5 = var1;
         Iterable var4;
         Iterator var14;
         if (!var1.getConstructor().getParameters().isEmpty()) {
            if (var1.getConstructor().getDeclarationDescriptor() == null) {
               var5 = var1;
            } else {
               var6 = var1.getConstructor().getParameters();
               Intrinsics.checkNotNullExpressionValue(var6, "constructor.parameters");
               var4 = (Iterable)var6;
               var7 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10)));
               var14 = var4.iterator();

               while(var14.hasNext()) {
                  var7.add(new StarProjectionImpl((TypeParameterDescriptor)var14.next()));
               }

               var5 = TypeSubstitutionKt.replace$default(var1, (List)var7, (TypeAttributes)null, 2, (Object)null);
            }
         }

         SimpleType var10 = var2.getUpperBound();
         var1 = var10;
         if (!var10.getConstructor().getParameters().isEmpty()) {
            if (var10.getConstructor().getDeclarationDescriptor() == null) {
               var1 = var10;
            } else {
               List var8 = var10.getConstructor().getParameters();
               Intrinsics.checkNotNullExpressionValue(var8, "constructor.parameters");
               var4 = (Iterable)var8;
               Collection var9 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10)));
               var14 = var4.iterator();

               while(var14.hasNext()) {
                  var9.add(new StarProjectionImpl((TypeParameterDescriptor)var14.next()));
               }

               var1 = TypeSubstitutionKt.replace$default(var10, (List)var9, (TypeAttributes)null, 2, (Object)null);
            }
         }

         var11 = KotlinTypeFactory.flexibleType(var5, var1);
      } else {
         if (!(var3 instanceof SimpleType)) {
            throw new NoWhenBranchMatchedException();
         }

         var1 = (SimpleType)var3;
         var5 = var1;
         if (!var1.getConstructor().getParameters().isEmpty()) {
            if (var1.getConstructor().getDeclarationDescriptor() == null) {
               var5 = var1;
            } else {
               var6 = var1.getConstructor().getParameters();
               Intrinsics.checkNotNullExpressionValue(var6, "constructor.parameters");
               Iterable var12 = (Iterable)var6;
               var7 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var12, 10)));
               Iterator var13 = var12.iterator();

               while(var13.hasNext()) {
                  var7.add(new StarProjectionImpl((TypeParameterDescriptor)var13.next()));
               }

               var5 = TypeSubstitutionKt.replace$default(var1, (List)var7, (TypeAttributes)null, 2, (Object)null);
            }
         }

         var11 = (UnwrappedType)var5;
      }

      return (KotlinType)TypeWithEnhancementKt.inheritEnhancement(var11, (KotlinType)var3);
   }

   public static final boolean requiresTypeAliasExpansion(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return contains(var0, (Function1)null.INSTANCE);
   }

   public static final boolean shouldBeUpdated(KotlinType var0) {
      boolean var1;
      if (var0 != null && !contains(var0, (Function1)null.INSTANCE)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }
}
