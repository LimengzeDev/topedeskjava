package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.BuiltInAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class FunctionTypesKt {
   public static final int contextFunctionTypeParamsCount(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      AnnotationDescriptor var1 = var0.getAnnotations().findAnnotation(StandardNames.FqNames.contextFunctionTypeParams);
      if (var1 == null) {
         return 0;
      } else {
         ConstantValue var2 = (ConstantValue)MapsKt.getValue(var1.getAllValueArguments(), StandardNames.CONTEXT_FUNCTION_TYPE_PARAMETER_COUNT_NAME);
         Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
         return ((Number)((IntValue)var2).getValue()).intValue();
      }
   }

   public static final SimpleType createFunctionType(KotlinBuiltIns var0, Annotations var1, KotlinType var2, List<? extends KotlinType> var3, List<? extends KotlinType> var4, List<Name> var5, KotlinType var6, boolean var7) {
      Intrinsics.checkNotNullParameter(var0, "builtIns");
      Intrinsics.checkNotNullParameter(var1, "annotations");
      Intrinsics.checkNotNullParameter(var3, "contextReceiverTypes");
      Intrinsics.checkNotNullParameter(var4, "parameterTypes");
      Intrinsics.checkNotNullParameter(var6, "returnType");
      var5 = getFunctionTypeArgumentProjections(var2, var3, var4, var5, var6, var0);
      int var10 = var4.size();
      int var9 = var3.size();
      byte var8;
      if (var2 == null) {
         var8 = 0;
      } else {
         var8 = 1;
      }

      ClassDescriptor var12 = getFunctionDescriptor(var0, var10 + var9 + var8, var7);
      Annotations var11 = var1;
      if (var2 != null) {
         var11 = withExtensionFunctionAnnotation(var1, var0);
      }

      var1 = var11;
      if (((Collection)var3).isEmpty() ^ true) {
         var1 = withContextReceiversFunctionAnnotation(var11, var0, var3.size());
      }

      return KotlinTypeFactory.simpleNotNullType(TypeAttributesKt.toDefaultAttributes(var1), var12, var5);
   }

   // $FF: synthetic method
   public static SimpleType createFunctionType$default(KotlinBuiltIns var0, Annotations var1, KotlinType var2, List var3, List var4, List var5, KotlinType var6, boolean var7, int var8, Object var9) {
      if ((var8 & 128) != 0) {
         var7 = false;
      }

      return createFunctionType(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static final Name extractParameterNameFromFunctionTypeArgument(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      AnnotationDescriptor var1 = var0.getAnnotations().findAnnotation(StandardNames.FqNames.parameterName);
      if (var1 == null) {
         return null;
      } else {
         Object var2 = CollectionsKt.singleOrNull((Iterable)var1.getAllValueArguments().values());
         StringValue var3;
         if (var2 instanceof StringValue) {
            var3 = (StringValue)var2;
         } else {
            var3 = null;
         }

         if (var3 != null) {
            String var4 = (String)var3.getValue();
            if (var4 != null) {
               if (!Name.isValidIdentifier(var4)) {
                  var4 = null;
               }

               if (var4 != null) {
                  return Name.identifier(var4);
               }
            }
         }

         return null;
      }
   }

   public static final List<KotlinType> getContextReceiverTypesFromFunctionType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      isBuiltinFunctionalType(var0);
      int var1 = contextFunctionTypeParamsCount(var0);
      List var4;
      if (var1 == 0) {
         var4 = CollectionsKt.emptyList();
      } else {
         Iterable var2 = (Iterable)var0.getArguments().subList(0, var1);
         Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            KotlinType var6 = ((TypeProjection)var3.next()).getType();
            Intrinsics.checkNotNullExpressionValue(var6, "it.type");
            var5.add(var6);
         }

         var4 = (List)var5;
      }

      return var4;
   }

   public static final ClassDescriptor getFunctionDescriptor(KotlinBuiltIns var0, int var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "builtIns");
      ClassDescriptor var3;
      if (var2) {
         var3 = var0.getSuspendFunction(var1);
      } else {
         var3 = var0.getFunction(var1);
      }

      Intrinsics.checkNotNullExpressionValue(var3, "if (isSuspendFunction) b…tFunction(parameterCount)");
      return var3;
   }

   public static final List<TypeProjection> getFunctionTypeArgumentProjections(KotlinType var0, List<? extends KotlinType> var1, List<? extends KotlinType> var2, List<Name> var3, KotlinType var4, KotlinBuiltIns var5) {
      Intrinsics.checkNotNullParameter(var1, "contextReceiverTypes");
      Intrinsics.checkNotNullParameter(var2, "parameterTypes");
      Intrinsics.checkNotNullParameter(var4, "returnType");
      Intrinsics.checkNotNullParameter(var5, "builtIns");
      int var8 = var2.size();
      int var9 = var1.size();
      byte var7 = 0;
      int var6;
      if (var0 != null) {
         var6 = 1;
      } else {
         var6 = 0;
      }

      ArrayList var10 = new ArrayList(var8 + var9 + var6 + 1);
      Iterable var11 = (Iterable)var1;
      Collection var15 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var11, 10)));
      Iterator var23 = var11.iterator();

      while(var23.hasNext()) {
         var15.add(TypeUtilsKt.asTypeProjection((KotlinType)var23.next()));
      }

      var10.addAll((Collection)((List)var15));
      Collection var24 = (Collection)var10;
      TypeProjection var14;
      if (var0 != null) {
         var14 = TypeUtilsKt.asTypeProjection(var0);
      } else {
         var14 = null;
      }

      kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(var24, var14);
      Iterator var12 = ((Iterable)var2).iterator();

      for(var6 = var7; var12.hasNext(); ++var6) {
         Object var16 = var12.next();
         if (var6 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         Name var17;
         KotlinType var20;
         label39: {
            var20 = (KotlinType)var16;
            if (var3 != null) {
               var17 = (Name)var3.get(var6);
               if (var17 != null && !var17.isSpecial()) {
                  break label39;
               }
            }

            var17 = null;
         }

         KotlinType var18 = var20;
         if (var17 != null) {
            FqName var13 = StandardNames.FqNames.parameterName;
            Name var19 = Name.identifier("name");
            String var21 = var17.asString();
            Intrinsics.checkNotNullExpressionValue(var21, "name.asString()");
            BuiltInAnnotationDescriptor var22 = new BuiltInAnnotationDescriptor(var5, var13, MapsKt.mapOf(TuplesKt.to(var19, new StringValue(var21))));
            var18 = TypeUtilsKt.replaceAnnotations(var20, Annotations.Companion.create(CollectionsKt.plus((Iterable)var20.getAnnotations(), var22)));
         }

         var24.add(TypeUtilsKt.asTypeProjection(var18));
      }

      var10.add(TypeUtilsKt.asTypeProjection(var4));
      return (List)var10;
   }

   public static final FunctionClassKind getFunctionalClassKind(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (!(var0 instanceof ClassDescriptor)) {
         return null;
      } else {
         return !KotlinBuiltIns.isUnderKotlinPackage(var0) ? null : getFunctionalClassKind(DescriptorUtilsKt.getFqNameUnsafe(var0));
      }
   }

   private static final FunctionClassKind getFunctionalClassKind(FqNameUnsafe var0) {
      if (var0.isSafe() && !var0.isRoot()) {
         FunctionClassKind.Companion var1 = FunctionClassKind.Companion;
         String var2 = var0.shortName().asString();
         Intrinsics.checkNotNullExpressionValue(var2, "shortName().asString()");
         FqName var3 = var0.toSafe().parent();
         Intrinsics.checkNotNullExpressionValue(var3, "toSafe().parent()");
         return var1.getFunctionalClassKind(var2, var3);
      } else {
         return null;
      }
   }

   public static final KotlinType getReceiverTypeFromFunctionType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      isBuiltinFunctionalType(var0);
      if (!isTypeAnnotatedWithExtensionFunctionType(var0)) {
         return null;
      } else {
         int var1 = contextFunctionTypeParamsCount(var0);
         return ((TypeProjection)var0.getArguments().get(var1)).getType();
      }
   }

   public static final KotlinType getReturnTypeFromFunctionType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      isBuiltinFunctionalType(var0);
      var0 = ((TypeProjection)CollectionsKt.last(var0.getArguments())).getType();
      Intrinsics.checkNotNullExpressionValue(var0, "arguments.last().type");
      return var0;
   }

   public static final List<TypeProjection> getValueParameterTypesFromFunctionType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      isBuiltinFunctionalType(var0);
      List var1 = var0.getArguments();
      return var1.subList(contextFunctionTypeParamsCount(var0) + isBuiltinExtensionFunctionalType(var0), var1.size() - 1);
   }

   public static final boolean isBuiltinExtensionFunctionalType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (isBuiltinFunctionalType(var0) && isTypeAnnotatedWithExtensionFunctionType(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isBuiltinFunctionalClassDescriptor(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      FunctionClassKind var2 = getFunctionalClassKind(var0);
      boolean var1;
      if (var2 != FunctionClassKind.Function && var2 != FunctionClassKind.SuspendFunction) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static final boolean isBuiltinFunctionalType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassifierDescriptor var2 = var0.getConstructor().getDeclarationDescriptor();
      boolean var1 = true;
      if (var2 == null || !isBuiltinFunctionalClassDescriptor((DeclarationDescriptor)var2)) {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isFunctionType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassifierDescriptor var2 = var0.getConstructor().getDeclarationDescriptor();
      FunctionClassKind var3;
      if (var2 != null) {
         var3 = getFunctionalClassKind((DeclarationDescriptor)var2);
      } else {
         var3 = null;
      }

      boolean var1;
      if (var3 == FunctionClassKind.Function) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isSuspendFunctionType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassifierDescriptor var2 = var0.getConstructor().getDeclarationDescriptor();
      FunctionClassKind var3;
      if (var2 != null) {
         var3 = getFunctionalClassKind((DeclarationDescriptor)var2);
      } else {
         var3 = null;
      }

      boolean var1;
      if (var3 == FunctionClassKind.SuspendFunction) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static final boolean isTypeAnnotatedWithExtensionFunctionType(KotlinType var0) {
      boolean var1;
      if (var0.getAnnotations().findAnnotation(StandardNames.FqNames.extensionFunctionType) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final Annotations withContextReceiversFunctionAnnotation(Annotations var0, KotlinBuiltIns var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "builtIns");
      if (!var0.hasAnnotation(StandardNames.FqNames.contextFunctionTypeParams)) {
         var0 = Annotations.Companion.create(CollectionsKt.plus((Iterable)var0, new BuiltInAnnotationDescriptor(var1, StandardNames.FqNames.contextFunctionTypeParams, MapsKt.mapOf(TuplesKt.to(StandardNames.CONTEXT_FUNCTION_TYPE_PARAMETER_COUNT_NAME, new IntValue(var2))))));
      }

      return var0;
   }

   public static final Annotations withExtensionFunctionAnnotation(Annotations var0, KotlinBuiltIns var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "builtIns");
      if (!var0.hasAnnotation(StandardNames.FqNames.extensionFunctionType)) {
         var0 = Annotations.Companion.create(CollectionsKt.plus((Iterable)var0, new BuiltInAnnotationDescriptor(var1, StandardNames.FqNames.extensionFunctionType, MapsKt.emptyMap())));
      }

      return var0;
   }
}
