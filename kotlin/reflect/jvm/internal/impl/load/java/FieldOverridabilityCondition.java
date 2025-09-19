package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.JavaDescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;

public final class FieldOverridabilityCondition implements ExternalOverridabilityCondition {
   public ExternalOverridabilityCondition.Contract getContract() {
      return ExternalOverridabilityCondition.Contract.BOTH;
   }

   public ExternalOverridabilityCondition.Result isOverridable(CallableDescriptor var1, CallableDescriptor var2, ClassDescriptor var3) {
      Intrinsics.checkNotNullParameter(var1, "superDescriptor");
      Intrinsics.checkNotNullParameter(var2, "subDescriptor");
      if (var2 instanceof PropertyDescriptor && var1 instanceof PropertyDescriptor) {
         PropertyDescriptor var5 = (PropertyDescriptor)var2;
         Name var6 = var5.getName();
         PropertyDescriptor var4 = (PropertyDescriptor)var1;
         if (!Intrinsics.areEqual(var6, var4.getName())) {
            return ExternalOverridabilityCondition.Result.UNKNOWN;
         } else if (JavaDescriptorUtilKt.isJavaField(var5) && JavaDescriptorUtilKt.isJavaField(var4)) {
            return ExternalOverridabilityCondition.Result.OVERRIDABLE;
         } else {
            return !JavaDescriptorUtilKt.isJavaField(var5) && !JavaDescriptorUtilKt.isJavaField(var4) ? ExternalOverridabilityCondition.Result.UNKNOWN : ExternalOverridabilityCondition.Result.INCOMPATIBLE;
         }
      } else {
         return ExternalOverridabilityCondition.Result.UNKNOWN;
      }
   }
}
