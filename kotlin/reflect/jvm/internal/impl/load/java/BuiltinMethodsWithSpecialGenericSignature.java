package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class BuiltinMethodsWithSpecialGenericSignature extends SpecialGenericSignatures {
   public static final BuiltinMethodsWithSpecialGenericSignature INSTANCE = new BuiltinMethodsWithSpecialGenericSignature();

   private BuiltinMethodsWithSpecialGenericSignature() {
   }

   private final boolean getHasErasedValueParametersInJava(CallableMemberDescriptor var1) {
      return CollectionsKt.contains((Iterable)SpecialGenericSignatures.Companion.getERASED_VALUE_PARAMETERS_SIGNATURES(), MethodSignatureMappingKt.computeJvmSignature((CallableDescriptor)var1));
   }

   @JvmStatic
   public static final FunctionDescriptor getOverriddenBuiltinFunctionWithErasedValueParametersInJava(FunctionDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "functionDescriptor");
      BuiltinMethodsWithSpecialGenericSignature var1 = INSTANCE;
      Name var2 = var0.getName();
      Intrinsics.checkNotNullExpressionValue(var2, "functionDescriptor.name");
      return !var1.getSameAsBuiltinMethodWithErasedValueParameters(var2) ? null : (FunctionDescriptor)DescriptorUtilsKt.firstOverridden$default((CallableMemberDescriptor)var0, false, (Function1)null.INSTANCE, 1, (Object)null);
   }

   @JvmStatic
   public static final SpecialGenericSignatures.SpecialSignatureInfo getSpecialSignatureInfo(CallableMemberDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (!SpecialGenericSignatures.Companion.getERASED_VALUE_PARAMETERS_SHORT_NAMES().contains(var0.getName())) {
         return null;
      } else {
         var0 = DescriptorUtilsKt.firstOverridden$default(var0, false, (Function1)null.INSTANCE, 1, (Object)null);
         if (var0 != null) {
            String var1 = MethodSignatureMappingKt.computeJvmSignature((CallableDescriptor)var0);
            if (var1 != null) {
               return SpecialGenericSignatures.Companion.getSpecialSignatureInfo(var1);
            }
         }

         return null;
      }
   }

   public final boolean getSameAsBuiltinMethodWithErasedValueParameters(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      return SpecialGenericSignatures.Companion.getERASED_VALUE_PARAMETERS_SHORT_NAMES().contains(var1);
   }
}
