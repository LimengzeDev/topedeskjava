package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

public abstract class NonReportingOverrideStrategy extends OverridingStrategy {
   protected abstract void conflict(CallableMemberDescriptor var1, CallableMemberDescriptor var2);

   public void inheritanceConflict(CallableMemberDescriptor var1, CallableMemberDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "first");
      Intrinsics.checkNotNullParameter(var2, "second");
      this.conflict(var1, var2);
   }

   public void overrideConflict(CallableMemberDescriptor var1, CallableMemberDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "fromSuper");
      Intrinsics.checkNotNullParameter(var2, "fromCurrent");
      this.conflict(var1, var2);
   }
}
