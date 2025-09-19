package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.deprecation.DeprecationLevelValue;
import kotlin.reflect.jvm.internal.impl.resolve.deprecation.DescriptorBasedDeprecationInfo;

public final class DeprecationCausedByFunctionNInfo extends DescriptorBasedDeprecationInfo {
   private final DeclarationDescriptor target;

   public DeprecationCausedByFunctionNInfo(DeclarationDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "target");
      super();
      this.target = var1;
   }

   public DeprecationLevelValue getDeprecationLevel() {
      return DeprecationLevelValue.ERROR;
   }
}
