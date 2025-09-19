package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

public abstract class OverridingStrategy {
   public abstract void addFakeOverride(CallableMemberDescriptor var1);

   public abstract void inheritanceConflict(CallableMemberDescriptor var1, CallableMemberDescriptor var2);

   public abstract void overrideConflict(CallableMemberDescriptor var1, CallableMemberDescriptor var2);

   public void setOverriddenDescriptors(CallableMemberDescriptor var1, Collection<? extends CallableMemberDescriptor> var2) {
      Intrinsics.checkNotNullParameter(var1, "member");
      Intrinsics.checkNotNullParameter(var2, "overridden");
      var1.setOverriddenDescriptors(var2);
   }
}
