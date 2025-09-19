package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class MethodSignatureMappingKt {
   private static final void appendErasedType(StringBuilder var0, KotlinType var1) {
      var0.append(mapToJvmType(var1));
   }

   public static final String computeJvmDescriptor(FunctionDescriptor var0, boolean var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      StringBuilder var4 = new StringBuilder();
      if (var2) {
         String var3;
         if (var0 instanceof ConstructorDescriptor) {
            var3 = "<init>";
         } else {
            var3 = var0.getName().asString();
            Intrinsics.checkNotNullExpressionValue(var3, "name.asString()");
         }

         var4.append(var3);
      }

      var4.append("(");
      ReceiverParameterDescriptor var8 = var0.getExtensionReceiverParameter();
      if (var8 != null) {
         KotlinType var9 = var8.getType();
         Intrinsics.checkNotNullExpressionValue(var9, "it.type");
         appendErasedType(var4, var9);
      }

      Iterator var10 = var0.getValueParameters().iterator();

      while(var10.hasNext()) {
         KotlinType var5 = ((ValueParameterDescriptor)var10.next()).getType();
         Intrinsics.checkNotNullExpressionValue(var5, "parameter.type");
         appendErasedType(var4, var5);
      }

      var4.append(")");
      if (var1) {
         if (DescriptorBasedTypeSignatureMappingKt.hasVoidReturnType((CallableDescriptor)var0)) {
            var4.append("V");
         } else {
            KotlinType var6 = var0.getReturnType();
            Intrinsics.checkNotNull(var6);
            appendErasedType(var4, var6);
         }
      }

      String var7 = var4.toString();
      Intrinsics.checkNotNullExpressionValue(var7, "StringBuilder().apply(builderAction).toString()");
      return var7;
   }

   // $FF: synthetic method
   public static String computeJvmDescriptor$default(FunctionDescriptor var0, boolean var1, boolean var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = true;
      }

      if ((var3 & 2) != 0) {
         var2 = true;
      }

      return computeJvmDescriptor(var0, var1, var2);
   }

   public static final String computeJvmSignature(CallableDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      SignatureBuildingComponents var2 = SignatureBuildingComponents.INSTANCE;
      if (DescriptorUtils.isLocal((DeclarationDescriptor)var0)) {
         return null;
      } else {
         DeclarationDescriptor var1 = var0.getContainingDeclaration();
         ClassDescriptor var4;
         if (var1 instanceof ClassDescriptor) {
            var4 = (ClassDescriptor)var1;
         } else {
            var4 = null;
         }

         if (var4 == null) {
            return null;
         } else if (var4.getName().isSpecial()) {
            return null;
         } else {
            var0 = var0.getOriginal();
            SimpleFunctionDescriptor var3;
            if (var0 instanceof SimpleFunctionDescriptor) {
               var3 = (SimpleFunctionDescriptor)var0;
            } else {
               var3 = null;
            }

            return var3 == null ? null : MethodSignatureBuildingUtilsKt.signature(var2, var4, computeJvmDescriptor$default((FunctionDescriptor)var3, false, false, 3, (Object)null));
         }
      }
   }

   public static final boolean forceSingleValueParameterBoxing(CallableDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "f");
      boolean var1 = var0 instanceof FunctionDescriptor;
      boolean var2 = false;
      if (!var1) {
         return false;
      } else {
         FunctionDescriptor var4 = (FunctionDescriptor)var0;
         var1 = var2;
         if (Intrinsics.areEqual(var4.getName().asString(), "remove")) {
            var1 = var2;
            if (var4.getValueParameters().size() == 1) {
               if (SpecialBuiltinMembers.isFromJavaOrBuiltins((CallableMemberDescriptor)var0)) {
                  var1 = var2;
               } else {
                  List var5 = var4.getOriginal().getValueParameters();
                  Intrinsics.checkNotNullExpressionValue(var5, "f.original.valueParameters");
                  KotlinType var6 = ((ValueParameterDescriptor)CollectionsKt.single(var5)).getType();
                  Intrinsics.checkNotNullExpressionValue(var6, "f.original.valueParameters.single().type");
                  JvmType var7 = mapToJvmType(var6);
                  var1 = var7 instanceof JvmType.Primitive;
                  JvmPrimitiveType var3 = null;
                  JvmType.Primitive var8;
                  if (var1) {
                     var8 = (JvmType.Primitive)var7;
                  } else {
                     var8 = null;
                  }

                  if (var8 != null) {
                     var3 = var8.getJvmPrimitiveType();
                  }

                  if (var3 != JvmPrimitiveType.INT) {
                     return false;
                  }

                  FunctionDescriptor var9 = BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava(var4);
                  if (var9 == null) {
                     return false;
                  }

                  List var11 = var9.getOriginal().getValueParameters();
                  Intrinsics.checkNotNullExpressionValue(var11, "overridden.original.valueParameters");
                  KotlinType var12 = ((ValueParameterDescriptor)CollectionsKt.single(var11)).getType();
                  Intrinsics.checkNotNullExpressionValue(var12, "overridden.original.valueParameters.single().type");
                  JvmType var13 = mapToJvmType(var12);
                  DeclarationDescriptor var10 = var9.getContainingDeclaration();
                  Intrinsics.checkNotNullExpressionValue(var10, "overridden.containingDeclaration");
                  var1 = var2;
                  if (Intrinsics.areEqual(DescriptorUtilsKt.getFqNameUnsafe(var10), StandardNames.FqNames.mutableCollection.toUnsafe())) {
                     var1 = var2;
                     if (var13 instanceof JvmType.Object) {
                        var1 = var2;
                        if (Intrinsics.areEqual(((JvmType.Object)var13).getInternalName(), "java/lang/Object")) {
                           var1 = true;
                        }
                     }
                  }
               }
            }
         }

         return var1;
      }
   }

   public static final String getInternalName(ClassDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      JavaToKotlinClassMap var1 = JavaToKotlinClassMap.INSTANCE;
      FqNameUnsafe var2 = DescriptorUtilsKt.getFqNameSafe((DeclarationDescriptor)var0).toUnsafe();
      Intrinsics.checkNotNullExpressionValue(var2, "fqNameSafe.toUnsafe()");
      ClassId var4 = var1.mapKotlinToJava(var2);
      if (var4 != null) {
         String var3 = JvmClassName.byClassId(var4).getInternalName();
         Intrinsics.checkNotNullExpressionValue(var3, "byClassId(it).internalName");
         return var3;
      } else {
         return DescriptorBasedTypeSignatureMappingKt.computeInternalName$default(var0, (TypeMappingConfiguration)null, 2, (Object)null);
      }
   }

   public static final JvmType mapToJvmType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (JvmType)DescriptorBasedTypeSignatureMappingKt.mapType$default(var0, (JvmTypeFactory)JvmTypeFactoryImpl.INSTANCE, TypeMappingMode.DEFAULT, (TypeMappingConfiguration)TypeMappingConfigurationImpl.INSTANCE, (JvmDescriptorTypeWriter)null, (Function3)null, 32, (Object)null);
   }
}
