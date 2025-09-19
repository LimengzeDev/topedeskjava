package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public interface PackageFragmentProviderOptimized extends PackageFragmentProvider {
   void collectPackageFragments(FqName var1, Collection<PackageFragmentDescriptor> var2);

   boolean isEmpty(FqName var1);
}
