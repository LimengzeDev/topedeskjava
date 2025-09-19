package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class BuiltinMethodsWithDifferentJvmName extends SpecialGenericSignatures {
   public static final BuiltinMethodsWithDifferentJvmName INSTANCE = new BuiltinMethodsWithDifferentJvmName();

   private BuiltinMethodsWithDifferentJvmName() {
   }

   public final Name getJvmName(SimpleFunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
      Map var2 = SpecialGenericSignatures.Companion.getSIGNATURE_TO_JVM_REPRESENTATION_NAME();
      String var3 = MethodSignatureMappingKt.computeJvmSignature((CallableDescriptor)var1);
      return var3 == null ? null : (Name)var2.get(var3);
   }

   public final boolean isBuiltinFunctionWithDifferentNameInJvm(SimpleFunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
      boolean var3 = KotlinBuiltIns.isBuiltIn((DeclarationDescriptor)var1);
      boolean var2 = true;
      if (!var3 || DescriptorUtilsKt.firstOverridden$default((CallableMemberDescriptor)var1, false, (Function1)(new Function1<CallableMemberDescriptor, Boolean>(var1) {
         final SimpleFunctionDescriptor $functionDescriptor;

         {
            this.$functionDescriptor = var1;
         }

         public final Boolean invoke(CallableMemberDescriptor var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            return SpecialGenericSignatures.Companion.getSIGNATURE_TO_JVM_REPRESENTATION_NAME().containsKey(MethodSignatureMappingKt.computeJvmSignature((CallableDescriptor)this.$functionDescriptor));
         }
      }), 1, (Object)null) == null) {
         var2 = false;
      }

      return var2;
   }

   public final boolean isRemoveAtByIndex(SimpleFunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      boolean var2;
      if (Intrinsics.areEqual(var1.getName().asString(), "removeAt") && Intrinsics.areEqual(MethodSignatureMappingKt.computeJvmSignature((CallableDescriptor)var1), SpecialGenericSignatures.Companion.getREMOVE_AT_NAME_AND_SIGNATURE().getSignature())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
}
