package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

public final class EmptyPackageFragmentDescriptor extends PackageFragmentDescriptorImpl {
   public EmptyPackageFragmentDescriptor(ModuleDescriptor var1, FqName var2) {
      Intrinsics.checkNotNullParameter(var1, "module");
      Intrinsics.checkNotNullParameter(var2, "fqName");
      super(var1, var2);
   }

   public MemberScope.Empty getMemberScope() {
      return MemberScope.Empty.INSTANCE;
   }
}
